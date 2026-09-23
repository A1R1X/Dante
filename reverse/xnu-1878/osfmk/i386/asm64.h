

#define	ENTER_64BIT_MODE()			\
	.code32					;\
	.byte   0xea		;\
	.long   1f				;\
	.word   KERNEL64_CS			;\
        .code64					;\
1:

#define	ENTER_UBERSPACE()			\
        mov     2f,%rax				;\
        jmp     *%rax				;\
2:      .long   3f				;\
        .long   KERNEL_UBER_BASE_HI32		;\
3:     

#define ENTER_COMPAT_MODE()			\
	ljmp	*(%rip)				;\
	.long	4f				;\
	.word	KERNEL32_CS			;\
	.code32					;\
4:

