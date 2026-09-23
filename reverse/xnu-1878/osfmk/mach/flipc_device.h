

#ifndef _MACH_FLIPC_DEVICE_H_
#define _MACH_FLIPC_DEVICE_H_

typedef enum {			
    	
    usermsg_Get_Initialized_Status = 1, 
    usermsg_Get_Epgroup_Semaphore, 
    usermsg_Return_Allocations_Lock, 

    
    usermsg_Init_Buffer,		

    usermsg_Process_Work,		
    usermsg_Acquire_Allocations_Lock, 
    usermsg_Release_Allocations_Lock, 
    usermsg_Epgroup_Associate_Semaphore 
} usermsg_devop_t;

#define FLIPC_DEVICE_FLAVOR(devop, param)  (((devop)<<16)|(param))

#endif 
