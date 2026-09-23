

#define	_IP_VHL

#include <sys/param.h>
#include <sys/systm.h>
#include <sys/kernel.h>
#include <sys/sysctl.h>
#include <sys/mbuf.h>
#include <sys/domain.h>
#include <sys/protosw.h>
#include <sys/socket.h>
#include <sys/socketvar.h>

#include <net/route.h>
#include <net/ntstat.h>
#include <net/if_var.h>
#include <net/if.h>
#include <net/if_types.h>

#include <netinet/in.h>
#include <netinet/in_systm.h>
#include <netinet/in_var.h>
#include <netinet/ip.h>
#include <netinet/in_pcb.h>
#include <netinet/ip_var.h>
#include <mach/sdt.h>
#if INET6
#include <netinet6/in6_pcb.h>
#include <netinet/ip6.h>
#include <netinet6/ip6_var.h>
#endif
#include <netinet/tcp.h>
#define	TCPOUTFLAGS
#include <netinet/tcp_fsm.h>
#include <netinet/tcp_seq.h>
#include <netinet/tcp_timer.h>
#include <netinet/tcp_var.h>
#include <netinet/tcpip.h>
#include <netinet/tcp_cc.h>
#if TCPDEBUG
#include <netinet/tcp_debug.h>
#endif
#include <sys/kdebug.h>
#include <mach/sdt.h>

#if IPSEC
#include <netinet6/ipsec.h>
#endif 

#if CONFIG_MACF_NET
#include <security/mac_framework.h>
#endif 

#include <netinet/lro_ext.h>

#define DBG_LAYER_BEG		NETDBG_CODE(DBG_NETTCP, 1)
#define DBG_LAYER_END		NETDBG_CODE(DBG_NETTCP, 3)
#define DBG_FNC_TCP_OUTPUT	NETDBG_CODE(DBG_NETTCP, (4 << 8) | 1)

#ifdef notyet
extern struct mbuf *m_copypack();
#endif

int path_mtu_discovery = 1;
SYSCTL_INT(_net_inet_tcp, OID_AUTO, path_mtu_discovery, CTLFLAG_RW | CTLFLAG_LOCKED,
	&path_mtu_discovery, 1, "Enable Path MTU Discovery");

int ss_fltsz = 1;
SYSCTL_INT(_net_inet_tcp, OID_AUTO, slowstart_flightsize, CTLFLAG_RW | CTLFLAG_LOCKED,
	&ss_fltsz, 1, "Slow start flight size");

int ss_fltsz_local = 8; 
SYSCTL_INT(_net_inet_tcp, OID_AUTO, local_slowstart_flightsize, CTLFLAG_RW | CTLFLAG_LOCKED,
	&ss_fltsz_local, 1, "Slow start flight size for local networks");

int	tcp_do_tso = 1;
SYSCTL_INT(_net_inet_tcp, OID_AUTO, tso, CTLFLAG_RW | CTLFLAG_LOCKED,
	&tcp_do_tso, 0, "Enable TCP Segmentation Offload");

int     tcp_ecn_outbound = 0;
SYSCTL_INT(_net_inet_tcp, OID_AUTO, ecn_initiate_out, CTLFLAG_RW | CTLFLAG_LOCKED, &tcp_ecn_outbound,
        0, "Initiate ECN for outbound connections");

int     tcp_ecn_inbound = 0;
SYSCTL_INT(_net_inet_tcp, OID_AUTO, ecn_negotiate_in, CTLFLAG_RW | CTLFLAG_LOCKED, &tcp_ecn_inbound,
        0, "Allow ECN negotiation for inbound connections");

int	tcp_packet_chaining = 50;
SYSCTL_INT(_net_inet_tcp, OID_AUTO, packetchain, CTLFLAG_RW | CTLFLAG_LOCKED, &tcp_packet_chaining,
        0, "Enable TCP output packet chaining");

int	tcp_output_unlocked = 1;
SYSCTL_INT(_net_inet_tcp, OID_AUTO, socket_unlocked_on_output, CTLFLAG_RW | CTLFLAG_LOCKED, &tcp_output_unlocked,
        0, "Unlock TCP when sending packets down to IP");

int tcp_do_rfc3390 = 1;
SYSCTL_INT(_net_inet_tcp, OID_AUTO, rfc3390, CTLFLAG_RW | CTLFLAG_LOCKED,
	&tcp_do_rfc3390, 1, "Calculate intial slowstart cwnd depending on MSS");

int tcp_min_iaj_win = MIN_IAJ_WIN;
SYSCTL_INT(_net_inet_tcp, OID_AUTO, min_iaj_win, CTLFLAG_RW | CTLFLAG_LOCKED,
	&tcp_min_iaj_win, 1, "Minimum recv win based on inter-packet arrival jitter");

int tcp_acc_iaj_react_limit = ACC_IAJ_REACT_LIMIT;
SYSCTL_INT(_net_inet_tcp, OID_AUTO, acc_iaj_react_limit, CTLFLAG_RW | CTLFLAG_LOCKED,
        &tcp_acc_iaj_react_limit, 1, "Accumulated IAJ when receiver starts to react");

uint32_t tcp_do_autosendbuf = 1;
SYSCTL_INT(_net_inet_tcp, OID_AUTO, doautosndbuf, CTLFLAG_RW | CTLFLAG_LOCKED,
        &tcp_do_autosendbuf, 1, "Enable send socket buffer auto-tuning");

uint32_t tcp_autosndbuf_inc = 8 * 1024;
SYSCTL_INT(_net_inet_tcp, OID_AUTO, autosndbufinc, CTLFLAG_RW | CTLFLAG_LOCKED,
        &tcp_autosndbuf_inc, 1, "Increment in send socket bufffer size");

uint32_t tcp_autosndbuf_max = 512 * 1024;
SYSCTL_INT(_net_inet_tcp, OID_AUTO, autosndbufmax, CTLFLAG_RW | CTLFLAG_LOCKED,
        &tcp_autosndbuf_max, 1, "Maximum send socket buffer size");

uint32_t tcp_prioritize_acks = 1;
SYSCTL_INT(_net_inet_tcp, OID_AUTO, ack_prioritize, CTLFLAG_RW | CTLFLAG_LOCKED,
        &tcp_prioritize_acks, 1, "Prioritize pure acks");

static int32_t packchain_newlist = 0;
static int32_t packchain_looped = 0;
static int32_t packchain_sent = 0;

#if IPSEC
extern int ipsec_bypass;
#endif

extern int slowlink_wsize;	
#if IPFIREWALL
extern int fw_enable; 		
extern int fw_bypass; 		
#endif 

extern vm_size_t	so_cache_zone_element_size;
#if RANDOM_IP_ID
extern int 		ip_use_randomid;
#endif 
extern u_int32_t dlil_filter_count;
extern u_int32_t kipf_count;
extern int tcp_recv_bg;
extern int maxseg_unacked;

static int tcp_ip_output(struct socket *, struct tcpcb *, struct mbuf *, int,
    struct mbuf *, int, int, int32_t, boolean_t);

extern uint32_t get_base_rtt(struct tcpcb *tp);
static struct mbuf* tcp_send_lroacks(struct tcpcb *tp, struct mbuf *m, struct tcphdr *th);

static __inline__ u_int16_t
get_socket_id(struct socket * s)
{
	u_int16_t 		val;

	if (so_cache_zone_element_size == 0) {
		return (0);
	}
	val = (u_int16_t)(((uintptr_t)s) / so_cache_zone_element_size);
	if (val == 0) {
		val = 0xffff;
	}
	return (val);
}

int
tcp_output(struct tcpcb *tp)
{
	struct socket *so = tp->t_inpcb->inp_socket;
	int32_t len, recwin, sendwin, off;
	int flags, error;
	register struct mbuf *m;
	struct ip *ip = NULL;
	register struct ipovly *ipov = NULL;
#if INET6
	struct ip6_hdr *ip6 = NULL;
#endif 
	register struct tcphdr *th;
	u_char opt[TCP_MAXOLEN];
	unsigned ipoptlen, optlen, hdrlen;
	int idle, sendalot, lost = 0;
	int i, sack_rxmit;
	int tso = 0;
	int sack_bytes_rxmt;
	struct sackhole *p;
#ifdef IPSEC
	unsigned ipsec_optlen = 0;
#endif
	int    last_off = 0;
	int    m_off;
	int    idle_time = 0;
	struct mbuf *m_lastm = NULL;
	struct mbuf *m_head = NULL;
	struct mbuf *packetlist = NULL;
	struct mbuf *tp_inp_options = tp->t_inpcb->inp_depend4.inp4_options;
#if INET6
	int isipv6 = tp->t_inpcb->inp_vflag & INP_IPV6 ;
#endif
	short packchain_listadd = 0;
	u_int16_t	socket_id = get_socket_id(so);
	int so_options = so->so_options;
	struct rtentry *rt;
	u_int32_t basertt, svc_flags = 0, allocated_len;
	u_int32_t lro_ackmore = (tp->t_lropktlen != 0) ? 1 : 0;
	struct mbuf *mnext = NULL;
	int sackoptlen = 0;

	

	idle = (tp->t_flags & TF_LASTIDLE) || (tp->snd_max == tp->snd_una);

	

	idle_time = tcp_now - tp->t_rcvtime;
	if (idle && idle_time >= TCP_IDLETIMEOUT(tp)) {
		if (CC_ALGO(tp)->after_idle != NULL) 
			CC_ALGO(tp)->after_idle(tp);
		DTRACE_TCP5(cc, void, NULL, struct inpcb *, tp->t_inpcb,
			struct tcpcb *, tp, struct tcphdr *, NULL,
			int32_t, TCP_CC_IDLE_TIMEOUT);
	}
	tp->t_flags &= ~TF_LASTIDLE;
	if (idle) {
		if (tp->t_flags & TF_MORETOCOME) {
			tp->t_flags |= TF_LASTIDLE;
			idle = 0;
		}
	}
again:
	KERNEL_DEBUG(DBG_FNC_TCP_OUTPUT | DBG_FUNC_START, 0,0,0,0,0);

#if INET6
	if (isipv6) {
		KERNEL_DEBUG(DBG_LAYER_BEG,
		     ((tp->t_inpcb->inp_fport << 16) | tp->t_inpcb->inp_lport),
		     (((tp->t_inpcb->in6p_laddr.s6_addr16[0] & 0xffff) << 16) |
		      (tp->t_inpcb->in6p_faddr.s6_addr16[0] & 0xffff)),
		     sendalot,0,0);
	} else
#endif

	{
		KERNEL_DEBUG(DBG_LAYER_BEG,
		     ((tp->t_inpcb->inp_fport << 16) | tp->t_inpcb->inp_lport),
		     (((tp->t_inpcb->inp_laddr.s_addr & 0xffff) << 16) |
		      (tp->t_inpcb->inp_faddr.s_addr & 0xffff)),
		     sendalot,0,0);
	}
	

	rt = tp->t_inpcb->inp_route.ro_rt;
	if (rt != NULL && (!(rt->rt_flags & RTF_UP) ||
	    rt->generation_id != route_generation)) {
		struct ifnet *ifp;
		struct in_ifaddr *ia = NULL;
		struct in6_ifaddr *ia6 = NULL;
		int found_srcaddr = 0;

		
		somultipages(so, FALSE);

		
		tp->t_flags &= ~TF_TSO;

		if (isipv6) {
			ia6 = ifa_foraddr6(&tp->t_inpcb->in6p_laddr);
			if (ia6 != NULL)
				found_srcaddr = 1;
		} else {
			ia = ifa_foraddr(tp->t_inpcb->inp_laddr.s_addr);
			if (ia != NULL)
				found_srcaddr = 1;
		}

		
		if (found_srcaddr == 0) {

			soevent(so,
			    (SO_FILT_HINT_LOCKED | SO_FILT_HINT_NOSRCADDR));

			if (tp->t_state >= TCPS_CLOSE_WAIT) {
				tcp_drop(tp, EADDRNOTAVAIL);
				return(EADDRNOTAVAIL);
			}

			

                        if (!tp->t_timer[TCPT_REXMT]) {
                                tp->t_timer[TCPT_REXMT] = OFFSET_FROM_START(tp, tp->t_rxtcur);
				if (tp->t_timer[TCPT_PERSIST]) {
					tp->t_timer[TCPT_PERSIST] = 0;
					tp->t_rxtshift = 0;
					tp->t_persist_stop = 0;
					tp->rxt_start = 0;
				}
			}

			if (tp->t_pktlist_head != NULL)
				m_freem_list(tp->t_pktlist_head);
			TCP_PKTLIST_CLEAR(tp);

			
			if (so->so_flags & SOF_NOADDRAVAIL) { 
				tcp_drop(tp, EADDRNOTAVAIL);
				return(EADDRNOTAVAIL);
			}
			else {
				tcp_check_timer_state(tp);
				return(0); 
			}
		}
		if (ia != NULL)
			IFA_REMREF(&ia->ia_ifa);

		if (ia6 != NULL)
			IFA_REMREF(&ia6->ia_ifa);

		

		RT_LOCK(rt);
		if ((ifp = rt->rt_ifp) != NULL) {
			somultipages(so, (ifp->if_hwassist & IFNET_MULTIPAGES));
			tcp_set_tso(tp, ifp);
		}
		if (rt->rt_flags & RTF_UP)
			rt->generation_id = route_generation;
		

	    	if (!path_mtu_discovery || ((rt != NULL) && 
		    (!(rt->rt_flags & RTF_UP) || (rt->rt_rmx.rmx_locks & RTV_MTU)))) 
			tp->t_flags &= ~TF_PMTUD;
		else
			tp->t_flags |= TF_PMTUD;

		RT_UNLOCK(rt);
	}

	

	if (tp->sack_enable && SEQ_LT(tp->snd_nxt, tp->snd_max))
		tcp_sack_adjust(tp);
	sendalot = 0;
	off = tp->snd_nxt - tp->snd_una;
	sendwin = min(tp->snd_wnd, tp->snd_cwnd);

	if (tp->t_flags & TF_SLOWLINK && slowlink_wsize > 0)
		sendwin = min(sendwin, slowlink_wsize);

	flags = tcp_outflags[tp->t_state];
	

	

	sack_rxmit = 0;
	sack_bytes_rxmt = 0;
	len = 0;
	p = NULL;
	if (tp->sack_enable && IN_FASTRECOVERY(tp) &&
	    (p = tcp_sack_output(tp, &sack_bytes_rxmt))) {
		int32_t cwin;
		
		cwin = min(tp->snd_wnd, tp->snd_cwnd) - sack_bytes_rxmt;
		if (cwin < 0)
			cwin = 0;
		
		if (SEQ_GT(p->end, tp->snd_recover)) {
			

			if (SEQ_GEQ(p->rxmit, tp->snd_recover)) {
				

				p = NULL;
				goto after_sack_rexmit;
			} else
				
				len = ((int32_t)min(cwin,
						   tp->snd_recover - p->rxmit));
		} else {
			len = ((int32_t)min(cwin, p->end - p->rxmit));
		}
		if (len > 0) {
			off = p->rxmit - tp->snd_una; 
			sack_rxmit = 1;
			sendalot = 1;
			tcpstat.tcps_sack_rexmits++;
			tcpstat.tcps_sack_rexmit_bytes +=
			    min(len, tp->t_maxseg);
			if (nstat_collect) {
				nstat_route_tx(tp->t_inpcb->inp_route.ro_rt, 1, 
					min(len, tp->t_maxseg), NSTAT_TX_FLAG_RETRANSMIT);
				locked_add_64(&tp->t_inpcb->inp_stat->txpackets, 1);
				locked_add_64(&tp->t_inpcb->inp_stat->txbytes, 
					min(len, tp->t_maxseg));
				tp->t_stat.txretransmitbytes += min(len, tp->t_maxseg);
			}
		} else {
			len = 0;
		}
	}
after_sack_rexmit:
	

	if (tp->t_flags & TF_NEEDFIN)
		flags |= TH_FIN;
	if (tp->t_flags & TF_NEEDSYN)
		flags |= TH_SYN;

	

	if (tp->t_force) {
		if (sendwin == 0) {
			

			if (off < so->so_snd.sb_cc)
				flags &= ~TH_FIN;
			sendwin = 1;
		} else {
			tp->t_timer[TCPT_PERSIST] = 0;
			tp->t_rxtshift = 0;
			tp->rxt_start = 0;
			tp->t_persist_stop = 0;
		}
	}

	

	if (sack_rxmit == 0) {
		if (sack_bytes_rxmt == 0)
			len = min(so->so_snd.sb_cc, sendwin) - off;
		else {
			int32_t cwin;

                        

			len = min(so->so_snd.sb_cc, tp->snd_wnd) 
			       - off;
			

			if (len > 0) {
				cwin = tp->snd_cwnd - 
					(tp->snd_nxt - tp->sack_newdata) -
					sack_bytes_rxmt;
				if (cwin < 0)
					cwin = 0;
				len = imin(len, cwin);
			}
			else 
				len = 0;
		}
	}

	

	if ((flags & TH_SYN) && SEQ_GT(tp->snd_nxt, tp->snd_una)) {
		flags &= ~TH_SYN;
		off--, len++;
		if (len > 0 && tp->t_state == TCPS_SYN_SENT) {
			while (tp->t_inpcb->inp_sndinprog_cnt == 0 &&
				tp->t_pktlist_head != NULL) {
				packetlist = tp->t_pktlist_head;
				packchain_listadd = tp->t_lastchain;
				packchain_sent++;
				TCP_PKTLIST_CLEAR(tp);

				error = tcp_ip_output(so, tp, packetlist,
				    packchain_listadd, tp_inp_options,
				    (so_options & SO_DONTROUTE),
				    (sack_rxmit | (sack_bytes_rxmt != 0)), 0,
#ifdef INET6
				    isipv6);
#else
				    0);
#endif

			}
			

			if (tp->t_inpcb->inp_sndinprog_cnt == 0 &&
				(tp->t_flags & TF_CLOSING)) {
				tp->t_flags &= ~TF_CLOSING;
				(void) tcp_close(tp);
			} else {
				tcp_check_timer_state(tp);
			}
			KERNEL_DEBUG(DBG_FNC_TCP_OUTPUT | DBG_FUNC_END,
			    0,0,0,0,0);
			return(0);
		}
	}

	

	if ((flags & TH_SYN) && (tp->t_flags & TF_NOOPT)) {
		len = 0;
		flags &= ~TH_FIN;
	}

	

  
	if (len <= 0 && !(flags & TH_SYN)) {
		

		len = 0;
		if (sendwin == 0) {
			tp->t_timer[TCPT_REXMT] = 0;
			tp->t_rxtshift = 0;
			tp->rxt_start = 0;
			tp->snd_nxt = tp->snd_una;
			if (tp->t_timer[TCPT_PERSIST] == 0)
				tcp_setpersist(tp);
		}
	}

	

	basertt = get_base_rtt(tp);
	if (tcp_do_autosendbuf == 1 &&
	    !INP_WAIT_FOR_IF_FEEDBACK(tp->t_inpcb) && !IN_FASTRECOVERY(tp) &&
	    (so->so_snd.sb_flags & (SB_AUTOSIZE | SB_TRIM)) == SB_AUTOSIZE &&
	    tcp_cansbgrow(&so->so_snd)) {
		if ((tp->snd_wnd / 4 * 5) >= so->so_snd.sb_hiwat &&
			so->so_snd.sb_cc >= (so->so_snd.sb_hiwat / 8 * 7) &&
			sendwin >= (so->so_snd.sb_cc - 
				(tp->snd_nxt - tp->snd_una))) {
			

			if (tp->t_rttcur <= 
				(basertt + 25)) {
				if (sbreserve(&so->so_snd, 
					min(so->so_snd.sb_hiwat + tcp_autosndbuf_inc,
					tcp_autosndbuf_max)) == 1) {
					so->so_snd.sb_idealsize = so->so_snd.sb_hiwat;
				}
			} else {
				so->so_snd.sb_idealsize = 
				    max(tcp_sendspace, so->so_snd.sb_hiwat -
					(2 * tcp_autosndbuf_inc));
				so->so_snd.sb_flags |= SB_TRIM;
			}
		}
	}

	

#if IPSEC
	

	if (ipsec_bypass == 0)
		ipsec_optlen = ipsec_hdrsiz_tcp(tp);
#endif

	if (len > tp->t_maxseg) {
		if ((tp->t_flags & TF_TSO) && tcp_do_tso &&
#if RANDOM_IP_ID
		    ip_use_randomid &&
#endif 
		    kipf_count == 0 && dlil_filter_count == 0 &&
		    tp->rcv_numsacks == 0 && sack_rxmit == 0  && sack_bytes_rxmt == 0 &&
		    tp->t_inpcb->inp_options == NULL &&
		    tp->t_inpcb->in6p_options == NULL
#if IPSEC
		    && ipsec_optlen == 0
#endif
#if IPFIREWALL
		    && (fw_enable == 0 || fw_bypass)
#endif
		    ) {
			tso = 1;
			sendalot = 0;
		} else {
			len = tp->t_maxseg;
			sendalot = 1;
			tso = 0;
		}
	}
	if (sack_rxmit) {
		if (SEQ_LT(p->rxmit + len, tp->snd_una + so->so_snd.sb_cc))
			flags &= ~TH_FIN;
	} else {
		if (SEQ_LT(tp->snd_nxt + len, tp->snd_una + so->so_snd.sb_cc))
			flags &= ~TH_FIN;
	}

	recwin = tcp_sbspace(tp);

	

	if (len) {
		if (tp->t_force) {
			tp->t_flags &= ~TF_MAXSEGSNT;
			goto send;
		}
		if (SEQ_LT(tp->snd_nxt, tp->snd_max)) {
			if (len >= tp->t_maxseg)
				tp->t_flags |= TF_MAXSEGSNT;
			else
				tp->t_flags &= ~TF_MAXSEGSNT;
			goto send;
		}
		if (sack_rxmit)
			goto send;

		

		if (!INP_WAIT_FOR_IF_FEEDBACK(tp->t_inpcb) ||
		    tp->t_state != TCPS_ESTABLISHED) {
			if (len >= tp->t_maxseg) {
				tp->t_flags |= TF_MAXSEGSNT;
				goto send;
			}
			if (!(tp->t_flags & TF_MORETOCOME) &&
			    (idle || tp->t_flags & TF_NODELAY || tp->t_flags & TF_MAXSEGSNT) &&
			    (tp->t_flags & TF_NOPUSH) == 0 &&
			    len + off >= so->so_snd.sb_cc) {
				tp->t_flags &= ~TF_MAXSEGSNT;
				goto send;
			}
			if (len >= tp->max_sndwnd / 2 && tp->max_sndwnd > 0) {
				tp->t_flags &= ~TF_MAXSEGSNT;
				goto send;
			}
		} else {
			tcpstat.tcps_fcholdpacket++;
		}
	}

	

	if (recwin > 0 && !(tp->t_flags & TF_NEEDSYN)) {
		

		int32_t adv = imin(recwin, (int)TCP_MAXWIN << tp->rcv_scale) -
			(tp->rcv_adv - tp->rcv_nxt);

		if (adv >= (int32_t) (2 * tp->t_maxseg)) {
			

			if ((tp->t_flags & TF_STRETCHACK) == 0 &&
				(tp->last_ack_sent != tp->rcv_nxt || 
				((recwin + adv) >> tp->rcv_scale) > recwin)) {
				goto send;
			}

			

			if ((tp->t_flags & TF_STRETCHACK) != 0 &&
				(tp->t_flags & TF_DELACK) == 0) { 
				tp->t_flags |= TF_DELACK;
				tp->t_timer[TCPT_DELACK] = OFFSET_FROM_START(tp, tcp_delack);
			}
		}
		if (4 * adv >= (int32_t) so->so_rcv.sb_hiwat) 
				goto send;
	}

	

	if (tp->t_flags & TF_ACKNOW)
		goto send;
	if ((flags & TH_RST) ||
	    ((flags & TH_SYN) && (tp->t_flags & TF_NEEDSYN) == 0))
		goto send;
	if (SEQ_GT(tp->snd_up, tp->snd_una))
		goto send;
	

	if (flags & TH_FIN &&
	    ((tp->t_flags & TF_SENTFIN) == 0 || tp->snd_nxt == tp->snd_una))
		goto send;
	

	if (tp->sack_enable && (tp->t_state >= TCPS_ESTABLISHED) && 
	    SEQ_GT(tp->snd_max, tp->snd_una) &&
	    tp->t_timer[TCPT_REXMT] == 0 &&
	    tp->t_timer[TCPT_PERSIST] == 0) {
			tp->t_timer[TCPT_REXMT] = OFFSET_FROM_START(tp, tp->t_rxtcur);
			goto just_return;
	} 
	

	if (so->so_snd.sb_cc && tp->t_timer[TCPT_REXMT] == 0 &&
	    tp->t_timer[TCPT_PERSIST] == 0) {
		tp->t_rxtshift = 0;
		tp->rxt_start = 0;
		tcp_setpersist(tp);
	}
just_return:
	

	while (tp->t_inpcb->inp_sndinprog_cnt == 0 &&
		tp->t_pktlist_head != NULL) {
		packetlist = tp->t_pktlist_head;
		packchain_listadd = tp->t_lastchain;
		packchain_sent++;
		TCP_PKTLIST_CLEAR(tp);

		error = tcp_ip_output(so, tp, packetlist, packchain_listadd,
		    tp_inp_options, (so_options & SO_DONTROUTE),
		    (sack_rxmit | (sack_bytes_rxmt != 0)), recwin,
#ifdef INET6
		    isipv6);
#else
		    0);
#endif
	}
	
	if (tp->t_inpcb->inp_sndinprog_cnt == 0 &&
		(tp->t_flags & TF_CLOSING)) {
		tp->t_flags &= ~TF_CLOSING;
		(void) tcp_close(tp);
	} else {
		tcp_check_timer_state(tp);
	}
	KERNEL_DEBUG(DBG_FNC_TCP_OUTPUT | DBG_FUNC_END, 0,0,0,0,0);
	return (0);

send:
	

	optlen = 0;
#if INET6
	if (isipv6)
		hdrlen = sizeof (struct ip6_hdr) + sizeof (struct tcphdr);
	else
#endif
		hdrlen = sizeof (struct tcpiphdr);
	if (flags & TH_SYN) {
		tp->snd_nxt = tp->iss;
		if ((tp->t_flags & TF_NOOPT) == 0) {
			u_short mss;

			opt[0] = TCPOPT_MAXSEG;
			opt[1] = TCPOLEN_MAXSEG;
			mss = htons((u_short) tcp_mssopt(tp));
			(void)memcpy(opt + 2, &mss, sizeof(mss));
			optlen = TCPOLEN_MAXSEG;

			if ((tp->t_flags & TF_REQ_SCALE) &&
			    ((flags & TH_ACK) == 0 ||
			    (tp->t_flags & TF_RCVD_SCALE))) {
				*((u_int32_t *)(void *)(opt + optlen)) = htonl(
					TCPOPT_NOP << 24 |
					TCPOPT_WINDOW << 16 |
					TCPOLEN_WINDOW << 8 |
					tp->request_r_scale);
				optlen += 4;
			}
		}
		
 	}
 	
 	

	

	if (tcp_ecn_inbound && (flags & (TH_SYN | TH_ACK)) == (TH_SYN | TH_ACK)) {
		if ((tp->ecn_flags & TE_SETUPRECEIVED) != 0) {
			if ((tp->ecn_flags & TE_SETUPSENT) == 0) {
				
				flags |= TH_ECE;
				
				

				tp->ecn_flags |= (TE_SETUPSENT | TE_SENDIPECT);
			}
			else {
				

				tp->ecn_flags &= ~TE_SETUPRECEIVED;
			}
		}
	}
	else if (tcp_ecn_outbound && (flags & (TH_SYN | TH_ACK)) == TH_SYN) {
		if ((tp->ecn_flags & TE_SETUPSENT) == 0) {
			
			flags |= (TH_ECE | TH_CWR);
			
			

			tp->ecn_flags |= (TE_SETUPSENT | TE_SENDIPECT);
		}
		else {
			

			tp->ecn_flags &= ~TE_SENDIPECT;
		}
	}
	
	

	if ((tp->ecn_flags & TE_SENDCWR) != 0 && len != 0 &&
		!SEQ_LT(tp->snd_nxt, tp->snd_max) && !sack_rxmit) {
		flags |= TH_CWR;
		tp->ecn_flags &= ~TE_SENDCWR;
	}
	
	

	if ((tp->ecn_flags & TE_SENDECE) != 0 && len == 0) {
		flags |= TH_ECE;
	}

 	

 	if ((tp->t_flags & (TF_REQ_TSTMP|TF_NOOPT)) == TF_REQ_TSTMP &&
 	    (flags & TH_RST) == 0 &&
	    ((flags & TH_ACK) == 0 ||
	     (tp->t_flags & TF_RCVD_TSTMP))) {
		u_int32_t *lp = (u_int32_t *)(void *)(opt + optlen);

 		
 		*lp++ = htonl(TCPOPT_TSTAMP_HDR);
 		*lp++ = htonl(tcp_now);
 		*lp   = htonl(tp->ts_recent);
 		optlen += TCPOLEN_TSTAMP_APPA;
 	}

	
	if (tp->rfbuf_ts == 0 && (so->so_rcv.sb_flags & SB_AUTOSIZE))
		tp->rfbuf_ts = tcp_now;

	if (tp->sack_enable && ((tp->t_flags & TF_NOOPT) == 0)) {
		

		

		if ((flags & TH_SYN) &&
		    (!(flags & TH_ACK) || (tp->t_flags & TF_SACK_PERMIT))) {
			u_char *bp;
			bp = (u_char *)opt + optlen;

			*bp++ = TCPOPT_SACK_PERMITTED;
			*bp++ = TCPOLEN_SACK_PERMITTED;
			optlen += TCPOLEN_SACK_PERMITTED;
		}

		

		if (TCPS_HAVEESTABLISHED(tp->t_state) &&
		    (tp->t_flags & TF_SACK_PERMIT) && tp->rcv_numsacks > 0 &&
		    MAX_TCPOPTLEN - optlen - 2 >= TCPOLEN_SACK) {
			int nsack, padlen;
			u_char *bp = (u_char *)opt + optlen;
			u_int32_t *lp;

			nsack = (MAX_TCPOPTLEN - optlen - 2) / TCPOLEN_SACK;
			nsack = min(nsack, tp->rcv_numsacks);
			sackoptlen = (2 + nsack * TCPOLEN_SACK);

			

			padlen = (MAX_TCPOPTLEN - optlen - sackoptlen) % 4;
			optlen += padlen;
			while (padlen-- > 0)
				*bp++ = TCPOPT_NOP;

			tcpstat.tcps_sack_send_blocks++;
			*bp++ = TCPOPT_SACK;
			*bp++ = sackoptlen;
			lp = (u_int32_t *)(void *)bp;
			for (i = 0; i < nsack; i++) {
				struct sackblk sack = tp->sackblks[i];
				*lp++ = htonl(sack.start);
				*lp++ = htonl(sack.end);
			}
			optlen += sackoptlen;
		}
	}

	
	if (optlen < MAX_TCPOPTLEN && (optlen % sizeof(u_int32_t))) {
		int pad = sizeof(u_int32_t) - (optlen % sizeof(u_int32_t));
		u_char *bp = (u_char *)opt + optlen;

		optlen += pad;
		while (pad) {
			*bp++ = TCPOPT_EOL;
			pad--;
		}
	}

	hdrlen += optlen;

#if INET6
	if (isipv6)
		ipoptlen = ip6_optlen(tp->t_inpcb);
	else
#endif
	{
		if (tp_inp_options) {
			ipoptlen = tp_inp_options->m_len -
				offsetof(struct ipoption, ipopt_list);
		} else
			ipoptlen = 0;
	}
#if IPSEC
		ipoptlen += ipsec_optlen;
#endif

	

	if (len + optlen + ipoptlen > tp->t_maxopd) {
		

		flags &= ~TH_FIN;
		if (tso) {
			int32_t tso_maxlen;

			tso_maxlen = tp->tso_max_segment_size ? tp->tso_max_segment_size : TCP_MAXWIN;

			if (len > tso_maxlen - hdrlen - optlen) {
				len = tso_maxlen - hdrlen - optlen;
				len = len - (len % (tp->t_maxopd - optlen));
				sendalot = 1;
			} else if (tp->t_flags & TF_NEEDFIN)
				sendalot = 1;
		} else {
			len = tp->t_maxopd - optlen - ipoptlen;
			sendalot = 1;
		}
	}

 	if (max_linkhdr + hdrlen > MCLBYTES)
		panic("tcphdr too big");

	

	if ((tp->t_flagsext & TF_MEASURESNDBW) != 0 &&
		(tp->t_bwmeas != NULL) &&
		(tp->t_flagsext & TF_BWMEAS_INPROGRESS) == 0 &&
		(so->so_snd.sb_cc - (tp->snd_max - tp->snd_una)) >= 
			tp->t_bwmeas->bw_minsize) {
		tp->t_bwmeas->bw_size = min((so->so_snd.sb_cc - (tp->snd_max - tp->snd_una)),
			tp->t_bwmeas->bw_maxsize);
		tp->t_flagsext |= TF_BWMEAS_INPROGRESS;
		tp->t_bwmeas->bw_start = tp->snd_max;
		tp->t_bwmeas->bw_ts = tcp_now;
	}

	VERIFY(tp->t_inpcb->inp_flowhash != 0);
	
	

	if (len) {
		if (tp->t_force && len == 1)
			tcpstat.tcps_sndprobe++;
		else if (SEQ_LT(tp->snd_nxt, tp->snd_max) || sack_rxmit) {
			tcpstat.tcps_sndrexmitpack++;
			tcpstat.tcps_sndrexmitbyte += len;
			if (nstat_collect) {
				nstat_route_tx(tp->t_inpcb->inp_route.ro_rt, 1, 
					len, NSTAT_TX_FLAG_RETRANSMIT);
				locked_add_64(&tp->t_inpcb->inp_stat->txpackets, 1);
				locked_add_64(&tp->t_inpcb->inp_stat->txbytes, len);
				tp->t_stat.txretransmitbytes += len;
			}
		} else {
			tcpstat.tcps_sndpack++;
			tcpstat.tcps_sndbyte += len;
			if (nstat_collect) {
				locked_add_64(&tp->t_inpcb->inp_stat->txpackets, 1);
				locked_add_64(&tp->t_inpcb->inp_stat->txbytes, len);
			}
		}
		

		m = NULL;

		
		allocated_len = MHLEN;
 		if (MHLEN < hdrlen + max_linkhdr) {
			MGETHDR(m, M_DONTWAIT, MT_HEADER);
			if (m == NULL) {
				error = ENOBUFS;
				goto out;
			}
 			MCLGET(m, M_DONTWAIT);
 			if ((m->m_flags & M_EXT) == 0) {
 				m_freem(m);
 				error = ENOBUFS;
 				goto out;
 			}
			m->m_data += max_linkhdr;
			m->m_len = hdrlen;
			allocated_len = MCLBYTES;
		}
		if (len <= allocated_len - hdrlen - max_linkhdr) {
		        if (m == NULL) {
				VERIFY(allocated_len <= MHLEN);
				MGETHDR(m, M_DONTWAIT, MT_HEADER);
				if (m == NULL) {
					error = ENOBUFS;
					goto out;
				}
				m->m_data += max_linkhdr;
				m->m_len = hdrlen;
			}
			
			if (so->so_snd.sb_mb == NULL || off < 0) {
				if (m != NULL) 	m_freem(m);
				error = 0; 
				goto out;
			}
			m_copydata(so->so_snd.sb_mb, off, (int) len,
			    mtod(m, caddr_t) + hdrlen);
			m->m_len += len;
		} else {
		        if (m != NULL) {
			        m->m_next = m_copy(so->so_snd.sb_mb, off, (int) len);
				if (m->m_next == 0) {
				        (void) m_free(m);
					error = ENOBUFS;
					goto out;
				}
			} else {
			        

			        if (m_head != so->so_snd.sb_mb || sack_rxmit || last_off != off)
				        m_lastm = NULL;
				last_off = off + len;
				m_head = so->so_snd.sb_mb;
	
				
				if (m_head == NULL) {
					error = 0; 
					goto out;
				}
				
				

			        if ((m = m_copym_with_hdrs(so->so_snd.sb_mb, off, len, M_DONTWAIT, &m_lastm, &m_off)) == NULL) {
				        error = ENOBUFS;
					goto out;
				}
				m->m_data += max_linkhdr;
				m->m_len = hdrlen;
			}
		}
		

		if (off + len == so->so_snd.sb_cc)
			flags |= TH_PUSH;
	} else {
		if (tp->t_flags & TF_ACKNOW)
			tcpstat.tcps_sndacks++;
		else if (flags & (TH_SYN|TH_FIN|TH_RST))
			tcpstat.tcps_sndctrl++;
		else if (SEQ_GT(tp->snd_up, tp->snd_una))
			tcpstat.tcps_sndurg++;
		else
			tcpstat.tcps_sndwinup++;

		MGETHDR(m, M_DONTWAIT, MT_HEADER);	
		if (m == NULL) {
			error = ENOBUFS;
			goto out;
		}
		if (MHLEN < (hdrlen + max_linkhdr)) {
 			MCLGET(m, M_DONTWAIT);
 			if ((m->m_flags & M_EXT) == 0) {
 				m_freem(m);
 				error = ENOBUFS;
 				goto out;
 			}
		}
		m->m_data += max_linkhdr;
		m->m_len = hdrlen;
	}
	m->m_pkthdr.rcvif = 0;
#if CONFIG_MACF_NET
	mac_mbuf_label_associate_inpcb(tp->t_inpcb, m);
#endif
#if INET6
	if (isipv6) {
		ip6 = mtod(m, struct ip6_hdr *);
		th = (struct tcphdr *)(void *)(ip6 + 1);
		tcp_fillheaders(tp, ip6, th);
		if ((tp->ecn_flags & TE_SENDIPECT) != 0 && len &&
			!SEQ_LT(tp->snd_nxt, tp->snd_max) && !sack_rxmit) {
			ip6->ip6_flow |= htonl(IPTOS_ECN_ECT0 << 20);
		}
		svc_flags |= PKT_SCF_IPV6;
	} else
#endif 
	{
		ip = mtod(m, struct ip *);
		ipov = (struct ipovly *)ip;
		th = (struct tcphdr *)(void *)(ip + 1);
		
		tcp_fillheaders(tp, ip, th);
		if ((tp->ecn_flags & TE_SENDIPECT) != 0 && len &&
			!SEQ_LT(tp->snd_nxt, tp->snd_max) && !sack_rxmit) {
			ip->ip_tos = IPTOS_ECN_ECT0;
		}
	}

	

	if (flags & TH_FIN && (tp->t_flags & TF_SENTFIN) &&
	    tp->snd_nxt == tp->snd_max)
		tp->snd_nxt--;
	

	if (sack_rxmit == 0) {
		if (len || (flags & (TH_SYN|TH_FIN)) || tp->t_timer[TCPT_PERSIST])
			th->th_seq = htonl(tp->snd_nxt);
		else
			th->th_seq = htonl(tp->snd_max);
	} else {
		th->th_seq = htonl(p->rxmit);
		p->rxmit += len;
		tp->sackhint.sack_bytes_rexmit += len;
	}
	th->th_ack = htonl(tp->rcv_nxt);
	tp->last_ack_sent = tp->rcv_nxt;

	if (optlen) {
		bcopy(opt, th + 1, optlen);
		th->th_off = (sizeof (struct tcphdr) + optlen) >> 2;
	}
	th->th_flags = flags;
	

	if (recwin < (int32_t)(so->so_rcv.sb_hiwat / 4) && recwin < (int)tp->t_maxseg)
		recwin = 0;
	if (recwin < (int32_t)(tp->rcv_adv - tp->rcv_nxt))
		recwin = (int32_t)(tp->rcv_adv - tp->rcv_nxt);
	if (tp->t_flags & TF_SLOWLINK && slowlink_wsize > 0) {
		if (recwin > (int32_t)slowlink_wsize) 
			recwin = slowlink_wsize;
	}

#if TRAFFIC_MGT
	if (tcp_recv_bg == 1  || IS_TCP_RECV_BG(so)) {
		if (tp->acc_iaj > tcp_acc_iaj_react_limit) {
			uint32_t min_iaj_win = tcp_min_iaj_win * tp->t_maxseg;
			if (tp->iaj_rwintop == 0 ||
				SEQ_LT(tp->iaj_rwintop, tp->rcv_adv))
				tp->iaj_rwintop = tp->rcv_adv; 
			if (SEQ_LT(tp->iaj_rwintop, tp->rcv_nxt + min_iaj_win))
				tp->iaj_rwintop =  tp->rcv_nxt + min_iaj_win;
			recwin = min(tp->iaj_rwintop - tp->rcv_nxt, recwin);
		}
	}
#endif 

	if (recwin > (int32_t)(TCP_MAXWIN << tp->rcv_scale))
		recwin = (int32_t)(TCP_MAXWIN << tp->rcv_scale);
	th->th_win = htons((u_short) (recwin>>tp->rcv_scale));

	

	if (th->th_win == 0)
		tp->t_flags |= TF_RXWIN0SENT;
	else
		tp->t_flags &= ~TF_RXWIN0SENT;
	if (SEQ_GT(tp->snd_up, tp->snd_nxt)) {
		th->th_urp = htons((u_short)(tp->snd_up - tp->snd_nxt));
		th->th_flags |= TH_URG;
	} else
		

		tp->snd_up = tp->snd_una;		

	

	m->m_pkthdr.len = hdrlen + len; 
#if INET6
	if (isipv6) {
		

		m->m_pkthdr.csum_flags = CSUM_TCPIPV6;
		m->m_pkthdr.csum_data = offsetof(struct tcphdr, th_sum);
		if (len + optlen)
			th->th_sum = in_addword(th->th_sum, 
				htons((u_short)(optlen + len)));
	}
	else
#endif 
	{
		m->m_pkthdr.csum_flags = CSUM_TCP;
		m->m_pkthdr.csum_data = offsetof(struct tcphdr, th_sum);
		if (len + optlen)
			th->th_sum = in_addword(th->th_sum, 
				htons((u_short)(optlen + len)));
	}

	

	if (tso) {
#if INET6
		if (isipv6) 
			m->m_pkthdr.csum_flags = CSUM_TSO_IPV6;
		else
#endif 
			m->m_pkthdr.csum_flags = CSUM_TSO_IPV4;

		m->m_pkthdr.tso_segsz = tp->t_maxopd - optlen;
	}
	else
		m->m_pkthdr.tso_segsz = 0;

	

	if (tp->t_force == 0 || tp->t_timer[TCPT_PERSIST] == 0) {
		tcp_seq startseq = tp->snd_nxt;

		

		if (flags & (TH_SYN|TH_FIN)) {
			if (flags & TH_SYN)
				tp->snd_nxt++;
			if (flags & TH_FIN) {
				tp->snd_nxt++;
				tp->t_flags |= TF_SENTFIN;
			}
		}
		if (sack_rxmit)
			goto timer;
		tp->snd_nxt += len;
		if (SEQ_GT(tp->snd_nxt, tp->snd_max)) {
			tp->snd_max = tp->snd_nxt;
			

			if (tp->t_rtttime == 0) {
				tp->t_rtttime = tcp_now;
				tp->t_rtseq = startseq;
				tcpstat.tcps_segstimed++;
			}
		}

		

timer:
		if (tp->t_timer[TCPT_REXMT] == 0 &&
		    ((sack_rxmit && tp->snd_nxt != tp->snd_max) ||
			tp->snd_nxt != tp->snd_una)) {
			if (tp->t_timer[TCPT_PERSIST]) {
				tp->t_timer[TCPT_PERSIST] = 0;
				tp->t_rxtshift = 0;
				tp->rxt_start = 0;
				tp->t_persist_stop = 0;
			}
			tp->t_timer[TCPT_REXMT] = OFFSET_FROM_START(tp, tp->t_rxtcur);
		}
	} else {
		

		int xlen = len;
		if (flags & TH_SYN)
			++xlen;
		if (flags & TH_FIN) {
			++xlen;
			tp->t_flags |= TF_SENTFIN;
		}
		if (SEQ_GT(tp->snd_nxt + xlen, tp->snd_max))
			tp->snd_max = tp->snd_nxt + len;
	}

#if TCPDEBUG
	

	if (so_options & SO_DEBUG)
		tcp_trace(TA_OUTPUT, tp->t_state, tp, mtod(m, void *), th, 0);
#endif

	

#ifdef INET6
	

	if (isipv6) {
		

		ip6->ip6_hlim = in6_selecthlim(tp->t_inpcb,
					       tp->t_inpcb->in6p_route.ro_rt ?
					       tp->t_inpcb->in6p_route.ro_rt->rt_ifp
					       : NULL);

		
		KERNEL_DEBUG(DBG_LAYER_BEG,
		    ((tp->t_inpcb->inp_fport << 16) | tp->t_inpcb->inp_lport),
		    (((tp->t_inpcb->in6p_laddr.s6_addr16[0] & 0xffff) << 16) |
		    (tp->t_inpcb->in6p_faddr.s6_addr16[0] & 0xffff)),
		    sendalot,0,0);
	} else
#endif 
	{
		ip->ip_len = m->m_pkthdr.len;
		ip->ip_ttl = tp->t_inpcb->inp_ip_ttl;	
		ip->ip_tos |= (tp->t_inpcb->inp_ip_tos & ~IPTOS_ECN_MASK);
 		KERNEL_DEBUG(DBG_LAYER_BEG,
 		    ((tp->t_inpcb->inp_fport << 16) | tp->t_inpcb->inp_lport),
 		    (((tp->t_inpcb->inp_laddr.s_addr & 0xffff) << 16) |
 		    (tp->t_inpcb->inp_faddr.s_addr & 0xffff)),
 		    0,0,0);
 	}

	

#ifdef INET6
	if (!isipv6)
#endif
		if (path_mtu_discovery && (tp->t_flags & TF_PMTUD))
			ip->ip_off |= IP_DF;

#if IPSEC
	if (ipsec_bypass == 0)
 		ipsec_setsocket(m, so);
#endif 

	

	lost = 0;
	m->m_pkthdr.socket_id = socket_id;

	

	m->m_pkthdr.m_flowhash = tp->t_inpcb->inp_flowhash;
	m->m_pkthdr.m_fhflags |=
	    (PF_TAG_TCP | PF_TAG_FLOWHASH | PF_TAG_FLOWADV);

	m->m_nextpkt = NULL;

	if (tp->t_inpcb->inp_last_outifp != NULL &&
	    tp->t_inpcb->inp_last_outifp != lo_ifp) {
		

		if (tcp_prioritize_acks != 0 && len == 0 &&
		    (tp->t_inpcb->inp_last_outifp->if_eflags & 
			(IFEF_TXSTART | IFEF_NOACKPRI)) == IFEF_TXSTART &&
		    th->th_flags == TH_ACK && tp->snd_una == tp->snd_max &&
		    tp->t_timer[TCPT_REXMT] == 0) {
			svc_flags |= PKT_SCF_TCP_ACK;
		}
		set_packet_service_class(m, so, MBUF_SC_UNSPEC, svc_flags);
	}

	tp->t_pktlist_sentlen += len;
	tp->t_lastchain++;

#ifdef INET6
	if (isipv6) {
		DTRACE_TCP5(send, struct mbuf *, m, struct inpcb *, tp->t_inpcb,
			struct ip6 *, ip6, struct tcpcb *, tp, struct tcphdr *,
			th);
	} else
#endif
	{
		DTRACE_TCP5(send, struct mbuf *, m, struct inpcb *, tp->t_inpcb,
			struct ip *, ip, struct tcpcb *, tp, struct tcphdr *, th);
	}

	if (tp->t_pktlist_head != NULL) {
		tp->t_pktlist_tail->m_nextpkt = m;
		tp->t_pktlist_tail = m;
	} else {
		packchain_newlist++;
		tp->t_pktlist_head = tp->t_pktlist_tail = m;
	}

	if ((lro_ackmore) && (!sackoptlen) && (!tp->t_timer[TCPT_PERSIST]) &&
			((th->th_flags & TH_ACK) == TH_ACK) && (!len) &&
			(tp->t_state == TCPS_ESTABLISHED)) {
			
		mnext = tcp_send_lroacks(tp, m, th);
		if (mnext) {
			tp->t_pktlist_tail->m_nextpkt = mnext;
			if (mnext->m_nextpkt == NULL) {
				tp->t_pktlist_tail = mnext;
				tp->t_lastchain++;
			} else {
				struct mbuf *tail, *next;
				next = mnext->m_nextpkt;
				tail = next->m_nextpkt;
				while (tail) {
					next = tail;
					tail = tail->m_nextpkt;
					tp->t_lastchain++;
				}
				tp->t_pktlist_tail = next;
			}
		}
	}

	if (sendalot == 0 || (tp->t_state != TCPS_ESTABLISHED) ||
	      (tp->snd_cwnd <= (tp->snd_wnd / 8)) ||
	      (tp->t_flags & (TH_PUSH | TF_ACKNOW)) || tp->t_force != 0 ||
	      tp->t_lastchain >= tcp_packet_chaining) {
		error = 0;
		while (tp->t_inpcb->inp_sndinprog_cnt == 0 &&
			tp->t_pktlist_head != NULL) {
			packetlist = tp->t_pktlist_head;
			packchain_listadd = tp->t_lastchain;
			packchain_sent++;
			lost = tp->t_pktlist_sentlen;
			TCP_PKTLIST_CLEAR(tp);

			error = tcp_ip_output(so, tp, packetlist,
			    packchain_listadd, tp_inp_options,
			    (so_options & SO_DONTROUTE),
			    (sack_rxmit | (sack_bytes_rxmt != 0)), recwin,
#ifdef INET6
			    isipv6);
#else
			    0);
#endif

			if (error) {
				

				lost += tp->t_pktlist_sentlen;
				break;
			} else {
				lost = 0;
			}
		}
		
		if (tp->t_inpcb->inp_sndinprog_cnt == 0 &&
			(tp->t_flags & TF_CLOSING)) {
			tp->t_flags &= ~TF_CLOSING;
			(void) tcp_close(tp);
			return (0);
		}
	} else {
		error = 0;
		packchain_looped++;
		tcpstat.tcps_sndtotal++;

		goto again;
	}
	if (error) {
		

		if (tp->t_force == 0 || tp->t_timer[TCPT_PERSIST] == 0) {
			

			if ((flags & TH_SYN) == 0) {
				if (sack_rxmit) {
					p->rxmit -= lost;
					tp->sackhint.sack_bytes_rexmit -= lost;
				} else
					tp->snd_nxt -= lost;
			}
		}
out:
		if (tp->t_pktlist_head != NULL)
			m_freem_list(tp->t_pktlist_head);
		TCP_PKTLIST_CLEAR(tp);

		if (error == ENOBUFS) {
			if (!tp->t_timer[TCPT_REXMT] &&
				!tp->t_timer[TCPT_PERSIST])
				tp->t_timer[TCPT_REXMT] = 
					OFFSET_FROM_START(tp, tp->t_rxtcur);

			tp->snd_cwnd = tp->t_maxseg;
			tp->t_bytes_acked = 0;

			tcp_check_timer_state(tp);
			KERNEL_DEBUG(DBG_FNC_TCP_OUTPUT | DBG_FUNC_END, 0,0,0,0,0);

			DTRACE_TCP5(cc, void, NULL, struct inpcb *, tp->t_inpcb,
				struct tcpcb *, tp, struct tcphdr *, NULL,
				int32_t, TCP_CC_OUTPUT_ERROR);
			return (0);
		}
		if (error == EMSGSIZE) {
			

			if (tso)
				tp->t_flags &= ~TF_TSO;

			tcp_mtudisc(tp->t_inpcb, 0);
			tcp_check_timer_state(tp);

			KERNEL_DEBUG(DBG_FNC_TCP_OUTPUT | DBG_FUNC_END, 0,0,0,0,0);
			return 0;
		}
		if ((error == EHOSTUNREACH || error == ENETDOWN)
		    && TCPS_HAVERCVDSYN(tp->t_state)) {
			tp->t_softerror = error;
			tcp_check_timer_state(tp);
			KERNEL_DEBUG(DBG_FNC_TCP_OUTPUT | DBG_FUNC_END, 0,0,0,0,0);
			return (0);
		}
		tcp_check_timer_state(tp);
		KERNEL_DEBUG(DBG_FNC_TCP_OUTPUT | DBG_FUNC_END, 0,0,0,0,0);
		return (error);
	}

	tcpstat.tcps_sndtotal++;

	KERNEL_DEBUG(DBG_FNC_TCP_OUTPUT | DBG_FUNC_END,0,0,0,0,0);
	if (sendalot)
		goto again;

	tcp_check_timer_state(tp);
	return (0);
}

static int
tcp_ip_output(struct socket *so, struct tcpcb *tp, struct mbuf *pkt,
    int cnt, struct mbuf *opt, int flags, int sack_in_progress, int recwin,
    boolean_t isipv6)
{
	int error = 0;
	boolean_t chain;
	boolean_t unlocked = FALSE;
	struct inpcb *inp = tp->t_inpcb;
	struct ip_out_args ipoa =
	    { IFSCOPE_NONE, { 0 }, IPOAF_SELECT_SRCIF | IPOAF_BOUND_SRCADDR };
	struct route ro;
	struct ifnet *outif = NULL;
#ifdef INET6
	struct ip6_out_args ip6oa =
	    { IFSCOPE_NONE, { 0 }, IP6OAF_SELECT_SRCIF | IP6OAF_BOUND_SRCADDR };
	struct route_in6 ro6;
	struct flowadv *adv =
	    (isipv6 ? &ip6oa.ip6oa_flowadv : &ipoa.ipoa_flowadv);
#else
	struct flowadv *adv = &ipoa.ipoa_flowadv;
#endif 

	
	if (inp->inp_flags & INP_BOUND_IF) {
#ifdef INET6
		if (isipv6) {
			ip6oa.ip6oa_boundif = inp->inp_boundifp->if_index;
			ip6oa.ip6oa_flags |= IP6OAF_BOUND_IF;
		} else
#endif
		{
			ipoa.ipoa_boundif = inp->inp_boundifp->if_index;
			ipoa.ipoa_flags |= IPOAF_BOUND_IF;
		}
	}

	if (inp->inp_flags & INP_NO_IFT_CELLULAR) {
#ifdef INET6
		if (isipv6)
			ip6oa.ip6oa_flags |=  IP6OAF_NO_CELLULAR;
		else
#endif
			ipoa.ipoa_flags |=  IPOAF_NO_CELLULAR;
	}
#ifdef INET6
	if (isipv6)
		flags |= IPV6_OUTARGS;
	else
#endif
		flags |= IP_OUTARGS;

	
#ifdef INET6
	if (isipv6)
		in6p_route_copyout(inp, &ro6);
	else
#endif
		inp_route_copyout(inp, &ro);

	

	if (recwin > 0 && SEQ_GT(tp->rcv_nxt + recwin, tp->rcv_adv))
		tp->rcv_adv = tp->rcv_nxt + recwin;
	tp->last_ack_sent = tp->rcv_nxt;
	tp->t_flags &= ~(TF_ACKNOW | TF_DELACK);
	tp->t_timer[TCPT_DELACK] = 0;
	tp->t_unacksegs = 0;

	
	inp->inp_sndinprog_cnt++;

	

	if (tcp_output_unlocked && !so->so_upcallusecount &&
	    (tp->t_state == TCPS_ESTABLISHED) && (sack_in_progress == 0) &&
	    ((tp->t_flags & TF_FASTRECOVERY) == 0)) {

		unlocked = TRUE;
		socket_unlock(so, 0);
	}
	
	

	chain = tcp_packet_chaining > 1
#if IPSEC
		&& ipsec_bypass
#endif
#if IPFIREWALL
		&& (fw_enable == 0 || fw_bypass)
#endif
		; 

	while (pkt != NULL) {
		struct mbuf *npkt = pkt->m_nextpkt;

		if (!chain) {
			pkt->m_nextpkt = NULL;
			

			cnt = 0;
		}
#ifdef INET6
		if (isipv6)
			error = ip6_output_list(pkt, cnt,
			    inp->in6p_outputopts, &ro6, flags, NULL, NULL,
			    &ip6oa);
		else
#endif
			error = ip_output_list(pkt, cnt, opt, &ro, flags, NULL,
			    &ipoa);

		if (chain || error) {
			

			if (!chain)
				m_freem_list(npkt);
			break;
		}
		pkt = npkt;
	}

	if (unlocked)
		socket_lock(so, 0);

	

	if (((adv->code == FADV_FLOW_CONTROLLED && !IN_FASTRECOVERY(tp)) ||
	    adv->code == FADV_SUSPENDED) && 
	    !(tp->t_flags & TF_CLOSING) &&
	    tp->t_state == TCPS_ESTABLISHED) {
		int rc;
		rc = inp_set_fc_state(inp, adv->code);

		if (rc == 1) 
			DTRACE_TCP5(cc, void, NULL, struct inpcb *, inp,
			    struct tcpcb *, tp, struct tcphdr *, NULL,
			    int32_t, ((adv->code == FADV_FLOW_CONTROLLED) ?
			    TCP_CC_FLOW_CONTROL : TCP_CC_SUSPEND));
	}

	

	if (adv->code == FADV_SUSPENDED)
		error = ENOBUFS;

	VERIFY(inp->inp_sndinprog_cnt > 0);
	if ( --inp->inp_sndinprog_cnt == 0)
		inp->inp_flags &= ~(INP_FC_FEEDBACK);

#ifdef INET6
	if (isipv6) {
		if (ro6.ro_rt != NULL && (outif = ro6.ro_rt->rt_ifp) !=
		    inp->in6p_last_outifp)
			inp->in6p_last_outifp = outif;
	} else
#endif
		if (ro.ro_rt != NULL && (outif = ro.ro_rt->rt_ifp) !=
		    inp->inp_last_outifp)
			inp->inp_last_outifp = outif;

	if ((inp->inp_flags & INP_NO_IFT_CELLULAR) && outif != NULL &&
	    outif->if_type == IFT_CELLULAR)
		soevent(inp->inp_socket,
		    (SO_FILT_HINT_LOCKED|SO_FILT_HINT_IFDENIED));

	
#ifdef INET6
	if (isipv6)
		in6p_route_copyin(inp, &ro6);
	else
#endif
		inp_route_copyin(inp, &ro);

	if (tp->t_state < TCPS_ESTABLISHED && tp->t_rxtshift == 0 && 
		tp->t_inpcb->inp_route.ro_rt != NULL) {
		

		tcp_getrt_rtt(tp, tp->t_inpcb->in6p_route.ro_rt);
		tp->t_timer[TCPT_REXMT] = OFFSET_FROM_START(tp, tp->t_rxtcur);
	}
	return (error);
}

void
tcp_setpersist(tp)
	register struct tcpcb *tp;
{
	int t = ((tp->t_srtt >> 2) + tp->t_rttvar) >> 1;

	

	if ((tp->t_persist_timeout != 0) &&
       	    (tp->t_timer[TCPT_PERSIST] == 0) &&
       	    (tp->t_persist_stop == 0)) {
		tp->t_persist_stop = tcp_now + tp->t_persist_timeout;
	}

	

	TCPT_RANGESET(tp->t_timer[TCPT_PERSIST],
	    t * tcp_backoff[tp->t_rxtshift],
	    TCPTV_PERSMIN, TCPTV_PERSMAX, 0);
	tp->t_timer[TCPT_PERSIST] = OFFSET_FROM_START(tp, tp->t_timer[TCPT_PERSIST]);

	if (tp->t_rxtshift < TCP_MAXRXTSHIFT)
		tp->t_rxtshift++;
}

static struct mbuf*
tcp_send_lroacks(struct tcpcb *tp, struct mbuf *m, struct tcphdr *th)
{
	struct mbuf *mnext = NULL, *ack_chain = NULL, *tail = NULL;
	int count = 0;
	tcp_seq org_ack = ntohl(th->th_ack);
	tcp_seq prev_ack = 0;
	int tack_offset = 28; 
	int ack_size = (tp->t_flags & TF_STRETCHACK) ?
			(maxseg_unacked * tp->t_maxseg) : (tp->t_maxseg << 1);
	int segs_acked = (tp->t_flags & TF_STRETCHACK) ? maxseg_unacked : 2;
	struct mbuf *prev_ack_pkt = NULL;
	struct socket *so = tp->t_inpcb->inp_socket;

	count = tp->t_lropktlen/tp->t_maxseg;

	prev_ack = (org_ack - tp->t_lropktlen) + ack_size;
	if (prev_ack < org_ack) {
		ack_chain = m_dup(m, M_DONTWAIT);
		if (ack_chain) {
			th->th_ack = htonl(prev_ack);
			tail = ack_chain;
			count -= segs_acked; 
			count = (count <= segs_acked) ? 0 : count - segs_acked;
			tcpstat.tcps_sndacks++;
			so_tc_update_stats(m, so, m_get_service_class(m));
		} else {
			return NULL;
		}
	}	
	else {
		tp->t_lropktlen = 0;
		return NULL;
	}

	prev_ack_pkt = ack_chain;
	
	while (count > 0) {
		if ((prev_ack + ack_size) < org_ack) {
			prev_ack += ack_size;
		} else {
			

			 prev_ack = org_ack;
		}
		mnext = m_dup(prev_ack_pkt, M_DONTWAIT);
		if (mnext) {
			HTONL(prev_ack);
			bcopy(&prev_ack, mtod(prev_ack_pkt, caddr_t) + tack_offset, 4);
			NTOHL(prev_ack);
			tail->m_nextpkt = mnext;
			tail = mnext;
			count -= segs_acked;
			tcpstat.tcps_sndacks++;
			so_tc_update_stats(m, so, m_get_service_class(m));
			if (lrodebug == 5) { 
				printf("%s: lropktlen = %d count = %d, th_ack = %x \n", 
					__func__, tp->t_lropktlen, count, 
					th->th_ack);
			}
		} else {
			if (lrodebug == 5) {
				printf("%s: failed to alloc mbuf.\n", __func__);
			}
			break;
		}
		prev_ack_pkt = mnext;
	} 
	tp->t_lropktlen = 0;
	return ack_chain;
}
