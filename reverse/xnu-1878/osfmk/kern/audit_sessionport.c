

#include <mach/mach_types.h>
#include <mach/notify.h>
#include <ipc/ipc_port.h>
#include <kern/ipc_kobject.h>
#include <kern/audit_sessionport.h>
#include <libkern/OSAtomic.h>

#if CONFIG_AUDIT

ipc_port_t
audit_session_mksend(struct auditinfo_addr *aia_p, ipc_port_t *sessionport)
{
	ipc_port_t sendport = IPC_PORT_NULL;
	ipc_port_t port;

	

	port = *sessionport;
	if (!IP_VALID(port)) {
		ipc_port_t new_port = ipc_port_alloc_kernel();
		if (!IP_VALID(new_port))
			return new_port;
		ipc_kobject_set(new_port, (ipc_kobject_t)aia_p, IKOT_AU_SESSIONPORT);
		if (!OSCompareAndSwapPtr(port, new_port, sessionport))
			ipc_port_dealloc_kernel(new_port);
		port = *sessionport;
	}

	assert(ip_active(port) && IKOT_AU_SESSIONPORT == ip_kotype(port));
	sendport = ipc_port_make_send(port);

	

	if (IP_NULL == port->ip_nsrequest) {
		ipc_port_t notifyport;

		audit_session_aiaref(aia_p);

		
		notifyport = ipc_port_make_sonce(port);

		
		ip_lock(port);
		ipc_port_nsrequest(port, port->ip_mscount, notifyport, &notifyport);
		

		if (IP_NULL != notifyport) {
			
			audit_session_aiaunref(aia_p);
			ipc_port_release_sonce(notifyport);
		}
	}

	return (sendport);
}

struct auditinfo_addr *
audit_session_porttoaia(ipc_port_t port)
{
	struct auditinfo_addr *aia_p = NULL;

	if (IP_VALID(port)) {
		ip_lock(port);
		if (IKOT_AU_SESSIONPORT == ip_kotype(port)) {
			assert(ip_active(port));
			aia_p = (struct auditinfo_addr *)port->ip_kobject;
		}
		ip_unlock(port);
	}

	return (aia_p);
}

void
audit_session_nosenders(mach_msg_header_t *msg)
{
	mach_no_senders_notification_t *notification = (void *)msg;
	ipc_port_t port = notification->not_header.msgh_remote_port;
	ipc_port_t notifyport;
	struct auditinfo_addr *port_aia_p = NULL;

	assert(IKOT_AU_SESSIONPORT == ip_kotype(port));
	ip_lock(port);
	assert(ip_active(port));
	port_aia_p = (struct auditinfo_addr *)port->ip_kobject;
	assert(NULL != port_aia_p);

	

	if (port->ip_mscount > notification->not_count) {
		ip_unlock(port);
		notifyport = ipc_port_make_sonce(port);
		ip_lock(port);
		ipc_port_nsrequest(port, port->ip_mscount, notifyport, &notifyport);
		

		if (IP_NULL != notifyport) {
			
			ipc_port_release_sonce(notifyport);
			audit_session_aiaunref(port_aia_p);
		}
		return;
	}

	

	ip_unlock(port);
	audit_session_aiaunref(port_aia_p);
}

void
audit_session_portdestroy(ipc_port_t *sessionport)
{
	ipc_port_t port = *sessionport;

	if (IP_VALID(port)) {
		assert (ip_active(port));
		assert(IKOT_AU_SESSIONPORT == ip_kotype(port));
		ipc_kobject_set_atomically(port, IKO_NULL, IKOT_NONE);
		ipc_port_dealloc_kernel(port);
		*sessionport = IP_NULL;
	}
}
#endif 
