

#ifndef DANTE_TUN_NAT_H
#define DANTE_TUN_NAT_H

#include <stddef.h>
#include <stdint.h>
#include <netinet/in.h>

void DNNatConfigure(struct in_addr local, struct in_addr fake,
                    uint16_t tcpPort, uint16_t udpPort);

int DNNatTranslate(uint8_t *ip, size_t len);

int DNNatLookupTCP(uint16_t fakePort, struct in_addr *dst, uint16_t *dport);

void DNNatCounters(unsigned long *out, unsigned long *back, unsigned long *dropped);

#endif
