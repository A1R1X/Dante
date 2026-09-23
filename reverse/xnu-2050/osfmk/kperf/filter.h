

struct kperf_context;

extern void kperf_filter_init(void);
extern int kperf_filter_should_sample(struct kperf_context *context);

extern int kperf_filter_on_pid(void);
extern void kperf_filter_pid_list( int *outcount, int **outv );
extern void kperf_filter_free_pid_list( int *incount, int **inv );

extern int pid_list[];
