

#define	KDP_RRQ	  1			
#define	KDP_WRQ	  2			
#define	KDP_DATA  3			
#define	KDP_ACK	  4			
#define	KDP_ERROR 5			
#define KDP_SEEK  6                     
#define KDP_EOF   7                     
#define KDP_FEATURE_MASK_STRING		"features"

enum	{KDP_FEATURE_LARGE_CRASHDUMPS = 1, KDP_FEATURE_LARGE_PKT_SIZE = 2};
extern	uint32_t	kdp_feature_large_crashdumps, kdp_feature_large_pkt_size;

struct	corehdr {
	short	th_opcode;		
	union {
		unsigned int	tu_block;	
		unsigned int	tu_code;	
		char	tu_rpl[1];	
	} th_u;
	char	th_data[0];		
}__attribute__((packed));

#define	th_block	th_u.tu_block
#define	th_code		th_u.tu_code
#define	th_stuff	th_u.tu_rpl
#define	th_msg		th_data

#define	EUNDEF		0		
#define	ENOTFOUND	1		
#define	EACCESS		2		
#define	ENOSPACE	3		
#define	EBADOP		4		
#define	EBADID		5		
#define	EEXISTS		6		
#define	ENOUSER		7		

#define CORE_REMOTE_PORT 1069 

void kdp_panic_dump (void);
void abort_panic_transfer (void);
void kdp_set_dump_info(const uint32_t flags, const char *file, const char *destip,
                       const char *routerip, const uint32_t port);
void kdp_get_dump_info(uint32_t *flags, char *file, char *destip, char *routerip, 
                       uint32_t *port);

struct corehdr *create_panic_header(unsigned int request, const char *corename, unsigned length, unsigned block);

int 	kdp_send_crashdump_pkt(unsigned int request, char *corename,
				uint64_t length, void *panic_data);

int	kdp_send_crashdump_data(unsigned int request, char *corename,
				int64_t length, caddr_t txstart);

#define KDP_CRASHDUMP_POLL_COUNT (2500)
