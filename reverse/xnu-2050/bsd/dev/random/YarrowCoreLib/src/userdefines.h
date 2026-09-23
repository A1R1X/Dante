

#ifndef __YARROW_USER_DEFINES_H__
#define __YARROW_USER_DEFINES_H__

#define STRICT				
#define K 0					
#define THRESHOLD 100		
#define BACKTRACKLIMIT 500	
#define COMPRESSION_ON		
							
#if		!defined(macintosh) && !defined(__APPLE__)
#define WIN_95				
#endif

#ifdef WIN_NT
#define _WIN32_WINNT 0x0400
#endif

#endif	
