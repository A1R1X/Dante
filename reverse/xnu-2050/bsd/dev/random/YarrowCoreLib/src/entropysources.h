

#ifndef __YARROW_ENTROPY_SOURCES_H__
#define __YARROW_ENTROPY_SOURCES_H__

#if		defined(macintosh) || defined(__APPLE__)

enum entropy_sources {
	ENTROPY_SOURCES = 0
};
#else
enum entropy_sources {
	KEYTIMESOURCE = 0,
	MOUSETIMESOURCE,
	MOUSEMOVESOURCE,
	SLOWPOLLSOURCE,
	ENTROPY_SOURCES,	
	MSG_CLOSE_PIPE		
};
#endif

#endif
