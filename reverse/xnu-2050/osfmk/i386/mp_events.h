

#ifndef __AT386_MP_EVENTS__
#define	__AT386_MP_EVENTS__

#ifndef ASSEMBLER

#include <sys/cdefs.h>

typedef enum {
	MP_TLB_FLUSH = 0,
	MP_KDP,
	MP_KDB,
	MP_AST,
	MP_RENDEZVOUS,
	MP_IDLE,
	MP_UNIDLE,
	MP_CHUD,
	MP_BROADCAST,
	MP_CALL,
	MP_CALL_PM,
	MP_LAST
} mp_event_t;

#define MP_EVENT_NAME_DECL()	\
const char *mp_event_name[] = {	\
	"MP_TLB_FLUSH",		\
	"MP_KDP",		\
	"MP_KDB",		\
	"MP_AST",		\
	"MP_RENDEZVOUS",	\
	"MP_IDLE",		\
	"MP_UNIDLE",		\
	"MP_CHUD",		\
	"MP_BROADCAST",		\
	"MP_CALL",		\
	"MP_CALL_PM",		\
	"MP_LAST"		\
}

typedef enum { SYNC, ASYNC, NOSYNC } mp_sync_t;

__BEGIN_DECLS

extern void	i386_signal_cpu(int cpu, mp_event_t event, mp_sync_t mode);
extern void	i386_signal_cpus(mp_event_t event, mp_sync_t mode);
extern int	i386_active_cpus(void);
extern void	i386_activate_cpu(void);
extern void	i386_deactivate_cpu(void);
extern void	cpu_NMI_interrupt(int );

__END_DECLS

#endif

#endif
