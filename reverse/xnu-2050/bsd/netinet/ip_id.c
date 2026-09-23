

#include <sys/param.h>
#include <sys/time.h>
#include <sys/kernel.h>
#include <sys/random.h>

#if RANDOM_IP_ID
#define RU_OUT  180		
#define RU_MAX	30000		
#define RU_GEN	2		
#define RU_N	32749		
#define RU_AGEN	7		
#define RU_M	31104		

#define PFAC_N 3
static u_int16_t pfacts[PFAC_N] = {
	2, 
	3,
	2729
};

static u_int16_t ru_x;
static u_int16_t ru_seed, ru_seed2;
static u_int16_t ru_a, ru_b;
static u_int16_t ru_g;
static u_int16_t ru_counter = 0;
static u_int16_t ru_msb = 0;
static time_t ru_reseed;
static u_int32_t tmp;		

static u_int16_t pmod(u_int16_t, u_int16_t, u_int16_t);
static void ip_initid(void);
u_int16_t ip_randomid(void);

extern u_short ip_id;
extern int ip_use_randomid;

#ifdef __STDC__
static u_int16_t
pmod(u_int16_t gen, u_int16_t exp, u_int16_t mod)
#else
static u_int16_t
pmod(gen, exp, mod)
	u_int16_t gen, exp, mod;
#endif
{
	u_int16_t s, t, u;

	s = 1;
	t = gen;
	u = exp;

	while (u) {
		if (u & 1)
			s = (s*t) % mod;
		u >>= 1;
		t = (t*t) % mod;
	}
	return (s);
}

static void 
ip_initid(void)
{
	u_int16_t j, i;
	int noprime = 1;
	struct timeval timenow;
	
	getmicrotime(&timenow);
	read_random((void *) &tmp, sizeof(tmp));
	ru_x = (tmp & 0xFFFF) % RU_M;

	
	ru_seed = (tmp >> 16) & 0x7FFF;
	read_random((void *) &tmp, sizeof(tmp));
	ru_seed2 = tmp & 0x7FFF;

	read_random((void *) &tmp, sizeof(tmp));

	
	ru_b = (tmp & 0xfffe) | 1;
	ru_a = pmod(RU_AGEN, (tmp >> 16) & 0xfffe, RU_M);
	while (ru_b % 3 == 0)
	  ru_b += 2;
	
	read_random((void *) &tmp, sizeof(tmp));
	j = tmp % RU_N;
	tmp = tmp >> 16;

	

	while (noprime) {
		for (i=0; i<PFAC_N; i++)
			if (j%pfacts[i] == 0)
				break;

		if (i>=PFAC_N)
			noprime = 0;
		else 
			j = (j+1) % RU_N;
	}

	ru_g = pmod(RU_GEN,j,RU_N);
	ru_counter = 0;

	ru_reseed = timenow.tv_sec + RU_OUT;
	ru_msb = ru_msb == 0x8000 ? 0 : 0x8000; 
}

u_int16_t
ip_randomid(void)
{
	int i, n;
	struct timeval timenow;

	

	if (ip_use_randomid == 0)
		return htons(ip_id++);

	getmicrotime(&timenow);
	if (ru_counter >= RU_MAX || timenow.tv_sec > ru_reseed)
		ip_initid();

	if (!tmp)
		read_random((void *) &tmp, sizeof(tmp));

	
	n = tmp & 0x3; tmp = tmp >> 2;
	if (ru_counter + n >= RU_MAX)
		ip_initid();

	for (i = 0; i <= n; i++)
		
		ru_x = (ru_a*ru_x + ru_b) % RU_M;

	ru_counter += i;

	return (ru_seed ^ pmod(ru_g,ru_seed2 ^ ru_x,RU_N)) | ru_msb;
}

#endif 
