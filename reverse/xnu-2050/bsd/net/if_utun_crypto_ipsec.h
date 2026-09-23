

#ifndef	_NET_IF_UTUN_CRYPTO_IPSEC_H_
#define	_NET_IF_UTUN_CRYPTO_IPSEC_H_

#ifdef KERNEL_PRIVATE

struct utun_pcb;

#define UTUN_CRYPTO_DIR_TO_IPSEC_DIR(dir)       (dir == UTUN_CRYPTO_DIR_IN)? IPSEC_DIR_INBOUND : IPSEC_DIR_OUTBOUND
#define IF_UTUN_GET_TX_CRYPTO_KEYS(pcb)         LIST_FIRST(&pcb->utun_crypto_ctx[UTUN_CRYPTO_DIR_TO_IDX(UTUN_CRYPTO_DIR_OUT)].keys_listhead)
#define IF_UTUN_GET_CRYPTO_KEYS_IPSEC_SAH(keys) keys->state.u.ipsec.sah
#define IF_UTUN_GET_CRYPTO_KEYS_IPSEC_SAV(keys) keys->state.u.ipsec.sav

void
utun_cleanup_all_crypto_ipsec(struct utun_pcb   *pcb);

void
utun_ctl_enable_crypto_ipsec(struct utun_pcb   *pcb, utun_crypto_args_t *args);

void
utun_ctl_disable_crypto_ipsec(struct utun_pcb   *pcb);

errno_t
utun_ctl_config_crypto_keys_ipsec(struct utun_pcb         *pcb,
				  utun_crypto_keys_args_t *args,
				  utun_crypto_keys_t      *crypto_ctx_mat);

errno_t
utun_ctl_unconfig_crypto_keys_ipsec(utun_crypto_keys_args_t *args,
				    utun_crypto_keys_t      *crypto_ctx_mat);

errno_t
utun_ctl_generate_crypto_keys_idx_ipsec(utun_crypto_keys_idx_args_t *args);

int
utun_pkt_ipsec_output(struct utun_pcb *pcb, mbuf_t *pkt);

int
utun_pkt_is_ipsec_keepalive(struct utun_pcb *pcb, mbuf_t *pkt, u_int16_t nxt, u_int32_t flags, size_t off);

int
utun_pkt_ipsec_input(struct utun_pcb *pcb, mbuf_t *pkt, protocol_family_t family);

#endif 

#endif 
