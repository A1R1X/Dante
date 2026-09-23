

#ifndef	_SYS_SPAWN_INTERNAL_H_
#define	_SYS_SPAWN_INTERNAL_H_

#include <sys/_types.h>		
#include <sys/syslimits.h>	
#include <sys/spawn.h>
#include <mach/machine.h>
#include <mach/port.h>
#include <mach/exception_types.h>

typedef enum {
	PSPA_SPECIAL = 0,
	PSPA_EXCEPTION = 1,
	PSPA_AU_SESSION = 2,
} pspa_t;

typedef struct _ps_port_action {
	pspa_t			port_type;
	exception_mask_t	mask;
	mach_port_name_t	new_port;
	exception_behavior_t	behavior;
	thread_state_flavor_t	flavor;
	int			which;
} _ps_port_action_t;

typedef struct _posix_spawn_port_actions {
	int			pspa_alloc;
	int			pspa_count;
	_ps_port_action_t 	pspa_actions[];
} *_posix_spawn_port_actions_t;

#define	PS_PORT_ACTIONS_SIZE(x)	\
	__offsetof(struct _posix_spawn_port_actions, pspa_actions[(x)])

#define NBINPREFS	4

typedef struct _posix_spawnattr {
	short		psa_flags;		
	sigset_t	psa_sigdefault;		
	sigset_t	psa_sigmask;		
	pid_t		psa_pgroup;		
	cpu_type_t	psa_binprefs[NBINPREFS];   
	int		psa_pcontrol;		
	int		psa_apptype;		
	uint64_t 	psa_cpumonitor_percent; 
	uint64_t 	psa_cpumonitor_interval; 
	_posix_spawn_port_actions_t	psa_ports; 
	
#if CONFIG_MEMORYSTATUS || CONFIG_EMBEDDED || TARGET_OS_EMBEDDED
	
	short       psa_jetsam_flags; 
	int         psa_priority;   
	int         psa_high_water_mark; 
#endif
} *_posix_spawnattr_t;

#if CONFIG_MEMORYSTATUS || CONFIG_EMBEDDED || TARGET_OS_EMBEDDED
#define	POSIX_SPAWN_JETSAM_USE_EFFECTIVE_PRIORITY	0x1
#endif

#if TARGET_OS_EMBEDDED || CONFIG_EMBEDDED

#define POSIX_SPAWN_OSX_TALAPP_START    0x0400
#define POSIX_SPAWN_IOS_RESV1_APP_START 0x0400
#define POSIX_SPAWN_IOS_APPLE_DAEMON_START      0x0800          
#define POSIX_SPAWN_IOS_APP_START       0x1000
#else 
#define POSIX_SPAWN_OSX_TALAPP_START    0x0400
#define POSIX_SPAWN_OSX_WIDGET_START    0x0800
#define POSIX_SPAWN_OSX_DBCLIENT_START  0x0800          
#define POSIX_SPAWN_OSX_RESVAPP_START   0x1000          
#endif 

#if TARGET_OS_EMBEDDED || CONFIG_EMBEDDED
#define POSIX_SPAWN_APPTYPE_IOS_APPLEDAEMON    0x0001          
#else 
#define POSIX_SPAWN_APPTYPE_OSX_TAL	0x0001		
#define POSIX_SPAWN_APPTYPE_OSX_WIDGET	0x0002		
#define POSIX_SPAWN_APPTYPE_DELAYIDLESLEEP   0x10000000	
#endif 

typedef enum {
	PSFA_OPEN = 0,
	PSFA_CLOSE = 1,
	PSFA_DUP2 = 2,
	PSFA_INHERIT = 3
} psfa_t;

typedef struct _psfa_action {
	psfa_t	psfaa_type;			
	int	psfaa_filedes;			
	struct _psfaa_open {
		int	psfao_oflag;		
		mode_t	psfao_mode;		
		char	psfao_path[PATH_MAX];	
	} psfaa_openargs;
} _psfa_action_t;

typedef struct _posix_spawn_file_actions {
	int		psfa_act_alloc;		
	int		psfa_act_count;		
	_psfa_action_t	psfa_act_acts[];	
} *_posix_spawn_file_actions_t;

#define	PSF_ACTIONS_SIZE(x)	\
	__offsetof(struct _posix_spawn_file_actions, psfa_act_acts[(x)])

#define	PSF_ACTIONS_INIT_COUNT	2

struct _posix_spawn_args_desc {
	__darwin_size_t		attr_size;	
	_posix_spawnattr_t	attrp;		
	__darwin_size_t	file_actions_size;	
	_posix_spawn_file_actions_t
				file_actions;	
	__darwin_size_t	port_actions_size; 	
	_posix_spawn_port_actions_t
				port_actions; 	
};

#ifdef KERNEL
#include <sys/appleapiopts.h>
#ifdef __APPLE_API_PRIVATE

#if __DARWIN_ALIGN_NATURAL
#pragma options align=natural
#endif

struct user32__posix_spawn_args_desc {
	uint32_t		attr_size;	
	uint32_t		attrp;		
	uint32_t	file_actions_size;	
	uint32_t		file_actions;	
	uint32_t	port_actions_size;	
	uint32_t		port_actions;	
};

struct user__posix_spawn_args_desc {
	user_size_t		attr_size;	
	user_addr_t		attrp;		
	user_size_t	file_actions_size;	
	user_addr_t		file_actions;	
	user_size_t	port_actions_size;	
	user_addr_t		port_actions;	
};

#if __DARWIN_ALIGN_NATURAL
#pragma options align=reset
#endif

#endif	
#endif	
	
#endif	
