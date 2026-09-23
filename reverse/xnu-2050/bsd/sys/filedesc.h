

#ifndef _SYS_FILEDESC_H_
#define	_SYS_FILEDESC_H_

#include <sys/appleapiopts.h>

#define NDFILE		25		
#define NDEXTENT	50		 

#ifdef BSD_KERNEL_PRIVATE

struct klist;

struct filedesc {
	struct	fileproc **fd_ofiles;	
	char	*fd_ofileflags;		
	struct	vnode *fd_cdir;		
	struct	vnode *fd_rdir;		
	int	fd_nfiles;		
	int	fd_lastfile;		
	int	fd_freefile;		
	u_short	fd_cmask;		
	uint32_t	fd_refcnt;		

	int     fd_knlistsize;          
	struct  klist *fd_knlist;       
	u_long  fd_knhashmask;          
	struct  klist *fd_knhash;       
        int	fd_flags;
};

#define	FD_CHROOT	0x01	
                                
                                

#define	UF_EXCLOSE 	0x01		
#define UF_RESERVED	0x04		
#define UF_CLOSING	0x08		

#ifdef KERNEL
#define UF_RESVWAIT	0x10		
#define	UF_INHERIT	0x20		
#define UF_VALID_FLAGS	\
	(UF_EXCLOSE | UF_RESERVED | UF_CLOSING | UF_RESVWAIT | UF_INHERIT)
#endif 

#define OFILESIZE (sizeof(struct file *) + sizeof(char))

#ifdef KERNEL

extern int	dupfdopen(struct filedesc *fdp,
				int indx, int dfd, int mode, int error);
extern int	fdalloc(proc_t p, int want, int *result);
extern void	fdrelse(proc_t p, int fd);
extern int	fdavail(proc_t p, int n);
#define		fdfile(p, fd)					\
			(&(p)->p_fd->fd_ofiles[(fd)])
#define		fdflags(p, fd)					\
			(&(p)->p_fd->fd_ofileflags[(fd)])
extern int	falloc(proc_t p, struct fileproc **resultfp, int *resultfd, vfs_context_t ctx);
extern void	ffree(struct file *fp);

#ifdef __APPLE_API_PRIVATE
extern struct	filedesc *fdcopy(proc_t p, struct vnode *uth_cdir);
extern void	fdfree(proc_t p);
extern void	fdexec(proc_t p, short flags);
#endif 

#endif 

#endif 

#endif 
