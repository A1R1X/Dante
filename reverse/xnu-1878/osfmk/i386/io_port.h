

#ifndef	_I386_IO_PORT_H_
#define	_I386_IO_PORT_H_

typedef	unsigned short	io_reg_t;

#define	IO_REG_NULL	(0x00ff)	

#if 0
extern void	io_port_create(
			device_t		device,
			io_reg_t *		portlist);
extern void	io_port_destroy(
			device_t		device);

#endif
#endif	
