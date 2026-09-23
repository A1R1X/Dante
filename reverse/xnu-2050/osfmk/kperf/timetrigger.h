

extern void kperf_timer_reprogram(void);
extern void kperf_timer_reprogram_all(void);

#define TIMER_REPROGRAM (0)
#define TIMER_STOP (1)

extern unsigned kperf_timer_get_count(void);
extern int kperf_timer_set_count(unsigned count);

extern int kperf_timer_get_period( unsigned timer, uint64_t *period );
extern int kperf_timer_set_period( unsigned timer, uint64_t period );

extern int kperf_timer_go(void);
extern int kperf_timer_stop(void);

extern unsigned kperf_timer_get_petid(void);
extern int kperf_timer_set_petid(unsigned count);

extern int kperf_timer_pet_set( unsigned timer );
