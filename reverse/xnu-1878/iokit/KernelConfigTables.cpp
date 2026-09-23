

const char * gIOKernelConfigTables =
"("
"   {"
"     'IOClass'         = IOPanicPlatform;"
"     'IOProviderClass' = IOPlatformExpertDevice;"
"     'IOProbeScore'    = 0:32;"
"   }"
")";

#if __i386__
const char * gIOKernelKmods = "";
#endif 
