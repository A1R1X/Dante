

#ifndef	_KERN_ASSERT_H_
#define	_KERN_ASSERT_H_

#include <kern/macro_help.h>
#include <sys/cdefs.h>

#ifdef	MACH_KERNEL_PRIVATE
#include <mach_assert.h>
#endif

__BEGIN_DECLS

extern void	Assert(
	const char	*file,
	int		line,
	const char	*expression);

#if CONFIG_NO_PANIC_STRINGS
#define Assert(file, line, ex) (Assert)("", line, "")
#endif

__END_DECLS

#if	MACH_ASSERT

#define assert(ex)  \
	((ex) ? (void)0 : Assert(__FILE__, __LINE__, # ex))
#define	assert_static(x)	assert(x)

#define __assert_only

#else	

#define assert(ex) ((void)0)
#define assert_static(ex) do {} while (0)

#define __assert_only __unused

#endif	

#endif	
