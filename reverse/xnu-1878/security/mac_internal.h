

#ifndef _SECURITY_MAC_INTERNAL_H_
#define _SECURITY_MAC_INTERNAL_H_

#include <string.h>
#include <sys/param.h>
#include <sys/queue.h>
#include <security/mac.h>
#include <security/mac_framework.h>
#include <security/mac_policy.h>
#include <security/mac_data.h>
#include <sys/sysctl.h>
#include <kern/wait_queue.h>
#include <kern/locks.h>
#include <sys/kernel.h>
#include <sys/lock.h>
#include <sys/malloc.h>
#include <sys/sbuf.h>
#include <sys/proc.h>
#include <sys/systm.h>
#include <sys/socket.h>
#include <sys/socketvar.h>
#include <sys/vnode.h>

SYSCTL_DECL(_security);
SYSCTL_DECL(_security_mac);

extern int mac_late;

struct mac_policy_list_element {
        struct mac_policy_conf *mpc;
};    

struct mac_policy_list {
	u_int				numloaded;
	u_int 				max;
	u_int				maxindex;
	u_int				staticmax;
	u_int				chunks;
	u_int				freehint;
	struct mac_policy_list_element	*entries;
};

typedef struct mac_policy_list mac_policy_list_t;

struct mac_label_listener {
	mac_policy_handle_t		mll_handle;
	LIST_ENTRY(mac_label_listener)	mll_list;
};

LIST_HEAD(mac_label_listeners_t, mac_label_listener);

   
struct mac_label_element {
	char				mle_name[MAC_MAX_LABEL_ELEMENT_NAME];
	struct mac_label_listeners_t	mle_listeners;
	LIST_ENTRY(mac_label_element)	mle_list;
};

LIST_HEAD(mac_label_element_list_t, mac_label_element);

#define	MLJ_TYPE_PORT		1
#define	MLJ_TYPE_TASK		2

#define	MLJ_PORT_OP_INIT	0x0001
#define	MLJ_PORT_OP_CREATE_K	0x0002
#define	MLJ_PORT_OP_CREATE	0x0004
#define	MLJ_PORT_OP_UPDATE	0x0008

#define	MLJ_TASK_OP_INIT	0x0001
#define	MLJ_TASK_OP_CREATE_K	0x0002

struct mac_label_journal {
	struct label *l;
	int type;
	int ops;

	int kotype;	

	TAILQ_ENTRY(mac_label_journal) link;
};
TAILQ_HEAD(mac_label_journal_list_t, mac_label_journal);

int	mac_label_journal_add	(struct label *, int);
int	mac_label_journal_remove(struct label *);
struct mac_label_journal *
	mac_label_journal_find	(struct label *);
int	mac_label_journal	(struct label *, int, ...);
void	mac_label_journal_replay(void);

extern struct mac_label_element_list_t mac_label_element_list;
extern struct mac_label_element_list_t mac_static_label_element_list;
extern struct mac_label_journal_list_t mac_label_journal_list;

extern struct mac_policy_list mac_policy_list;

extern unsigned int mac_device_enforce;
extern unsigned int mac_file_enforce;
extern unsigned int mac_iokit_enforce;
extern unsigned int mac_pipe_enforce;
extern unsigned int mac_posixsem_enforce;
extern unsigned int mac_posixshm_enforce;
extern unsigned int mac_proc_enforce;
extern unsigned int mac_socket_enforce;
extern unsigned int mac_system_enforce;
extern unsigned int mac_sysvmsg_enforce;
extern unsigned int mac_sysvsem_enforce;
extern unsigned int mac_sysvshm_enforce;
extern unsigned int mac_vm_enforce;
extern unsigned int mac_vnode_enforce;

#if CONFIG_MACF_MACH
extern unsigned int mac_port_enforce;
extern unsigned int mac_task_enforce;
#endif

#if CONFIG_MACF_NET
extern unsigned int mac_label_mbufs;
#endif

extern unsigned int mac_label_vnodes;

static int mac_proc_check_enforce(proc_t p, int enforce_flag);

static __inline__ int mac_proc_check_enforce(proc_t p, int enforce_flags)
{
#if CONFIG_MACF
	return ((p->p_mac_enforce & enforce_flags) != 0);
#else
	return 0;
#endif
}

static int mac_context_check_enforce(vfs_context_t ctx, int enforce_flags);
static void mac_context_set_enforce(vfs_context_t ctx, int enforce_flags);

static __inline__ int mac_context_check_enforce(vfs_context_t ctx, int enforce_flags)
{
	proc_t proc = vfs_context_proc(ctx);

	if (proc == NULL)
		return 0;

	return (mac_proc_check_enforce(proc, enforce_flags));
}

static __inline__ void mac_context_set_enforce(vfs_context_t ctx, int enforce_flags)
{
	proc_t proc = vfs_context_proc(ctx);

	if (proc == NULL)
		return;

	mac_proc_set_enforce(proc, enforce_flags);
}

int mac_error_select(int error1, int error2);

void  mac_policy_list_busy(void);
int   mac_policy_list_conditional_busy(void);
void  mac_policy_list_unbusy(void);

void           mac_labelzone_init(void);
struct label  *mac_labelzone_alloc(int flags);
void           mac_labelzone_free(struct label *label);

void  mac_label_init(struct label *label);
void  mac_label_destroy(struct label *label);
#if KERNEL
int   mac_check_structmac_consistent(struct user_mac *mac);
#else
int   mac_check_structmac_consistent(struct mac *mac);
#endif
	
int mac_cred_label_externalize(struct label *, char *e, char *out, size_t olen, int flags);
int mac_lctx_label_externalize(struct label *, char *e, char *out, size_t olen);
#if CONFIG_MACF_SOCKET
int mac_socket_label_externalize(struct label *, char *e, char *out, size_t olen);
#endif 
int mac_vnode_label_externalize(struct label *, char *e, char *out, size_t olen, int flags);
int mac_pipe_label_externalize(struct label *label, char *elements,
 char *outbuf, size_t outbuflen);

int mac_cred_label_internalize(struct label *label, char *string);
int mac_lctx_label_internalize(struct label *label, char *string);
#if CONFIG_MACF_SOCKET
int mac_socket_label_internalize(struct label *label, char *string);
#endif 
int mac_vnode_label_internalize(struct label *label, char *string);
int mac_pipe_label_internalize(struct label *label, char *string);

#if CONFIG_MACF_SOCKET

struct  label *mac_socket_label_alloc(int flags);
void    mac_socket_label_free(struct label *l);
int     mac_socket_label_update(struct ucred *cred, struct socket *so, struct label *l);
#endif 

#if CONFIG_MACF_NET
struct label *mac_mbuf_to_label(struct mbuf *m);
#else
#define mac_mbuf_to_label(m) (NULL)
#endif

#define	MAC_CHECK(check, args...) do {					\
	struct mac_policy_conf *mpc;					\
	u_int i;                                               		\
									\
	error = 0;							\
	for (i = 0; i < mac_policy_list.staticmax; i++) {		\
		mpc = mac_policy_list.entries[i].mpc;              	\
		if (mpc == NULL)                                	\
			continue;                               	\
									\
		if (mpc->mpc_ops->mpo_ ## check != NULL)		\
			error = mac_error_select(      			\
			    mpc->mpc_ops->mpo_ ## check (args),		\
			    error);					\
	}								\
	if (mac_policy_list_conditional_busy() != 0) {			\
		for (; i <= mac_policy_list.maxindex; i++) {		\
			mpc = mac_policy_list.entries[i].mpc;		\
			if (mpc == NULL)                                \
				continue;                               \
                                                                        \
			if (mpc->mpc_ops->mpo_ ## check != NULL)	\
				error = mac_error_select(      		\
				    mpc->mpc_ops->mpo_ ## check (args),	\
				    error);				\
		}							\
		mac_policy_list_unbusy();				\
	}								\
} while (0)

#define MAC_GRANT(check, args...) do {					\
	struct mac_policy_conf *mpc;					\
	u_int i;							\
									\
	error = EPERM;							\
	for (i = 0; i < mac_policy_list.staticmax; i++) {		\
		mpc = mac_policy_list.entries[i].mpc;			\
		if (mpc == NULL)					\
			continue;					\
									\
		if (mpc->mpc_ops->mpo_ ## check != NULL) {		\
			if (mpc->mpc_ops->mpo_ ## check (args) == 0)	\
				error = 0;				\
		}							\
	}								\
	if (mac_policy_list_conditional_busy() != 0) {			\
		for (; i <= mac_policy_list.maxindex; i++) {		\
			mpc = mac_policy_list.entries[i].mpc;		\
			if (mpc == NULL)				\
				continue;				\
									\
			if (mpc->mpc_ops->mpo_ ## check != NULL) {	\
				if (mpc->mpc_ops->mpo_ ## check (args)	\
				    == 0)				\
					error = 0;			\
			}						\
		}							\
		mac_policy_list_unbusy();				\
	}								\
} while (0)

#define	MAC_BOOLEAN(operation, composition, args...) do {		\
	struct mac_policy_conf *mpc;					\
	u_int i;							\
									\
	for (i = 0; i < mac_policy_list.staticmax; i++) {		\
		mpc = mac_policy_list.entries[i].mpc;			\
		if (mpc == NULL)                                	\
			continue;                               	\
									\
		if (mpc->mpc_ops->mpo_ ## operation != NULL)		\
			result = result composition			\
			    mpc->mpc_ops->mpo_ ## operation		\
			    (args);					\
	}								\
	if (mac_policy_list_conditional_busy() != 0) {			\
		for (; i <= mac_policy_list.maxindex; i++) {		\
			mpc = mac_policy_list.entries[i].mpc;		\
			if (mpc == NULL)                                \
				continue;                               \
                                                                        \
			if (mpc->mpc_ops->mpo_ ## operation != NULL)	\
				result = result composition		\
				    mpc->mpc_ops->mpo_ ## operation	\
				    (args);				\
		}							\
		mac_policy_list_unbusy();				\
	}								\
} while (0)

#define	MAC_INTERNALIZE(obj, label, instring)				\
	mac_internalize(offsetof(struct mac_policy_ops, mpo_ ## obj ## _label_internalize), label, instring)

#define MAC_EXTERNALIZE(obj, label, elementlist, outbuf, outbuflen)	\
	mac_externalize(offsetof(struct mac_policy_ops, mpo_ ## obj ## _label_externalize), label, elementlist, outbuf, outbuflen)

#define MAC_EXTERNALIZE_AUDIT(obj, label, outbuf, outbuflen)	\
	mac_externalize(offsetof(struct mac_policy_ops, mpo_ ## obj ## _label_externalize_audit), label, "*", outbuf, outbuflen)

#define	MAC_PERFORM(operation, args...) do {				\
	struct mac_policy_conf *mpc;					\
	u_int i;							\
									\
	for (i = 0; i < mac_policy_list.staticmax; i++) {		\
		mpc = mac_policy_list.entries[i].mpc;			\
		if (mpc == NULL)					\
			continue;					\
									\
		if (mpc->mpc_ops->mpo_ ## operation != NULL)		\
			mpc->mpc_ops->mpo_ ## operation (args);		\
	}								\
	if (mac_policy_list_conditional_busy() != 0) {			\
		for (; i <= mac_policy_list.maxindex; i++) {		\
			mpc = mac_policy_list.entries[i].mpc;		\
			if (mpc == NULL)				\
				continue;				\
									\
			if (mpc->mpc_ops->mpo_ ## operation != NULL)	\
				mpc->mpc_ops->mpo_ ## operation (args);	\
		}							\
		mac_policy_list_unbusy();				\
	}								\
} while (0)

struct __mac_get_pid_args;
struct __mac_get_proc_args;
struct __mac_set_proc_args;
struct __mac_get_lcid_args;
struct __mac_get_lctx_args;
struct __mac_set_lctx_args;
struct __mac_get_fd_args;
struct __mac_get_file_args;
struct __mac_get_link_args;
struct __mac_set_fd_args;
struct __mac_set_file_args;
struct __mac_syscall_args;

void mac_policy_addto_labellist(const mac_policy_handle_t, int);
void mac_policy_removefrom_labellist(const mac_policy_handle_t);

int mac_externalize(size_t mpo_externalize_off, struct label *label,
    const char *elementlist, char *outbuf, size_t outbuflen);
int mac_internalize(size_t mpo_internalize_off, struct label *label,
    char *elementlist);
#endif	
