

#ifndef SYS_KERN_EVENT_H
#define SYS_KERN_EVENT_H

#include <sys/appleapiopts.h>
#include <sys/ioccom.h>
#include <sys/sys_domain.h>

#define KEVENTS_ON  1
#define KEV_SNDSPACE (4 * 1024)
#define KEV_RECVSPACE (32 * 1024)

#define KEV_ANY_VENDOR    0
#define KEV_ANY_CLASS     0
#define KEV_ANY_SUBCLASS  0

#define KEV_VENDOR_APPLE	1

#define KEV_NETWORK_CLASS 	1

#define KEV_IOKIT_CLASS   	2

#define KEV_SYSTEM_CLASS  	3

#define KEV_APPLESHARE_CLASS	4

#define KEV_FIREWALL_CLASS	5

#define KEV_IEEE80211_CLASS	6

struct kern_event_msg {
	u_int32_t	total_size;	
	u_int32_t	vendor_code;	
	u_int32_t	kev_class;	
	u_int32_t	kev_subclass;	
	u_int32_t	id;		
	u_int32_t	event_code;	
	u_int32_t	event_data[1];	
};

#define KEV_MSG_HEADER_SIZE (offsetof(struct kern_event_msg, event_data[0]))

struct kev_request {
	u_int32_t	vendor_code;
	u_int32_t	kev_class;
	u_int32_t	kev_subclass;
};

#define KEV_VENDOR_CODE_MAX_STR_LEN	200

#pragma pack(4)

struct kev_vendor_code {
	u_int32_t	vendor_code;
	char		vendor_string[KEV_VENDOR_CODE_MAX_STR_LEN];
};

#pragma pack()

#define SIOCGKEVID	_IOR('e', 1, u_int32_t)

#define SIOCSKEVFILT	_IOW('e', 2, struct kev_request)

#define SIOCGKEVFILT    _IOR('e', 3, struct kev_request)

#define	SIOCGKEVVENDOR	_IOWR('e', 4, struct kev_vendor_code)

#ifdef KERNEL

#define N_KEV_VECTORS     5

struct kev_d_vectors {
	u_int32_t	data_length;	
	void		*data_ptr;	
};

struct kev_msg {
	u_int32_t		vendor_code;		
	u_int32_t		kev_class;		
	u_int32_t		kev_subclass;		
	u_int32_t		event_code;		
	struct kev_d_vectors	dv[N_KEV_VECTORS];	
};

errno_t	kev_vendor_code_find(const char *vendor_string, u_int32_t *vendor_code);

errno_t kev_msg_post(struct kev_msg *event_msg);

#ifdef PRIVATE

int	kev_post_msg(struct kev_msg *event);

LIST_HEAD(kern_event_head, kern_event_pcb);

struct  kern_event_pcb {
	LIST_ENTRY(kern_event_pcb) ev_link;	
	struct socket	*ev_socket;		
	u_int32_t	vendor_code_filter;
	u_int32_t	class_filter;
	u_int32_t	subclass_filter;
};

#define sotoevpcb(so)   ((struct kern_event_pcb *)((so)->so_pcb))

#endif 
#endif 
#endif 
