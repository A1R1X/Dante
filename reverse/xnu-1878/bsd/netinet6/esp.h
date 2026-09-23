

#ifndef _NETINET6_ESP_H_
#define _NETINET6_ESP_H_
#include <sys/appleapiopts.h>

struct esp {
	u_int32_t	esp_spi;	
		
			
			
				
				
				
		
};

struct newesp {
	u_int32_t	esp_spi;	
	u_int32_t	esp_seq;	
			
			
				
				
				
		
};

struct esptail {
	u_int8_t	esp_padlen;	
	u_int8_t	esp_nxt;	
		
};

#ifdef KERNEL_PRIVATE
struct secasvar;

struct esp_algorithm {
	size_t padbound;	
	int ivlenval;		
	int (*mature)(struct secasvar *);
	int keymin;	
	int keymax;	
	int (*schedlen)(const struct esp_algorithm *);
	const char *name;
	int (*ivlen)(const struct esp_algorithm *, struct secasvar *);
	int (*decrypt)(struct mbuf *, size_t,
		struct secasvar *, const struct esp_algorithm *, int);
	int (*encrypt)(struct mbuf *, size_t, size_t,
		struct secasvar *, const struct esp_algorithm *, int);
	
	int (*schedule)(const struct esp_algorithm *, struct secasvar *);
	int (*blockdecrypt)(const struct esp_algorithm *,
		struct secasvar *, u_int8_t *, u_int8_t *);
	int (*blockencrypt)(const struct esp_algorithm *,
		struct secasvar *, u_int8_t *, u_int8_t *);
};

extern const struct esp_algorithm *esp_algorithm_lookup(int);
extern int esp_max_ivlen(void);

extern int esp4_output(struct mbuf *, struct secasvar *);
extern void esp4_input(struct mbuf *, int off);
extern size_t esp_hdrsiz(struct ipsecrequest *);

extern int esp_schedule(const struct esp_algorithm *, struct secasvar *);
extern int esp_auth(struct mbuf *, size_t, size_t,
	struct secasvar *, u_char *);
#endif 

#endif 
