

#include "threadinfo.h"
#include "callstack.h"

struct kperf_sample
{
	struct threadinfo threadinfo;
	struct tinfo_ex   tinfo_ex;
	struct callstack  kcallstack;
	struct callstack  ucallstack;
};

