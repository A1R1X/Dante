

#ifndef _SYSTEM_DOMAIN_H_
#define _SYSTEM_DOMAIN_H_

#include <sys/appleapiopts.h>
#include <sys/cdefs.h>
#include <sys/types.h>

#ifdef KERNEL_PRIVATE
#include <sys/queue.h>
#include <libkern/locks.h>
#include <sys/kern_control.h>
#endif 

 
#define SYSPROTO_EVENT 		1	

#define SYSPROTO_CONTROL       	2	
#define AF_SYS_CONTROL		2	

struct sockaddr_sys
{
	u_char	ss_len;				
	u_char	ss_family;			
	u_int16_t 	ss_sysaddr; 	
	u_int32_t 	ss_reserved[7]; 
};

#ifdef KERNEL_PRIVATE

struct ctl_cb;
struct socket;

struct kctl
{
	TAILQ_ENTRY(kctl)		next;					

	
	char					name[MAX_KCTL_NAME];	
	u_int32_t				id;
	u_int32_t				reg_unit;

	
	u_int32_t				flags;					
	u_int32_t				recvbufsize;			
	u_int32_t				sendbufsize;			

	
	ctl_connect_func		connect;				
	ctl_disconnect_func		disconnect;				
	ctl_send_func			send;					
	ctl_setopt_func			setopt;					
	ctl_getopt_func			getopt;					

	TAILQ_HEAD(, ctl_cb)	kcb_head;
	u_int32_t				lastunit;
};

struct ctl_cb {
	TAILQ_ENTRY(ctl_cb)		next;					
	lck_mtx_t				*mtx;
	struct socket			*so;					
	struct kctl				*kctl;					
	void					*userdata;
	u_int32_t				unit;
	u_int32_t				usecount;
};

extern struct domain systemdomain;

__BEGIN_DECLS
int kern_event_init(void) __attribute__((section("__TEXT, initcode")));
int kern_control_init(void) __attribute__((section("__TEXT, initcode")));
__END_DECLS

#endif 

#endif 

