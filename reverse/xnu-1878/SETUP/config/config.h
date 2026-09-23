

#include <stdio.h>
#include <sys/types.h>
#include <sys/param.h>
#include <stdlib.h>
#include <string.h>

struct file_list {
	struct	file_list *f_next;	
	char	*f_fn;			
	u_char	f_type;			
	u_char	f_flags;		
	short	f_special;		
	char	*f_needs;
	char	*f_extra;		
	

	union {
		struct {		
			dev_t	fuw_swapdev;
			int	fuw_swapsize;
		} fuw;
		struct {		
			dev_t	fus_rootdev;
			dev_t	fus_argdev;
			dev_t	fus_dumpdev;
		} fus;
	} fun;
#define	f_swapdev	fun.fuw.fuw_swapdev
#define	f_swapsize	fun.fuw.fuw_swapsize
#define	f_rootdev	fun.fus.fus_rootdev
#define	f_argdev	fun.fus.fus_argdev
#define	f_dumpdev	fun.fus.fus_dumpdev
};

#define DRIVER		1
#define NORMAL		2
#define	INVISIBLE	3
#define	PROFILING	4
#define	SYSTEMSPEC	5
#define	SWAPSPEC	6

#define	CONFIGDEP	0x01	
#define	OPTIONSDEF	0x02	
#define ORDERED		0x04	
#define SEDIT		0x08	

#define	NFIELDS		10

struct	idlst {
	char	*id;
	struct	idlst *id_next;
	int	id_vec;		
};

struct device {
	int	d_type;			
	struct	device *d_conn;		
	const char	*d_name;	
	struct	idlst *d_vec;		
	int	d_pri;			
	int	d_addr;			
	int	d_unit;			
	int	d_drive;		
	int	d_slave;		
#define QUES	-1	
#define	UNKNOWN -2	
	int	d_dk;			
	int	d_flags;		
	struct	device *d_next;		
        u_short d_mach;                 
        u_short d_bus;                  
	u_long	d_fields[NFIELDS];	
	int	d_bin;			
	int	d_addrmod;		
	char	*d_init;		
};
#define TO_NEXUS	(struct device *)-1
#define TO_SLOT		(struct device *)-1

struct config {
	char	*c_dev;
	char	*s_sysname;
};

extern int	machine;
extern const char	*machinename;
#define	MACHINE_VAX	1
#define	MACHINE_SUN	2
#define	MACHINE_ROMP	3
#define	MACHINE_SUN2	4
#define	MACHINE_SUN3	5
#define	MACHINE_MMAX	6
#define	MACHINE_SQT	7
#define MACHINE_SUN4	8
#define	MACHINE_I386	9
#define	MACHINE_IX	10
#define MACHINE_MIPSY	11
#define	MACHINE_MIPS	12
#define	MACHINE_I860	13
#define	MACHINE_M68K	14
#define	MACHINE_M88K	15
#define	MACHINE_M98K	16
#define MACHINE_HPPA	17
#define MACHINE_SPARC	18
#define MACHINE_PPC	19
#define MACHINE_ARM	20
#define MACHINE_X86_64	21

struct cputype {
	char	*cpu_name;
	struct	cputype *cpu_next;
};

extern struct cputype  *cputype;

extern const char *source_directory;
extern const char *object_directory;
extern char *config_directory;

FILE *fopenp(const char *fpath, char *file, char *complete, const char *ftype);
const char *get_VPATH(void);
#define VPATH	get_VPATH()

struct opt {
	char	*op_name;
	char	*op_value;
	struct	opt *op_next;
};

extern struct opt *opt, *mkopt, *opt_tail, *mkopt_tail;

extern char	*ident;
const char	*get_word(FILE *fp);
char	*ns(const char *str);
char	*qu(int num);
char	*path(const char *file);

extern int	do_trace;

#if	MACHINE_VAX
extern int	seen_mba, seen_uba;
#endif

extern int	seen_vme, seen_mbii;

extern struct	device *dtab;
dev_t	nametodev(char *name, int defunit, char defpartition);
char	*devtoname(dev_t dev);

extern char	errbuf[80];
extern int	yyline;

extern struct	file_list *ftab, *conf_list, **confp;
extern char	*build_directory;

extern int	profiling;

extern int	maxusers;

#define eq(a,b)	(!strcmp(a,b))

#ifdef	mips
#define DEV_MASK 0xf
#define	DEV_SHIFT  4
#else	mips
#define DEV_MASK 0x7
#define	DEV_SHIFT  3
#endif	mips

char *get_rest(FILE *fp);

int yyparse(void);
void yyerror(const char *s);

void vax_ioconf(void);
void sun_ioconf(void);
void romp_ioconf(void);
void mmax_ioconf(void);
void sqt_ioconf(void);
void i386_ioconf(void);
void mips_ioconf(void);
void m68k_ioconf(void);
void m88k_ioconf(void);
void m98k_ioconf(void);
void hppa_ioconf(void);
void sparc_ioconf(void);
void ppc_ioconf(void);
void arm_ioconf(void);
void x86_64_ioconf(void);

void swapconf(void);

void ubglue(void);
void mbglue(void);

void makefile(void);
void headers(void);
int opteq(const char *cp, const char *dp);

void init_dev(struct device *dp);
void newdev(struct device *dp);
void dev_param(struct device *dp, const char *str, long num);

int searchp(const char *spath, char *file, char *fullname, int (*func)(char *));
