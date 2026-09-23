

#ifndef _NET_PF_MTAG_H_
#define _NET_PF_MTAG_H_

#if PF
#if KERNEL_PRIVATE

#ifdef  __cplusplus
extern "C" {
#endif

#define	PF_TAG_GENERATED		0x01
#define	PF_TAG_FRAGCACHE		0x02
#define	PF_TAG_TRANSLATE_LOCALHOST	0x04

struct pf_mtag {
	void		*hdr;		
	unsigned int	rtableid;	
	u_int32_t	qid;		
	u_int16_t	tag;		
	u_int8_t	flags;
	u_int8_t	routed;
};

__private_extern__ struct pf_mtag *pf_find_mtag(struct mbuf *);
__private_extern__ struct pf_mtag *pf_get_mtag(struct mbuf *);

#ifdef  __cplusplus
}
#endif
#endif 
#endif 
#endif 
