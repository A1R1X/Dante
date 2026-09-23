

#ifndef __USERNOTIFICATION_UNDTYPES_H
#define __USERNOTIFICATION_UNDTYPES_H

#include <sys/appleapiopts.h>

#ifdef __APPLE_API_PRIVATE

#include <mach/mach_types.h>

typedef char *UNDMessage;
typedef char *UNDLabel;
typedef char *UNDKey;
typedef char *UNDPath;

typedef const char * xmlData_t;

#ifdef KERNEL_PRIVATE
#ifdef MACH_KERNEL_PRIVATE

typedef struct UNDReply *UNDReplyRef;

#include <sys/cdefs.h>
__BEGIN_DECLS
extern UNDReplyRef convert_port_to_UNDReply(mach_port_t);
__END_DECLS

#else 

typedef struct __UNDReply__ *UNDReplyRef;

#endif 

#else 

typedef mach_port_t UNDReplyRef;

#endif 

#define UND_REPLY_NULL ((UNDReplyRef)0)
#define XML_DATA_NULL	((xmlData_t)0)

#endif  

#endif	

