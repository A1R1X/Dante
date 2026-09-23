

#include <libkern/version.h>

const char version[] = OSTYPE " Kernel Version ###KERNEL_VERSION_LONG###: ###KERNEL_BUILD_DATE###; ###KERNEL_BUILDER###:###KERNEL_BUILD_OBJROOT###";
const int  version_major = VERSION_MAJOR;
const int  version_minor = VERSION_MINOR;
const int  version_revision = VERSION_REVISION;
const int  version_stage = VERSION_STAGE;
const int  version_prerelease_level = VERSION_PRERELEASE_LEVEL;
const char version_variant[] = VERSION_VARIANT;
const char osbuilder[] = "###KERNEL_BUILDER###";
const char osrelease[] = OSRELEASE;
const char ostype[] = OSTYPE;
char osversion[OSVERSIZE];

__private_extern__ const char compiler_version[] = __VERSION__;
