

#ifndef VM_PRESSURE_H
#define VM_PRESSURE_H

#include <sys/queue.h>

static lck_mtx_t vm_pressure_klist_mutex;

int vm_knote_register(struct knote *);
void vm_knote_unregister(struct knote *);

void consider_pressure_events(void);

#endif 
