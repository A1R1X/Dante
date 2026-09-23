

#ifndef _I386_RTCLOCK_PROTOS_H_
#define _I386_RTCLOCK_PROTOS_H_

typedef struct pal_rtc_nanotime pal_rtc_nanotime_t;
extern uint64_t tsc_rebase_abs_time;

extern void	_rtc_nanotime_adjust(
		        uint64_t		tsc_base_delta,
		        pal_rtc_nanotime_t	*dst);

extern uint64_t	_rtc_nanotime_read(
			pal_rtc_nanotime_t	*rntp);

extern uint64_t _rtc_tsc_to_nanoseconds(
			uint64_t    value,
			pal_rtc_nanotime_t	*rntp);

extern void	rtclock_intr(x86_saved_state_t *regs);

typedef struct {
	void	 (*config)(void);
	uint64_t (*set)   (uint64_t, uint64_t);
} rtc_timer_t;
extern rtc_timer_t	*rtc_timer;

extern void		rtc_timer_init(void);

#endif 
