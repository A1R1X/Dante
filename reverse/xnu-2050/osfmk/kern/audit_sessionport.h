

#ifdef KERNEL_PRIVATE
#ifndef _KERN_AUDIT_SESSIONPORT_H_
#define _KERN_AUDIT_SESSIONPORT_H_

struct auditinfo_addr;

ipc_port_t audit_session_mksend(struct auditinfo_addr *, ipc_port_t *);
struct auditinfo_addr *audit_session_porttoaia(ipc_port_t);
void audit_session_portdestroy(ipc_port_t *);
void audit_session_nosenders(mach_msg_header_t *);
void audit_session_aiaref(struct auditinfo_addr *);
void audit_session_aiaunref(struct auditinfo_addr *);
#endif 
#endif 
