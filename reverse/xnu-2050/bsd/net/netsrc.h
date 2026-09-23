

#ifndef __NET_NETSRC_H__

#define	NETSRC_CTLNAME	"com.apple.netsrc"

#define	NETSRC_VERSION1	1
#define	NETSRC_CURVERS	NETSRC_VERSION1

struct netsrc_req {
	unsigned int nrq_ver;
	unsigned int nrq_ifscope;
	union {
		struct sockaddr_in  _usin;
		struct sockaddr_in6 _usin6;
	} _usa;
};

#define	nrq_sin		_usa._usin
#define	nrq_sin6	_usa._usin6

struct netsrc_rep {
	union {
		struct sockaddr_in  _usin;
		struct sockaddr_in6 _usin6;
	} _usa;
#define	NETSRC_IP6_FLAG_TENTATIVE	0x0001
#define	NETSRC_IP6_FLAG_TEMPORARY	0x0002
#define	NETSRC_IP6_FLAG_DEPRECATED	0x0004
#define	NETSRC_IP6_FLAG_OPTIMISTIC	0x0008
	uint16_t nrp_flags;
	uint16_t nrp_label;
	uint16_t nrp_precedence;
	uint16_t nrp_dstlabel;
	uint16_t nrp_dstprecedence;
};

#define	nrp_sin		_usa._usin
#define	nrp_sin6	_usa._usin6

#ifdef KERNEL_PRIVATE
__private_extern__ void netsrc_init(void);
#endif

#endif 
