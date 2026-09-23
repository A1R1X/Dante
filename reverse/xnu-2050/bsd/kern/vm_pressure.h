

#ifndef VM_PRESSURE_H
#define VM_PRESSURE_H

#include <sys/queue.h>

void vm_pressure_init(lck_grp_t *grp, lck_attr_t *attr);

int vm_knote_register(struct knote *);
void vm_knote_unregister(struct knote *);

void consider_vm_pressure_events(void);
void vm_pressure_proc_cleanup(proc_t);

#if CONFIG_MEMORYSTATUS && (DEVELOPMENT || DEBUG)
boolean_t vm_dispatch_pressure_note_to_pid(pid_t pid);
#endif

#endif 
