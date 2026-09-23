

struct kperf_sample;
struct kperf_context;

#define SAMPLER_TINFO    (1<<0)
#define SAMPLER_TINFOEX  (1<<1)
#define SAMPLER_KSTACK   (1<<2)
#define SAMPLER_USTACK   (1<<3)

extern kern_return_t kperf_sample( struct kperf_sample *sbuf, 
				   struct kperf_context*, 
                                   unsigned actionid,
                                   boolean_t pend_user );

#define SAMPLE_CONTINUE (0)
#define SAMPLE_SHUTDOWN (1)

extern struct kperf_sample* kperf_intr_sample_buffer(void);

extern unsigned kperf_action_get_count(void);
extern int kperf_action_set_count(unsigned count);

extern int kperf_action_set_samplers( unsigned actionid,
                                      uint32_t samplers );
extern int kperf_action_get_samplers( unsigned actionid,
                                      uint32_t *samplers_out );

extern void
kperf_thread_ast_handler( thread_t thread );
