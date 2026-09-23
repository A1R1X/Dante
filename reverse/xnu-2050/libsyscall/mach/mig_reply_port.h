

#include <mach/mach.h>

void _mig_fork_child(void);
void _mig_init(int init_done);

void _mig_reply_port_callbacks(mach_port_t (*get)(void), void (*set)(mach_port_t));
