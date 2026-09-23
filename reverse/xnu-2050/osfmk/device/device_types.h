

#ifndef	DEVICE_TYPES_H
#define	DEVICE_TYPES_H

#include <mach/std_types.h>
#include <mach/mach_types.h>
#include <mach/message.h>
#include <mach/port.h>

typedef char *	io_buf_ptr_t;

#ifdef IOKIT

typedef	char			io_name_t[128];
typedef	char			io_string_t[512];	
typedef char 			io_struct_inband_t[4096];

#if KERNEL
typedef uint64_t		io_user_scalar_t;
typedef uint64_t		io_user_reference_t;
typedef int 			io_scalar_inband_t[16];

typedef natural_t		io_async_ref_t[8];
typedef io_user_scalar_t	io_scalar_inband64_t[16];
typedef io_user_reference_t	io_async_ref64_t[8];
#elif __LP64__
typedef uint64_t		io_user_scalar_t;
typedef uint64_t		io_user_reference_t;
typedef io_user_scalar_t	io_scalar_inband_t[16];
typedef io_user_reference_t	io_async_ref_t[8];
typedef io_user_scalar_t	io_scalar_inband64_t[16];
typedef io_user_reference_t	io_async_ref64_t[8];
#else
typedef int			io_user_scalar_t;
typedef natural_t		io_user_reference_t;
typedef io_user_scalar_t	io_scalar_inband_t[16];
typedef io_user_reference_t	io_async_ref_t[8];
typedef uint64_t		io_scalar_inband64_t[16];
typedef uint64_t		io_async_ref64_t[8];
#endif 

#ifdef MACH_KERNEL

typedef struct IOObject * io_object_t;
typedef io_object_t io_connect_t;

extern void iokit_remove_reference( io_object_t	obj );

extern io_object_t iokit_lookup_object_port( ipc_port_t port );
extern io_connect_t iokit_lookup_connect_port( ipc_port_t port );

extern ipc_port_t iokit_make_object_port( io_object_t obj );
extern ipc_port_t iokit_make_connect_port( io_connect_t obj );

extern boolean_t iokit_notify( mach_msg_header_t *msg );

#else

#ifndef	__IOKIT_PORTS_DEFINED__
#define __IOKIT_PORTS_DEFINED__
typedef mach_port_t	io_object_t;
#endif	

#endif  

#endif  

#endif	

