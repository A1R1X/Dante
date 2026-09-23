

#ifndef IPTAP_H
#define IPTAP_H

#include <net/if.h>

#define IPTAP_CONTROL_NAME "com.apple.net.iptap_control"

#define IPTAP_BUFFERSZ	(128 * 1024)
#define IPTAP_VERSION_1		0x1

enum {
	IPTAP_OUTPUT_TAG	=	0x01,
	IPTAP_INPUT_TAG		=	0x10,
	IPTAP_UNKNOWN_TAG	=	0x11
};

#pragma pack(push)
#pragma pack(1)

typedef struct iptap_hdr_t {
	uint32_t	hdr_length;
	uint8_t		version;
	uint32_t	length;
	uint8_t		type;
	uint16_t	unit;
	uint8_t		io;
	uint32_t	protocol_family;
	uint32_t	frame_pre_length;
	uint32_t	frame_pst_length;
	char		if_name[IFNAMSIZ];
} __attribute__ ((__packed__)) iptap_hdr_t;

#pragma pack(pop)

#ifdef KERNEL_PRIVATE

extern void iptap_init(void);
extern void iptap_ipf_input(struct ifnet *, protocol_family_t, struct mbuf *, char *);
extern void iptap_ipf_output(struct ifnet *, protocol_family_t, struct mbuf *, u_int32_t, u_int32_t);
#if 0
extern void iptap_destroy(void);
#endif

#endif 
#endif 