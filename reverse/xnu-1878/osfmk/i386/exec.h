

#ifndef	_EXEC_
#define	_EXEC_	1

struct exec
{
#ifdef	sun
    unsigned short  a_machtype; 
    unsigned short  a_info;	
#else	
    unsigned long   a_info;	
#endif	
  unsigned long a_text;		
  unsigned long a_data;		
  unsigned long a_bss;		
  unsigned long a_syms;		
  unsigned long a_entry;	
  unsigned long a_trsize;	
  unsigned long a_drsize;	
};

#define OMAGIC 0407

#define NMAGIC 0410

#define ZMAGIC 0413

#ifdef sun

#define M_OLDSUN2	0	
#define M_68010		1	
#define M_68020		2	
#endif 

#endif	
