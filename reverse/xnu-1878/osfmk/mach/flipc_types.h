

#ifndef _MACH_FLIPC_TYPES_H_
#define _MACH_FLIPC_TYPES_H_

#include <mach/port.h>

#include <mach/mach_types.h>

#ifndef MACH_KERNEL
#define SEMAPHORE_NULL (semaphore_port_t)0
#endif 

typedef unsigned int FLIPC_address_t;
#define FLIPC_ADDRESS_ERROR ((FLIPC_address_t) -1)

typedef void *FLIPC_endpoint_t;
#define FLIPC_ENDPOINT_NULL ((FLIPC_endpoint_t) 0)

typedef void *FLIPC_buffer_t;   
#define FLIPC_BUFFER_NULL ((FLIPC_buffer_t) 0)   

typedef void *FLIPC_epgroup_t;
#define FLIPC_EPGROUP_NULL ((FLIPC_epgroup_t) 0)
#define FLIPC_EPGROUP_ERROR ((FLIPC_epgroup_t) -1)

typedef unsigned int FLIPC_domain_index_t;

typedef mach_port_t FLIPC_domain_t;

typedef enum {
    FLIPC_Inactive = -1,
    FLIPC_Send,
    FLIPC_Receive
} FLIPC_endpoint_type_t;

typedef struct FLIPC_domain_performance_info {
    unsigned long performance_valid;	

    unsigned long messages_sent;		
    unsigned long messages_received;	

} *FLIPC_domain_performance_info_t;

typedef void (*FLIPC_thread_yield_function)(void);

typedef struct FLIPC_domain_info {
    int max_endpoints;
    int max_epgroups;
    int max_buffers;
    int max_buffers_per_endpoint;
    int msg_buffer_size;
    FLIPC_thread_yield_function yield_fn;
    int policy;			

    struct FLIPC_domain_performance_info performance;
    int error_log_size;		
} *FLIPC_domain_info_t;

typedef struct FLIPC_domain_errors {
    int error_full_config_p;		

 
    int msgdrop_inactive;		

    int msgdrop_disabled;		

    int msgdrop_badtype;		

    int transport_error_size;	

    int transport_error_info[1];	
} *FLIPC_domain_errors_t;

typedef struct FLIPC_endpoint_info {
    FLIPC_endpoint_type_t type;
    unsigned int processed_buffers_dropped_p;
    unsigned long number_buffers;
    FLIPC_epgroup_t epgroup;
} *FLIPC_endpoint_info_t;

typedef struct FLIPC_epgroup_info {
    unsigned long msgs_per_wakeup;
} *FLIPC_epgroup_info_t;

#endif 
