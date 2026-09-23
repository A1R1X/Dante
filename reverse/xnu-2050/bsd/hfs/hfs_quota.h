

#ifndef _HFS_QUOTA_H_
#define _HFS_QUOTA_H_

#include <sys/appleapiopts.h>

#ifdef KERNEL
#ifdef __APPLE_API_PRIVATE
#include <sys/queue.h>

#include <sys/cdefs.h>

struct cnode;
struct mount;
struct proc;
#ifndef _KAUTH_CRED_T
#define	_KAUTH_CRED_T
struct ucred;
typedef struct ucred *kauth_cred_t;
#endif	
__BEGIN_DECLS
int	hfs_chkdq(struct cnode *, int64_t, kauth_cred_t, int);
int	hfs_chkdqchg(struct cnode *, int64_t, kauth_cred_t, int);
int	hfs_chkiq(struct cnode *, int32_t, kauth_cred_t, int);
int	hfs_chkiqchg(struct cnode *, int32_t, kauth_cred_t, int);
int	hfs_getinoquota(struct cnode *);
int	hfs_getquota(struct mount *, u_int32_t, int, caddr_t);
int	hfs_qsync(struct mount *mp);
int	hfs_quotaoff(struct proc *, struct mount *, int);
int	hfs_quotaon(struct proc *, struct mount *, int, caddr_t);
int hfs_quotastat(struct mount *, int, caddr_t);
int	hfs_setquota(struct mount *, u_int32_t, int, caddr_t);
int	hfs_setuse(struct mount *, u_int32_t, int, caddr_t);
int hfs_isiqchg_allowed(struct dquot *, struct hfsmount *, int32_t, kauth_cred_t, int, uid_t);
int hfs_quotacheck (struct hfsmount *, int , uid_t, gid_t, kauth_cred_t);
__END_DECLS

#if DIAGNOSTIC
__BEGIN_DECLS
void	hfs_chkdquot(struct cnode *);
__END_DECLS
#endif
#endif 
#endif 

#endif 
