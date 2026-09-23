

#ifndef _SYS_LINKER_SET_H_
#define _SYS_LINKER_SET_H_

#include <sys/appleapiopts.h>
#if !defined(KERNEL) || defined(__APPLE_API_PRIVATE)

#ifdef KERNEL
# include <mach-o/loader.h>
# include <libkern/kernel_mach_header.h>
#else
# include <mach-o/ldsyms.h>
# include <mach-o/getsect.h>
# include <mach-o/loader.h>
#endif

#ifdef __LS_VA_STRINGIFY__
#  undef __LS_VA_STRINGIFY__
#endif
#ifdef __LS_VA_STRCONCAT__
#  undef __LS_VA_STRCONCAT__
#endif
#define __LS_VA_STRINGIFY(_x...)	#_x
#define __LS_VA_STRCONCAT(_x,_y)	__LS_VA_STRINGIFY(_x,_y)
#define __LINKER_MAKE_SET(_set, _sym)					\
	  void const *  __set_##_set##_sym_##_sym		\
	__attribute__ ((section(__LS_VA_STRCONCAT(__DATA,_set)))) = (void *)&_sym

#define LINKER_SET_ENTRY(_set, _sym)	__LINKER_MAKE_SET(_set, _sym)

#ifdef __APPLE_API_OBSOLETE
# define TEXT_SET(_set, _sym)	__LINKER_MAKE_SET(_set, _sym)
# define DATA_SET(_set, _sym)	__LINKER_MAKE_SET(_set, _sym)
# define BSS_SET(_set, _sym)	__LINKER_MAKE_SET(_set, _sym)
# define ABS_SET(_set, _sym)	__LINKER_MAKE_SET(_set, _sym)
# define SET_ENTRY(_set, _sym)	__LINKER_MAKE_SET(_set, _sym)
#endif 

#define LINKER_SET_OBJECT_BEGIN(_object, _set)	__linker_set_object_begin(_object, _set)
#define LINKER_SET_OBJECT_LIMIT(_object, _set)	__linker_set_object_limit(_object, _set)

#define LINKER_SET_OBJECT_FOREACH(_object, _pvar, _cast, _set)		\
	for (_pvar = (_cast) LINKER_SET_OBJECT_BEGIN(_object, _set);	\
     	     _pvar < (_cast) LINKER_SET_OBJECT_LIMIT(_object, _set);	\
	     _pvar++)

#define LINKER_SET_OBJECT_ITEM(_object, _set, _i)			\
	((LINKER_SET_OBJECT_BEGIN(_object, _set))[_i])

#define LINKER_SET_BEGIN(_set)						\
		LINKER_SET_OBJECT_BEGIN((kernel_mach_header_t *)&_mh_execute_header, _set)
#define LINKER_SET_LIMIT(_set)						\
		LINKER_SET_OBJECT_LIMIT((kernel_mach_header_t *)&_mh_execute_header, _set)
#define LINKER_SET_FOREACH(_pvar, _cast, _set)					\
	LINKER_SET_OBJECT_FOREACH((kernel_mach_header_t *)&_mh_execute_header, _pvar, _cast, _set)
#define LINKER_SET_ITEM(_set, _i)					\
      	LINKER_SET_OBJECT_ITEM((kernel_mach_header_t *)&_mh_execute_header, _set, _i)

static __inline void **
__linker_set_object_begin(kernel_mach_header_t *_header, const char *_set)
     __attribute__((__const__));
static __inline void **
__linker_set_object_begin(kernel_mach_header_t *_header, const char *_set)
{
	void *_set_begin;
	unsigned long _size;

	_set_begin = getsectdatafromheader(_header, "__DATA", _set, &_size);
	return( (void **) _set_begin );
}

static __inline void **
__linker_set_object_limit(kernel_mach_header_t *_header, const char *_set)
     __attribute__((__const__));
static __inline void **
__linker_set_object_limit(kernel_mach_header_t *_header, const char *_set)
{
	void *_set_begin;
	unsigned long _size;

	_set_begin = getsectdatafromheader(_header, "__DATA", _set, &_size);
	
	return ((void **) ((uintptr_t) _set_begin + _size));
}

#endif 

#endif 

