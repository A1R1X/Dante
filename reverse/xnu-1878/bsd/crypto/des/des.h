

#ifndef HEADER_DES_H
#define HEADER_DES_H

#ifdef  __cplusplus
extern "C" {
#endif

#define DES_LONG u_int32_t

typedef unsigned char des_cblock[8];
typedef struct des_ks_struct
	{
	union   {
	des_cblock cblock;
	

	DES_LONG deslong[2];
	} ks;
	int weak_key;
} des_key_schedule[16];

#define DES_KEY_SZ 	(sizeof(des_cblock))
#define DES_SCHEDULE_SZ (sizeof(des_key_schedule))

#define DES_ENCRYPT	1
#define DES_DECRYPT	0

#define DES_CBC_MODE	0
#define DES_PCBC_MODE	1

extern int des_check_key;	

char *des_options(void);
void des_ecb_encrypt(des_cblock *, des_cblock *, des_key_schedule, int);

void des_encrypt1(DES_LONG *, des_key_schedule, int);
void des_encrypt2(DES_LONG *, des_key_schedule, int);
void des_encrypt3(DES_LONG *, des_key_schedule, des_key_schedule,
		      des_key_schedule);
void des_decrypt3(DES_LONG *, des_key_schedule, des_key_schedule,
		      des_key_schedule);

void des_ecb3_encrypt(des_cblock *, des_cblock *, des_key_schedule, 
			  des_key_schedule, des_key_schedule, int);

void des_ncbc_encrypt(const unsigned char *, unsigned char *, long,
			  des_key_schedule, des_cblock *, int);

void des_ede3_cbc_encrypt(const unsigned char *, unsigned char *, long,
			  des_key_schedule, des_key_schedule, 
			  des_key_schedule, des_cblock *, int);

void des_set_odd_parity(des_cblock *);
void des_fixup_key_parity(des_cblock *); 
int des_is_weak_key(des_cblock *);
int des_set_key(des_cblock *, des_key_schedule);
int des_key_sched(des_cblock *, des_key_schedule);
int des_set_key_checked(des_cblock *, des_key_schedule);
void des_set_key_unchecked(des_cblock *, des_key_schedule);
int des_check_key_parity(des_cblock *);

#ifdef  __cplusplus
}
#endif

#endif
