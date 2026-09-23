

#ifndef	_I386_FP_SAVE_H_
#define	_I386_FP_SAVE_H_

#ifdef  MACH_KERNEL_PRIVATE

struct 	x86_fx_thread_state {
	unsigned short  fx_control;     
	unsigned short  fx_status;      
	unsigned char  	fx_tag;         
	unsigned char	fx_bbz1;	
	unsigned short  fx_opcode;
	unsigned int    fx_eip;         
	unsigned short  fx_cs;          
	unsigned short  fx_bbz2;	 
	unsigned int    fx_dp;          
	unsigned short  fx_ds;          
	unsigned short  fx_bbz3;	
	unsigned int  	fx_MXCSR;
	unsigned int  	fx_MXCSR_MASK;
	unsigned short  fx_reg_word[8][8];      
	unsigned short  fx_XMM_reg[8][16];	
                                                

	unsigned char 	fx_reserved[16*5];	

	unsigned int	fp_valid;
	unsigned int	fp_save_layout;
	unsigned char	fx_pad[8];
}__attribute__ ((packed));

struct x86_avx_thread_state {
	unsigned short  fx_control;     
	unsigned short  fx_status;      
	unsigned char  	fx_tag;         
	unsigned char	fx_bbz1;	
	unsigned short  fx_opcode;
	unsigned int    fx_eip;         
	unsigned short  fx_cs;          
	unsigned short  fx_bbz2;	
	unsigned int    fx_dp;          
	unsigned short  fx_ds;          
	unsigned short  fx_bbz3;	
	unsigned int  	fx_MXCSR;
	unsigned int  	fx_MXCSR_MASK;
	unsigned short  fx_reg_word[8][8];      
	unsigned short  fx_XMM_reg[8][16];	
                                                
	unsigned char 	fx_reserved[16*5];	
	unsigned int	fp_valid;
	unsigned int	fp_save_layout;
	unsigned char	fx_pad[8];

	struct	xsave_header {			
		uint64_t xsbv;
		char	xhrsvd[56];
	}_xh;

	unsigned int	x_YMMH_reg[4][16];	
}__attribute__ ((packed));

#endif 

#define	FPC_IE		0x0001		

#define FPC_IM		FPC_IE
#define	FPC_DE		0x0002		

#define FPC_DM		FPC_DE
#define	FPC_ZE		0x0004		
#define FPC_ZM		FPC_ZE
#define	FPC_OE		0x0008		
#define FPC_OM		FPC_OE
#define	FPC_UE		0x0010		
#define	FPC_PE		0x0020		
#define	FPC_PC		0x0300		
#define	FPC_PC_24	0x0000			
#define	FPC_PC_53	0x0200			
#define	FPC_PC_64	0x0300			
#define	FPC_RC		0x0c00		
#define	FPC_RC_RN	0x0000			
#define	FPC_RC_RD	0x0400			
#define	FPC_RC_RU	0x0800			
#define	FPC_RC_CHOP	0x0c00			
#define	FPC_IC		0x1000		
#define	FPC_IC_PROJ	0x0000			
#define	FPC_IC_AFF	0x1000			

#define	FPS_IE		0x0001		
#define	FPS_DE		0x0002		
#define	FPS_ZE		0x0004		
#define	FPS_OE		0x0008		
#define	FPS_UE		0x0010		
#define	FPS_PE		0x0020		
#define	FPS_SF		0x0040		
#define	FPS_ES		0x0080		
#define	FPS_C0		0x0100		
#define	FPS_C1		0x0200		
#define	FPS_C2		0x0400		
#define	FPS_TOS		0x3800		
#define	FPS_TOS_SHIFT	11
#define	FPS_C3		0x4000		
#define	FPS_BUSY	0x8000		

#define	FP_NO		0		
#define	FP_SOFT		1		
#define	FP_287		2		
#define	FP_387		3		
#define FP_FXSR		4		

#endif	
