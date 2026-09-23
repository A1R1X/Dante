

typedef union {
	kern_return_t		(*args_0)(void);
	kern_return_t		(*args_1)(uint32_t);
	kern_return_t		(*args64_1)(uint64_t);
	kern_return_t		(*args_2)(uint32_t,uint32_t);
	kern_return_t		(*args_3)(uint32_t,uint32_t,uint32_t);
	kern_return_t		(*args_4)(uint32_t,uint32_t,uint32_t,uint32_t);
	kern_return_t		(*args_var)(uint32_t,...);
	int			(*args_bsd_3)(uint32_t *, uint32_t,
					      uint32_t, uint32_t);
} machdep_call_routine_t;

#define MACHDEP_CALL_ROUTINE(func, args)	\
	{ { .args_ ## args = func }, args, 0 }
	
#define MACHDEP_CALL_ROUTINE64(func, args)	\
	{ { .args64_ ## args = func }, args, 0 }

#define MACHDEP_BSD_CALL_ROUTINE(func, args)	\
	{ { .args_bsd_ ## args = func }, args, 1 }

typedef struct {
    machdep_call_routine_t	routine;
    int				nargs;
    int				bsd_style;
} machdep_call_t;

extern const machdep_call_t		machdep_call_table[];
extern const machdep_call_t		machdep_call_table64[];

extern int			machdep_call_count;

extern kern_return_t		thread_fast_set_cthread_self(uint32_t);
extern kern_return_t		thread_fast_set_cthread_self64(uint64_t);
extern kern_return_t		thread_set_user_ldt(uint32_t,uint32_t,uint32_t);

extern int		i386_set_ldt(uint32_t *,uint32_t,uint32_t,uint32_t);
extern int		i386_get_ldt(uint32_t *,uint32_t,uint32_t,uint32_t);

extern void			machdep_syscall(x86_saved_state_t *);
extern void			machdep_syscall64(x86_saved_state_t *);
