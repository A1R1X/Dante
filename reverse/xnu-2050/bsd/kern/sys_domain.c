

#include <sys/param.h>
#include <sys/socket.h>
#include <sys/protosw.h>
#include <sys/domain.h>
#include <sys/mbuf.h>
#include <sys/sys_domain.h>

void systemdomain_init(void) __attribute__((section("__TEXT, initcode")));

struct domain systemdomain =
    { PF_SYSTEM, "system", systemdomain_init, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, { 0, 0} };

void
systemdomain_init(void)
{
    

    kern_event_init();
    kern_control_init();
}
