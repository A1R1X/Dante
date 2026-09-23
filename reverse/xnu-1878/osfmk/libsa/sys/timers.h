

#ifndef _SYS_TIMERS_H_
#define _SYS_TIMERS_H_

struct timespec {
	unsigned long tv_sec;
	long tv_nsec;
};

#define TIMEOFDAY 1

extern int getclock(int, struct timespec *);

#endif	
