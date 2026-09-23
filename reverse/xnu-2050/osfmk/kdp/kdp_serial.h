

#ifndef _KDP_SERIAL_H_
#define _KDP_SERIAL_H_

enum {SERIALIZE_WAIT_START, SERIALIZE_READING};

void kdp_serialize_packet(unsigned char *, unsigned int, void (*func)(char));

unsigned char *kdp_unserialize_packet(unsigned char, unsigned int *);

#endif
