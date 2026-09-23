

#ifndef	_NET_IF_UTUN_H_
#define	_NET_IF_UTUN_H_

#ifdef KERNEL_PRIVATE

errno_t utun_register_control(void);

#endif

#define UTUN_CONTROL_NAME "com.apple.net.utun_control"

#define UTUN_OPT_FLAGS					1
#define UTUN_OPT_IFNAME					2
#define UTUN_OPT_EXT_IFDATA_STATS		3	
#define UTUN_OPT_INC_IFDATA_STATS_IN	4	 
#define UTUN_OPT_INC_IFDATA_STATS_OUT	5	 

#define	UTUN_FLAGS_NO_OUTPUT		0x0001
#define UTUN_FLAGS_NO_INPUT			0x0002

struct utun_stats_param {
        u_int64_t       utsp_packets;
        u_int64_t       utsp_bytes;
        u_int64_t       utsp_errors;
};

#endif
