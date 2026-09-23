

#ifndef _NFS_NFSDISKLESS_H_
#define _NFS_NFSDISKLESS_H_

#include <sys/appleapiopts.h>

#ifdef __APPLE_API_PRIVATE

struct nfs_dlmount {
	struct sockaddr_in ndm_saddr;  		
	char		ndm_host[MAXHOSTNAMELEN];
	char		*ndm_path; 		
	char		*ndm_mntfrom; 		
	u_int32_t		ndm_nfsv3;		
	u_int32_t		ndm_sotype;		
	u_int32_t		ndm_fhlen;		
	u_char		ndm_fh[NFSX_V3FHMAX];	
};

struct nfs_diskless {
	struct nfs_dlmount nd_root; 	
	struct nfs_dlmount nd_private; 	
};

#endif 
#endif 
