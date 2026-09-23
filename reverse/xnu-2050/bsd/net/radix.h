

#ifndef _RADIX_H_
#define	_RADIX_H_
#include <sys/appleapiopts.h>

#ifdef PRIVATE

#ifdef MALLOC_DECLARE
MALLOC_DECLARE(M_RTABLE);
#endif

struct radix_node {
	struct	radix_mask *rn_mklist;	
	struct	radix_node *rn_parent;	
	short	rn_bit;			
	char	rn_bmask;		
	u_char	rn_flags;		
#define RNF_NORMAL	1		
#define RNF_ROOT	2		
#define RNF_ACTIVE	4		
	union {
		struct {			
			caddr_t	rn_Key;		
			caddr_t	rn_Mask;	
			struct	radix_node *rn_Dupedkey;
		} rn_leaf;
		struct {			
			int	rn_Off;		
			struct	radix_node *rn_L;
			struct	radix_node *rn_R;
		} rn_node;
	}		rn_u;
#ifdef RN_DEBUG
	int rn_info;
	struct radix_node *rn_twin;
	struct radix_node *rn_ybro;
#endif
};

#define	rn_dupedkey	rn_u.rn_leaf.rn_Dupedkey
#define	rn_key		rn_u.rn_leaf.rn_Key
#define	rn_mask		rn_u.rn_leaf.rn_Mask
#define	rn_offset	rn_u.rn_node.rn_Off
#define	rn_left		rn_u.rn_node.rn_L
#define	rn_right	rn_u.rn_node.rn_R

struct radix_mask {
	short	rm_bit;			
	char	rm_unused;		
	u_char	rm_flags;		
	struct	radix_mask *rm_mklist;	
	union	{
		caddr_t	rmu_mask;		
		struct	radix_node *rmu_leaf;	
	}	rm_rmu;
	int	rm_refs;		
};

#define	rm_mask rm_rmu.rmu_mask
#define	rm_leaf rm_rmu.rmu_leaf		

#define MKGet(m) {\
	if (rn_mkfreelist) {\
		m = rn_mkfreelist; \
		rn_mkfreelist = (m)->rm_mklist; \
	} else \
		R_Malloc(m, struct radix_mask *, sizeof (*(m))); }\

#define MKFree(m) { (m)->rm_mklist = rn_mkfreelist; rn_mkfreelist = (m);}

typedef int walktree_f_t(struct radix_node *, void *);
typedef int rn_matchf_t(struct radix_node *, void *);

struct radix_node_head {
	struct	radix_node *rnh_treetop;
	int	rnh_addrsize;		
	int	rnh_pktsize;		
	struct	radix_node *(*rnh_addaddr)	
		(void *v, void *mask,
		     struct radix_node_head *head, struct radix_node nodes[]);
	struct	radix_node *(*rnh_addpkt)	
		(void *v, void *mask,
		     struct radix_node_head *head, struct radix_node nodes[]);
	struct	radix_node *(*rnh_deladdr)	
		(void *v, void *mask, struct radix_node_head *head);
	struct	radix_node *(*rnh_delpkt)	
		(void *v, void *mask, struct radix_node_head *head);
	struct	radix_node *(*rnh_matchaddr)	
		(void *v, struct radix_node_head *head);
	
	struct	radix_node *(*rnh_matchaddr_args)
		(void *v, struct radix_node_head *head,
		rn_matchf_t *f, void *w);
	struct	radix_node *(*rnh_lookup)	
		(void *v, void *mask, struct radix_node_head *head);
	
	struct	radix_node *(*rnh_lookup_args)
		(void *v, void *mask, struct radix_node_head *head,
		rn_matchf_t *f, void *);
	struct	radix_node *(*rnh_matchpkt)	
		(void *v, struct radix_node_head *head);
	int	(*rnh_walktree)			
		(struct radix_node_head *head, walktree_f_t *f, void *w);
	int	(*rnh_walktree_from)		
		(struct radix_node_head *head, void *a, void *m,
		     walktree_f_t *f, void *w);
	void	(*rnh_close)	
		(struct radix_node *rn, struct radix_node_head *head);
	struct	radix_node rnh_nodes[3];	
	int	rnh_cnt;			
};

#ifndef KERNEL
#define Bcmp(a, b, n) bcmp(((char *)(a)), ((char *)(b)), (n))
#define Bcopy(a, b, n) bcopy(((char *)(a)), ((char *)(b)), (unsigned)(n))
#define Bzero(p, n) bzero((char *)(p), (int)(n));
#define R_Malloc(p, t, n) (p = (t) malloc((unsigned int)(n)))
#define R_Free(p) free((char *)p);
#else
#define Bcmp(a, b, n) bcmp(((caddr_t)(a)), ((caddr_t)(b)), (unsigned)(n))
#define Bcopy(a, b, n) bcopy(((caddr_t)(a)), ((caddr_t)(b)), (unsigned)(n))
#define Bzero(p, n) bzero((caddr_t)(p), (unsigned)(n));
#define R_Malloc(p, t, n) (p = (t) _MALLOC((uint32_t)(n), M_RTABLE, M_WAITOK))
#define R_Free(p) FREE((caddr_t)p, M_RTABLE);
#endif 

void	 rn_init(void) __attribute__((section("__TEXT, initcode")));
int	 rn_inithead(void **, int);
int	 rn_refines(void *, void *);
struct radix_node
	 *rn_addmask(void *, int, int),
	 *rn_addroute(void *, void *, struct radix_node_head *,
			struct radix_node [2]),
	 *rn_delete(void *, void *, struct radix_node_head *),
	 *rn_lookup(void *v_arg, void *m_arg, struct radix_node_head *head),
	 *rn_lookup_args(void *v_arg, void *m_arg, struct radix_node_head *head,
	     rn_matchf_t *, void *),
	 *rn_match(void *, struct radix_node_head *),
	 *rn_match_args(void *, struct radix_node_head *, rn_matchf_t *, void *);

#endif 
#endif 
