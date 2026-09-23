

#ifndef _SYS_UCRED_H_
#define	_SYS_UCRED_H_

#include <sys/appleapiopts.h>
#include <sys/cdefs.h>
#include <sys/param.h>
#include <bsm/audit.h>

struct label;

#ifdef __APPLE_API_UNSTABLE
#include <sys/queue.h>

struct ucred {
	TAILQ_ENTRY(ucred)	cr_link; 
	u_long	cr_ref;			
	
struct posix_cred {
	

	uid_t	cr_uid;			
	uid_t	cr_ruid;		
	uid_t	cr_svuid;		
	short	cr_ngroups;		
	gid_t	cr_groups[NGROUPS];	
	gid_t	cr_rgid;		
	gid_t	cr_svgid;		
	uid_t	cr_gmuid;		
	int	cr_flags;		
} cr_posix;
	struct label	*cr_label;	
	

	struct au_session cr_audit;		
};
#ifndef _KAUTH_CRED_T
#define	_KAUTH_CRED_T
typedef struct ucred *kauth_cred_t;
typedef struct posix_cred *posix_cred_t;
#endif	

#define CRF_NOMEMBERD	0x00000001	
#define CRF_MAC_ENFORCE 0x00000002	
                                  	

struct xucred {
        u_int   cr_version;             
        uid_t   cr_uid;                 
        short   cr_ngroups;             
        gid_t   cr_groups[NGROUPS];     
};
#define XUCRED_VERSION  0

#define cr_gid cr_groups[0]
#define NOCRED ((kauth_cred_t )0)	
#define FSCRED ((kauth_cred_t )-1)	

#define IS_VALID_CRED(_cr)	((_cr) != NOCRED && (_cr) != FSCRED)

#ifdef KERNEL
#ifdef __APPLE_API_OBSOLETE
__BEGIN_DECLS
int		crcmp(kauth_cred_t cr1, kauth_cred_t cr2);
int		suser(kauth_cred_t cred, u_short *acflag);
int		is_suser(void);
int		is_suser1(void);
int		set_security_token(struct proc * p);
void		cru2x(kauth_cred_t cr, struct xucred *xcr);
__END_DECLS
#endif 
#endif 
#endif 

#endif 
