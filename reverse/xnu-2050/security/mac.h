

#ifndef _SECURITY_MAC_H_
#define	_SECURITY_MAC_H_

#ifndef _POSIX_MAC
#define	_POSIX_MAC
#endif

#include <sys/types.h>

#define	MAC_MAX_POLICY_NAME		32
#define	MAC_MAX_LABEL_ELEMENT_NAME	32
#define	MAC_MAX_LABEL_ELEMENT_DATA	4096
#define	MAC_MAX_LABEL_BUF_LEN		8192
#define MAC_MAX_MANAGED_NAMESPACES	4

struct mac {
	size_t		 m_buflen;
	char		*m_string;
};

typedef struct mac	*mac_t;

#ifdef KERNEL
struct user_mac {
	user_size_t	m_buflen;
	user_addr_t	m_string;
};

struct user32_mac {
	uint32_t	m_buflen;
	uint32_t	m_string;
};

struct user64_mac {
	uint64_t	m_buflen;
	uint64_t	m_string;
};
#endif 

#define MAC_SYSTEM_ENFORCE	0x0001	
#define MAC_PROC_ENFORCE	0x0002	
#define MAC_MACH_ENFORCE	0x0004	
#define MAC_VM_ENFORCE		0x0008	
#define MAC_FILE_ENFORCE	0x0010	
#define MAC_SOCKET_ENFORCE	0x0020	
#define MAC_PIPE_ENFORCE	0x0040	
#define MAC_VNODE_ENFORCE	0x0080	
#define MAC_NET_ENFORCE		0x0100	
#define MAC_MBUF_ENFORCE	0x0200	
#define MAC_POSIXSEM_ENFORCE	0x0400	
#define MAC_POSIXSHM_ENFORCE	0x0800	
#define MAC_SYSVMSG_ENFORCE	0x1000	
#define MAC_SYSVSEM_ENFORCE	0x2000	
#define MAC_SYSVSHM_ENFORCE	0x4000	
#define MAC_ALL_ENFORCE		0x7fff	

#define MAC_DEVICE_USB		"USB"
#define MAC_DEVICE_FIREWIRE	"FireWire"
#define MAC_DEVICE_TYPE_KEY	"DeviceType"

#define MAC_PROC_CHECK_SUSPEND   		0
#define MAC_PROC_CHECK_RESUME    		1
#define MAC_PROC_CHECK_HIBERNATE 		2
#define MAC_PROC_CHECK_SHUTDOWN_SOCKETS		3
#define MAC_PROC_CHECK_PIDBIND			4

#ifndef KERNEL

#define	MAC_CONFFILE	"/etc/mac.conf"

#ifdef __APPLE_API_PRIVATE
__BEGIN_DECLS
int	 __mac_execve(char *fname, char **argv, char **envv, mac_t _label);
int	 __mac_get_fd(int _fd, mac_t _label);
int	 __mac_get_file(const char *_path, mac_t _label);
int	 __mac_get_lcid(pid_t _lcid, mac_t _label);
int	 __mac_get_lctx(mac_t _label);
int	 __mac_get_link(const char *_path, mac_t _label);
int	 __mac_get_pid(pid_t _pid, mac_t _label);
int	 __mac_get_proc(mac_t _label);
int	 __mac_set_fd(int _fildes, const mac_t _label);
int	 __mac_set_file(const char *_path, mac_t _label);
int	 __mac_set_lctx(mac_t _label);
int	 __mac_set_link(const char *_path, mac_t _label);
int	 __mac_mount(const char *type, const char *path, int flags, void *data,
    struct mac *label);
int	 __mac_get_mount(const char *path, struct mac *label);
int	 __mac_set_proc(const mac_t _label);
int	 __mac_syscall(const char *_policyname, int _call, void *_arg);
__END_DECLS
#endif 

#endif

#endif 
