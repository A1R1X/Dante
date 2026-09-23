

                                                                   

#ifndef _NETAT_NBP_H_
#define _NETAT_NBP_H_
#include <sys/appleapiopts.h>

#ifdef __APPLE_API_OBSOLETE

#define NBP_BRRQ		0x01  	
#define NBP_LKUP    		0x02  	
#define NBP_LKUP_REPLY		0x03  	
#define NBP_FWDRQ		0x04	

#define NBP_CONFIRM   		0x09	

#ifdef NOT_USED
#define NBP_REGISTER    	0x07	
#define NBP_DELETE      	0x08	
#define NBP_STATUS_REPLY	0x0a	
#define	NBP_CLOSE_NOTE		0x0b	
#endif

#define NBP_RETRY_COUNT		8	
#define NBP_RETRY_INTERVAL	1	

#define	NBP_SPL_WILDCARD	0xC5
#define	NBP_ORD_WILDCARD	'='

#define NBP_TUPLE_MAX	15	
#define	NBP_HDR_SIZE	2

typedef struct at_nbp {
#if BYTE_ORDER == BIG_ENDIAN
        unsigned      	
        	control : 4,
        	tuple_count : 4;
#endif
#if BYTE_ORDER == LITTLE_ENDIAN
		unsigned
			tuple_count : 4,
			control : 4;
#endif
	u_char		at_nbp_id;
	at_nbptuple_t	tuple[NBP_TUPLE_MAX];
} at_nbp_t;

#define DEFAULT_ZONE(zone) (!(zone)->len || ((zone)->len == 1 && (zone)->str[0] == '*'))

#ifdef KERNEL_PRIVATE

typedef struct _nve_ {
	TAILQ_ENTRY(_nve_) nve_link; 
	gbuf_t		*tag;		
					

	at_nvestr_t	zone;
	u_int		zone_hash;
	at_nvestr_t	object;
	u_int		object_hash;
	at_nvestr_t	type;
	u_int		type_hash;
	at_inet_t	address;
	u_char		ddptype;
	u_char		enumerator;
	int		pid;
	long		unique_nbp_id;	
} nve_entry_t;

#define	NBP_WILD_OBJECT	0x01
#define	NBP_WILD_TYPE	0x02
#define	NBP_WILD_MASK	0x03

struct nbp_req;
typedef	struct nbp_req nbp_req_t;
struct nbp_req	{
	int		(*func)(nbp_req_t *, nve_entry_t *);
	gbuf_t		*response;	
	int		space_unused;	
					
	gbuf_t		*request;	
					
	nve_entry_t	nve;
	u_char		flags;		
					
					
};

extern int	nbp_insert_entry(nve_entry_t *);
extern u_int	nbp_strhash (at_nvestr_t *);
extern nve_entry_t *nbp_find_nve(nve_entry_t *);
extern int	nbp_fillin_nve(at_entity_t *, nve_entry_t *);

extern at_nvestr_t *getSPLocalZone(int);
extern at_nvestr_t *getLocalZone(int);

struct at_ifaddr;
void	nbp_add_multicast( at_nvestr_t *, struct at_ifaddr *);
void nbp_shutdown(void );

int nbp_mh_reg(at_nbp_reg_t *);
int nbp_new_nve_entry(nve_entry_t *, struct at_ifaddr *);
void nbp_delete_entry(nve_entry_t *);

#endif 
#endif 
#endif 
