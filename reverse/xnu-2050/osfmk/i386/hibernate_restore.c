

#include <i386/pmap.h>
#include <i386/proc_reg.h>
#include <IOKit/IOHibernatePrivate.h>

#include <i386/pal_hibernate.h>

extern pd_entry_t BootPTD[2048];

uintptr_t 
hibernate_restore_phys_page(uint64_t src, uint64_t dst, uint32_t len, uint32_t procFlags)
{
	(void)procFlags;
	uint64_t * d;
	uint64_t * s;
	uint32_t idx;

	if (src == 0)
		return (uintptr_t)dst;

	d = (uint64_t *)pal_hib_map(DEST_COPY_AREA, dst);
	s = (uint64_t *) (uintptr_t)src;

	for (idx = 0; idx < (len / (uint32_t)sizeof(uint64_t)); idx++) 
		d[idx] = s[idx];

	return (uintptr_t)d;
}
#undef hibprintf

void hibprintf(const char *fmt, ...);

uintptr_t
pal_hib_map(uintptr_t virt, uint64_t phys)
{
    uintptr_t index;

    switch (virt)
    {
	case DEST_COPY_AREA:
	case SRC_COPY_AREA:
	case COPY_PAGE_AREA:
	case BITMAP_AREA:
	case IMAGE_AREA:
	case IMAGE2_AREA:
	    break;
	default:
	    asm("cli;hlt;");
	    break;
    }

    index = (virt >> I386_LPGSHIFT);
    virt += (uintptr_t)(phys & I386_LPGMASK);
    phys  = ((phys & ~((uint64_t)I386_LPGMASK)) | INTEL_PTE_PS  | INTEL_PTE_VALID | INTEL_PTE_WRITE);
    if (phys == BootPTD[index]) return (virt);
    BootPTD[index] = phys;
    invlpg(virt);
    BootPTD[index + 1] = (phys + I386_LPGBYTES);
    invlpg(virt + I386_LPGBYTES);

    return (virt);
}

void hibernateRestorePALState(uint32_t *arg)
{
    (void)arg;
}

void
pal_hib_patchup(void)
{
}
