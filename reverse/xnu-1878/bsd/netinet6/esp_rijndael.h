

#include <sys/appleapiopts.h>

#ifdef KERNEL_PRIVATE
int esp_aes_schedlen(const struct esp_algorithm *);
int esp_aes_schedule(const struct esp_algorithm *, struct secasvar *);
int esp_cbc_decrypt_aes(struct mbuf *, size_t, struct secasvar *, 
	const struct esp_algorithm *, int);
int
esp_cbc_encrypt_aes(struct mbuf *, size_t, size_t, struct secasvar *, 
	const struct esp_algorithm *, int);

#endif 
