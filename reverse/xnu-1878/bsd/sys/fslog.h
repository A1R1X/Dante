

#ifndef	_FSLOG_H_
#define _FSLOG_H_

#include <sys/syslog.h>
#include <sys/mount.h>
#include <machine/limits.h>

#ifdef KERNEL

unsigned long fslog_err(unsigned long msg_id, ... );

#define FSLOG_MSG_SINGLE	ULONG_MAX
#define FSLOG_MSG_FIRST		0x0
#define FSLOG_MSG_LAST		(~(ULONG_MAX >> 1)) 

#ifdef BSD_KERNEL_PRIVATE

void fslog_fs_corrupt(struct mount *mnt);

void fslog_io_error(const buf_t bp);

#endif 

#ifdef XNU_KERNEL_PRIVATE

void fslog_extmod_msgtracer(proc_t caller, proc_t target);

#endif 

#endif 

#define FSLOG_KEY_FACILITY	"Facility"	
#define FSLOG_KEY_LEVEL		"Level"		
#define FSLOG_KEY_MSG_ID	"FSLogMsgID"	
#define FSLOG_KEY_MSG_ORDER	"FSLogMsgOrder"	
#define FSLOG_KEY_READ_UID	"ReadUID"	

#define FSLOG_VAL_ORDER_FIRST	"First"		
#define FSLOG_VAL_ORDER_MIDDLE	"Middle"
#define FSLOG_VAL_ORDER_LAST 	"Last"

#define FSLOG_VAL_FACILITY	"com.apple.system.fs" 
#define FSLOG_VAL_LEVEL		LOG_ERR		
#define FSLOG_VAL_READ_UID	0		

#define	FSLOG_KEY_ERR_TYPE	"ErrType"	
#define	FSLOG_KEY_ERRNO		"ErrNo"		
#define FSLOG_KEY_IOTYPE	"IOType"	
#define FSLOG_KEY_PHYS_BLKNUM	"PBlkNum"	
#define FSLOG_KEY_LOG_BLKNUM	"LBlkNum"	
#define FSLOG_KEY_DEVNODE	"DevNode"	
#define FSLOG_KEY_PATH		"Path"		
#define FSLOG_KEY_MNTPT		"MountPt"	

#define FSLOG_VAL_ERR_TYPE_IO	"IO"		
#define FSLOG_VAL_ERR_TYPE_FS	"FS"		

#define FSLOG_VAL_IOTYPE_READ	"Read"
#define FSLOG_VAL_IOTYPE_WRITE	"Write"

#endif 
