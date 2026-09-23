

#ifdef	__sun
#pragma ident	"@(#)socket.c	1.3	05/08/04 Apple Inc."
#endif

#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>
#include <fcntl.h>
#include <string.h>
#include <errno.h>

#include "../libmicro.h"

int  open_file(void* tsd);
void server(void* tsd);

typedef int (*open_f)(void* tsd);

typedef struct {
	char	fname[L_tmpnam];
	open_f	fid_f;
	pid_t	pid;
	int	sock;
	int	fid;
	int	num;
	int	max;
	fd_set  set;
} tsd_t;

static int 	optt = 1;
static int 	optn = -1;
static int 	optp = 1;
static int	optw = 0;

 
void
morefds(void)
{
#ifdef  RLIMIT_NOFILE
        struct  rlimit r;

        getrlimit(RLIMIT_NOFILE, &r);
        r.rlim_cur = r.rlim_max;
        setrlimit(RLIMIT_NOFILE, &r);
#endif
}

int
open_file(void* tsd)
{
	tsd_t* ts = (tsd_t*)tsd;
	
	return (int) open(ts->fname, O_RDONLY);
}

void
server(void* tsd)
{
	int pid;
	tsd_t* ts = (tsd_t*)tsd;

	pid = getpid();
	ts->pid = 0;
	
	
	if (ts->fid_f == open_file) {
		
		sprintf(ts->fname, "/tmp/lat_selectXXXXXX");
		
		ts->fid = mkstemp(ts->fname);
		

		if (ts->fid <= 0) {
			char buf[L_tmpnam+128];
			sprintf(buf, "lat_select: Could not create temp file %s", ts->fname);
			perror(buf);
			exit(1);
		}
		close(ts->fid);
		return;
	}

	

}

int
benchmark_initbatch(void *tsd)
{
	

	return (0);
}

int
benchmark_finirun()
{
	
	return (0);
}

int
benchmark_init()
{
	
	

	(void) sprintf(lm_optstr, "p:w:n:t:");
	

	lm_tsdsize = sizeof (tsd_t);

	(void) sprintf(lm_usage,
		"       [-p parallelism (default 1)]\n"			
		"       [-w warmup (default 0)]\n"
		"       [-n number of descriptors (default 1)]\n"
	    "       [-t int (default 1)]\n"
	    "notes: measures lmbench_select_file\n");
	lm_defB = 1;
	return (0);
}

int
benchmark_fini()
{
	
	return (0);
}

int
benchmark_finibatch(void *tsd)
{
	return (0);
}

char *
benchmark_result()
{
	static char		result = '\0';
	
	return (&result);
}

int
benchmark_finiworker(void *tsd)
{
	tsd_t			*ts = (tsd_t *)tsd;
	int i;
	
	
	for (i = 0; i <= ts->max; ++i) {
		if (FD_ISSET(i, &(ts->set)))
			close(i);
	}
	FD_ZERO(&(ts->set));
	unlink(ts->fname);
	return (0);
}

int
benchmark_optswitch(int opt, char *optarg)
{
	
	
	switch (opt) {
	case 't':
		optt = sizetoint(optarg);
		break;
	case 'n':
		optn = sizetoint(optarg);
		break;
	case 'p':
		optp = sizetoint(optarg);
		break;
	case 'w':
		optw = sizetoint(optarg);
		break;
	default:
		return (-1);
	}
	return (0);
}

int
benchmark_initworker(void *tsd)
{	
	
	int		n = 0;
	

	tsd_t			*ts = (tsd_t *)tsd;
	int	N, fid, fd;
	
	

	
	ts->num = 200;
	if (optn > 0) {
		ts->num = optn;
	}
	N = ts->num;
	
	
	

	 
	morefds();
	
	ts->fid_f = open_file;
	server(ts);
	
	

	fid = (*ts->fid_f)(ts);
	
	if (fid <= 0) {
		perror("Could not open device");
		exit(1);
	}
	ts->max = 0;
	FD_ZERO(&(ts->set));
	
	
	for (n = 0; n < N; n++) {
		
		fd = dup(fid);
		
		

		if (fd == -1) break;
		if (fd > ts->max)
			ts->max = fd;
		FD_SET(fd, &(ts->set));
		

	}
	

	ts->max++;
	close(fid);
	
	if (n != N)
		exit(1);
	
	
	return (0);
}

int
benchmark_initrun()
{
	
	return (0);
}

int
benchmark(void *tsd, result_t *res)
{
	

	tsd_t			*ts = (tsd_t *)tsd;
	fd_set		nosave;
	static struct timeval tv;

	

	int			i;
	
	tv.tv_sec = 0;
	tv.tv_usec = 0;

	
	for (i = 0; i < lm_optB; i++) {
		 nosave = ts->set;
		 

		 select(ts->num, 0, &nosave, 0, &tv);
		 
		 

		 
	}
	res->re_count = i;
	return (0);
}

