

#include	<sys/types.h>
#include	<mach/machine.h>
#include	<kern/cpu_number.h>
#include	<machine/exec.h>
#include	<machine/machine_routines.h>

extern int bootarg_no64exec;	

int
grade_binary(cpu_type_t exectype, __unused cpu_subtype_t execsubtype)
{
	switch(exectype) {
	case CPU_TYPE_X86:		
	case CPU_TYPE_POWERPC:		
		return 1;
	case CPU_TYPE_X86_64:		
		return ((ml_is64bit() && !bootarg_no64exec) ? 2 : 0);
	default:			
		return 0;
	}
}

extern void md_prepare_for_shutdown(int, int, char *);

void
md_prepare_for_shutdown(
	__unused int paniced,
	__unused int howto,
	__unused char * command)
{
}
