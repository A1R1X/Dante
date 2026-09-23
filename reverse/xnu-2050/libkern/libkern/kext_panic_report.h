

#ifndef	_KEXT_PANIC_REPORT_H_
#define	_KEXT_PANIC_REPORT_H_

#include <sys/cdefs.h>

__BEGIN_DECLS

typedef struct subs_entry_t {
    const char * substring;
    char         substitute;
} subs_entry_t;

subs_entry_t kext_identifier_prefix_subs[] = {
    { "com.apple.driver.",   '>' },
    { "com.apple.iokit.",    '|' },
    { "com.apple.security.", '$' },
    { "com.apple.",          '@' },

    { (char *)0,             '\0' }
};

subs_entry_t kext_identifier_substring_subs[] = {
    { "AppleUSB",   'U' },
    { "Apple",      'A' },
    { "Family",     'F' },
    { "Storage",    'S' },
    { "Controller", 'C' },
    { "Bluetooth",  'B' },
    { "Intel",      'I' },
    
    
    { "Profile",    'P' },
    { "Action",     'a' },   

    { (char *)0,    '\0' }
};

__END_DECLS
#endif 
