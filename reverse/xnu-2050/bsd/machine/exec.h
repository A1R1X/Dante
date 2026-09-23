

#ifndef _BSD_MACHINE_EXEC_H_
#define _BSD_MACHINE_EXEC_H_

#include <sys/param.h>

struct exec_info {
	char	path[MAXPATHLEN];
	int	ac;
	int	ec;
	char	**av;
	char	**ev;
};

int grade_binary(cpu_type_t, cpu_subtype_t);

#if defined (__i386__) || defined(__x86_64__)
#include "i386/exec.h"
#else
#error architecture not supported
#endif

#endif 
