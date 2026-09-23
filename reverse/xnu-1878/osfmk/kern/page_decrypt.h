

#ifdef	KERNEL_PRIVATE

#ifndef _KERN_PAGE_DECRYPT_H
#define _KERN_PAGE_DECRYPT_H

typedef	int	(*dsmos_page_transform_hook_t) (const void *,void*, unsigned long long, void *);
extern	void	dsmos_page_transform_hook(dsmos_page_transform_hook_t hook);	

extern	int	dsmos_page_transform(const void *,void*, unsigned long long, void*);

struct pager_crypt_info {
        
        int     (*page_decrypt)(const void *src_vaddr, void *dst_vaddr, 
				unsigned long long src_offset, void *crypt_ops);
        
        void    (*crypt_end)(void *crypt_ops);
        
        void    *crypt_ops;
};
typedef struct pager_crypt_info pager_crypt_info_t;

typedef int (*text_crypter_create_hook_t)(struct pager_crypt_info *crypt_info, 
						const char *id, void *crypt_data);
extern void text_crypter_create_hook_set(text_crypter_create_hook_t hook);
extern text_crypter_create_hook_t text_crypter_create;

#endif	

#endif	
