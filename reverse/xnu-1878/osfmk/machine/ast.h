

#ifndef _MACHINE_AST_H
#define _MACHINE_AST_H

#if defined (__i386__) || defined (__x86_64__)
#include "i386/ast.h"
#else
#error architecture not supported
#endif

#endif 
