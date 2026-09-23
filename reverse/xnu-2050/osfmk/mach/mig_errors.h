

#ifndef	_MACH_MIG_ERRORS_H_
#define _MACH_MIG_ERRORS_H_

#include <mach/mig.h>
#include <mach/ndr.h>
#include <mach/message.h>
#include <mach/kern_return.h>

#include <sys/cdefs.h>

#define MIG_TYPE_ERROR		-300	
#define MIG_REPLY_MISMATCH	-301	
#define MIG_REMOTE_ERROR	-302	
#define MIG_BAD_ID		-303	
#define MIG_BAD_ARGUMENTS	-304	
#define MIG_NO_REPLY		-305	
#define MIG_EXCEPTION		-306	
#define MIG_ARRAY_TOO_LARGE	-307	
#define MIG_SERVER_DIED		-308	
#define MIG_TRAILER_ERROR       -309    

#pragma pack(4)
typedef struct {
	mach_msg_header_t	Head;
	NDR_record_t		NDR;
	kern_return_t		RetCode;
} mig_reply_error_t;
#pragma pack()

__BEGIN_DECLS

#if !defined(__NDR_convert__mig_reply_error_t__defined)
#define __NDR_convert__mig_reply_error_t__defined

static __inline__ void
__NDR_convert__mig_reply_error_t(__unused mig_reply_error_t *x)
{
#if defined(__NDR_convert__int_rep__kern_return_t__defined)
	if (x->NDR.int_rep != NDR_record.int_rep)
		__NDR_convert__int_rep__kern_return_t(&x->RetCode, x->NDR.int_rep);
#endif 
}
#endif 

__END_DECLS

#endif	
