

#ifndef _I386_PAL_HIBERNATE_H
#define _I386_PAL_HIBERNATE_H

#define HIB_MAP_SIZE    (2*I386_LPGBYTES)
#define DEST_COPY_AREA	(4*GB - HIB_MAP_SIZE) 
#define SRC_COPY_AREA	(DEST_COPY_AREA - HIB_MAP_SIZE)
#define COPY_PAGE_AREA	(SRC_COPY_AREA  - HIB_MAP_SIZE)
#define BITMAP_AREA	(COPY_PAGE_AREA - HIB_MAP_SIZE)
#define IMAGE_AREA	(BITMAP_AREA    - HIB_MAP_SIZE)
#define IMAGE2_AREA	(IMAGE_AREA     - HIB_MAP_SIZE)

#define HIB_BASE sectINITPTB
#define HIB_ENTRYPOINT acpi_wake_prot_entry

uintptr_t pal_hib_map(uintptr_t v, uint64_t p);
void hibernateRestorePALState(uint32_t *src);
void pal_hib_patchup(void);
#define PAL_HIBERNATE_MAGIC_1 0xfeedfacedeadbeef 
#define PAL_HIBERNATE_MAGIC_2 0x41b312133714 
#endif 
