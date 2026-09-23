

#ifndef _SECURITY_LABEL_H_
#define	_SECURITY_LABEL_H_

#define	MAC_MAX_SLOTS	7

#define	MAC_FLAG_INITIALIZED	0x0000001	

struct label {
	int	l_flags;
	union {
		void	*l_ptr;
		long	 l_long;
	}	l_perpolicy[MAC_MAX_SLOTS];
};

#endif 
