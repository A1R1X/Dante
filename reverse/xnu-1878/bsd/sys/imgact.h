

#ifndef _SYS_IMGACT_H_
#define	_SYS_IMGACT_H_

#define	IMG_SHSIZE	512	

struct label;
struct proc;
struct nameidata;

struct image_params {
	user_addr_t	ip_user_fname;		
	user_addr_t	ip_user_argv;		
	user_addr_t	ip_user_envv;		
	int		ip_seg;			
	struct vnode	*ip_vp;			
	struct vnode_attr	*ip_vattr;	
	struct vnode_attr	*ip_origvattr;	
	cpu_type_t	ip_origcputype;		
	cpu_subtype_t	ip_origcpusubtype;	
	char		*ip_vdata;		
	int		ip_flags;		
	int		ip_argc;		
	int		ip_envc;		
	int		ip_applec;		

	char		*ip_startargv;		
	char		*ip_endargv;	
	char		*ip_endenvv;	

	char		*ip_strings;		
	char		*ip_strendp;		

	int 		ip_argspace;	
	int		ip_strspace;		

	user_size_t 	ip_arch_offset;		
	user_size_t 	ip_arch_size;		
	char		ip_interp_buffer[IMG_SHSIZE];	
	int		ip_interp_sugid_fd;		

	
	char		*ip_p_comm;		
	struct vfs_context	*ip_vfs_context;	
	struct nameidata *ip_ndp;		
	thread_t	ip_new_thread;		

	struct label	*ip_execlabelp;		
	struct label	*ip_scriptlabelp;	
	unsigned int	ip_csflags;		
	void		*ip_px_sa;
	void		*ip_px_sfa;
	void		*ip_px_spa;
};

#define	IMGPF_NONE		0x00000000	
#define	IMGPF_INTERPRET		0x00000001	
#define	IMGPF_POWERPC		0x00000002	
#if CONFIG_EMBEDDED
#undef IMGPF_POWERPC
#endif
#define	IMGPF_WAS_64BIT		0x00000004	
#define	IMGPF_IS_64BIT		0x00000008	
#define	IMGPF_SPAWN		0x00000010	
#define	IMGPF_DISABLE_ASLR	0x00000020	
#define	IMGPF_ALLOW_DATA_EXEC	0x00000040	

#endif	
