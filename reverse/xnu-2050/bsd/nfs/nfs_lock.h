

#include <sys/appleapiopts.h>

#ifdef __APPLE_API_PRIVATE

#include <sys/mount.h>

#define LOCKD_MSG_VERSION	3
typedef struct nfs_lock_msg {
	int			lm_version;		
	int			lm_flags;		
	u_int64_t		lm_xid;			
	struct flock		lm_fl;			
	struct sockaddr_storage lm_addr;		
	int			lm_fh_len;		
	struct xucred		lm_cred;		
	u_int8_t		lm_fh[NFSV3_MAX_FH_SIZE]; 
} LOCKD_MSG;

#define LOCKD_MSG_BLOCK		0x0001	
#define LOCKD_MSG_TEST		0x0002	
#define LOCKD_MSG_NFSV3		0x0004  
#define LOCKD_MSG_CANCEL	0x0008  
#define LOCKD_MSG_DENIED_GRACE	0x0010	
#define LOCKD_MSG_RECLAIM	0x0020  
#define LOCKD_MSG_TCP		0x0040  

typedef struct nfs_lock_msg_request {
	TAILQ_ENTRY(nfs_lock_msg_request) lmr_next;	
	int			lmr_answered;		
	int			lmr_errno;		
	int			lmr_saved_errno;	
	LOCKD_MSG		lmr_msg;		
} LOCKD_MSG_REQUEST;

TAILQ_HEAD(nfs_lock_msg_queue, nfs_lock_msg_request);
typedef struct nfs_lock_msg_queue LOCKD_MSG_QUEUE;

#define LOCKD_ANS_VERSION	2
struct lockd_ans {
	int		la_version;		
	int		la_errno;		
	u_int64_t	la_xid;			
	int		la_flags;		
	pid_t		la_pid;			
	off_t		la_start;		
	off_t		la_len;			
	int 		la_fh_len;		
	u_int8_t	la_fh[NFSV3_MAX_FH_SIZE];
};

#define LOCKD_ANS_GRANTED	0x0001	
#define LOCKD_ANS_LOCK_INFO	0x0002	
#define LOCKD_ANS_LOCK_EXCL	0x0004	
#define LOCKD_ANS_DENIED_GRACE	0x0008	

#define LOCKD_NOTIFY_VERSION	1
struct lockd_notify {
	int			ln_version;		
	int			ln_flags;		
	int			ln_pad;			
	int			ln_addrcount;		
	struct sockaddr_storage	ln_addr[1];		
};

#ifdef KERNEL
void	nfs_lockinit(void);
void	nfs_lockd_mount_register(struct nfsmount *);
void	nfs_lockd_mount_unregister(struct nfsmount *);
int	nfs3_lockd_request(nfsnode_t, int, LOCKD_MSG_REQUEST *, int, thread_t);
int	nfslockdans(proc_t p, struct lockd_ans *ansp);
int	nfslockdnotify(proc_t p, user_addr_t argp);

#endif
#endif 
