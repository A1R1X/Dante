

 
struct consdev {
	char	*cn_name;	
	int	(*cn_probe)(void);	
	int	(*cn_init)(void);	
	int	(*cn_getc)(void);	
	int	(*cn_putc)(void);	
	struct	tty *cn_tp;	
	dev_t	cn_dev;		
	short	cn_pri;		
};

#define	CN_DEAD		0	
#define CN_NORMAL	1	
#define CN_INTERNAL	2	
#define CN_REMOTE	3	

#define	CONSMAJOR	0

#ifdef KERNEL

#include <sys/types.h>
#include <sys/conf.h>

extern	struct consdev constab[];
extern	struct consdev *cn_tab;
extern	struct tty *cn_tty;

extern struct tty	*constty;		

int consopen(dev_t, int, int, struct proc *);
int consclose(dev_t, int, int, struct proc *);
int consread(dev_t, struct uio *, int);
int conswrite(dev_t, struct uio *, int);
int consioctl(dev_t, u_long, caddr_t, int, struct proc *);
int consselect(dev_t, int, void *, struct proc *);

int kmopen(dev_t, int, int, struct proc *);
int kmclose(dev_t, int, int, struct proc *);
int kmread(dev_t, struct uio *, int);
int kmwrite(dev_t, struct uio *, int);
int kmioctl(dev_t, u_long, caddr_t, int, struct proc *);
int kmputc(dev_t, char);

#endif

