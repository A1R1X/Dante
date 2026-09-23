

#ifndef _SYS_BSDTASK_INFO_H
#define _SYS_BSDTASK_INFO_H

struct proc_taskinfo_internal {          
        uint64_t                pti_virtual_size;   
        uint64_t                pti_resident_size;  
        uint64_t                pti_total_user;         
        uint64_t                pti_total_system;
        uint64_t                pti_threads_user;       
        uint64_t                pti_threads_system;
        int32_t                 pti_policy;             
        int32_t                 pti_faults;             
        int32_t                 pti_pageins;    
        int32_t                 pti_cow_faults; 
        int32_t                 pti_messages_sent;      
        int32_t                 pti_messages_received; 
        int32_t                 pti_syscalls_mach;  
        int32_t                 pti_syscalls_unix;  
        int32_t                 pti_csw;            
        int32_t                 pti_threadnum;          
        int32_t                 pti_numrunning;         
	int32_t                 pti_priority;           
};

#define MAXTHREADNAMESIZE 64

struct proc_threadinfo_internal {
	uint64_t		pth_user_time;      
	uint64_t		pth_system_time;    
	int32_t			pth_cpu_usage;      
	int32_t			pth_policy;		
	int32_t			pth_run_state;      
	int32_t			pth_flags;          
	int32_t			pth_sleep_time;     
	int32_t			pth_curpri;		
	int32_t			pth_priority;		
	int32_t			pth_maxpriority;		
	char			pth_name[MAXTHREADNAMESIZE];		
};

struct proc_regioninfo_internal {
	uint32_t		pri_protection;
	uint32_t		pri_max_protection;
	uint32_t		pri_inheritance;
	uint32_t		pri_flags;		
	uint64_t		pri_offset;
	uint32_t		pri_behavior;
	uint32_t		pri_user_wired_count;
	uint32_t		pri_user_tag;
	uint32_t		pri_pages_resident;
	uint32_t		pri_pages_shared_now_private;
	uint32_t		pri_pages_swapped_out;
	uint32_t		pri_pages_dirtied;
	uint32_t		pri_ref_count;
	uint32_t		pri_shadow_depth;
	uint32_t		pri_share_mode;
	uint32_t		pri_private_pages_resident;
	uint32_t		pri_shared_pages_resident;
	uint32_t		pri_obj_id;
	uint32_t		pri_depth;
	uint64_t		pri_address;
	uint64_t		pri_size;
};

#ifdef  MACH_KERNEL_PRIVATE

#define PROC_REGION_SUBMAP	1
#define PROC_REGION_SHARED	2

void  vm_map_region_top_walk(vm_map_entry_t entry, vm_region_top_info_t top);
void vm_map_region_walk(vm_map_t map, vm_map_offset_t a, vm_map_entry_t entry, vm_object_offset_t offset, vm_object_size_t range, vm_region_extended_info_t extended);
kern_return_t vnode_pager_get_object_vnode(memory_object_t mem_obj, uintptr_t * vnodeaddr, uint32_t * vid);
extern uint32_t vnode_vid(void *vp);

#endif 

extern int fill_procregioninfo(task_t t, uint64_t arg, struct proc_regioninfo_internal *pinfo, uintptr_t *vp, uint32_t *vid);
void fill_taskprocinfo(task_t task, struct proc_taskinfo_internal * ptinfo);
int fill_taskthreadinfo(task_t task, uint64_t thaddr, int thuniqueid, struct proc_threadinfo_internal * ptinfo, void *, int *);
int fill_taskthreadlist(task_t task, void * buffer, int thcount);
int get_numthreads(task_t);
void bsd_getthreadname(void *uth, char* buffer);
void bsd_threadcdir(void * uth, void *vptr, int *vidp);

#endif 

