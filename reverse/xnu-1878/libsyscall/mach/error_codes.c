

#include <mach/error.h>
#include "errorlib.h"
#include "err_libkern.sub"
#include "err_iokit.sub"
#include "err_ipc.sub"
#include "err_kern.sub"
#include "err_mach_ipc.sub"
#include "err_server.sub"
#include "err_us.sub"

const struct error_system _mach_errors[err_max_system+1] = {
	
	{
		errlib_count(err_os_sub),
		"(operating system/?) unknown subsystem error",
		err_os_sub,
	},
	
	{
		errlib_count(err_us_sub),
		"(user space/?) unknown subsystem error",
		err_us_sub,
	},
	
	{
		errlib_count(err_server_sub),
		"(server/?) unknown subsystem error",
		err_server_sub,
	},
	
	{
		errlib_count(err_ipc_sub),
		"(ipc/?) unknown subsystem error",
		err_ipc_sub,
	},
	
	{
		errlib_count(err_mach_ipc_sub),
		"(ipc/?) unknown subsystem error",
		err_mach_ipc_sub,
	},

	 errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,

	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,

	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,

	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,

	
	{
		errlib_count(err_libkern_sub),
		"(libkern/?) unknown subsystem error",
		err_libkern_sub,
	},

	
	{
		errlib_count(err_iokit_sub),
		"(iokit/?) unknown subsystem error",
		err_iokit_sub,
		err_iokit_sub_map,
		errlib_count(err_iokit_sub_map)
	},

	                                  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
	 errorlib_system_null,  errorlib_system_null,
};

