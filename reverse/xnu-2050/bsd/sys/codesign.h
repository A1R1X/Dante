

#ifndef _SYS_CODESIGN_H_
#define _SYS_CODESIGN_H_

#include <sys/types.h>

#define	CS_VALID		0x0001	
#define	CS_HARD			0x0100	
#define	CS_KILL			0x0200	
#define CS_EXEC_SET_HARD	0x1000	
#define CS_EXEC_SET_KILL	0x2000	
#define CS_KILLED		0x10000	
#define CS_RESTRICT		0x20000 

#define	CS_OPS_STATUS		0	
#define	CS_OPS_MARKINVALID	1	
#define	CS_OPS_MARKHARD		2	
#define	CS_OPS_MARKKILL		3	
#define	CS_OPS_PIDPATH		4	
#define	CS_OPS_CDHASH		5	
#define CS_OPS_PIDOFFSET	6	
#define CS_OPS_ENTITLEMENTS_BLOB 7	
#define CS_OPS_MARKRESTRICT	8	

#ifndef KERNEL

__BEGIN_DECLS

int csops(pid_t pid, unsigned int  ops, void * useraddr, size_t usersize);

int csops_audittoken(pid_t pid, unsigned int  ops, void * useraddr, size_t usersize, audit_token_t * token);

__END_DECLS

#endif 

#endif 
