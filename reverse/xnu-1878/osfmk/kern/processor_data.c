

#include <mach/mach_types.h>

#include <kern/processor.h>
#include <kern/timer.h>

void
processor_data_init(
	processor_t		processor)
{
	(void)memset(&processor->processor_data, 0, sizeof (processor_data_t));

	timer_init(&PROCESSOR_DATA(processor, idle_state));
	timer_init(&PROCESSOR_DATA(processor, system_state));
	timer_init(&PROCESSOR_DATA(processor, user_state));
}
