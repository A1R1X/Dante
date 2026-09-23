

#ifndef _LOCKD_MACH_TYPES_H_
#define _LOCKD_MACH_TYPES_H_

 
#ifndef NFSV3_MAX_FH_SIZE
#define NFSV3_MAX_FH_SIZE 64
#endif

typedef uint32_t sock_storage[32];
typedef uint32_t xcred[19];
typedef uint8_t nfs_handle[NFSV3_MAX_FH_SIZE];

#endif
