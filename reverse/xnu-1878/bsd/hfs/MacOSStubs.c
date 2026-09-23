

#include <sys/param.h>
#include <sys/systm.h>
#include <sys/kernel.h>
#include <sys/malloc.h>
#include <sys/types.h>

#include <pexpert/pexpert.h>

#include "hfs.h"
#include "hfs_dbg.h"
#include "hfscommon/headers/FileMgrInternal.h"

struct timezone gTimeZone = {8*60,1};

u_int32_t GetTimeUTC(void)
{
	struct timeval tv;

	microtime(&tv);

	return (tv.tv_sec + MAC_GMT_FACTOR);
}

u_int32_t LocalToUTC(u_int32_t localTime)
{
	u_int32_t gtime = localTime;
	
	if (gtime != 0) {
		gtime += (gTimeZone.tz_minuteswest * 60);
	

	}
    return (gtime);
}

u_int32_t UTCToLocal(u_int32_t utcTime)
{
	u_int32_t ltime = utcTime;
	
	if (ltime != 0) {
		ltime -= (gTimeZone.tz_minuteswest * 60);
	

	}
    return (ltime);
}

time_t to_bsd_time(u_int32_t hfs_time)
{
	u_int32_t gmt = hfs_time;

	if (gmt > MAC_GMT_FACTOR)
		gmt -= MAC_GMT_FACTOR;
	else
		gmt = 0;	

	return (time_t)gmt;
}

u_int32_t to_hfs_time(time_t bsd_time)
{
	u_int32_t hfs_time = (u_int32_t)bsd_time;

	
	if (hfs_time != 0)
		hfs_time += MAC_GMT_FACTOR;

	return (hfs_time);
}

Ptr  NewPtrSysClear (Size byteCount)
{
    Ptr		tmptr;
    MALLOC (tmptr, Ptr, byteCount, M_TEMP, M_WAITOK);
    if (tmptr)
        bzero(tmptr, byteCount);
    return tmptr;
}

Ptr  NewPtr (Size byteCount)
{
    Ptr		tmptr;
    MALLOC (tmptr, Ptr, byteCount, M_TEMP, M_WAITOK);
    return tmptr;
}

void DisposePtr (Ptr p)
{
    FREE (p, M_TEMP);
}

void
DebugStr(
	const char * debuggerMsg
	)
{
    kprintf ("*** Mac OS Debugging Message: %s\n", debuggerMsg);
	DEBUG_BREAK;
}

