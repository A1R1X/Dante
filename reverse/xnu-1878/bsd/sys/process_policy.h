

#ifndef _SYS_PROCESS_POLICY_H
#define _SYS_PROCESS_POLICY_H

#include <sys/cdefs.h>
#include <sys/param.h>
#include <sys/types.h>
#include <stdint.h>

__BEGIN_DECLS

#define PROC_POLICY_SCOPE_PROCESS	1	
#define PROC_POLICY_SCOPE_THREAD	2	

#define PROC_POLICY_ACTION_APPLY	1	
#define PROC_POLICY_ACTION_RESTORE	2	
#define PROC_POLICY_ACTION_DENYINHERIT	3	
#define PROC_POLICY_ACTION_DENYSELFSET	4	
#define PROC_POLICY_ACTION_ENABLE	5	
#define PROC_POLICY_ACTION_DISABLE	6	

#define PROC_POLICY_ACTION_SET		10	
#define PROC_POLICY_ACTION_GET		11	
#define PROC_POLICY_ACTION_ADD		12	
#define PROC_POLICY_ACTION_REMOVE	13	

#define PROC_POLICY NONE		0
#define PROC_POLICY_BACKGROUND		1	
#define PROC_POLICY_HARDWARE_ACCESS	2	
#define PROC_POLICY_RESOURCE_STARVATION	3	
#define PROC_POLICY_RESOURCE_USAGE	4	
#define PROC_POLICY_RESERVED		5	
#define PROC_POLICY_APPTYPE		6	

#define PROC_POLICY_BG_NONE		0	
#define PROC_POLICY_BG_LOWCPUPRI	1	
#define PROC_POLICY_BG_DISKTHROTTLE 	2	
#define PROC_POLICY_BG_NETTHROTTLE 	4	
#define PROC_POLICY_BG_GPUDENY	 	8	
#if CONFIG_EMBEDDED
#define PROC_POLICY_BG_ALL            0x0F
#else 
#define PROC_POLICY_BG_ALL            0x07
#endif 
#define PROC_POLICY_BG_DEFAULT	 	PROC_POLICY_BG_ALL

#define PROC_POLICY_HWACCESS_NONE	0
#define PROC_POLICY_HWACCESS_DISK	1	
#define PROC_POLICY_HWACCESS_GPU	2	
#define PROC_POLICY_HWACCESS_NETWORK	3	
#define PROC_POLICY_HWACCESS_CPU	4	

#define PROC_POLICY_DISKACC_NONE	0
#define PROC_POLICY_DISKACC_NORMAL	1	
#define PROC_POLICY_DISKACC_PASSIVE	2	
#define PROC_POLICY_DISKACC_THROTTLE	3	
#define PROC_POLICY_DISKACC_DEFAULT	0

#define PROC_POLICY_GPUACC_NONE	0
#define PROC_POLICY_GPUACC_FULLACCESS	0	
#define PROC_POLICY_GPUACC_DENYACCESS	1	
#define PROC_POLICY_GPUACC_DEFAULT	0	

#define PROC_POLICY_NETACC_NONE	0
#define PROC_POLICY_NETACC_NORMAL	0	
#define PROC_POLICY_NETACC_THROTTLE	1	
#define PROC_POLICY_NETACC_DEFAULT	0	

#define PROC_POLICY_CPUACC_NONE		0
#define PROC_POLICY_CPUACC_ALL		0	
#define PROC_POLICY_CPUACC_ONE		1	
#define PROC_POLICY_CPUACC_LLCACHE	2	
#define PROC_POLICY_CPUACC_DEFAULT	0	

#define PROC_POLICY_RS_NONE		0
#define PROC_POLICY_RS_VIRTUALMEM	1	

#define PROC_POLICY_RUSAGE_NONE		0
#define PROC_POLICY_RUSAGE_WIREDMEM	1	
#define PROC_POLICY_RUSAGE_VIRTMEM	2	
#define PROC_POLICY_RUSAGE_CPU		3	
#define PROC_POLICY_RUSAGE_DISK		4	
#define PROC_POLICY_RUSAGE_NETWORK	5	
#define PROC_POLICY_RUSAGE_POWER	6	

#define PROC_POLICY_RSRCACT_NONE	0
#define PROC_POLICY_RSRCACT_THROTTLE	1	
#define PROC_POLICY_RSRCACT_SUSPEND	2	
#define PROC_POLICY_RSRCACT_TERMINATE	3	
#define PROC_POLICY_RSRCACT_NOTIFY	4	

#define PROC_POLICY_RSRTYPE_CPU		1
#define PROC_POLICY_RSRTYPE_WIREDMEM	2
#define PROC_POLICY_RSRTYPE_VIRTUALMEM	4
#define PROC_POLICY_RSRTYPE_DISK	8
#define PROC_POLICY_RSRTYPE_NETWORK	0x010
#define PROC_POLICY_RSRTYPE_POWER	0x20

typedef struct proc_policy_attribute {
	uint32_t	ppattr_attribute;  
	uint32_t	ppattr_resv;       
	uint64_t	ppattr_value1;     
	uint64_t	ppattr_value2;     
	uint64_t	ppattr_value3;     
	uint64_t	ppattr_resv1[4];    
} proc_policy_attribute_t;

typedef struct proc_policy_cpuusage_attr {
	uint32_t	ppattr_cpu_attr ; 
	uint32_t	ppattr_cpu_percentage;       
	uint64_t	ppattr_cpu_attr_interval;     
	uint64_t	ppattr_cpu_attr_deadline;     
} proc_policy_cpuusage_attr_t;

#define PROC_POLICY_OSX_APPTYPE_NONE            0
#define PROC_POLICY_OSX_APPTYPE_TAL             1	
#define PROC_POLICY_OSX_APPTYPE_WIDGET          2	
#define PROC_POLICY_OSX_APPTYPE_DASHCLIENT      2	
#define PROC_POLICY_IOS_APPTYPE                 3	
#define PROC_POLICY_IOS_NONUITYPE               4	

#ifndef KERNEL
int process_policy(int scope, int action, int policy, int policy_subtype, proc_policy_attribute_t * attrp, pid_t target_pid, uint64_t target_threadid);
#endif 

__END_DECLS

#endif 
