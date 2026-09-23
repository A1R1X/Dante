

#ifndef _IP_DUMMYNET_H
#define _IP_DUMMYNET_H

#include <sys/appleapiopts.h>

#ifdef PRIVATE

typedef u_int64_t dn_key ;      
#define DN_KEY_LT(a,b)     ((int64_t)((a)-(b)) < 0)
#define DN_KEY_LEQ(a,b)    ((int64_t)((a)-(b)) <= 0)
#define DN_KEY_GT(a,b)     ((int64_t)((a)-(b)) > 0)
#define DN_KEY_GEQ(a,b)    ((int64_t)((a)-(b)) >= 0)
#define MAX64(x,y)  (( (int64_t) ( (y)-(x) )) > 0 ) ? (y) : (x)
#define MY_M	16 

#define OFFSET_OF(type, field) ((int)&( ((type *)0)->field) )

#define DN_MAX_HASH_SIZE 65536

struct dn_heap_entry {
    dn_key key ;	
    void *object ;	
} ;

struct dn_heap {
    int size ;
    int elements ;
    int offset ; 
    struct dn_heap_entry *p ;	
} ;

#ifdef KERNEL
#include <netinet/ip_var.h>	

struct dn_pkt_tag {
    struct ip_fw *rule;		
    int dn_dir;			
#define DN_TO_IP_OUT	1
#define DN_TO_IP_IN	2
#define DN_TO_BDG_FWD	3

    dn_key output_time;		
    struct ifnet *ifp;		
    struct sockaddr_in dn_dst ;
    struct route ro;		
    int flags ;			
    struct ip_out_args ipoa;	
};
#else
struct dn_pkt;
#endif 

struct dn_flow_queue {
    struct dn_flow_queue *next ;
    struct ipfw_flow_id id ;

    struct mbuf *head, *tail ;	
    u_int len ;
    u_int len_bytes ;
    u_int32_t numbytes ;		

    u_int64_t tot_pkts ;	
    u_int64_t tot_bytes ;
    u_int32_t drops ;

    int hash_slot ;		

    
    int avg ;                   
    int count ;                 
    int random ;                
    u_int32_t q_time ;          

    
    struct dn_flow_set *fs ;	
    int heap_pos ;		
    dn_key sched_time ;		

    dn_key S,F ;		
    

} ;

struct dn_flow_set {
    SLIST_ENTRY(dn_flow_set)	next;	

    u_short fs_nr ;             
    u_short flags_fs;
#define DN_HAVE_FLOW_MASK	0x0001
#define DN_IS_RED		0x0002
#define DN_IS_GENTLE_RED	0x0004
#define DN_QSIZE_IS_BYTES	0x0008	
#define DN_NOERROR		0x0010	
#define DN_IS_PIPE		0x4000
#define DN_IS_QUEUE		0x8000

    struct dn_pipe *pipe ;	
    u_short parent_nr ;		

    int weight ;		
    int qsize ;			
    int plr ;			

    struct ipfw_flow_id flow_mask ;

    
    int rq_size ;		
    int rq_elements ;		
    struct dn_flow_queue **rq;	

    u_int32_t last_expired ;	
    int backlogged ;		

        
#define SCALE_RED               16
#define SCALE(x)                ( (x) << SCALE_RED )
#define SCALE_VAL(x)            ( (x) >> SCALE_RED )
#define SCALE_MUL(x,y)          ( ( (x) * (y) ) >> SCALE_RED )
    int w_q ;			
    int max_th ;		
    int min_th ;		
    int max_p ;			
    u_int c_1 ;			
    u_int c_2 ;			
    u_int c_3 ;			
    u_int c_4 ;			
    u_int * w_q_lookup ;	
    u_int lookup_depth ;	
    int lookup_step ;		
    int lookup_weight ;		
    int avg_pkt_size ;		
    int max_pkt_size ;		
} ;

SLIST_HEAD(dn_flow_set_head, dn_flow_set);

struct dn_pipe {		
    SLIST_ENTRY(dn_pipe)	next;	

    int	pipe_nr ;		
    int bandwidth;		
    int	delay ;			

    struct	mbuf *head, *tail ;	

    
    struct dn_heap scheduler_heap ; 
    struct dn_heap not_eligible_heap; 
    struct dn_heap idle_heap ; 

    dn_key V ;			
    int sum;			
    int numbytes;		

    dn_key sched_time ;		

    

    char if_name[IFNAMSIZ];
    struct ifnet *ifp ;
    int ready ; 

    struct dn_flow_set fs ; 
};

SLIST_HEAD(dn_pipe_head, dn_pipe);

#ifdef KERNEL

void ip_dn_init(void); 

typedef	int ip_dn_ctl_t(struct sockopt *); 
typedef	void ip_dn_ruledel_t(void *); 
typedef	int ip_dn_io_t(struct mbuf *m, int pipe_nr, int dir,
	struct ip_fw_args *fwa);
extern	ip_dn_ctl_t *ip_dn_ctl_ptr;
extern	ip_dn_ruledel_t *ip_dn_ruledel_ptr;
extern	ip_dn_io_t *ip_dn_io_ptr;
#define	DUMMYNET_LOADED	(ip_dn_io_ptr != NULL)

#pragma pack(4)

struct dn_heap_32 {
    int size ;
    int elements ;
    int offset ; 
    user32_addr_t p ;	
} ;

struct dn_flow_queue_32 {
    user32_addr_t next ;
    struct ipfw_flow_id id ;

    user32_addr_t head, tail ;	
    u_int len ;
    u_int len_bytes ;
    u_int32_t numbytes ;	

    u_int64_t tot_pkts ;	
    u_int64_t tot_bytes ;
    u_int32_t drops ;

    int hash_slot ;			

    
    int avg ;                   
    int count ;                 
    int random ;                
    u_int32_t q_time ;          

    
    user32_addr_t fs ;	
    int heap_pos ;		
    dn_key sched_time ;		

    dn_key S,F ;		
    

} ;

struct dn_flow_set_32 {
    user32_addr_t	next; 
	
    u_short fs_nr ;             	
    u_short flags_fs;
#define DN_HAVE_FLOW_MASK	0x0001
#define DN_IS_RED		0x0002
#define DN_IS_GENTLE_RED	0x0004
#define DN_QSIZE_IS_BYTES	0x0008	
#define DN_NOERROR		0x0010		
#define DN_IS_PIPE		0x4000
#define DN_IS_QUEUE		0x8000
	
    user32_addr_t pipe ;	
    u_short parent_nr ;		
	
    int weight ;		
    int qsize ;			
    int plr ;			
	
    struct ipfw_flow_id flow_mask ;
	
    
    int rq_size ;		
    int rq_elements ;	
    user32_addr_t rq;	
	
    u_int32_t last_expired ;	
    int backlogged ;			
	
	
#define SCALE_RED               16
#define SCALE(x)                ( (x) << SCALE_RED )
#define SCALE_VAL(x)            ( (x) >> SCALE_RED )
#define SCALE_MUL(x,y)          ( ( (x) * (y) ) >> SCALE_RED )
    int w_q ;			
    int max_th ;		
    int min_th ;		
    int max_p ;			
    u_int c_1 ;			
    u_int c_2 ;			
    u_int c_3 ;			
    u_int c_4 ;			
    user32_addr_t w_q_lookup ;	
    u_int lookup_depth ;	
    int lookup_step ;		
    int lookup_weight ;		
    int avg_pkt_size ;		
    int max_pkt_size ;		
} ;

struct dn_pipe_32 {		
    user32_addr_t	next ;
	
    int	pipe_nr ;		
    int bandwidth;		
    int	delay ;			
	
    user32_addr_t head, tail ;	
	
    
    struct dn_heap_32 scheduler_heap ; 
    struct dn_heap_32 not_eligible_heap; 
    struct dn_heap_32 idle_heap ; 
	
    dn_key V ;			
    int sum;			
    int numbytes;		
	
    dn_key sched_time ;	
	
    

    char if_name[IFNAMSIZ];
    user32_addr_t ifp ;
    int ready ; 		
	
    struct dn_flow_set_32 fs ; 
};
#pragma pack()

struct dn_heap_64 {
    int size ;
    int elements ;
    int offset ; 
    user64_addr_t p ;	
} ;

struct dn_flow_queue_64 {
    user64_addr_t next ;
    struct ipfw_flow_id id ;

    user64_addr_t head, tail ;	
    u_int len ;
    u_int len_bytes ;
    u_int32_t numbytes ;		

    u_int64_t tot_pkts ;		
    u_int64_t tot_bytes ;
    u_int32_t drops ;

    int hash_slot ;				

    
    int avg ;                   
    int count ;                 
    int random ;                
    u_int32_t q_time ;          

    
    user64_addr_t fs ;			
    int heap_pos ;				
    dn_key sched_time ;			

    dn_key S,F ;				
    

} ;

struct dn_flow_set_64 {
    user64_addr_t next; 		
	
    u_short fs_nr ;             
    u_short flags_fs;
#define DN_HAVE_FLOW_MASK	0x0001
#define DN_IS_RED		0x0002
#define DN_IS_GENTLE_RED	0x0004
#define DN_QSIZE_IS_BYTES	0x0008	
#define DN_NOERROR		0x0010		
#define DN_IS_PIPE		0x4000
#define DN_IS_QUEUE		0x8000
	
    user64_addr_t pipe ;	
    u_short parent_nr ;		
	
    int weight ;		
    int qsize ;			
    int plr ;			
	
    struct ipfw_flow_id flow_mask ;
	
    
    int rq_size ;		
    int rq_elements ;	
    user64_addr_t rq;	
	
    u_int32_t last_expired ;	
    int backlogged ;			
	
	
#define SCALE_RED               16
#define SCALE(x)                ( (x) << SCALE_RED )
#define SCALE_VAL(x)            ( (x) >> SCALE_RED )
#define SCALE_MUL(x,y)          ( ( (x) * (y) ) >> SCALE_RED )
    int w_q ;			
    int max_th ;		
    int min_th ;		
    int max_p ;			
    u_int c_1 ;			
    u_int c_2 ;			
    u_int c_3 ;			
    u_int c_4 ;			
    user64_addr_t w_q_lookup ;	
    u_int lookup_depth ;	
    int lookup_step ;		
    int lookup_weight ;		
    int avg_pkt_size ;		
    int max_pkt_size ;		
} ;

struct dn_pipe_64 {		
    user64_addr_t	next ;
	
    int	pipe_nr ;		
    int bandwidth;		
    int	delay ;			
	
    user64_addr_t head, tail ;	
	
    
    struct dn_heap_64 scheduler_heap ; 		
    struct dn_heap_64 not_eligible_heap;	
    struct dn_heap_64 idle_heap ; 			
	
    dn_key V ;			
    int sum;			
    int numbytes;		
	
    dn_key sched_time ;	
	
    

    char if_name[IFNAMSIZ];
    user64_addr_t ifp ;
    int ready ; 
	
    struct dn_flow_set_64 fs ; 
};

static __inline struct ip_fw *
ip_dn_claim_rule(struct mbuf *m)
{
	struct m_tag *mtag = m_tag_locate(m, KERNEL_MODULE_TAG_ID,
									  KERNEL_TAG_TYPE_DUMMYNET, NULL);
	if (mtag != NULL) {
		mtag->m_tag_type = KERNEL_TAG_TYPE_NONE;
		return (((struct dn_pkt_tag *)(mtag+1))->rule);
	} else
		return (NULL);
}
#endif 

#endif 
#endif 
