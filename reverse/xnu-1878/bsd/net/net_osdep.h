

#ifndef __NET_NET_OSDEP_H_DEFINED_
#define __NET_NET_OSDEP_H_DEFINED_
#include <sys/appleapiopts.h>
#ifdef KERNEL_PRIVATE

struct ifnet;
extern const char *if_name(struct ifnet *);

#define HAVE_OLD_BPF

#define ifa_list	ifa_link
#define if_addrlist	if_addrhead
#define if_list		if_link

#define WITH_CONVERT_AND_STRIP_IP_LEN

#if 1				
#define WITH_CONVERT_IP_OFF
#endif

#endif 
#endif 
