

#ifndef	_SYS_SOCKIO_H_
#define	_SYS_SOCKIO_H_

#include <sys/appleapiopts.h>

#include <sys/ioccom.h>

#define	SIOCSHIWAT	 _IOW('s',  0, int)		
#define	SIOCGHIWAT	 _IOR('s',  1, int)		
#define	SIOCSLOWAT	 _IOW('s',  2, int)		
#define	SIOCGLOWAT	 _IOR('s',  3, int)		
#define	SIOCATMARK	 _IOR('s',  7, int)		
#define	SIOCSPGRP	 _IOW('s',  8, int)		
#define	SIOCGPGRP	 _IOR('s',  9, int)		

#define	SIOCSIFADDR	_IOW('i', 12, struct ifreq)	
#ifdef KERNEL_PRIVATE
#define	OSIOCGIFADDR	_IOWR('i', 13, struct ifreq)	
#endif 
#define	SIOCSIFDSTADDR	 _IOW('i', 14, struct ifreq)	
#ifdef KERNEL_PRIVATE
#define	OSIOCGIFDSTADDR	_IOWR('i', 15, struct ifreq)	
#endif 
#define	SIOCSIFFLAGS	 _IOW('i', 16, struct ifreq)	
#define	SIOCGIFFLAGS	_IOWR('i', 17, struct ifreq)	
#ifdef KERNEL_PRIVATE
#define	OSIOCGIFBRDADDR	_IOWR('i', 18, struct ifreq)	
#endif 
#define	SIOCSIFBRDADDR	 _IOW('i', 19, struct ifreq)	
#ifdef KERNEL_PRIVATE
#define	OSIOCGIFCONF	_IOWR('i', 20, struct ifconf)	
#define	OSIOCGIFCONF32	_IOWR('i', 20, struct ifconf32)	
#define	OSIOCGIFCONF64	_IOWR('i', 20, struct ifconf64)	
#define	OSIOCGIFNETMASK	_IOWR('i', 21, struct ifreq)	
#endif 
#define	SIOCSIFNETMASK	 _IOW('i', 22, struct ifreq)	
#define	SIOCGIFMETRIC	_IOWR('i', 23, struct ifreq)	
#define	SIOCSIFMETRIC	_IOW('i', 24, struct ifreq)	
#define	SIOCDIFADDR	_IOW('i', 25, struct ifreq)	
#define	SIOCAIFADDR	_IOW('i', 26, struct ifaliasreq)
#define	SIOCGETVIFCNT	_IOWR('r', 27, struct sioc_vif_req)
#define	SIOCGETSGCNT	_IOWR('r', 28, struct sioc_sg_req) 
#define SIOCALIFADDR    _IOW('i', 29, struct if_laddrreq) 
#define SIOCGLIFADDR    _IOWR('i', 30, struct if_laddrreq)    
#define SIOCDLIFADDR    _IOW('i', 31, struct if_laddrreq)  

#define	SIOCGIFADDR	_IOWR('i', 33, struct ifreq)	
#define	SIOCGIFDSTADDR	_IOWR('i', 34, struct ifreq)	
#define	SIOCGIFBRDADDR	_IOWR('i', 35, struct ifreq)	
#if !defined(KERNEL) || defined(KERNEL_PRIVATE)
#define	SIOCGIFCONF	_IOWR('i', 36, struct ifconf)	
#endif 
#ifdef KERNEL_PRIVATE
#define	SIOCGIFCONF32	_IOWR('i', 36, struct ifconf32)	
#define	SIOCGIFCONF64	_IOWR('i', 36, struct ifconf64)	
#endif 
#define	SIOCGIFNETMASK	_IOWR('i', 37, struct ifreq)	
#define SIOCAUTOADDR	_IOWR('i', 38, struct ifreq)	
#define SIOCAUTONETMASK	_IOW('i', 39, struct ifreq)	
#define SIOCARPIPLL		_IOWR('i', 40, struct ifreq)	

#define	SIOCADDMULTI	 _IOW('i', 49, struct ifreq)	
#define	SIOCDELMULTI	 _IOW('i', 50, struct ifreq)	
#define	SIOCGIFMTU	_IOWR('i', 51, struct ifreq)	
#define	SIOCSIFMTU	 _IOW('i', 52, struct ifreq)	
#define	SIOCGIFPHYS	_IOWR('i', 53, struct ifreq)	
#define	SIOCSIFPHYS	 _IOW('i', 54, struct ifreq)	
#define	SIOCSIFMEDIA	_IOWR('i', 55, struct ifreq)	
#define	SIOCGIFMEDIA	_IOWR('i', 56, struct ifmediareq) 
#ifdef KERNEL_PRIVATE
#define	SIOCGIFMEDIA32	_IOWR('i', 56, struct ifmediareq32) 
#define	SIOCGIFMEDIA64	_IOWR('i', 56, struct ifmediareq64) 
#endif 
#define	SIOCSIFGENERIC	 _IOW('i', 57, struct ifreq)	
#define	SIOCGIFGENERIC	_IOWR('i', 58, struct ifreq)	
#define SIOCRSLVMULTI   _IOWR('i', 59, struct rslvmulti_req)

#define	SIOCSIFLLADDR	_IOW('i', 60, struct ifreq)	
#define	SIOCGIFSTATUS	_IOWR('i', 61, struct ifstat)	
#define	SIOCSIFPHYADDR   _IOW('i', 62, struct ifaliasreq) 
#define	SIOCGIFPSRCADDR	_IOWR('i', 63, struct ifreq)	
#define	SIOCGIFPDSTADDR	_IOWR('i', 64, struct ifreq)	
#define	SIOCDIFPHYADDR	 _IOW('i', 65, struct ifreq)	
#define	SIOCSLIFPHYADDR	 _IOW('i', 66, struct if_laddrreq) 
#define	SIOCGLIFPHYADDR	_IOWR('i', 67, struct if_laddrreq) 

#define	SIOCGIFDEVMTU	_IOWR('i', 68, struct ifreq) 	
#define	SIOCSIFALTMTU	 _IOW('i', 69, struct ifreq)	
#define SIOCGIFALTMTU	_IOWR('i', 72, struct ifreq) 	
#define SIOCSIFBOND	 _IOW('i', 70, struct ifreq)	
#define SIOCGIFBOND	_IOWR('i', 71, struct ifreq)	

#ifdef PRIVATE

#define	SIOCPROTOATTACH	_IOWR('i', 80, struct ifreq)	
#define	SIOCPROTODETACH	_IOWR('i', 81, struct ifreq)	
#endif 

#define SIOCSIFCAP       _IOW('i', 90, struct ifreq)     
#define SIOCGIFCAP      _IOWR('i', 91, struct ifreq)    

#define	SIOCIFCREATE	_IOWR('i', 120, struct ifreq)	
#define	SIOCIFDESTROY	 _IOW('i', 121, struct ifreq)	
#define SIOCIFCREATE2   _IOWR('i', 122, struct ifreq)   

#define SIOCSDRVSPEC    _IOW('i', 123, struct ifdrv)    

#define SIOCGDRVSPEC    _IOWR('i', 123, struct ifdrv)   

#ifdef KERNEL_PRIVATE
#define SIOCSDRVSPEC32    _IOW('i', 123, struct ifdrv32)    

#define SIOCGDRVSPEC32    _IOWR('i', 123, struct ifdrv32)   

#define SIOCSDRVSPEC64    _IOW('i', 123, struct ifdrv64)    

#define SIOCGDRVSPEC64    _IOWR('i', 123, struct ifdrv64)   

#endif 
#define	SIOCSIFVLAN	 _IOW('i', 126, struct ifreq)	
#define	SIOCGIFVLAN	_IOWR('i', 127, struct ifreq)	
#define	SIOCSETVLAN	SIOCSIFVLAN
#define	SIOCGETVLAN	SIOCGIFVLAN
#ifdef KERNEL_PRIVATE
#define	SIOCSIFDEVMTU	 SIOCSIFALTMTU			
#endif 

#ifdef PRIVATE
#ifdef KERNEL
#define	SIOCIFGCLONERS	_IOWR('i', 129, struct if_clonereq) 
#define	SIOCIFGCLONERS32 _IOWR('i', 129, struct if_clonereq32) 
#define	SIOCIFGCLONERS64 _IOWR('i', 129, struct if_clonereq64) 
#endif 

#endif 

#define	SIOCGIFASYNCMAP _IOWR('i', 124, struct ifreq)	
#define	SIOCSIFASYNCMAP _IOW('i', 125, struct ifreq)	

#ifdef PRIVATE
#define SIOCSETOT     _IOW('s', 128, int)             
#endif 

#define SIOCGIFMAC	_IOWR('i', 130, struct ifreq)	
#define SIOCSIFMAC	_IOW('i', 131, struct ifreq)	
#define	SIOCSIFKPI	_IOW('i', 134, struct ifreq) 
#define	SIOCGIFKPI	_IOWR('i', 135, struct ifreq) 

#define	SIOCGIFWAKEFLAGS _IOWR('i', 136, struct ifreq) 

#ifdef PRIVATE
#define	SIOCGIFGETRTREFCNT _IOWR('i', 137, struct ifreq) 
#define	SIOCGIFLINKQUALITYMETRIC _IOWR('i', 138, struct ifreq) 
#define SIOCSIFOPPORTUNISTIC	 _IOWR('i', 139, struct ifreq)	
#define SIOCGIFOPPORTUNISTIC	 _IOWR('i', 140, struct ifreq)	
#define	SIOCSETROUTERMODE	_IOWR('i', 141, struct ifreq)	
#define	SIOCGIFEFLAGS		_IOWR('i', 142, struct ifreq)	
#define	SIOCSIFDESC	_IOWR('i', 143, struct if_descreq)
#define	SIOCGIFDESC	_IOWR('i', 144, struct if_descreq)
#define	SIOCSIFLINKPARAMS _IOWR('i', 145, struct if_linkparamsreq)
#define	SIOCGIFLINKPARAMS _IOWR('i', 146, struct if_linkparamsreq)
#define	SIOCGIFQUEUESTATS _IOWR('i', 147, struct if_qstatsreq)
#define	SIOCSIFTHROTTLE	_IOWR('i', 148, struct if_throttlereq)
#define	SIOCGIFTHROTTLE	_IOWR('i', 149, struct if_throttlereq)
#endif 

#endif 
