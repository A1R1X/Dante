

#ifndef _SECURITY_MAC_POLICY_H_
#define _SECURITY_MAC_POLICY_H_

#include <security/_label.h>

struct attrlist;
struct auditinfo;
struct bpf_d;
struct devnode;
struct fileglob;
struct ifnet;
struct inpcb;
struct ipq;
struct label;
struct lctx;
struct mac_module_data;
struct mac_policy_conf;
struct mbuf;
struct mount;
struct pipe;
struct pseminfo;
struct pshminfo;
struct sbuf;
struct semid_kernel;
struct shmid_kernel;
struct task;
struct thread;
struct ucred;
struct vnode;

#ifndef _KAUTH_CRED_T
#define	_KAUTH_CRED_T
typedef struct ucred *kauth_cred_t;
#endif	

#ifndef __IOKIT_PORTS_DEFINED__
#define __IOKIT_PORTS_DEFINED__
#ifdef __cplusplus
class OSObject;
typedef OSObject *io_object_t;
#else
struct OSObject;
typedef struct OSObject *io_object_t;
#endif
#endif 

typedef int mpo_audit_check_postselect_t(
	kauth_cred_t cred,
	unsigned short syscode,
	void *args,
	int error,
	int retval
);

typedef int mpo_audit_check_preselect_t(
	kauth_cred_t cred,
	unsigned short syscode,
	void *args
);

typedef void mpo_bpfdesc_label_init_t(
	struct label *label
);

typedef void mpo_bpfdesc_label_destroy_t(
	struct label *label
);

typedef void mpo_bpfdesc_label_associate_t(
	kauth_cred_t cred,
	struct bpf_d *bpf_d,
	struct label *bpflabel
);

typedef int mpo_bpfdesc_check_receive_t(
	struct bpf_d *bpf_d,
	struct label *bpflabel,
	struct ifnet *ifp,
	struct label *ifnetlabel
);

typedef int mpo_cred_check_label_update_execve_t(
	kauth_cred_t old,
	struct vnode *vp,
	struct label *vnodelabel,
	struct label *scriptvnodelabel,
	struct label *execlabel,
	struct proc *proc
);

typedef int mpo_cred_check_label_update_t(
	kauth_cred_t cred,
	struct label *newlabel
);

typedef int mpo_cred_check_visible_t(
	kauth_cred_t u1,
	kauth_cred_t u2
);

typedef void mpo_cred_label_associate_fork_t(
	kauth_cred_t cred,
	proc_t proc
);

typedef void mpo_cred_label_associate_kernel_t(
	kauth_cred_t cred
);

typedef void mpo_cred_label_associate_t(
	kauth_cred_t parent_cred,
	kauth_cred_t child_cred
);

typedef void mpo_cred_label_associate_user_t(
	kauth_cred_t cred
);

typedef void mpo_cred_label_destroy_t(
	struct label *label
);

typedef int mpo_cred_label_externalize_audit_t(
	struct label *label,
	char *element_name,
	struct sbuf *sb
);

typedef int mpo_cred_label_externalize_t(
	struct label *label,
	char *element_name,
	struct sbuf *sb
);

typedef void mpo_cred_label_init_t(
	struct label *label
);

typedef int mpo_cred_label_internalize_t(
	struct label *label,
	char *element_name,
	char *element_data
);

typedef void mpo_cred_label_update_execve_t(
	kauth_cred_t old_cred,
	kauth_cred_t new_cred,
	struct vnode *vp,
	struct label *vnodelabel,
	struct label *scriptvnodelabel,
	struct label *execlabel,
	int *disjointp
);

typedef void mpo_cred_label_update_t(
	kauth_cred_t cred,
	struct label *newlabel
);

typedef void mpo_devfs_label_associate_device_t(
	dev_t dev,
	struct devnode *de,
	struct label *label,
	const char *fullpath
);

typedef void mpo_devfs_label_associate_directory_t(
	const char *dirname,
	int dirnamelen,
	struct devnode *de,
	struct label *label,
	const char *fullpath
);

typedef void mpo_devfs_label_copy_t(
	struct label *src,
	struct label *dest
);

typedef void mpo_devfs_label_destroy_t(
	struct label *label
);

typedef void mpo_devfs_label_init_t(
	struct label *label
);

typedef void mpo_devfs_label_update_t(
	struct mount *mp,
	struct devnode *de,
	struct label *delabel,
	struct vnode *vp,
	struct label *vnodelabel
);

typedef int mpo_file_check_change_offset_t(
	kauth_cred_t cred,
	struct fileglob *fg,
	struct label *label
);

typedef int mpo_file_check_create_t(
	kauth_cred_t cred
);

typedef int mpo_file_check_dup_t(
	kauth_cred_t cred,
	struct fileglob *fg,
	struct label *label,
	int newfd
);

typedef int mpo_file_check_fcntl_t(
	kauth_cred_t cred,
	struct fileglob *fg,
	struct label *label,
	int cmd,
	user_long_t arg
);

typedef int mpo_file_check_get_t(
	kauth_cred_t cred,
	struct fileglob *fg,
	char *elements,
	int len
);

typedef int mpo_file_check_get_offset_t(
	kauth_cred_t cred,
	struct fileglob *fg,
	struct label *label
);

typedef int mpo_file_check_inherit_t(
	kauth_cred_t cred,
	struct fileglob *fg,
	struct label *label
);

typedef int mpo_file_check_ioctl_t(
	kauth_cred_t cred,
	struct fileglob *fg,
	struct label *label,
	unsigned int cmd
);

typedef int mpo_file_check_lock_t(
	kauth_cred_t cred,
	struct fileglob *fg,
	struct label *label,
	int op,
	struct flock *fl
);

typedef int mpo_file_check_mmap_t(
	kauth_cred_t cred,
	struct fileglob *fg,
	struct label *label,
	int prot,
	int flags,
	int *maxprot
);

typedef void mpo_file_check_mmap_downgrade_t(
	kauth_cred_t cred,
	struct fileglob *fg,
	struct label *label,
	int *prot
);

typedef int mpo_file_check_receive_t(
	kauth_cred_t cred,
	struct fileglob *fg,
	struct label *label
);

typedef int mpo_file_check_set_t(
	kauth_cred_t cred,
	struct fileglob *fg,
	char *elements,
	int len
);

typedef void mpo_file_label_associate_t(
	kauth_cred_t cred,
	struct fileglob *fg,
	struct label *label
);

typedef void mpo_file_label_destroy_t(
	struct label *label
);

typedef void mpo_file_label_init_t(
	struct label *label
);

typedef int mpo_ifnet_check_label_update_t(
	kauth_cred_t cred,
	struct ifnet *ifp,
	struct label *ifnetlabel,
	struct label *newlabel
);

typedef int mpo_ifnet_check_transmit_t(
	struct ifnet *ifp,
	struct label *ifnetlabel,
	struct mbuf *m,
	struct label *mbuflabel,
	int family,
	int type
);

typedef void mpo_ifnet_label_associate_t(
	struct ifnet *ifp,
	struct label *ifnetlabel
);

typedef void mpo_ifnet_label_copy_t(
	struct label *src,
	struct label *dest
);

typedef void mpo_ifnet_label_destroy_t(
	struct label *label
);

typedef int mpo_ifnet_label_externalize_t(
	struct label *label,
	char *element_name,
	struct sbuf *sb
);

typedef void mpo_ifnet_label_init_t(
	struct label *label
);

typedef int mpo_ifnet_label_internalize_t(
	struct label *label,
	char *element_name,
	char *element_data
);

typedef void mpo_ifnet_label_recycle_t(
	struct label *label
);

typedef void mpo_ifnet_label_update_t(
	kauth_cred_t cred,
	struct ifnet *ifp,
	struct label *ifnetlabel,
	struct label *newlabel
);

typedef int mpo_inpcb_check_deliver_t(
	struct inpcb *inp,
	struct label *inplabel,
	struct mbuf *m,
	struct label *mbuflabel,
	int family,
	int type
);

typedef void mpo_inpcb_label_associate_t(
	struct socket *so,
	struct label *solabel,
	struct inpcb *inp,
	struct label *inplabel
);

typedef void mpo_inpcb_label_destroy_t(
	struct label *label
);

typedef int mpo_inpcb_label_init_t(
	struct label *label,
	int flag
);

typedef void mpo_inpcb_label_recycle_t(
	struct label *label
);

typedef void mpo_inpcb_label_update_t(
	struct socket *so,
	struct label *solabel,
	struct inpcb *inp,
	struct label *inplabel
);

typedef int mpo_iokit_check_device_t(
	char *devtype,
	struct mac_module_data *mdata
);

typedef int mpo_iokit_check_open_t(
	kauth_cred_t cred,
	io_object_t user_client,
	unsigned int user_client_type
);

typedef int mpo_iokit_check_set_properties_t(
	kauth_cred_t cred,
	io_object_t entry,
	io_object_t properties
);

typedef int mpo_iokit_check_hid_control_t(
	kauth_cred_t cred
);

typedef void mpo_ipq_label_associate_t(
	struct mbuf *fragment,
	struct label *fragmentlabel,
	struct ipq *ipq,
	struct label *ipqlabel
);

typedef int mpo_ipq_label_compare_t(
	struct mbuf *fragment,
	struct label *fragmentlabel,
	struct ipq *ipq,
	struct label *ipqlabel
);

typedef void mpo_ipq_label_destroy_t(
	struct label *label
);

typedef int mpo_ipq_label_init_t(
	struct label *label,
	int flag
);

typedef void mpo_ipq_label_update_t(
	struct mbuf *fragment,
	struct label *fragmentlabel,
	struct ipq *ipq,
	struct label *ipqlabel
);

typedef int mpo_lctx_check_label_update_t(
	struct lctx *l,
	struct label *newlabel
);

typedef void mpo_lctx_label_destroy_t(
	struct label *label
);

typedef int mpo_lctx_label_externalize_t(
	struct label *label,
	char *element_name,
	struct sbuf *sb
);

typedef void mpo_lctx_label_init_t(
	struct label *label
);

typedef int mpo_lctx_label_internalize_t(
	struct label *label,
	char *element_name,
	char *element_data
);

typedef void mpo_lctx_label_update_t(
	struct lctx *l,
	struct label *newlabel
);

typedef void mpo_lctx_notify_create_t(
	struct proc *p,
	struct lctx *l
);

typedef void mpo_lctx_notify_join_t(
	struct proc *p,
	struct lctx *l
);

typedef void mpo_lctx_notify_leave_t(
	struct proc *p,
	struct lctx *l
);

typedef void mpo_mbuf_label_associate_bpfdesc_t(
	struct bpf_d *bpf_d,
	struct label *b_label,
	struct mbuf *m,
	struct label *m_label
);

typedef void mpo_mbuf_label_associate_ifnet_t(
	struct ifnet *ifp,
	struct label *i_label,
	struct mbuf *m,
	struct label *m_label
);

typedef void mpo_mbuf_label_associate_inpcb_t(
	struct inpcb *inp,
	struct label *i_label,
	struct mbuf *m,
	struct label *m_label
);

typedef void mpo_mbuf_label_associate_ipq_t(
	struct ipq *ipq,
	struct label *ipqlabel,
	struct mbuf *mbuf,
	struct label *mbuflabel
);

typedef void mpo_mbuf_label_associate_linklayer_t(
	struct ifnet *ifp,
	struct label *i_label,
	struct mbuf *m,
	struct label *m_label
);

typedef void mpo_mbuf_label_associate_multicast_encap_t(
	struct mbuf *oldmbuf,
	struct label *oldmbuflabel,
	struct ifnet *ifp,
	struct label *ifplabel,
	struct mbuf *newmbuf,
	struct label *newmbuflabel
);

typedef void mpo_mbuf_label_associate_netlayer_t(
	struct mbuf *oldmbuf,
	struct label *oldmbuflabel,
	struct mbuf *newmbuf,
	struct label *newmbuflabel
);

typedef void mpo_mbuf_label_associate_socket_t(
	socket_t so,
	struct label *so_label,
	struct mbuf *m,
	struct label *m_label
);

typedef void mpo_mbuf_label_copy_t(
	struct label *src,
	struct label *dest
);

typedef void mpo_mbuf_label_destroy_t(
	struct label *label
);

typedef int mpo_mbuf_label_init_t(
	struct label *label,
	int flag
);

typedef int mpo_mount_check_fsctl_t(
	kauth_cred_t cred,
	struct mount *mp,
	struct label *label,
	unsigned int cmd
);

typedef int mpo_mount_check_getattr_t(
	kauth_cred_t cred,
	struct mount *mp,
	struct label *mp_label,
	struct vfs_attr *vfa
);

typedef int mpo_mount_check_label_update_t(
	kauth_cred_t cred,
	struct mount *mp,
	struct label *mntlabel
);

typedef int mpo_mount_check_mount_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *vlabel,
	struct componentname *cnp,
	const char *vfc_name
);

typedef int mpo_mount_check_remount_t(
	kauth_cred_t cred,
	struct mount *mp,
	struct label *mlabel
);

typedef int mpo_mount_check_setattr_t(
	kauth_cred_t cred,
	struct mount *mp,
	struct label *mp_label,
	struct vfs_attr *vfa
);

typedef int mpo_mount_check_stat_t(
	kauth_cred_t cred,
	struct mount *mp,
	struct label *mntlabel
);

typedef int mpo_mount_check_umount_t(
	kauth_cred_t cred,
	struct mount *mp,
	struct label *mlabel
);

typedef void mpo_mount_label_associate_t(
	kauth_cred_t cred,
	struct mount *mp,
	struct label *mntlabel
);

typedef void mpo_mount_label_destroy_t(
	struct label *label
);

typedef int mpo_mount_label_externalize_t(
	struct label *label,
	char *element_name,
	struct sbuf *sb
);

typedef void mpo_mount_label_init_t(
	struct label *label
);

typedef int mpo_mount_label_internalize_t(
	struct label *label,
	char *element_name,
	char *element_data
);

typedef void mpo_netinet_fragment_t(
	struct mbuf *datagram,
	struct label *datagramlabel,
	struct mbuf *fragment,
	struct label *fragmentlabel
);

typedef void mpo_netinet_icmp_reply_t(
	struct mbuf *m,
	struct label *mlabel
);

typedef void mpo_netinet_tcp_reply_t(
	struct mbuf *m,
	struct label *mlabel
);

typedef int mpo_pipe_check_ioctl_t(
	kauth_cred_t cred,
	struct pipe *cpipe,
	struct label *pipelabel,
	unsigned int cmd
);

typedef int mpo_pipe_check_kqfilter_t(
	kauth_cred_t cred,
	struct knote *kn,
	struct pipe *cpipe,
	struct label *pipelabel
);

typedef int mpo_pipe_check_label_update_t(
	kauth_cred_t cred,
	struct pipe *cpipe,
	struct label *pipelabel,
	struct label *newlabel
);

typedef int mpo_pipe_check_read_t(
	kauth_cred_t cred,
	struct pipe *cpipe,
	struct label *pipelabel
);

typedef int mpo_pipe_check_select_t(
	kauth_cred_t cred,
	struct pipe *cpipe,
	struct label *pipelabel,
	int which
);

typedef int mpo_pipe_check_stat_t(
	kauth_cred_t cred,
	struct pipe *cpipe,
	struct label *pipelabel
);

typedef int mpo_pipe_check_write_t(
	kauth_cred_t cred,
	struct pipe *cpipe,
	struct label *pipelabel
);

typedef void mpo_pipe_label_associate_t(
	kauth_cred_t cred,
	struct pipe *cpipe,
	struct label *pipelabel
);

typedef void mpo_pipe_label_copy_t(
	struct label *src,
	struct label *dest
);

typedef void mpo_pipe_label_destroy_t(
	struct label *label
);

typedef int mpo_pipe_label_externalize_t(
	struct label *label,
	char *element_name,
	struct sbuf *sb
);

typedef void mpo_pipe_label_init_t(
	struct label *label
);

typedef int mpo_pipe_label_internalize_t(
	struct label *label,
	char *element_name,
	char *element_data
);

typedef void mpo_pipe_label_update_t(
	kauth_cred_t cred,
	struct pipe *cpipe,
	struct label *oldlabel,
	struct label *newlabel
);

typedef void mpo_policy_destroy_t(
	struct mac_policy_conf *mpc
);

typedef void mpo_policy_init_t(
	struct mac_policy_conf *mpc
);

typedef void mpo_policy_initbsd_t(
	struct mac_policy_conf *mpc
);

typedef int mpo_policy_syscall_t(
	struct proc *p,
	int call,
	user_addr_t arg
);

typedef int mpo_port_check_copy_send_t(
	struct label *task,
	struct label *port
);

typedef int mpo_port_check_hold_receive_t(
	struct label *task,
	struct label *port
);

typedef int mpo_port_check_hold_send_once_t(
	struct label *task,
	struct label *port
);

typedef int mpo_port_check_hold_send_t(
	struct label *task,
	struct label *port
);

typedef int mpo_port_check_label_update_t(
	struct label *task,
	struct label *oldlabel,
	struct label *newlabel
);

typedef int mpo_port_check_make_send_once_t(
	struct label *task,
	struct label *port
);

typedef int mpo_port_check_make_send_t(
	struct label *task,
	struct label *port
);

typedef int mpo_port_check_method_t(
	struct proc *proc,
	struct label *task,
	struct label *port,
	int msgid
);

typedef int mpo_port_check_move_receive_t(
	struct label *task,
	struct label *port
);

typedef int mpo_port_check_move_send_once_t(
	struct label *task,
	struct label *port
);

typedef int mpo_port_check_move_send_t(
	struct label *task,
	struct label *port
);

typedef int mpo_port_check_receive_t(
	struct label *task,
	struct label *sender
);

typedef int mpo_port_check_send_t(
	struct label *task,
	struct label *port
);

typedef int mpo_port_check_service_t(
	struct label *subj,
	struct label *obj,
	const char *serv,
	const char *perm
);

typedef void mpo_port_label_associate_kernel_t(
	struct label *portlabel,
	int isreply
);

typedef void mpo_port_label_associate_t(
	struct label *it,
	struct label *st,
	struct label *portlabel
);

typedef int mpo_port_label_compute_t(
	struct label *subj,
	struct label *obj,
	const char *serv,
	struct label *out
);

typedef void mpo_port_label_copy_t(
	struct label *src,
	struct label *dest
);

typedef void mpo_port_label_destroy_t(
	struct label *label
);

typedef void mpo_port_label_init_t(
	struct label *label
);

typedef void mpo_port_label_update_cred_t(
	struct label *cred,
	struct label *task
);

typedef void mpo_port_label_update_kobject_t(
	struct label *portlabel,
	int kotype
);

typedef int mpo_posixsem_check_create_t(
	kauth_cred_t cred,
	const char *name
);

typedef int mpo_posixsem_check_open_t(
	kauth_cred_t cred,
	struct pseminfo *ps,
	struct label *semlabel
);

typedef int mpo_posixsem_check_post_t(
	kauth_cred_t cred,
	struct pseminfo *ps,
	struct label *semlabel
);

typedef int mpo_posixsem_check_unlink_t(
	kauth_cred_t cred,
	struct pseminfo *ps,
	struct label *semlabel,
	const char *name
);

typedef int mpo_posixsem_check_wait_t(
	kauth_cred_t cred,
	struct pseminfo *ps,
	struct label *semlabel
);

typedef void mpo_posixsem_label_associate_t(
	kauth_cred_t cred,
	struct pseminfo *ps,
	struct label *semlabel,
	const char *name
);

typedef void mpo_posixsem_label_destroy_t(
	struct label *label
);

typedef void mpo_posixsem_label_init_t(
	struct label *label
);

typedef int mpo_posixshm_check_create_t(
	kauth_cred_t cred,
	const char *name
);

typedef int mpo_posixshm_check_mmap_t(
	kauth_cred_t cred,
	struct pshminfo *ps,
	struct label *shmlabel,
	int prot,
	int flags
);

typedef int mpo_posixshm_check_open_t(
	kauth_cred_t cred,
	struct pshminfo *ps,
	struct label *shmlabel,
	int fflags
);

typedef int mpo_posixshm_check_stat_t(
	kauth_cred_t cred,
	struct pshminfo *ps,
	struct label *shmlabel
);

typedef int mpo_posixshm_check_truncate_t(
	kauth_cred_t cred,
	struct pshminfo *ps,
	struct label *shmlabel,
	off_t len
);

typedef int mpo_posixshm_check_unlink_t(
	kauth_cred_t cred,
	struct pshminfo *ps,
	struct label *shmlabel,
	const char *name
);

typedef void mpo_posixshm_label_associate_t(
	kauth_cred_t cred,
	struct pshminfo *ps,
	struct label *shmlabel,
	const char *name
);

typedef void mpo_posixshm_label_destroy_t(
	struct label *label
);

typedef void mpo_posixshm_label_init_t(
	struct label *label
);

typedef int mpo_priv_check_t(
	kauth_cred_t cred,
	int priv
);

typedef int mpo_priv_grant_t(
	kauth_cred_t cred,
	int priv
);

typedef int mpo_proc_check_debug_t(
	kauth_cred_t cred,
	struct proc *proc
);

typedef int mpo_proc_check_fork_t(
	kauth_cred_t cred,
	struct proc *proc
);

typedef int mpo_proc_check_suspend_resume_t(
	kauth_cred_t cred,
	struct proc *proc,
	int sr
);

typedef int mpo_proc_check_getaudit_t(
	kauth_cred_t cred
);

typedef int mpo_proc_check_getauid_t(
	kauth_cred_t cred
);

typedef int mpo_proc_check_getlcid_t(
	struct proc *p0,
	struct proc *p,
	pid_t pid
);

typedef int mpo_proc_check_ledger_t(
	kauth_cred_t cred,
	struct proc *target,
	int op
);

typedef int mpo_proc_check_map_anon_t(
	struct proc *proc,
	kauth_cred_t cred,
	user_addr_t u_addr,
	user_size_t u_size,
	int prot,
	int flags,
	int *maxprot
);

typedef int mpo_proc_check_mprotect_t(
	kauth_cred_t cred,
	struct proc *proc,
	user_addr_t addr,
	user_size_t size,
	int prot
);

typedef int mpo_proc_check_sched_t(
	kauth_cred_t cred,
	struct proc *proc
);

typedef int mpo_proc_check_setaudit_t(
	kauth_cred_t cred,
	struct auditinfo_addr *ai
);

typedef int mpo_proc_check_setauid_t(
	kauth_cred_t cred,
	uid_t auid
);

typedef int mpo_proc_check_setlcid_t(
	struct proc *p0,
	struct proc *p,
	pid_t pid,
	pid_t lcid
);

typedef int mpo_proc_check_signal_t(
	kauth_cred_t cred,
	struct proc *proc,
	int signum
);

typedef int mpo_proc_check_wait_t(
	kauth_cred_t cred,
	struct proc *proc
);

typedef void mpo_proc_label_destroy_t(
	struct label *label
);

typedef void mpo_proc_label_init_t(
	struct label *label
);

typedef int mpo_socket_check_accept_t(
	kauth_cred_t cred,
	socket_t so,
	struct label *socklabel
);

typedef int mpo_socket_check_accepted_t(
	kauth_cred_t cred,
	socket_t so,
	struct label *socklabel,
	struct sockaddr *addr
);

typedef int mpo_socket_check_bind_t(
	kauth_cred_t cred,
	socket_t so,
	struct label *socklabel,
	struct sockaddr *addr
);

typedef int mpo_socket_check_connect_t(
	kauth_cred_t cred,
	socket_t so,
	struct label *socklabel,
	struct sockaddr *addr
);

typedef int mpo_socket_check_create_t(
	kauth_cred_t cred,
	int domain,
	int type,
	int protocol
);

typedef int mpo_socket_check_deliver_t(
	socket_t so,
	struct label *so_label,
	struct mbuf *m,
	struct label *m_label
);

typedef int mpo_socket_check_kqfilter_t(
	kauth_cred_t cred,
	struct knote *kn,
	socket_t so,
	struct label *socklabel
);

typedef int mpo_socket_check_label_update_t(
	kauth_cred_t cred,
	socket_t so,
	struct label *so_label,
	struct label *newlabel
);

typedef int mpo_socket_check_listen_t(
	kauth_cred_t cred,
	socket_t so,
	struct label *socklabel
);

typedef int mpo_socket_check_receive_t(
	kauth_cred_t cred,
	socket_t so,
	struct label *socklabel
);

typedef int mpo_socket_check_received_t(
					kauth_cred_t cred,
					struct socket *sock,
					struct label *socklabel,
					struct sockaddr *saddr
					);

typedef int mpo_socket_check_select_t(
	kauth_cred_t cred,
	socket_t so,
	struct label *socklabel,
	int which
);

typedef int mpo_socket_check_send_t(
	kauth_cred_t cred,
	socket_t so,
	struct label *socklabel,
	struct sockaddr *addr
);

typedef int mpo_socket_check_stat_t(
	kauth_cred_t cred,
	socket_t so,
	struct label *socklabel
);

typedef int mpo_socket_check_setsockopt_t(
	kauth_cred_t cred,
	socket_t so,
	struct label *socklabel,
	struct sockopt *sopt
);

typedef int mpo_socket_check_getsockopt_t(
	kauth_cred_t cred,
	socket_t so,
	struct label *socklabel,
	struct sockopt *sopt
);

typedef void mpo_socket_label_associate_accept_t(
	socket_t oldsock,
	struct label *oldlabel,
	socket_t newsock,
	struct label *newlabel
);

typedef void mpo_socket_label_associate_t(
	kauth_cred_t cred,
	socket_t so,
	struct label *solabel
);

typedef void mpo_socket_label_copy_t(
	struct label *src,
	struct label *dest
);

typedef void mpo_socket_label_destroy_t(
	struct label *label
);

typedef int mpo_socket_label_externalize_t(
	struct label *label,
	char *element_name,
	struct sbuf *sb
);

typedef int mpo_socket_label_init_t(
	struct label *label,
	int waitok
);

typedef int mpo_socket_label_internalize_t(
	struct label *label,
	char *element_name,
	char *element_data
);

typedef void mpo_socket_label_update_t(
	kauth_cred_t cred,
	socket_t so,
	struct label *so_label,
	struct label *newlabel
);

typedef void mpo_socketpeer_label_associate_mbuf_t(
	struct mbuf *m,
	struct label *m_label,
	socket_t so,
	struct label *so_label
);

typedef void mpo_socketpeer_label_associate_socket_t(
	socket_t source,
	struct label *sourcelabel,
	socket_t target,
	struct label *targetlabel
);

typedef void mpo_socketpeer_label_destroy_t(
	struct label *label
);

typedef int mpo_socketpeer_label_externalize_t(
	struct label *label,
	char *element_name,
	struct sbuf *sb
);

typedef int mpo_socketpeer_label_init_t(
	struct label *label,
	int waitok
);

typedef int mpo_system_check_acct_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *vlabel
);

typedef int mpo_system_check_audit_t(
	kauth_cred_t cred,
	void *record,
	int length
);

typedef int mpo_system_check_auditctl_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *vl
);

typedef int mpo_system_check_auditon_t(
	kauth_cred_t cred,
	int cmd
);

typedef int mpo_system_check_chud_t(
	kauth_cred_t cred
);

typedef int mpo_system_check_host_priv_t(
	kauth_cred_t cred
);

typedef int mpo_system_check_nfsd_t(
	kauth_cred_t cred
);

typedef int mpo_system_check_reboot_t(
	kauth_cred_t cred,
	int howto
);

typedef int mpo_system_check_settime_t(
	kauth_cred_t cred
);

typedef int mpo_system_check_swapoff_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *label
);

typedef int mpo_system_check_swapon_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *label
);

typedef int mpo_system_check_sysctl_t(
	kauth_cred_t cred,
	int *name,
	u_int namelen,
	user_addr_t old,	
	user_addr_t oldlenp,	
	int inkernel,
	user_addr_t newvalue,	
	size_t newlen
);

typedef int mpo_system_check_kas_info_t(
	kauth_cred_t cred,
	int selector
);

typedef void mpo_sysvmsg_label_associate_t(
	kauth_cred_t cred,
	struct msqid_kernel *msqptr,
	struct label *msqlabel,
	struct msg *msgptr,
	struct label *msglabel
);

typedef void mpo_sysvmsg_label_destroy_t(
	struct label *label
);

typedef void mpo_sysvmsg_label_init_t(
	struct label *label
);

typedef void mpo_sysvmsg_label_recycle_t(
	struct label *label
);

typedef int mpo_sysvmsq_check_enqueue_t(
	kauth_cred_t cred,
	struct msg *msgptr,
	struct label *msglabel,
	struct msqid_kernel *msqptr,
	struct label *msqlabel
);

typedef int mpo_sysvmsq_check_msgrcv_t(
	kauth_cred_t cred,
	struct msg *msgptr,
	struct label *msglabel
);

typedef int mpo_sysvmsq_check_msgrmid_t(
	kauth_cred_t cred,
	struct msg *msgptr,
	struct label *msglabel
);

typedef int mpo_sysvmsq_check_msqctl_t(
	kauth_cred_t cred,
	struct msqid_kernel *msqptr,
	struct label *msqlabel,
	int cmd
);

typedef int mpo_sysvmsq_check_msqget_t(
	kauth_cred_t cred,
	struct msqid_kernel *msqptr,
	struct label *msqlabel
);

typedef int mpo_sysvmsq_check_msqrcv_t(
	kauth_cred_t cred,
	struct msqid_kernel *msqptr,
	struct label *msqlabel
);

typedef int mpo_sysvmsq_check_msqsnd_t(
	kauth_cred_t cred,
	struct msqid_kernel *msqptr,
	struct label *msqlabel
);

typedef void mpo_sysvmsq_label_associate_t(
	kauth_cred_t cred,
	struct msqid_kernel *msqptr,
	struct label *msqlabel
);

typedef void mpo_sysvmsq_label_destroy_t(
	struct label *label
);

typedef void mpo_sysvmsq_label_init_t(
	struct label *label
);

typedef void mpo_sysvmsq_label_recycle_t(
	struct label *label
);

typedef int mpo_sysvsem_check_semctl_t(
	kauth_cred_t cred,
	struct semid_kernel *semakptr,
	struct label *semaklabel,
	int cmd
);

typedef int mpo_sysvsem_check_semget_t(
	kauth_cred_t cred,
	struct semid_kernel *semakptr,
	struct label *semaklabel
);

typedef int mpo_sysvsem_check_semop_t(
	kauth_cred_t cred,
	struct semid_kernel *semakptr,
	struct label *semaklabel,
	size_t accesstype
);

typedef void mpo_sysvsem_label_associate_t(
	kauth_cred_t cred,
	struct semid_kernel *semakptr,
	struct label *semalabel
);

typedef void mpo_sysvsem_label_destroy_t(
	struct label *label
);

typedef void mpo_sysvsem_label_init_t(
	struct label *label
);

typedef void mpo_sysvsem_label_recycle_t(
	struct label *label
);

typedef int mpo_sysvshm_check_shmat_t(
	kauth_cred_t cred,
	struct shmid_kernel *shmsegptr,
	struct label *shmseglabel,
	int shmflg
);

typedef int mpo_sysvshm_check_shmctl_t(
	kauth_cred_t cred,
	struct shmid_kernel *shmsegptr,
	struct label *shmseglabel,
	int cmd
);

typedef int mpo_sysvshm_check_shmdt_t(
	kauth_cred_t cred,
	struct shmid_kernel *shmsegptr,
	struct label *shmseglabel
);

typedef int mpo_sysvshm_check_shmget_t(
	kauth_cred_t cred,
	struct shmid_kernel *shmsegptr,
	struct label *shmseglabel,
	int shmflg
);

typedef void mpo_sysvshm_label_associate_t(
	kauth_cred_t cred,
	struct shmid_kernel *shmsegptr,
	struct label *shmlabel
);

typedef void mpo_sysvshm_label_destroy_t(
	struct label *label
);

typedef void mpo_sysvshm_label_init_t(
	struct label *label
);

typedef void mpo_sysvshm_label_recycle_t(
	struct label *shmlabel
);

typedef int mpo_proc_check_get_task_name_t(
	kauth_cred_t cred,
	struct proc *p
);

typedef int mpo_proc_check_get_task_t(
	kauth_cred_t cred,
	struct proc *p
);

typedef int mac_proc_check_run_cs_invalid_t(
	struct proc *p
);

typedef void mpo_task_label_associate_kernel_t(
	struct task *kproc,
	struct label *tasklabel,
	struct label *portlabel
);

typedef void mpo_task_label_associate_t(
	struct task *parent,
	struct task *child,
	struct label *parentlabel,
	struct label *childlabel,
	struct label *childportlabel
);

typedef void mpo_task_label_copy_t(
	struct label *src,
	struct label *dest
);

typedef void mpo_task_label_destroy_t(
	struct label *label
);

typedef int mpo_task_label_externalize_t(
	struct label *label,
	char *element_name,
	struct sbuf *sb
);

typedef void mpo_task_label_init_t(
	struct label *label
);

typedef int mpo_task_label_internalize_t(
	struct label *label,
	char *element_name,
	char *element_data
);

typedef void mpo_task_label_update_t(
	struct label *cred,
	struct label *task
);

typedef void mpo_thread_userret_t(
	struct thread *thread
);

typedef void mpo_thread_label_init_t(
	struct label *label
);

typedef void mpo_thread_label_destroy_t(
	struct label *label
);

typedef int mpo_vnode_check_access_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *label,
	int acc_mode
);

typedef int mpo_vnode_check_chdir_t(
	kauth_cred_t cred,
	struct vnode *dvp,
	struct label *dlabel
);

typedef int mpo_vnode_check_chroot_t(
	kauth_cred_t cred,
	struct vnode *dvp,
	struct label *dlabel,
	struct componentname *cnp
);

typedef int mpo_vnode_check_create_t(
	kauth_cred_t cred,
	struct vnode *dvp,
	struct label *dlabel,
	struct componentname *cnp,
	struct vnode_attr *vap
);

typedef int mpo_vnode_check_deleteextattr_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *vlabel,
	const char *name
);

typedef int mpo_vnode_check_exchangedata_t(
	kauth_cred_t cred,
	struct vnode *v1,
	struct label *vl1,
	struct vnode *v2,
	struct label *vl2
);

typedef int mpo_vnode_check_exec_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *label,
	struct label *execlabel,	
	struct componentname *cnp,
	u_int *csflags
);

typedef int mpo_vnode_check_fsgetpath_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *label
);

typedef int mpo_vnode_check_signature_t(struct vnode *vp,  struct label *label, 
					unsigned char *sha1, void *signature, 
					int size);

typedef int mpo_vnode_check_getattrlist_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *vlabel,
	struct attrlist *alist
);

typedef int mpo_vnode_check_getextattr_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *label,		
	const char *name,
	struct uio *uio			
);

typedef int mpo_vnode_check_ioctl_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *label,
	unsigned int cmd
);

typedef int mpo_vnode_check_kqfilter_t(
	kauth_cred_t active_cred,
	kauth_cred_t file_cred,		
	struct knote *kn,
	struct vnode *vp,
	struct label *label
);

typedef int mpo_vnode_check_label_update_t(
	struct ucred *cred,
	struct vnode *vp,
	struct label *vnodelabel,
	struct label *newlabel
);

typedef int mpo_vnode_check_link_t(
	kauth_cred_t cred,
	struct vnode *dvp,
	struct label *dlabel,
	struct vnode *vp,
	struct label *label,
	struct componentname *cnp
);

typedef int mpo_vnode_check_listextattr_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *vlabel
);

typedef int mpo_vnode_check_lookup_t(
	kauth_cred_t cred,
	struct vnode *dvp,
	struct label *dlabel,
	struct componentname *cnp
);

typedef int mpo_vnode_check_open_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *label,
	int acc_mode
);

typedef int mpo_vnode_check_read_t(
	kauth_cred_t active_cred,	
	kauth_cred_t file_cred,	
	struct vnode *vp,		
	struct label *label		
);

typedef int mpo_vnode_check_readdir_t(
	kauth_cred_t cred,		
	struct vnode *dvp,		
	struct label *dlabel		
);

typedef int mpo_vnode_check_readlink_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *label
);

typedef int mpo_vnode_check_rename_from_t(
	kauth_cred_t cred,
	struct vnode *dvp,
	struct label *dlabel,
	struct vnode *vp,
	struct label *label,
	struct componentname *cnp
);

typedef int mpo_vnode_check_rename_to_t(
	kauth_cred_t cred,
	struct vnode *dvp,
	struct label *dlabel,
	struct vnode *vp,			
	struct label *label,			
	int samedir,
	struct componentname *cnp
);

typedef int mpo_vnode_check_revoke_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *label
);

typedef int mpo_vnode_check_searchfs_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *vlabel,
	struct attrlist *alist
);

typedef int mpo_vnode_check_select_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *label,
	int which
);

typedef int mpo_vnode_check_setattrlist_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *vlabel,
	struct attrlist *alist
);

typedef int mpo_vnode_check_setextattr_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *label,
	const char *name,
	struct uio *uio
);

typedef int mpo_vnode_check_setflags_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *label,
	u_long flags
);

typedef int mpo_vnode_check_setmode_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *label,
	mode_t mode
);

typedef int mpo_vnode_check_setowner_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *label,
	uid_t uid,
	gid_t gid
);

typedef int mpo_vnode_check_setutimes_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *label,
	struct timespec atime,
	struct timespec mtime
);

typedef int mpo_vnode_check_stat_t(
	struct ucred *active_cred,
	struct ucred *file_cred,	
	struct vnode *vp,
	struct label *label
);

typedef int mpo_vnode_check_truncate_t(
	kauth_cred_t active_cred,
	kauth_cred_t file_cred,	
	struct vnode *vp,
	struct label *label
);

typedef int mpo_vnode_check_uipc_bind_t(
	kauth_cred_t cred,
	struct vnode *dvp,
	struct label *dlabel,
	struct componentname *cnp,
	struct vnode_attr *vap
);

typedef int mpo_vnode_check_uipc_connect_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *label
);

typedef int mpo_vnode_check_unlink_t(
	kauth_cred_t cred,
	struct vnode *dvp,
	struct label *dlabel,
	struct vnode *vp,
	struct label *label,
	struct componentname *cnp
);

typedef int mpo_vnode_check_write_t(
	kauth_cred_t active_cred,
	kauth_cred_t file_cred,	
	struct vnode *vp,
	struct label *label
);

typedef void mpo_vnode_label_associate_devfs_t(
	struct mount *mp,
	struct label *mntlabel,
	struct devnode *de,
	struct label *delabel,
	struct vnode *vp,
	struct label *vlabel
);

typedef int mpo_vnode_label_associate_extattr_t(
	struct mount *mp,
	struct label *mntlabel,
	struct vnode *vp,
	struct label *vlabel
);

typedef void mpo_vnode_label_associate_file_t(
	struct ucred *cred,
	struct mount *mp,
	struct label *mntlabel,
	struct fileglob *fg,
	struct label *label,
	struct vnode *vp,
	struct label *vlabel
);

typedef void mpo_vnode_label_associate_pipe_t(
	struct ucred *cred,
	struct pipe *cpipe,
	struct label *pipelabel,
	struct vnode *vp,
	struct label *vlabel
);

typedef void mpo_vnode_label_associate_posixsem_t(
	struct ucred *cred,
	struct pseminfo *psem,
	struct label *psemlabel,
	struct vnode *vp,
	struct label *vlabel
);

typedef void mpo_vnode_label_associate_posixshm_t(
	struct ucred *cred,
	struct pshminfo *pshm,
	struct label *pshmlabel,
	struct vnode *vp,
	struct label *vlabel
);

typedef void mpo_vnode_label_associate_singlelabel_t(
	struct mount *mp,
	struct label *mntlabel,
	struct vnode *vp,
	struct label *vlabel
);

typedef void mpo_vnode_label_associate_socket_t(
	kauth_cred_t cred,
	socket_t so,
	struct label *solabel,
	struct vnode *vp,
	struct label *vlabel
);

typedef void mpo_vnode_label_copy_t(
	struct label *src,
	struct label *dest
);

typedef void mpo_vnode_label_destroy_t(
	struct label *label
);

typedef int mpo_vnode_label_externalize_audit_t(
	struct label *label,
	char *element_name,
	struct sbuf *sb
);

typedef int mpo_vnode_label_externalize_t(
	struct label *label,
	char *element_name,
	struct sbuf *sb
);

typedef void mpo_vnode_label_init_t(
	struct label *label
);

typedef int mpo_vnode_label_internalize_t(
	struct label *label,
	char *element_name,
	char *element_data
);

typedef void mpo_vnode_label_recycle_t(
	struct label *label
);

typedef int mpo_vnode_label_store_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *vlabel,
	struct label *intlabel
);

typedef int mpo_vnode_label_update_extattr_t(
	struct mount *mp,
	struct label *mntlabel,
	struct vnode *vp,
	struct label *vlabel,
	const char *name
);

typedef void mpo_vnode_label_update_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *vnodelabel,
	struct label *label
);

typedef int mpo_vnode_notify_create_t(
	kauth_cred_t cred,
	struct mount *mp,
	struct label *mntlabel,
	struct vnode *dvp,
	struct label *dlabel,
	struct vnode *vp,
	struct label *vlabel,
	struct componentname *cnp
);

typedef void mpo_vnode_notify_open_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *label,
	int acc_mode
);

typedef void mpo_vnode_notify_rename_t(
	kauth_cred_t cred,
	struct vnode *vp,
	struct label *label,
	struct vnode *dvp,
	struct label *dlabel,
	struct componentname *cnp
);

typedef void mpo_reserved_hook_t(void);

#define MAC_POLICY_OPS_VERSION 13 
struct mac_policy_ops {
	mpo_audit_check_postselect_t		*mpo_audit_check_postselect;
	mpo_audit_check_preselect_t		*mpo_audit_check_preselect;
	mpo_bpfdesc_label_associate_t		*mpo_bpfdesc_label_associate;
	mpo_bpfdesc_label_destroy_t		*mpo_bpfdesc_label_destroy;
	mpo_bpfdesc_label_init_t		*mpo_bpfdesc_label_init;
	mpo_bpfdesc_check_receive_t		*mpo_bpfdesc_check_receive;
	mpo_cred_check_label_update_execve_t	*mpo_cred_check_label_update_execve;
	mpo_cred_check_label_update_t		*mpo_cred_check_label_update;
	mpo_cred_check_visible_t		*mpo_cred_check_visible;
	mpo_cred_label_associate_fork_t		*mpo_cred_label_associate_fork;
	mpo_cred_label_associate_kernel_t	*mpo_cred_label_associate_kernel;
	mpo_cred_label_associate_t		*mpo_cred_label_associate;
	mpo_cred_label_associate_user_t		*mpo_cred_label_associate_user;
	mpo_cred_label_destroy_t		*mpo_cred_label_destroy;
	mpo_cred_label_externalize_audit_t	*mpo_cred_label_externalize_audit;
	mpo_cred_label_externalize_t		*mpo_cred_label_externalize;
	mpo_cred_label_init_t			*mpo_cred_label_init;
	mpo_cred_label_internalize_t		*mpo_cred_label_internalize;
	mpo_cred_label_update_execve_t		*mpo_cred_label_update_execve;
	mpo_cred_label_update_t			*mpo_cred_label_update;
	mpo_devfs_label_associate_device_t	*mpo_devfs_label_associate_device;
	mpo_devfs_label_associate_directory_t	*mpo_devfs_label_associate_directory;
	mpo_devfs_label_copy_t			*mpo_devfs_label_copy;
	mpo_devfs_label_destroy_t		*mpo_devfs_label_destroy;
	mpo_devfs_label_init_t			*mpo_devfs_label_init;
	mpo_devfs_label_update_t		*mpo_devfs_label_update;
	mpo_file_check_change_offset_t		*mpo_file_check_change_offset;
	mpo_file_check_create_t			*mpo_file_check_create;
	mpo_file_check_dup_t			*mpo_file_check_dup;
	mpo_file_check_fcntl_t			*mpo_file_check_fcntl;
	mpo_file_check_get_offset_t		*mpo_file_check_get_offset;
	mpo_file_check_get_t			*mpo_file_check_get;
	mpo_file_check_inherit_t		*mpo_file_check_inherit;
	mpo_file_check_ioctl_t			*mpo_file_check_ioctl;
	mpo_file_check_lock_t			*mpo_file_check_lock;
	mpo_file_check_mmap_downgrade_t		*mpo_file_check_mmap_downgrade;
	mpo_file_check_mmap_t			*mpo_file_check_mmap;
	mpo_file_check_receive_t		*mpo_file_check_receive;
	mpo_file_check_set_t			*mpo_file_check_set;
	mpo_file_label_init_t			*mpo_file_label_init;
	mpo_file_label_destroy_t		*mpo_file_label_destroy;
	mpo_file_label_associate_t		*mpo_file_label_associate;
	mpo_ifnet_check_label_update_t		*mpo_ifnet_check_label_update;
	mpo_ifnet_check_transmit_t		*mpo_ifnet_check_transmit;
	mpo_ifnet_label_associate_t		*mpo_ifnet_label_associate;
	mpo_ifnet_label_copy_t			*mpo_ifnet_label_copy;
	mpo_ifnet_label_destroy_t		*mpo_ifnet_label_destroy;
	mpo_ifnet_label_externalize_t		*mpo_ifnet_label_externalize;
	mpo_ifnet_label_init_t			*mpo_ifnet_label_init;
	mpo_ifnet_label_internalize_t		*mpo_ifnet_label_internalize;
	mpo_ifnet_label_update_t		*mpo_ifnet_label_update;
	mpo_ifnet_label_recycle_t		*mpo_ifnet_label_recycle;
	mpo_inpcb_check_deliver_t		*mpo_inpcb_check_deliver;
	mpo_inpcb_label_associate_t		*mpo_inpcb_label_associate;
	mpo_inpcb_label_destroy_t		*mpo_inpcb_label_destroy;
	mpo_inpcb_label_init_t			*mpo_inpcb_label_init;
	mpo_inpcb_label_recycle_t		*mpo_inpcb_label_recycle;
	mpo_inpcb_label_update_t		*mpo_inpcb_label_update;
	mpo_iokit_check_device_t		*mpo_iokit_check_device;
	mpo_ipq_label_associate_t		*mpo_ipq_label_associate;
	mpo_ipq_label_compare_t			*mpo_ipq_label_compare;
	mpo_ipq_label_destroy_t			*mpo_ipq_label_destroy;
	mpo_ipq_label_init_t			*mpo_ipq_label_init;
	mpo_ipq_label_update_t			*mpo_ipq_label_update;
	mpo_lctx_check_label_update_t		*mpo_lctx_check_label_update;
	mpo_lctx_label_destroy_t		*mpo_lctx_label_destroy;
	mpo_lctx_label_externalize_t		*mpo_lctx_label_externalize;
	mpo_lctx_label_init_t			*mpo_lctx_label_init;
	mpo_lctx_label_internalize_t		*mpo_lctx_label_internalize;
	mpo_lctx_label_update_t			*mpo_lctx_label_update;
	mpo_lctx_notify_create_t		*mpo_lctx_notify_create;
	mpo_lctx_notify_join_t			*mpo_lctx_notify_join;
	mpo_lctx_notify_leave_t			*mpo_lctx_notify_leave;
	mpo_mbuf_label_associate_bpfdesc_t	*mpo_mbuf_label_associate_bpfdesc;
	mpo_mbuf_label_associate_ifnet_t	*mpo_mbuf_label_associate_ifnet;
	mpo_mbuf_label_associate_inpcb_t	*mpo_mbuf_label_associate_inpcb;
	mpo_mbuf_label_associate_ipq_t		*mpo_mbuf_label_associate_ipq;
	mpo_mbuf_label_associate_linklayer_t	*mpo_mbuf_label_associate_linklayer;
	mpo_mbuf_label_associate_multicast_encap_t *mpo_mbuf_label_associate_multicast_encap;
	mpo_mbuf_label_associate_netlayer_t	*mpo_mbuf_label_associate_netlayer;
	mpo_mbuf_label_associate_socket_t	*mpo_mbuf_label_associate_socket;
	mpo_mbuf_label_copy_t			*mpo_mbuf_label_copy;
	mpo_mbuf_label_destroy_t		*mpo_mbuf_label_destroy;
	mpo_mbuf_label_init_t			*mpo_mbuf_label_init;
	mpo_mount_check_fsctl_t			*mpo_mount_check_fsctl;
	mpo_mount_check_getattr_t		*mpo_mount_check_getattr;
	mpo_mount_check_label_update_t		*mpo_mount_check_label_update;
	mpo_mount_check_mount_t			*mpo_mount_check_mount;
	mpo_mount_check_remount_t		*mpo_mount_check_remount;
	mpo_mount_check_setattr_t		*mpo_mount_check_setattr;
	mpo_mount_check_stat_t			*mpo_mount_check_stat;
	mpo_mount_check_umount_t		*mpo_mount_check_umount;
	mpo_mount_label_associate_t		*mpo_mount_label_associate;
	mpo_mount_label_destroy_t		*mpo_mount_label_destroy;
	mpo_mount_label_externalize_t		*mpo_mount_label_externalize;
	mpo_mount_label_init_t			*mpo_mount_label_init;
	mpo_mount_label_internalize_t		*mpo_mount_label_internalize;
	mpo_netinet_fragment_t			*mpo_netinet_fragment;
	mpo_netinet_icmp_reply_t		*mpo_netinet_icmp_reply;
	mpo_netinet_tcp_reply_t			*mpo_netinet_tcp_reply;
	mpo_pipe_check_ioctl_t			*mpo_pipe_check_ioctl;
	mpo_pipe_check_kqfilter_t		*mpo_pipe_check_kqfilter;
	mpo_pipe_check_label_update_t		*mpo_pipe_check_label_update;
	mpo_pipe_check_read_t			*mpo_pipe_check_read;
	mpo_pipe_check_select_t			*mpo_pipe_check_select;
	mpo_pipe_check_stat_t			*mpo_pipe_check_stat;
	mpo_pipe_check_write_t			*mpo_pipe_check_write;
	mpo_pipe_label_associate_t		*mpo_pipe_label_associate;
	mpo_pipe_label_copy_t			*mpo_pipe_label_copy;
	mpo_pipe_label_destroy_t		*mpo_pipe_label_destroy;
	mpo_pipe_label_externalize_t		*mpo_pipe_label_externalize;
	mpo_pipe_label_init_t			*mpo_pipe_label_init;
	mpo_pipe_label_internalize_t		*mpo_pipe_label_internalize;
	mpo_pipe_label_update_t			*mpo_pipe_label_update;
	mpo_policy_destroy_t			*mpo_policy_destroy;
	mpo_policy_init_t			*mpo_policy_init;
	mpo_policy_initbsd_t			*mpo_policy_initbsd;
	mpo_policy_syscall_t			*mpo_policy_syscall;
	mpo_port_check_copy_send_t		*mpo_port_check_copy_send;
	mpo_port_check_hold_receive_t		*mpo_port_check_hold_receive;
	mpo_port_check_hold_send_once_t		*mpo_port_check_hold_send_once;
	mpo_port_check_hold_send_t		*mpo_port_check_hold_send;
	mpo_port_check_label_update_t		*mpo_port_check_label_update;
	mpo_port_check_make_send_once_t		*mpo_port_check_make_send_once;
	mpo_port_check_make_send_t		*mpo_port_check_make_send;
	mpo_port_check_method_t			*mpo_port_check_method;
	mpo_port_check_move_receive_t		*mpo_port_check_move_receive;
	mpo_port_check_move_send_once_t		*mpo_port_check_move_send_once;
	mpo_port_check_move_send_t		*mpo_port_check_move_send;
	mpo_port_check_receive_t		*mpo_port_check_receive;
	mpo_port_check_send_t			*mpo_port_check_send;
	mpo_port_check_service_t		*mpo_port_check_service;
	mpo_port_label_associate_kernel_t	*mpo_port_label_associate_kernel;
	mpo_port_label_associate_t		*mpo_port_label_associate;
	mpo_port_label_compute_t		*mpo_port_label_compute;
	mpo_port_label_copy_t			*mpo_port_label_copy;
	mpo_port_label_destroy_t		*mpo_port_label_destroy;
	mpo_port_label_init_t			*mpo_port_label_init;
	mpo_port_label_update_cred_t		*mpo_port_label_update_cred;
	mpo_port_label_update_kobject_t		*mpo_port_label_update_kobject;
	mpo_posixsem_check_create_t		*mpo_posixsem_check_create;
	mpo_posixsem_check_open_t		*mpo_posixsem_check_open;
	mpo_posixsem_check_post_t		*mpo_posixsem_check_post;
	mpo_posixsem_check_unlink_t		*mpo_posixsem_check_unlink;
	mpo_posixsem_check_wait_t		*mpo_posixsem_check_wait;
	mpo_posixsem_label_associate_t		*mpo_posixsem_label_associate;
	mpo_posixsem_label_destroy_t		*mpo_posixsem_label_destroy;
	mpo_posixsem_label_init_t		*mpo_posixsem_label_init;
	mpo_posixshm_check_create_t		*mpo_posixshm_check_create;
	mpo_posixshm_check_mmap_t		*mpo_posixshm_check_mmap;
	mpo_posixshm_check_open_t		*mpo_posixshm_check_open;
	mpo_posixshm_check_stat_t		*mpo_posixshm_check_stat;
	mpo_posixshm_check_truncate_t		*mpo_posixshm_check_truncate;
	mpo_posixshm_check_unlink_t		*mpo_posixshm_check_unlink;
	mpo_posixshm_label_associate_t		*mpo_posixshm_label_associate;
	mpo_posixshm_label_destroy_t		*mpo_posixshm_label_destroy;
	mpo_posixshm_label_init_t		*mpo_posixshm_label_init;
	mpo_proc_check_debug_t			*mpo_proc_check_debug;
	mpo_proc_check_fork_t			*mpo_proc_check_fork;
	mpo_proc_check_get_task_name_t		*mpo_proc_check_get_task_name;
	mpo_proc_check_get_task_t		*mpo_proc_check_get_task;
	mpo_proc_check_getaudit_t		*mpo_proc_check_getaudit;
	mpo_proc_check_getauid_t		*mpo_proc_check_getauid;
	mpo_proc_check_getlcid_t		*mpo_proc_check_getlcid;
	mpo_proc_check_mprotect_t		*mpo_proc_check_mprotect;
	mpo_proc_check_sched_t			*mpo_proc_check_sched;
	mpo_proc_check_setaudit_t		*mpo_proc_check_setaudit;
	mpo_proc_check_setauid_t		*mpo_proc_check_setauid;
	mpo_proc_check_setlcid_t		*mpo_proc_check_setlcid;
	mpo_proc_check_signal_t			*mpo_proc_check_signal;
	mpo_proc_check_wait_t			*mpo_proc_check_wait;
	mpo_proc_label_destroy_t		*mpo_proc_label_destroy;
	mpo_proc_label_init_t			*mpo_proc_label_init;
	mpo_socket_check_accept_t		*mpo_socket_check_accept;
	mpo_socket_check_accepted_t		*mpo_socket_check_accepted;
	mpo_socket_check_bind_t			*mpo_socket_check_bind;
	mpo_socket_check_connect_t		*mpo_socket_check_connect;
	mpo_socket_check_create_t		*mpo_socket_check_create;
	mpo_socket_check_deliver_t		*mpo_socket_check_deliver;
	mpo_socket_check_kqfilter_t		*mpo_socket_check_kqfilter;
	mpo_socket_check_label_update_t		*mpo_socket_check_label_update;
	mpo_socket_check_listen_t		*mpo_socket_check_listen;
	mpo_socket_check_receive_t		*mpo_socket_check_receive;
	mpo_socket_check_received_t		*mpo_socket_check_received;
	mpo_socket_check_select_t		*mpo_socket_check_select;
	mpo_socket_check_send_t			*mpo_socket_check_send;
	mpo_socket_check_stat_t			*mpo_socket_check_stat;
	mpo_socket_check_setsockopt_t		*mpo_socket_check_setsockopt;
	mpo_socket_check_getsockopt_t		*mpo_socket_check_getsockopt;
	mpo_socket_label_associate_accept_t	*mpo_socket_label_associate_accept;
	mpo_socket_label_associate_t		*mpo_socket_label_associate;
	mpo_socket_label_copy_t			*mpo_socket_label_copy;
	mpo_socket_label_destroy_t		*mpo_socket_label_destroy;
	mpo_socket_label_externalize_t		*mpo_socket_label_externalize;
	mpo_socket_label_init_t			*mpo_socket_label_init;
	mpo_socket_label_internalize_t		*mpo_socket_label_internalize;
	mpo_socket_label_update_t		*mpo_socket_label_update;
	mpo_socketpeer_label_associate_mbuf_t	*mpo_socketpeer_label_associate_mbuf;
	mpo_socketpeer_label_associate_socket_t	*mpo_socketpeer_label_associate_socket;
	mpo_socketpeer_label_destroy_t		*mpo_socketpeer_label_destroy;
	mpo_socketpeer_label_externalize_t	*mpo_socketpeer_label_externalize;
	mpo_socketpeer_label_init_t		*mpo_socketpeer_label_init;
	mpo_system_check_acct_t			*mpo_system_check_acct;
	mpo_system_check_audit_t		*mpo_system_check_audit;
	mpo_system_check_auditctl_t		*mpo_system_check_auditctl;
	mpo_system_check_auditon_t		*mpo_system_check_auditon;
	mpo_system_check_host_priv_t		*mpo_system_check_host_priv;
	mpo_system_check_nfsd_t			*mpo_system_check_nfsd;
	mpo_system_check_reboot_t		*mpo_system_check_reboot;
	mpo_system_check_settime_t		*mpo_system_check_settime;
	mpo_system_check_swapoff_t		*mpo_system_check_swapoff;
	mpo_system_check_swapon_t		*mpo_system_check_swapon;
	mpo_system_check_sysctl_t		*mpo_system_check_sysctl;
	mpo_sysvmsg_label_associate_t		*mpo_sysvmsg_label_associate;
	mpo_sysvmsg_label_destroy_t		*mpo_sysvmsg_label_destroy;
	mpo_sysvmsg_label_init_t		*mpo_sysvmsg_label_init;
	mpo_sysvmsg_label_recycle_t		*mpo_sysvmsg_label_recycle;
	mpo_sysvmsq_check_enqueue_t		*mpo_sysvmsq_check_enqueue;
	mpo_sysvmsq_check_msgrcv_t		*mpo_sysvmsq_check_msgrcv;
	mpo_sysvmsq_check_msgrmid_t		*mpo_sysvmsq_check_msgrmid;
	mpo_sysvmsq_check_msqctl_t		*mpo_sysvmsq_check_msqctl;
	mpo_sysvmsq_check_msqget_t		*mpo_sysvmsq_check_msqget;
	mpo_sysvmsq_check_msqrcv_t		*mpo_sysvmsq_check_msqrcv;
	mpo_sysvmsq_check_msqsnd_t		*mpo_sysvmsq_check_msqsnd;
	mpo_sysvmsq_label_associate_t		*mpo_sysvmsq_label_associate;
	mpo_sysvmsq_label_destroy_t		*mpo_sysvmsq_label_destroy;
	mpo_sysvmsq_label_init_t		*mpo_sysvmsq_label_init;
	mpo_sysvmsq_label_recycle_t		*mpo_sysvmsq_label_recycle;
	mpo_sysvsem_check_semctl_t		*mpo_sysvsem_check_semctl;
	mpo_sysvsem_check_semget_t		*mpo_sysvsem_check_semget;
	mpo_sysvsem_check_semop_t		*mpo_sysvsem_check_semop;
	mpo_sysvsem_label_associate_t		*mpo_sysvsem_label_associate;
	mpo_sysvsem_label_destroy_t		*mpo_sysvsem_label_destroy;
	mpo_sysvsem_label_init_t		*mpo_sysvsem_label_init;
	mpo_sysvsem_label_recycle_t		*mpo_sysvsem_label_recycle;
	mpo_sysvshm_check_shmat_t		*mpo_sysvshm_check_shmat;
	mpo_sysvshm_check_shmctl_t		*mpo_sysvshm_check_shmctl;
	mpo_sysvshm_check_shmdt_t		*mpo_sysvshm_check_shmdt;
	mpo_sysvshm_check_shmget_t		*mpo_sysvshm_check_shmget;
	mpo_sysvshm_label_associate_t		*mpo_sysvshm_label_associate;
	mpo_sysvshm_label_destroy_t		*mpo_sysvshm_label_destroy;
	mpo_sysvshm_label_init_t		*mpo_sysvshm_label_init;
	mpo_sysvshm_label_recycle_t		*mpo_sysvshm_label_recycle;
	mpo_task_label_associate_kernel_t	*mpo_task_label_associate_kernel;
	mpo_task_label_associate_t		*mpo_task_label_associate;
	mpo_task_label_copy_t			*mpo_task_label_copy;
	mpo_task_label_destroy_t		*mpo_task_label_destroy;
	mpo_task_label_externalize_t		*mpo_task_label_externalize;
	mpo_task_label_init_t			*mpo_task_label_init;
	mpo_task_label_internalize_t		*mpo_task_label_internalize;
	mpo_task_label_update_t			*mpo_task_label_update;
	mpo_iokit_check_hid_control_t	*mpo_iokit_check_hid_control;
	mpo_vnode_check_access_t		*mpo_vnode_check_access;
	mpo_vnode_check_chdir_t			*mpo_vnode_check_chdir;
	mpo_vnode_check_chroot_t		*mpo_vnode_check_chroot;
	mpo_vnode_check_create_t		*mpo_vnode_check_create;
	mpo_vnode_check_deleteextattr_t		*mpo_vnode_check_deleteextattr;
	mpo_vnode_check_exchangedata_t		*mpo_vnode_check_exchangedata;
	mpo_vnode_check_exec_t			*mpo_vnode_check_exec;
	mpo_vnode_check_getattrlist_t		*mpo_vnode_check_getattrlist;
	mpo_vnode_check_getextattr_t		*mpo_vnode_check_getextattr;
	mpo_vnode_check_ioctl_t			*mpo_vnode_check_ioctl;
	mpo_vnode_check_kqfilter_t		*mpo_vnode_check_kqfilter;
	mpo_vnode_check_label_update_t		*mpo_vnode_check_label_update;
	mpo_vnode_check_link_t			*mpo_vnode_check_link;
	mpo_vnode_check_listextattr_t		*mpo_vnode_check_listextattr;
	mpo_vnode_check_lookup_t		*mpo_vnode_check_lookup;
	mpo_vnode_check_open_t			*mpo_vnode_check_open;
	mpo_vnode_check_read_t			*mpo_vnode_check_read;
	mpo_vnode_check_readdir_t		*mpo_vnode_check_readdir;
	mpo_vnode_check_readlink_t		*mpo_vnode_check_readlink;
	mpo_vnode_check_rename_from_t		*mpo_vnode_check_rename_from;
	mpo_vnode_check_rename_to_t		*mpo_vnode_check_rename_to;
	mpo_vnode_check_revoke_t		*mpo_vnode_check_revoke;
	mpo_vnode_check_select_t		*mpo_vnode_check_select;
	mpo_vnode_check_setattrlist_t		*mpo_vnode_check_setattrlist;
	mpo_vnode_check_setextattr_t		*mpo_vnode_check_setextattr;
	mpo_vnode_check_setflags_t		*mpo_vnode_check_setflags;
	mpo_vnode_check_setmode_t		*mpo_vnode_check_setmode;
	mpo_vnode_check_setowner_t		*mpo_vnode_check_setowner;
	mpo_vnode_check_setutimes_t		*mpo_vnode_check_setutimes;
	mpo_vnode_check_stat_t			*mpo_vnode_check_stat;
	mpo_vnode_check_truncate_t		*mpo_vnode_check_truncate;
	mpo_vnode_check_unlink_t		*mpo_vnode_check_unlink;
	mpo_vnode_check_write_t			*mpo_vnode_check_write;
	mpo_vnode_label_associate_devfs_t	*mpo_vnode_label_associate_devfs;
	mpo_vnode_label_associate_extattr_t	*mpo_vnode_label_associate_extattr;
	mpo_vnode_label_associate_file_t	*mpo_vnode_label_associate_file;
	mpo_vnode_label_associate_pipe_t	*mpo_vnode_label_associate_pipe;
	mpo_vnode_label_associate_posixsem_t	*mpo_vnode_label_associate_posixsem;
	mpo_vnode_label_associate_posixshm_t	*mpo_vnode_label_associate_posixshm;
	mpo_vnode_label_associate_singlelabel_t	*mpo_vnode_label_associate_singlelabel;
	mpo_vnode_label_associate_socket_t	*mpo_vnode_label_associate_socket;
	mpo_vnode_label_copy_t			*mpo_vnode_label_copy;
	mpo_vnode_label_destroy_t		*mpo_vnode_label_destroy;
	mpo_vnode_label_externalize_audit_t	*mpo_vnode_label_externalize_audit;
	mpo_vnode_label_externalize_t		*mpo_vnode_label_externalize;
	mpo_vnode_label_init_t			*mpo_vnode_label_init;
	mpo_vnode_label_internalize_t		*mpo_vnode_label_internalize;
	mpo_vnode_label_recycle_t		*mpo_vnode_label_recycle;
	mpo_vnode_label_store_t			*mpo_vnode_label_store;
	mpo_vnode_label_update_extattr_t	*mpo_vnode_label_update_extattr;
	mpo_vnode_label_update_t		*mpo_vnode_label_update;
	mpo_vnode_notify_create_t		*mpo_vnode_notify_create;
	mpo_vnode_check_signature_t		*mpo_vnode_check_signature;
	mpo_vnode_check_uipc_bind_t		*mpo_vnode_check_uipc_bind;
	mpo_vnode_check_uipc_connect_t		*mpo_vnode_check_uipc_connect;
	mac_proc_check_run_cs_invalid_t		*mpo_proc_check_run_cs_invalid;
	mpo_proc_check_suspend_resume_t		*mpo_proc_check_suspend_resume;
	mpo_thread_userret_t			*mpo_thread_userret;
	mpo_iokit_check_set_properties_t	*mpo_iokit_check_set_properties;
	mpo_system_check_chud_t			*mpo_system_check_chud;
	mpo_vnode_check_searchfs_t		*mpo_vnode_check_searchfs;
	mpo_priv_check_t			*mpo_priv_check;
	mpo_priv_grant_t			*mpo_priv_grant;
	mpo_proc_check_map_anon_t		*mpo_proc_check_map_anon;
	mpo_vnode_check_fsgetpath_t		*mpo_vnode_check_fsgetpath;
	mpo_iokit_check_open_t			*mpo_iokit_check_open;
 	mpo_proc_check_ledger_t			*mpo_proc_check_ledger;
	mpo_vnode_notify_rename_t		*mpo_vnode_notify_rename;
	mpo_thread_label_init_t			*mpo_thread_label_init;
	mpo_thread_label_destroy_t		*mpo_thread_label_destroy;
	mpo_system_check_kas_info_t	*mpo_system_check_kas_info;
	mpo_reserved_hook_t			*mpo_reserved18;
 	mpo_vnode_notify_open_t			*mpo_vnode_notify_open;
	mpo_reserved_hook_t			*mpo_reserved20;
	mpo_reserved_hook_t			*mpo_reserved21;
	mpo_reserved_hook_t			*mpo_reserved22;
	mpo_reserved_hook_t			*mpo_reserved23;
	mpo_reserved_hook_t			*mpo_reserved24;
	mpo_reserved_hook_t			*mpo_reserved25;
	mpo_reserved_hook_t			*mpo_reserved26;
	mpo_reserved_hook_t			*mpo_reserved27;
	mpo_reserved_hook_t			*mpo_reserved28;
	mpo_reserved_hook_t			*mpo_reserved29;
};

typedef unsigned int mac_policy_handle_t;

#define mpc_t	struct mac_policy_conf *

struct mac_policy_conf {
	const char		*mpc_name;		
	const char		*mpc_fullname;		
	const char		**mpc_labelnames;	
	unsigned int		 mpc_labelname_count;	
	struct mac_policy_ops	*mpc_ops;		
	int			 mpc_loadtime_flags;	
	int			*mpc_field_off;		
	int			 mpc_runtime_flags;	
	mpc_t			 mpc_list;		
	void			*mpc_data;		
};

int	mac_policy_register(struct mac_policy_conf *mpc,
    mac_policy_handle_t *handlep, void *xd);

int	mac_policy_unregister(mac_policy_handle_t handle);

int	mac_audit_text(char *text, mac_policy_handle_t handle);

int	mac_vnop_setxattr(struct vnode *, const char *, char *, size_t);
int	mac_vnop_getxattr(struct vnode *, const char *, char *, size_t,
			  size_t *);
int	mac_vnop_removexattr(struct vnode *, const char *);

#define	MAC_AUDIT_DATA_LIMIT	1024

#define	MAC_AUDIT_DEFAULT	0	
#define	MAC_AUDIT_NO		1	
#define	MAC_AUDIT_YES		2	

#define	MPC_LOADTIME_FLAG_NOTLATE	0x00000001

#define	MPC_LOADTIME_FLAG_UNLOADOK	0x00000002

#define	MPC_LOADTIME_FLAG_LABELMBUFS	0x00000004

#define	MPC_LOADTIME_BASE_POLICY	0x00000008

#define	MPC_RUNTIME_FLAG_REGISTERED	0x00000001

#ifndef POLICY_VER
#define	POLICY_VER	1.0
#endif

#define	MAC_POLICY_SET(handle, mpops, mpname, mpfullname, lnames, lcount, slot, lflags, rflags) \
	static struct mac_policy_conf mpname##_mac_policy_conf = {	\
		.mpc_name		= #mpname,			\
		.mpc_fullname		= mpfullname,			\
		.mpc_labelnames		= lnames,			\
		.mpc_labelname_count	= lcount,			\
		.mpc_ops		= mpops,			\
		.mpc_loadtime_flags	= lflags,			\
		.mpc_field_off		= slot,				\
		.mpc_runtime_flags	= rflags			\
	};								\
									\
	static kern_return_t						\
	kmod_start(kmod_info_t *ki, void *xd)				\
	{								\
		return mac_policy_register(&mpname##_mac_policy_conf,	\
		    &handle, xd);					\
	}								\
									\
	static kern_return_t						\
	kmod_stop(kmod_info_t *ki, void *xd)				\
	{								\
		return mac_policy_unregister(handle);			\
	}								\
									\
	extern kern_return_t _start(kmod_info_t *ki, void *data);	\
	extern kern_return_t _stop(kmod_info_t *ki, void *data);	\
									\
	KMOD_EXPLICIT_DECL(security.mpname, POLICY_VER, _start, _stop)	\
	kmod_start_func_t *_realmain = kmod_start;			\
	kmod_stop_func_t *_antimain = kmod_stop;			\
	int _kext_apple_cc = __APPLE_CC__

#define	LABEL_TO_SLOT(l, s)	(l)->l_perpolicy[s]

intptr_t        mac_label_get(struct label *l, int slot);
void            mac_label_set(struct label *l, int slot, intptr_t v);

#define	mac_get_mpc(h)		(mac_policy_list.entries[h].mpc)

#define MAC_WAITOK  0

#define MAC_NOWAIT  1

#endif 
