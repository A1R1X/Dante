

#ifndef _NET_IF_MEDIA_H_
#define _NET_IF_MEDIA_H_
#include <sys/appleapiopts.h>

#ifdef KERNEL_PRIVATE
#include <sys/queue.h>

typedef	int (*ifm_change_cb_t)(struct ifnet *ifp);
typedef	void (*ifm_stat_cb_t)(struct ifnet *ifp, struct ifmediareq *req);

struct ifmedia_entry {
	LIST_ENTRY(ifmedia_entry) ifm_list;
	int	ifm_media;	
	int	ifm_data;	
	void	*ifm_aux;	
};

struct ifmedia {
	int	ifm_mask;	
	int	ifm_media;	
	struct ifmedia_entry *ifm_cur;	
	LIST_HEAD(, ifmedia_entry) ifm_list; 
	ifm_change_cb_t	ifm_change;	
	ifm_stat_cb_t	ifm_status;	
};

void	ifmedia_init(struct ifmedia *ifm, int dontcare_mask,
	    ifm_change_cb_t change_callback, ifm_stat_cb_t status_callback);

void	ifmedia_add(struct ifmedia *ifm, int mword, int data, void *aux);

void	ifmedia_list_add(struct ifmedia *mp, struct ifmedia_entry *lp,
	    int count);

void	ifmedia_set(struct ifmedia *ifm, int mword);

int	ifmedia_ioctl(struct ifnet *ifp, struct ifreq *ifr,
	    struct ifmedia *ifm, uint32_t cmd);

#endif 

#define IFM_ETHER	0x00000020
#define	IFM_10_T	3		
#define	IFM_10_2	4		
#define	IFM_10_5	5		
#define	IFM_100_TX	6		
#define	IFM_100_FX	7		
#define	IFM_100_T4	8		
#define	IFM_100_VG	9		
#define	IFM_100_T2	10		
#define	IFM_1000_SX	11		
#define IFM_10_STP	12		
#define IFM_10_FL	13		
#define	IFM_1000_LX	14		
#define	IFM_1000_CX	15		
#define	IFM_1000_T	16		
#ifdef PRIVATE
#define	IFM_1000_TX	IFM_1000_T	
#endif 
#define	IFM_HPNA_1	17		
#define	IFM_10G_SR	18		
#define	IFM_10G_LR	19		
#define	IFM_10G_CX4	20		
#define	IFM_10G_T	21		

#define	IFM_TOKEN	0x00000040
#define	IFM_TOK_STP4	3		
#define	IFM_TOK_STP16	4		
#define	IFM_TOK_UTP4	5		
#define	IFM_TOK_UTP16	6		
#define IFM_TOK_STP100  7		
#define IFM_TOK_UTP100  8		
#define	IFM_TOK_ETR	0x00000200	
#define	IFM_TOK_SRCRT	0x00000400	
#define	IFM_TOK_ALLR	0x00000800	
#define IFM_TOK_DTR	0x00002000	
#define IFM_TOK_CLASSIC	0x00004000	
#define IFM_TOK_AUTO	0x00008000	

#define	IFM_FDDI	0x00000060
#define	IFM_FDDI_SMF	3		
#define	IFM_FDDI_MMF	4		
#define IFM_FDDI_UTP	5		
#define IFM_FDDI_DA	0x00000100	

#define	IFM_IEEE80211	0x00000080
#define	IFM_IEEE80211_FH1	3	
#define	IFM_IEEE80211_FH2	4	
#define	IFM_IEEE80211_DS2	5	
#define	IFM_IEEE80211_DS5	6	
#define	IFM_IEEE80211_DS11	7	
#define	IFM_IEEE80211_DS1	8	
#define IFM_IEEE80211_DS22	9	
#define	IFM_IEEE80211_ADHOC	0x00000100	

#define	IFM_AUTO	0		
#define	IFM_MANUAL	1		
#define	IFM_NONE	2		

#define IFM_FDX		0x00100000	
#define	IFM_HDX		0x00200000	
#define	IFM_FLOW	0x00400000	
#define IFM_EEE		0x00800000	
#define IFM_FLAG0	0x01000000	
#define IFM_FLAG1	0x02000000	
#define IFM_FLAG2	0x04000000	
#define	IFM_LOOP	0x08000000	

#define	IFM_NMASK	0x000000e0	
#define	IFM_TMASK	0x0000001f	
#define	IFM_IMASK	0xf0000000	
#define	IFM_ISHIFT	28		
#define	IFM_OMASK	0x0000ff00	
#define	IFM_GMASK	0x0ff00000	

#define	IFM_AVALID	0x00000001	
#define	IFM_ACTIVE	0x00000002	

#define	IFM_TYPE(x)         ((x) & IFM_NMASK)
#define	IFM_SUBTYPE(x)      ((x) & IFM_TMASK)
#define IFM_TYPE_OPTIONS(x) ((x) & IFM_OMASK)
#define	IFM_INST(x)         (((x) & IFM_IMASK) >> IFM_ISHIFT)
#define IFM_OPTIONS(x)	((x) & (IFM_OMASK|IFM_GMASK))

#define IFM_INST_MAX	IFM_INST(IFM_IMASK)

#define IFM_MAKEWORD(type, subtype, options, instance)			\
	((type) | (subtype) | (options) | ((instance) << IFM_ISHIFT))

struct ifmedia_description {
	int	ifmt_word;		
	const char *ifmt_string;	
};

#define IFM_TYPE_DESCRIPTIONS {                     \
    { IFM_ETHER,     "Ethernet"   },                \
    { IFM_TOKEN,     "Token ring" },                \
    { IFM_FDDI,      "FDDI"       },                \
    { IFM_IEEE80211, "IEEE802.11" },                \
    { 0, NULL },                                    \
}

#define IFM_SUBTYPE_ETHERNET_DESCRIPTIONS {         \
    { IFM_10_T,     "10baseT/UTP" },                \
    { IFM_10_2,     "10base2/BNC" },                \
    { IFM_10_5,     "10base5/AUI" },                \
    { IFM_100_TX,   "100baseTX"   },                \
    { IFM_100_FX,   "100baseFX"   },                \
    { IFM_100_T4,   "100baseT4"   },                \
    { IFM_100_VG,   "100baseVG"   },                \
    { IFM_100_T2,   "100baseT2"   },                \
    { IFM_1000_SX,  "1000baseSX"  },                \
    { IFM_10_STP,   "10baseSTP"   },                \
    { IFM_10_FL,    "10baseFL"    },                \
    { IFM_1000_LX,  "1000baseLX"  },                \
    { IFM_1000_CX,  "1000baseCX"  },                \
    { IFM_1000_T,   "1000baseT"   },                \
    { IFM_HPNA_1,   "HomePNA1"    },                \
    { IFM_10G_SR,   "10GbaseSR"   },                \
    { IFM_10G_LR,   "10GbaseLR"   },                \
    { IFM_10G_CX4,  "10GbaseCX4"  },                \
    { IFM_10G_T,    "10GbaseT"    },                \
    { 0, NULL },                                    \
}

#define IFM_SUBTYPE_ETHERNET_ALIASES {              \
    { IFM_10_T,     "UTP"    },                     \
    { IFM_10_T,     "10UTP"  },                     \
    { IFM_10_2,     "BNC"    },                     \
    { IFM_10_2,     "10BNC"  },                     \
    { IFM_10_5,     "AUI"    },                     \
    { IFM_10_5,     "10AUI"  },                     \
    { IFM_100_TX,   "100TX"  },                     \
    { IFM_100_FX,   "100FX"  },                     \
    { IFM_100_T4,   "100T4"  },                     \
    { IFM_100_VG,   "100VG"  },                     \
    { IFM_100_T2,   "100T2"  },                     \
    { IFM_1000_SX,  "1000SX" },                     \
    { IFM_10_STP,   "STP"    },                     \
    { IFM_10_STP,   "10STP"  },                     \
    { IFM_10_FL,    "FL"     },                     \
    { IFM_10_FL,    "10FL"   },                     \
    { IFM_1000_LX,  "1000LX" },                     \
    { IFM_1000_CX,  "1000CX" },                     \
    { IFM_1000_T,   "1000T"  },                     \
    { IFM_HPNA_1,   "HPNA1"  },                     \
    { IFM_10G_SR,   "10GSR"  },                     \
    { IFM_10G_LR,   "10GLR"  },                     \
    { IFM_10G_CX4,  "10GCX4" },                     \
    { IFM_10G_T,    "10GT"   },                     \
    { 0, NULL },                                    \
}

#define IFM_SUBTYPE_ETHERNET_OPTION_DESCRIPTIONS {  \
    { 0, NULL },                                    \
}

#define IFM_SUBTYPE_TOKENRING_DESCRIPTIONS {        \
    { IFM_TOK_STP4,  "DB9/4Mbit" },                 \
    { IFM_TOK_STP16, "DB9/16Mbit" },                \
    { IFM_TOK_UTP4,  "UTP/4Mbit" },                 \
    { IFM_TOK_UTP16, "UTP/16Mbit" },                \
    { 0, NULL },                                    \
}

#define IFM_SUBTYPE_TOKENRING_ALIASES {             \
    { IFM_TOK_STP4,  "4STP" },                      \
    { IFM_TOK_STP16, "16STP" },                     \
    { IFM_TOK_UTP4,  "4UTP" },                      \
    { IFM_TOK_UTP16, "16UTP" },                     \
    { 0, NULL },                                    \
}

#define IFM_SUBTYPE_TOKENRING_OPTION_DESCRIPTIONS { \
    { IFM_TOK_ETR,   "EarlyTokenRelease" },         \
    { IFM_TOK_SRCRT, "SourceRouting" },             \
    { IFM_TOK_ALLR,  "AllRoutes" },                 \
    { 0, NULL },                                    \
}

#define IFM_SUBTYPE_FDDI_DESCRIPTIONS {             \
    { IFM_FDDI_SMF, "Single-mode" },                \
    { IFM_FDDI_MMF, "Multi-mode" },                 \
    { IFM_FDDI_UTP, "UTP" },                        \
    { 0, NULL },                                    \
}

#define IFM_SUBTYPE_FDDI_ALIASES {                  \
    { IFM_FDDI_SMF, "SMF" },                        \
    { IFM_FDDI_MMF, "MMF" },                        \
    { IFM_FDDI_UTP, "CDDI" },                       \
    { 0, NULL },                                    \
}

#define IFM_SUBTYPE_FDDI_OPTION_DESCRIPTIONS {      \
    { IFM_FDDI_DA,  "Dual-attach" },                \
    { 0, NULL },                                    \
}

#define IFM_SUBTYPE_IEEE80211_DESCRIPTIONS {        \
    { IFM_IEEE80211_FH1,  "FH1"  },                 \
    { IFM_IEEE80211_FH2,  "FH2"  },                 \
    { IFM_IEEE80211_DS1,  "DS1"  },                 \
    { IFM_IEEE80211_DS2,  "DS2"  },                 \
    { IFM_IEEE80211_DS5,  "DS5"  },                 \
    { IFM_IEEE80211_DS11, "DS11" },                 \
    { IFM_IEEE80211_DS22, "DS22" },                 \
    { 0, NULL },                                    \
}

#define IFM_SUBTYPE_IEEE80211_OPTION_DESCRIPTIONS { \
    { IFM_IEEE80211_ADHOC,  "adhoc" },              \
    { 0, NULL },                                    \
}

#define IFM_SUBTYPE_SHARED_DESCRIPTIONS {           \
    { IFM_AUTO,     "autoselect" },                 \
    { IFM_MANUAL,   "manual" },                     \
    { IFM_NONE,     "none" },                       \
    { 0, NULL },                                    \
}

#define IFM_SUBTYPE_SHARED_ALIASES {                \
    { IFM_AUTO,     "auto" },                       \
    { 0, NULL },                                    \
}

#define IFM_SHARED_OPTION_DESCRIPTIONS {            \
    { IFM_FDX,      "full-duplex" },                \
    { IFM_HDX,      "half-duplex" },                \
    { IFM_FLOW,     "flow-control" },               \
    { IFM_EEE,	    "energy-efficient-ethernet" },  \
    { IFM_FLAG0,    "flag0" },                      \
    { IFM_FLAG1,    "flag1" },                      \
    { IFM_FLAG2,    "flag2" },                      \
    { IFM_LOOP,     "hw-loopback" },                \
    { 0, NULL },                                    \
}

#endif	
