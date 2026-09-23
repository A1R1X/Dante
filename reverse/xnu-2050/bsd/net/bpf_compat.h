

#ifndef _NET_BPF_COMPAT_H_
#define _NET_BPF_COMPAT_H_

#define malloc(size, type, canwait) _MALLOC(size, type, canwait)
#define free(cp, type) m_free(*(struct mbuf **)(cp - 8))

#endif
