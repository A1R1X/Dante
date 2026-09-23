

#ifndef _I386_RTCLOCK_H_
#define _I386_RTCLOCK_H_

#include <i386/pal_rtclock_asm.h>

#if defined(__i386__)

#define NANOTIME							  \
	mov	%gs:CPU_NANOTIME,%edi					; \
	PAL_RTC_NANOTIME_READ_FAST()

#define TIMER_UPDATE(treg,dreg,areg,offset)				       \
	addl	(TIMER_LOW+(offset))(treg),areg		   ; \
	adcl	dreg,(TIMER_HIGH+(offset))(treg)	; \
	movl	areg,(TIMER_LOW+(offset))(treg)		; \
	movl	(TIMER_HIGH+(offset))(treg),dreg	 ; \
	movl	dreg,(TIMER_HIGHCHK+(offset))(treg)	

#define TIMER_EVENT(old,new)						       \
	NANOTIME				       ; \
	movl	%eax,%esi				     ; \
	movl	%edx,%edi				     ; \
	movl	%gs:CPU_ACTIVE_THREAD,%ecx	     ; \
	subl	(old##_TIMER)+TIMER_TSTAMP(%ecx),%eax   	     ; \
	sbbl	(old##_TIMER)+TIMER_TSTAMP+4(%ecx),%edx		     ; \
	TIMER_UPDATE(%ecx,%edx,%eax,old##_TIMER)  	     ; \
	movl	%esi,(new##_TIMER)+TIMER_TSTAMP(%ecx)     ; \
	movl	%edi,(new##_TIMER)+TIMER_TSTAMP+4(%ecx)	  ; \
	leal	(new##_TIMER)(%ecx), %ecx     ; \
	movl	%gs:CPU_PROCESSOR,%ebx		  ; \
	movl	%ecx,THREAD_TIMER(%ebx)			     ; \
	movl	%esi,%eax				     ; \
	movl	%edi,%edx				     ; \
	subl	(old##_STATE)+TIMER_TSTAMP(%ebx),%eax	 	     ; \
	sbbl	(old##_STATE)+TIMER_TSTAMP+4(%ebx),%edx	 	     ; \
	TIMER_UPDATE(%ebx,%edx,%eax,old##_STATE)	     ; \
	leal	(new##_STATE)(%ebx),%ecx	      ; \
	movl	%ecx,CURRENT_STATE(%ebx)		     ; \
	movl	%esi,TIMER_TSTAMP(%ecx)		          ; \
	movl	%edi,TIMER_TSTAMP+4(%ecx)	

#define	TIME_TRAP_UENTRY			TIMER_EVENT(USER,SYSTEM)

#define	TIME_TRAP_UEXIT				TIMER_EVENT(SYSTEM,USER)

#define	TIME_INT_ENTRY							       \
	NANOTIME					     ; \
	movl	%eax,%gs:CPU_INT_EVENT_TIME		     ; \
	movl	%edx,%gs:CPU_INT_EVENT_TIME+4		     ; \
	movl	%eax,%esi				     ; \
	movl	%edx,%edi				     ; \
	movl	%gs:CPU_PROCESSOR,%ebx		  ; \
	movl 	THREAD_TIMER(%ebx),%ecx			     ; \
	subl	TIMER_TSTAMP(%ecx),%eax		   ; \
	sbbl	TIMER_TSTAMP+4(%ecx),%edx	   ; \
	TIMER_UPDATE(%ecx,%edx,%eax,0)			     ; \
	movl	KERNEL_TIMER(%ebx),%ecx		  ; \
	movl	%esi,TIMER_TSTAMP(%ecx)			     ; \
	movl	%edi,TIMER_TSTAMP+4(%ecx)		     ; \
	movl	%esi,%eax				     ; \
	movl	%edi,%edx				     ; \
	movl	CURRENT_STATE(%ebx),%ecx		     ; \
	pushl	%ecx					     ; \
	subl	TIMER_TSTAMP(%ecx),%eax		   ; \
	sbbl	TIMER_TSTAMP+4(%ecx),%edx	   ; \
	TIMER_UPDATE(%ecx,%edx,%eax,0)			     ; \
	leal	IDLE_STATE(%ebx),%eax			     ; \
	cmpl	%eax,%ecx			  ; \
	je	0f					     ; \
	leal	SYSTEM_STATE(%ebx),%ecx			     ; \
	movl	%ecx,CURRENT_STATE(%ebx)		     ; \
0:	movl	%esi,TIMER_TSTAMP(%ecx)			     ; \
	movl	%edi,TIMER_TSTAMP+4(%ecx)	

#define	TIME_INT_EXIT							       \
	NANOTIME				       ; \
	movl	%eax,%gs:CPU_INT_EVENT_TIME		     ; \
	movl	%edx,%gs:CPU_INT_EVENT_TIME+4		     ; \
	movl	%eax,%esi				     ; \
	movl	%edx,%edi				     ; \
	movl	%gs:CPU_PROCESSOR,%ebx		  ; \
	movl	KERNEL_TIMER(%ebx),%ecx		  ; \
	subl	TIMER_TSTAMP(%ecx),%eax		   ; \
	sbbl	TIMER_TSTAMP+4(%ecx),%edx	   ; \
	TIMER_UPDATE(%ecx,%edx,%eax,0)			     ; \
	movl	THREAD_TIMER(%ebx),%ecx			     ; \
	movl	%esi,TIMER_TSTAMP(%ecx)			     ; \
	movl	%edi,TIMER_TSTAMP+4(%ecx)		     ; \
	movl	%esi,%eax				     ; \
	movl	%edi,%edx				     ; \
	movl	CURRENT_STATE(%ebx),%ecx		     ; \
	subl	TIMER_TSTAMP(%ecx),%eax		   ; \
	sbbl	TIMER_TSTAMP+4(%ecx),%edx	   ; \
	TIMER_UPDATE(%ecx,%edx,%eax,0)			     ; \
	popl	%ecx					     ; \
	movl	%ecx,CURRENT_STATE(%ebx)		     ; \
	movl	%esi,TIMER_TSTAMP(%ecx)			     ; \
	movl	%edi,TIMER_TSTAMP+4(%ecx)	

#elif defined(__x86_64__)

#define NANOTIME							       \
	movq	%gs:CPU_NANOTIME,%rdi					     ; \
	PAL_RTC_NANOTIME_READ_FAST()

#define TIMER_UPDATE(treg,reg,offset)					       \
	addq	reg,(offset)+TIMER_ALL(treg)		

#define TIMER_EVENT(old,new)						       \
	NANOTIME				       ; \
	movq	%rax,%rsi				     ; \
	movq	%gs:CPU_ACTIVE_THREAD,%rcx		     ; \
	subq	(old##_TIMER)+TIMER_TSTAMP(%rcx),%rax	; \
	TIMER_UPDATE(%rcx,%rax,old##_TIMER)		     ; \
	leaq	(new##_TIMER)(%rcx),%rcx	     ; \
	movq	%rsi,TIMER_TSTAMP(%rcx)			     ; \
	movq	%gs:CPU_PROCESSOR,%rdx			     ; \
	movq	%rcx,THREAD_TIMER(%rdx)			     ; \
	movq	%rsi,%rax				     ; \
	subq	(old##_STATE)+TIMER_TSTAMP(%rdx),%rax	; \
	TIMER_UPDATE(%rdx,%rax,old##_STATE)		     ; \
	leaq	(new##_STATE)(%rdx),%rcx 	     ; \
	movq	%rcx,CURRENT_STATE(%rdx)		     ; \
	movq	%rsi,TIMER_TSTAMP(%rcx)		

#define	TIME_TRAP_UENTRY	TIMER_EVENT(USER,SYSTEM)

#define	TIME_TRAP_UEXIT		TIMER_EVENT(SYSTEM,USER)

#define	TIME_INT_ENTRY							       \
	NANOTIME					     ; \
	movq	%rax,%gs:CPU_INT_EVENT_TIME		     ; \
	movq	%rax,%rsi				     ; \
	movq	%gs:CPU_PROCESSOR,%rdx			     ; \
	movq 	THREAD_TIMER(%rdx),%rcx			     ; \
	subq	TIMER_TSTAMP(%rcx),%rax			     ; \
	TIMER_UPDATE(%rcx,%rax,0)			     ; \
	movq	KERNEL_TIMER(%rdx),%rcx			     ; \
	movq	%rsi,TIMER_TSTAMP(%rcx)			     ; \
	movq	%rsi,%rax				     ; \
	movq	CURRENT_STATE(%rdx),%rcx		     ; \
	pushq	%rcx					     ; \
	subq	TIMER_TSTAMP(%rcx),%rax			     ; \
	TIMER_UPDATE(%rcx,%rax,0)			     ; \
	leaq	IDLE_STATE(%rdx),%rax			     ; \
	cmpq	%rax,%rcx				     ; \
	je	0f					     ; \
	leaq	SYSTEM_STATE(%rdx),%rcx			     ; \
	movq	%rcx,CURRENT_STATE(%rdx)		     ; \
0:	movq	%rsi,TIMER_TSTAMP(%rcx)		

#define	TIME_INT_EXIT							       \
	NANOTIME					     ; \
	movq	%rax,%gs:CPU_INT_EVENT_TIME		     ; \
	movq	%rax,%rsi				     ; \
	movq	%gs:CPU_PROCESSOR,%rdx			     ; \
	movq	KERNEL_TIMER(%rdx),%rcx			     ; \
	subq	TIMER_TSTAMP(%rcx),%rax		        ; \
	TIMER_UPDATE(%rcx,%rax,0)			     ; \
	movq	THREAD_TIMER(%rdx),%rcx			     ; \
	movq	%rsi,TIMER_TSTAMP(%rcx)			     ; \
	movq	%rsi,%rax				     ; \
	movq	CURRENT_STATE(%rdx),%rcx		     ; \
	subq	TIMER_TSTAMP(%rcx),%rax			     ; \
	TIMER_UPDATE(%rcx,%rax,0)			     ; \
	popq	%rcx					     ; \
	movq	%rcx,CURRENT_STATE(%rdx)		     ; \
	movq	%rsi,TIMER_TSTAMP(%rcx)		

#endif

#define TASK_VTIMER_CHECK(task_reg,thread_reg)				       \
	cmpl	$0,TASK_VTIMERS(task_reg)				     ; \
	jz	1f							     ; \
	orl	$(AST_BSD),%gs:CPU_PENDING_AST		     ; \
	lock								     ; \
	orl	$(AST_BSD),TH_AST(thread_reg)		     ; \
1:									     ; \

#endif 
