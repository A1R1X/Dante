

#ifndef __KPI_PROTOCOL__
#define __KPI_PROTOCOL__
#include <sys/kernel_types.h>
#include <net/kpi_interface.h>

__BEGIN_DECLS

#ifdef KERNEL_PRIVATE

typedef void (*proto_input_handler)(protocol_family_t protocol, mbuf_t packet);

typedef void (*proto_input_detached_handler)(protocol_family_t protocol);

extern errno_t proto_register_input(protocol_family_t protocol,
    proto_input_handler input, proto_input_detached_handler detached,
    int chains);

extern void proto_unregister_input(protocol_family_t protocol);
#endif 

extern errno_t proto_input(protocol_family_t protocol, mbuf_t packet);

extern errno_t proto_inject(protocol_family_t protocol, mbuf_t packet);

typedef errno_t (*proto_plumb_handler)(ifnet_t ifp, protocol_family_t protocol);

typedef void (*proto_unplumb_handler)(ifnet_t ifp, protocol_family_t protocol);

extern errno_t proto_register_plumber(protocol_family_t proto_fam,
    ifnet_family_t if_fam, proto_plumb_handler plumb,
    proto_unplumb_handler unplumb);

extern void proto_unregister_plumber(protocol_family_t proto_fam,
    ifnet_family_t if_fam);

#ifdef KERNEL_PRIVATE

extern errno_t proto_plumb(protocol_family_t protocol_family, ifnet_t ifp);

extern errno_t proto_unplumb(protocol_family_t protocol_family, ifnet_t ifp);

__private_extern__ void
proto_kpi_init(void) __attribute__((section("__TEXT, initcode")));

#endif 
__END_DECLS

#endif 
