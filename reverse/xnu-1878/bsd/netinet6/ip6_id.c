

#include <sys/cdefs.h>

#include <sys/types.h>
#include <sys/socket.h>
#include <sys/param.h>
#include <sys/time.h>
#include <sys/kernel.h>
#include <sys/random.h>
#include <libkern/libkern.h>

#include <net/if.h>
#include <net/route.h>
#include <netinet/in.h>
#include <netinet/ip6.h>
#include <netinet6/ip6_var.h>

#ifndef INT32_MAX
#define INT32_MAX	0x7fffffffU
#endif

struct randomtab {
	const int	ru_bits; 
	const long	ru_out;	
	const u_int32_t ru_max;	
	const u_int32_t ru_gen;	
	const u_int32_t ru_n;	
	const u_int32_t ru_agen; 
	const u_int32_t ru_m;	
	const u_int32_t pfacts[4];	

	u_int32_t ru_counter;
	u_int32_t ru_msb;

	u_int32_t ru_x;
	u_int32_t ru_seed, ru_seed2;
	u_int32_t ru_a, ru_b;
	u_int32_t ru_g;
	long ru_reseed;
};

static struct randomtab randomtab_32 = {
	32,			
	180,			
	1000000000,		
	2,			
	2147483629,		
	7,			
	1836660096,		
	{ 2, 3, 59652323, 0 },	
	0, 0, 0, 0, 0, 0, 0, 0, 0
};

static struct randomtab randomtab_20 = {
	20,			
	180,			
	200000,			
	2,			
	524269,			
	7,			
	279936,			
	{ 2, 3, 14563, 0 },	
	0, 0, 0, 0, 0, 0, 0, 0, 0
};

static u_int32_t pmod(u_int32_t, u_int32_t, u_int32_t);
static void initid(struct randomtab *);
static u_int32_t randomid(struct randomtab *);

static u_int32_t
pmod(u_int32_t gen, u_int32_t expo, u_int32_t mod)
{
	u_int64_t s, t, u;

	s = 1;
	t = gen;
	u = expo;

	while (u) {
		if (u & 1)
			s = (s * t) % mod;
		u >>= 1;
		t = (t * t) % mod;
	}
	return (s);
}

static void
initid(struct randomtab *p)
{
	u_int32_t j, i;
	int noprime = 1;
	struct timeval timenow;
	
	getmicrotime(&timenow);

	p->ru_x = random() % p->ru_m;

	
	p->ru_seed = random() & (~0U >> (32 - p->ru_bits + 1));
	p->ru_seed2 = random() & (~0U >> (32 - p->ru_bits + 1));

	
	p->ru_b = (random() & (~0U >> (32 - p->ru_bits))) | 1;
	p->ru_a = pmod(p->ru_agen,
	    (random() & (~0U >> (32 - p->ru_bits))) & (~1U), p->ru_m);
	while (p->ru_b % 3 == 0)
		p->ru_b += 2;

	j = random() % p->ru_n;

	

	while (noprime) {
		for (i = 0; p->pfacts[i] > 0; i++)
			if (j % p->pfacts[i] == 0)
				break;

		if (p->pfacts[i] == 0)
			noprime = 0;
		else
			j = (j + 1) % p->ru_n;
	}

	p->ru_g = pmod(p->ru_gen, j, p->ru_n);
	p->ru_counter = 0;

	p->ru_reseed = timenow.tv_sec + p->ru_out;
	p->ru_msb = p->ru_msb ? 0 : (1U << (p->ru_bits - 1));
}

static u_int32_t
randomid(struct randomtab *p)
{
	int i, n;
	u_int32_t tmp;
	struct timeval timenow;

	getmicrotime(&timenow);

	if (p->ru_counter >= p->ru_max || timenow.tv_sec > p->ru_reseed)
		initid(p);

	tmp = random();

	
	n = tmp & 0x3; tmp = tmp >> 2;
	if (p->ru_counter + n >= p->ru_max)
		initid(p);

	for (i = 0; i <= n; i++) {
		
		p->ru_x = (u_int32_t)((u_int64_t)p->ru_a * p->ru_x + p->ru_b) % p->ru_m;
	}

	p->ru_counter += i;

	return (p->ru_seed ^ pmod(p->ru_g, p->ru_seed2 ^ p->ru_x, p->ru_n)) |
	    p->ru_msb;
}

u_int32_t
ip6_randomid(void)
{

	return randomid(&randomtab_32);
}

u_int32_t
ip6_randomflowlabel(void)
{

	return randomid(&randomtab_20) & 0xfffff;
}
