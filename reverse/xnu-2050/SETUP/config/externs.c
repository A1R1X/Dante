

#include <config.h>

int	machine;
const char	*machinename;

struct cputype  *cputype;

const char *source_directory;
const char *object_directory;
char *config_directory;

struct opt *opt, *mkopt, *opt_tail, *mkopt_tail;

char	*ident;

int	do_trace;

#if	MACHINE_VAX
int	seen_mba, seen_uba;
#endif

int	seen_vme, seen_mbii;

struct	device *dtab;

char	errbuf[80];
int	yyline;

struct	file_list *ftab, *conf_list, **confp;
char	*build_directory;

int	profiling = 0;

int	maxusers;

