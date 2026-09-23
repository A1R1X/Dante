

 
#ifdef	KERNEL_PRIVATE

#ifndef	_BSD_DEV_KMREG_COM_
#define _BSD_DEV_KMREG_COM_

#include <sys/types.h>
#include <sys/ioctl.h> 

#define KM_COLOR_WHITE		0
#define KM_COLOR_LTGRAY		1
#define KM_COLOR_DKGRAY		2
#define KM_COLOR_BLACK		3

struct km_drawrect {
	unsigned short x;	
	unsigned short y;
	unsigned short width;	

	unsigned short height;
	union {
		void *bits;	
		int   fill;	
	} data;
};

typedef enum {
	KM_ANIM_STOP,		
	KM_ANIM_SUSPEND,	
	KM_ANIM_RESUME		
} km_anim_ctl_t;

#define	KMIOCPOPUP	_IO('k', 1)		
#define	KMIOCRESTORE	_IO('k', 2)		
#define	KMIOCDUMPLOG	_IO('k', 3)		
#define KMIOCDRAWRECT	_IOW('k', 5, struct km_drawrect)  

#define KMIOCERASERECT	_IOW('k', 6, struct km_drawrect)  

#ifdef	KERNEL_PRIVATE
#define	KMIOCDISABLCONS	_IO('k', 8)		
#endif	

#define KMIOCANIMCTL	_IOW('k',9, km_anim_ctl_t)	
						
#define KMIOCSTATUS	_IOR('k',10, int)	
#define KMIOCSIZE	_IOR('k',11, struct winsize) 

#define KMS_SEE_MSGS	0x00000001

#endif	

#endif	
