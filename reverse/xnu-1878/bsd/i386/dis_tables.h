

#ifndef _DIS_TABLES_H
#define	_DIS_TABLES_H

#ifdef __cplusplus
extern "C" {
#endif

#if !defined(__APPLE__)
#include <sys/types.h>
#include <sys/inttypes.h>
#include <sys/param.h>
#else
#include <sys/types.h>
#include <stdint.h>
#include <sys/param.h>
#endif 

#define	SIZE16	1
#define	SIZE32	2
#define	SIZE64	3

#define	OPLEN	256
#define	PFIXLEN	  8
#define	NCPS	12	

typedef struct d86opnd {
	char		d86_opnd[OPLEN];	
	char		d86_prefix[PFIXLEN];	
	uint_t		d86_mode;		
	uint_t		d86_value_size;		
	uint64_t	d86_value;		
} d86opnd_t;

typedef struct dis86 {
	uint_t		d86_mode;
	uint_t		d86_error;
	uint_t		d86_len;		
	int		d86_rmindex;		
	uint_t		d86_memsize;		
	char		d86_bytes[16];		
	char		d86_mnem[OPLEN];
	uint_t		d86_numopnds;
	uint_t		d86_rex_prefix;		
	char		*d86_seg_prefix;	
	uint_t		d86_opnd_size;
	uint_t		d86_addr_size;
	uint_t		d86_got_modrm;
	struct d86opnd	d86_opnd[4];		
	int		(*d86_check_func)(void *);
	int		(*d86_get_byte)(void *);
#ifdef DIS_TEXT
	int		(*d86_sym_lookup)(void *, uint64_t, char *, size_t);
	int		(*d86_sprintf_func)(char *, size_t, const char *, ...);
	int		d86_flags;
	uint_t		d86_imm_bytes;
#endif
	void		*d86_data;
} dis86_t;

extern int dtrace_disx86(dis86_t *x, uint_t cpu_mode);

#define	DIS_F_OCTAL	0x1	
#define	DIS_F_NOIMMSYM	0x2	

#ifdef DIS_TEXT
extern void dtrace_disx86_str(dis86_t *x, uint_t cpu_mode, uint64_t pc,
    char *buf, size_t len);
#endif

#ifdef __cplusplus
}
#endif

#endif 

