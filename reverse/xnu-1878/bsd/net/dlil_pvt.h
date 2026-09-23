

#ifndef DLIL_PVT_H
#define DLIL_PVT_H
#include <sys/appleapiopts.h>
#ifdef KERNEL_PRIVATE

#include <net/dlil.h>
#include <sys/queue.h>

struct dlil_family_mod_str {
    TAILQ_ENTRY(dlil_family_mod_str)	dl_fam_next;
    char	*interface_family;
    int (*add_if)(struct ifnet_ptr  *ifp);
    int (*del_if)(struct ifnet    *ifp);
    int (*add_proto)(struct ifnet *ifp, uint32_t protocol_family,
    				 struct ddesc_head_str *demux_desc_head);
    int (*del_proto)(struct ifnet *ifp, uint32_t proto_family);
}

#endif 
#endif
