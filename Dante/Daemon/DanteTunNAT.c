

#include "DanteTunNAT.h"

#include <libkern/OSAtomic.h>
#include <string.h>

typedef struct {
    uint32_t src;      
    uint32_t dst;      
    uint16_t dport;    
    uint16_t used;
} DNNatEntry;

static DNNatEntry gTCP[65536];
static DNNatEntry gUDP[65536];
static OSSpinLock gLock = OS_SPINLOCK_INIT;

static uint32_t gLocal, gFake;          
static uint16_t gTCPPort, gUDPPort;     
static volatile unsigned long gOut, gBack, gDropped;

void DNNatConfigure(struct in_addr local, struct in_addr fake,
                    uint16_t tcpPort, uint16_t udpPort) {
    OSSpinLockLock(&gLock);
    gLocal = local.s_addr;
    gFake = fake.s_addr;
    gTCPPort = htons(tcpPort);
    gUDPPort = htons(udpPort);
    memset(gTCP, 0, sizeof(gTCP));
    memset(gUDP, 0, sizeof(gUDP));
    OSSpinLockUnlock(&gLock);
    gOut = gBack = gDropped = 0;
}

static inline uint16_t rd16(const uint8_t *p) { uint16_t v; memcpy(&v, p, 2); return v; }
static inline uint32_t rd32(const uint8_t *p) { uint32_t v; memcpy(&v, p, 4); return v; }
static inline void wr16(uint8_t *p, uint16_t v) { memcpy(p, &v, 2); }
static inline void wr32(uint8_t *p, uint32_t v) { memcpy(p, &v, 4); }

static void DNCsumAdjust(uint8_t *csum, const uint8_t *oldb, const uint8_t *newb, size_t n) {
    uint32_t sum = (uint16_t)~rd16(csum);
    for (size_t i = 0; i < n; i += 2) {
        sum += (uint16_t)~rd16(oldb + i);
        sum += rd16(newb + i);
    }
    while (sum >> 16) sum = (sum & 0xffff) + (sum >> 16);
    wr16(csum, (uint16_t)~sum);
}

static void DNIPChecksum(uint8_t *ip, size_t ihl) {
    ip[10] = ip[11] = 0;
    uint32_t sum = 0;
    for (size_t i = 0; i < ihl; i += 2) sum += (uint32_t)(ip[i] << 8 | ip[i + 1]);
    while (sum >> 16) sum = (sum & 0xffff) + (sum >> 16);
    uint16_t c = (uint16_t)~sum;
    ip[10] = (uint8_t)(c >> 8);
    ip[11] = (uint8_t)c;
}

static void DNRewrite(uint8_t *ip, size_t ihl, uint8_t *csum, int udp,
                      uint32_t src, uint32_t dst, uint16_t sport, uint16_t dport) {
    uint8_t *l4 = ip + ihl;
    uint8_t oldb[12], newb[12];
    memcpy(oldb, ip + 12, 8);
    memcpy(oldb + 8, l4, 4);
    wr32(newb, src);
    wr32(newb + 4, dst);
    wr16(newb + 8, sport);
    wr16(newb + 10, dport);
    if (!(udp && rd16(csum) == 0)) {           
        DNCsumAdjust(csum, oldb, newb, 12);
        if (udp && rd16(csum) == 0) wr16(csum, 0xffff);
    }
    memcpy(ip + 12, newb, 8);
    memcpy(l4, newb + 8, 4);
    DNIPChecksum(ip, ihl);
}

int DNNatTranslate(uint8_t *ip, size_t len) {
    if (len < 20 || (ip[0] >> 4) != 4) goto drop;
    size_t ihl = (size_t)(ip[0] & 0x0f) * 4;
    size_t total = (size_t)ip[2] << 8 | ip[3];
    if (ihl < 20 || total < ihl || total > len) goto drop;
    
    if (((ip[6] & 0x3f) << 8 | ip[7]) != 0) goto drop;

    int proto = ip[9];
    int udp = proto == 17;
    if (proto != 6 && !udp) goto drop;
    if (total < ihl + (udp ? 8 : 20)) goto drop;
    uint8_t *l4 = ip + ihl;
    uint8_t *csum = l4 + (udp ? 6 : 16);

    uint32_t src = rd32(ip + 12), dst = rd32(ip + 16);
    uint16_t sport = rd16(l4), dport = rd16(l4 + 2);
    DNNatEntry *table = udp ? gUDP : gTCP;
    uint16_t listen = udp ? gUDPPort : gTCPPort;

    
    if (src == gLocal && dst == gFake && sport == listen) {
        OSSpinLockLock(&gLock);
        DNNatEntry e = table[ntohs(dport)];
        OSSpinLockUnlock(&gLock);
        if (!e.used) goto drop;
        DNRewrite(ip, ihl, csum, udp, e.dst, e.src, e.dport, dport);
        gBack++;
        return 1;
    }
    if (src == gFake || dst == gLocal || dst == gFake) goto drop;

    
    if (udp) {
        if (dport != htons(53)) goto drop;     
        OSSpinLockLock(&gLock);
        DNNatEntry *e = &table[ntohs(sport)];
        e->src = src; e->dst = dst; e->dport = dport; e->used = 1;
        OSSpinLockUnlock(&gLock);
    } else {
        int syn = (l4[13] & 0x12) == 0x02;     
        OSSpinLockLock(&gLock);
        DNNatEntry *e = &table[ntohs(sport)];
        if (syn) {
            e->src = src; e->dst = dst; e->dport = dport; e->used = 1;
        }
        int known = e->used && e->dst == dst && e->dport == dport && e->src == src;
        OSSpinLockUnlock(&gLock);
        
        if (!known) goto drop;
    }
    DNRewrite(ip, ihl, csum, udp, gFake, gLocal, sport, listen);
    gOut++;
    return 1;

drop:
    gDropped++;
    return 0;
}

int DNNatLookupTCP(uint16_t fakePort, struct in_addr *dst, uint16_t *dport) {
    OSSpinLockLock(&gLock);
    DNNatEntry e = gTCP[fakePort];
    OSSpinLockUnlock(&gLock);
    if (!e.used) return 0;
    dst->s_addr = e.dst;
    *dport = ntohs(e.dport);
    return 1;
}

void DNNatCounters(unsigned long *out, unsigned long *back, unsigned long *dropped) {
    if (out) *out = gOut;
    if (back) *back = gBack;
    if (dropped) *dropped = gDropped;
}
