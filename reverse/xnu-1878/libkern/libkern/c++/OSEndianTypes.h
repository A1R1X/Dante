

#if 0

typedef class BigUInt16 BigUInt16;

typedef class BigSInt16 BigSInt16;

typedef class BigUInt32 BigUInt32;

typedef class BigSInt32 BigSInt32;

typedef class BigUInt64 BigUInt64;

typedef class BigSInt64 BigSInt64;

typedef class LittleUInt16 LittleUInt16;

typedef class LittleSInt16 LittleSInt16;

typedef class LittleUInt32 LittleUInt32;

typedef class LittleSInt32 LittleSInt32;

typedef class LittleUInt64 LittleUInt64;

typedef class LittleSInt64 LittleSInt64;

#endif 

#ifndef _OS_OSENDIANHELPER_H
#define _OS_OSENDIANHELPER_H

#if __cplusplus

#include <libkern/OSTypes.h>
#include <libkern/OSByteOrder.h>

#define __OSEndianSignIntSizeDEF(argname, argend, argtype, argsize) {  \
public:                                                                \
    typedef argtype ## argsize        Value;                           \
                                                                       \
private:                                                               \
    typedef UInt ## argsize        UValue;                             \
    UValue mValue;                                                     \
                                                                       \
    void writeValue(Value v) {                                         \
    if (__builtin_constant_p(v))                                       \
        mValue = OSSwapHostTo ## argend ## ConstInt ## argsize(v);     \
    else                                                               \
        OSWrite ## argend ## Int ## argsize(&mValue, 0, (UValue) v);   \
    };                                                                 \
                                                                       \
    Value readValue() const {                                          \
    return (Value) OSRead ## argend ## Int ## argsize(&mValue, 0);     \
    };                                                                 \
                                                                       \
public:                                                                \
    argname() { };                                                     \
                                                                       \
    argname (Value v) { writeValue(v); };                              \
    argname  &operator = (Value v) { writeValue(v); return *this; }    \
                                                                       \
    Value get() const { return readValue(); };                         \
    operator Value () const { return readValue(); };                   \
}

class BigUInt16    __OSEndianSignIntSizeDEF(BigUInt16,    Big,    UInt, 16);
class BigSInt16    __OSEndianSignIntSizeDEF(BigSInt16,    Big,    SInt, 16);
class BigUInt32    __OSEndianSignIntSizeDEF(BigUInt32,    Big,    UInt, 32);
class BigSInt32    __OSEndianSignIntSizeDEF(BigSInt32,    Big,    SInt, 32);
class BigUInt64    __OSEndianSignIntSizeDEF(BigUInt64,    Big,    UInt, 64);
class BigSInt64    __OSEndianSignIntSizeDEF(BigSInt64,    Big,    SInt, 64);
class LittleUInt16 __OSEndianSignIntSizeDEF(LittleUInt16, Little, UInt, 16);
class LittleSInt16 __OSEndianSignIntSizeDEF(LittleSInt16, Little, SInt, 16);
class LittleUInt32 __OSEndianSignIntSizeDEF(LittleUInt32, Little, UInt, 32);
class LittleSInt32 __OSEndianSignIntSizeDEF(LittleSInt32, Little, SInt, 32);
class LittleUInt64 __OSEndianSignIntSizeDEF(LittleUInt64, Little, UInt, 64);
class LittleSInt64 __OSEndianSignIntSizeDEF(LittleSInt64, Little, SInt, 64);

#undef __OSEndianSignIntSizeDEF

#endif 

#endif 

