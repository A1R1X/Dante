

#ifndef	_IO_ASSERT_H_
#define	_IO_ASSERT_H_
#include <sys/cdefs.h>

#ifdef __cplusplus
extern "C" {
#endif

#ifdef KERNEL
#if IOASSERT
#undef MACH_ASSERT
#define MACH_ASSERT	1
#endif
#endif
#include <kern/assert.h>

#ifdef __cplusplus
}
#endif

#if( !defined( OSCompileAssert ) )
#	define OSCompileAssert( TEST )     \
	extern int OSCompileAssertFailed[ ( TEST ) ? 1 : -1 ] __unused;
#endif

#endif	

