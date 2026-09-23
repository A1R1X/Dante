

#ifndef _CONSOLE_SERIAL_PROTOS_H_
#define _CONSOLE_SERIAL_PROTOS_H_

void serial_keyboard_init(void);
void serial_keyboard_start(void);
void serial_keyboard_poll(void);

extern uint32_t serialmode;
extern uint32_t cons_ops_index;
extern uint32_t nconsops;
extern unsigned int disable_serial_output;

int _serial_getc(int unit, int line, boolean_t wait, boolean_t raw);

struct console_ops {
	void	(*putc)(int, int, int);
	int	(*getc)(int, int, boolean_t, boolean_t);
};

boolean_t console_is_serial(void);
int switch_to_serial_console(void);
int switch_to_video_console(void);
void switch_to_old_console(int old_console);
void console_set_serial_ops( struct console_ops *newops );

#define SERIAL_CONS_OPS 0
#define VC_CONS_OPS 1

#endif 
