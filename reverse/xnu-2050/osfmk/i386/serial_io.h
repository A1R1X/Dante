

#ifndef _I386_SERIAL_IO_H_
#define _I386_SERIAL_IO_H_

#include <console/serial_protos.h>

int  serial_init(void);
void serial_putc(char);
int  serial_getc(void);

#endif 
