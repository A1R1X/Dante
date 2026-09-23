

#include <profiling/profile-internal.h>
#include <mach/std_types.h>
#include <types.h>
#include <device/device_types.h>

#if 0
extern void kmstartup(void);
extern int gprofprobe(caddr_t, void *);
extern void gprofattach(void);
extern int gprofopen(dev_t, int, io_req_t);
extern void gprofclose(dev_t);
extern void gprofstrategy(io_req_t);
extern int gprofread(dev_t, io_req_t);
extern int gprofwrite(dev_t, io_req_t);
#endif

#define PROFILE_VARS(cpu) (&_profile_vars)

