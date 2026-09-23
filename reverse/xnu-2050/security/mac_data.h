

#ifndef _SECURITY_MAC_DATA_H_
#define	_SECURITY_MAC_DATA_H_

struct mac_module_data_element {
	unsigned int key_size;
	unsigned int value_size;
	unsigned int value_type;
	char *key;
	char *value;
};
struct mac_module_data_list {
	unsigned int count;
	unsigned int type;
	struct mac_module_data_element list[1];
};
struct mac_module_data {
	void *base_addr;		
	unsigned int size;
	unsigned int count;
	struct mac_module_data_element data[1];	
};

#define MAC_DATA_TYPE_PRIMITIVE	0	
#define MAC_DATA_TYPE_ARRAY	1	
#define MAC_DATA_TYPE_DICT	2	

#ifdef _SECURITY_MAC_POLICY_H_

int mac_find_policy_data(const mac_policy_handle_t, const char *key,
    void **valp, size_t *sizep);
int mac_find_module_data(struct mac_module_data *mmd, const char *key,
    void **valp, size_t *sizep);

static __inline void
mmd_fixup_ele(struct mac_module_data *oldbase,
    struct mac_module_data *newbase, struct mac_module_data_element *ele)
{
	if (ele->key != NULL) {		
		ele->key -= (uintptr_t)oldbase;
		ele->key += (uintptr_t)newbase;
	}
	ele->value -= (uintptr_t)oldbase;
	ele->value += (uintptr_t)newbase;
}

#endif

#endif 
