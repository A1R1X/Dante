

#include <libkern/c++/OSBoolean.h>
#include <libkern/c++/OSString.h>
#include <libkern/c++/OSSerialize.h>
#include <libkern/c++/OSLib.h>

#define super OSObject

OSDefineMetaClassAndStructorsWithInit(OSBoolean, OSObject, OSBoolean::initialize())
OSMetaClassDefineReservedUnused(OSBoolean, 0);
OSMetaClassDefineReservedUnused(OSBoolean, 1);
OSMetaClassDefineReservedUnused(OSBoolean, 2);
OSMetaClassDefineReservedUnused(OSBoolean, 3);
OSMetaClassDefineReservedUnused(OSBoolean, 4);
OSMetaClassDefineReservedUnused(OSBoolean, 5);
OSMetaClassDefineReservedUnused(OSBoolean, 6);
OSMetaClassDefineReservedUnused(OSBoolean, 7);

static OSBoolean * gOSBooleanTrue  = 0;
static OSBoolean * gOSBooleanFalse = 0;

OSBoolean * const & kOSBooleanTrue  = gOSBooleanTrue;
OSBoolean * const & kOSBooleanFalse = gOSBooleanFalse;

void OSBoolean::initialize()
{
    gOSBooleanTrue = new OSBoolean;
    assert(gOSBooleanTrue);

    if (!gOSBooleanTrue->init()) {
        gOSBooleanTrue->OSObject::free();
        assert(false);
    };
    gOSBooleanTrue->value = true;

    gOSBooleanFalse = new OSBoolean;
    assert(gOSBooleanFalse);

    if (!gOSBooleanFalse->init()) {
        gOSBooleanFalse->OSObject::free();
        assert(false);
    };
    gOSBooleanFalse->value = false;
}

void OSBoolean::free()
{
    

    assert(false);
}

void OSBoolean::taggedRetain(__unused const void *tag) const { }
void OSBoolean::taggedRelease(__unused const void *tag, __unused const int when) const { }

OSBoolean *OSBoolean::withBoolean(bool inValue)
{
    return (inValue) ? kOSBooleanTrue : kOSBooleanFalse;
}

bool OSBoolean::isTrue() const { return value; }
bool OSBoolean::isFalse() const { return !value; }
bool OSBoolean::getValue() const { return value; }

bool OSBoolean::isEqualTo(const OSBoolean *boolean) const
{
    return (boolean == this);
}

bool OSBoolean::isEqualTo(const OSMetaClassBase *obj) const
{
    OSBoolean *	boolean;
    if ((boolean = OSDynamicCast(OSBoolean, obj)))
	return isEqualTo(boolean);
    else
	return false;
}

bool OSBoolean::serialize(OSSerialize *s) const
{
    return s->addString(value ? "<true/>" : "<false/>");
}
