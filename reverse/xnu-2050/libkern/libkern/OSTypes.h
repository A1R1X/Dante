

#ifndef _OS_OSTYPES_H
#define _OS_OSTYPES_H

#define OSTYPES_K64_REV		2

typedef unsigned int 	   UInt;
typedef signed int         SInt;

#ifndef __MACTYPES__	
#ifndef __TYPES__	

typedef unsigned char 	   UInt8;
typedef unsigned short 	   UInt16;
#if __LP64__
typedef unsigned int       UInt32;
#else
typedef unsigned long      UInt32;
#endif
typedef unsigned long long UInt64;
#if		defined(__BIG_ENDIAN__)
typedef	struct UnsignedWide {
			UInt32		hi;
			UInt32		lo;
}							UnsignedWide;
#elif		defined(__LITTLE_ENDIAN__)
typedef	struct UnsignedWide {
			UInt32		lo;
			UInt32		hi;
}							UnsignedWide;
#else
#error Unknown endianess.
#endif

typedef signed char 	   SInt8;
typedef signed short 	   SInt16;
#if __LP64__
typedef signed int         SInt32;
#else
typedef signed long        SInt32;
#endif
typedef signed long long   SInt64;
#if		defined(__BIG_ENDIAN__)
typedef	struct wide {
			SInt32		hi;
			UInt32		lo;
}							wide;
#elif		defined(__LITTLE_ENDIAN__)
typedef	struct wide {
			UInt32		lo;
			SInt32		hi;
}							wide;
#else
#error Unknown endianess.
#endif

typedef SInt32				OSStatus;

#if (defined(__LP64__) || defined (__arm__)) && defined(KERNEL)
#ifndef ABSOLUTETIME_SCALAR_TYPE
#define ABSOLUTETIME_SCALAR_TYPE    1
#endif
typedef UInt64		AbsoluteTime;
#else
typedef UnsignedWide		AbsoluteTime;
#endif

typedef UInt32				OptionBits;

#if defined(KERNEL) && defined(__LP64__)

#ifdef __cplusplus
typedef bool Boolean;
#else	
#if defined(__STDC_VERSION__) && ((__STDC_VERSION__ - 199901L) > 0L)

typedef _Bool Boolean;
#else	

typedef unsigned char Boolean;
#endif	
#endif	
#else	
typedef unsigned char Boolean;
#endif	

#endif 
#endif 

#if !defined(OS_INLINE)
#	define OS_INLINE static inline
#endif

#endif 
