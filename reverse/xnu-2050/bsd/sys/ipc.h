

#ifndef _SYS_IPC_H_
#define _SYS_IPC_H_

#include <sys/appleapiopts.h>
#include <sys/cdefs.h>

#include <sys/_types.h>

#ifndef _UID_T
typedef __darwin_uid_t	uid_t;		
#define _UID_T
#endif

#ifndef _GID_T
typedef __darwin_gid_t	gid_t;
#define _GID_T
#endif

#ifndef	_MODE_T
typedef	__darwin_mode_t	mode_t;
#define _MODE_T
#endif

#ifndef _KEY_T
#define _KEY_T
typedef	__int32_t	key_t;
#endif

#pragma pack(4)

#if __DARWIN_UNIX03 || defined(KERNEL)

struct ipc_perm
{
	uid_t		uid;		
	gid_t		gid;		
	uid_t		cuid;		
	gid_t		cgid;		
	mode_t		mode;		
	unsigned short	_seq;		
	key_t		_key;		
};
#define	__ipc_perm_new	ipc_perm
#else	
#define	ipc_perm	__ipc_perm_old
#endif	

#if !__DARWIN_UNIX03

struct __ipc_perm_old {
	__uint16_t	cuid;		
	__uint16_t	cgid;		
	__uint16_t	uid;		
	__uint16_t	gid;		
	mode_t		mode;		
	__uint16_t	seq;		
	key_t		key;		
};
#endif	

#pragma pack()

#define	IPC_CREAT	001000		
#define	IPC_EXCL	002000		
#define	IPC_NOWAIT	004000		

#define	IPC_PRIVATE	((key_t)0)	

#define	IPC_RMID	0		
#define	IPC_SET		1		
#define	IPC_STAT	2		

#if !defined(_POSIX_C_SOURCE) || defined(_DARWIN_C_SOURCE)

#define	IPC_R		000400		
#define	IPC_W		000200		
#define	IPC_M		010000		

#endif	

#ifdef BSD_KERNEL_PRIVATE

#define	IPCID_TO_IX(id)		((id) & 0xffff)
#define	IPCID_TO_SEQ(id)	(((id) >> 16) & 0xffff)
#define	IXSEQ_TO_IPCID(ix,perm)	(((perm._seq) << 16L) | ((ix) & 0xffff))

struct ucred;

int	ipcperm(struct ucred *, struct ipc_perm *, int);
#endif 

#ifndef KERNEL

__BEGIN_DECLS

key_t	ftok(const char *, int);
__END_DECLS

#endif	

#endif 
