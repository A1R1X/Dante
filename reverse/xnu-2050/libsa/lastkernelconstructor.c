

extern void iokit_post_constructor_init(void);

static void last_kernel_constructor(void) __attribute__ ((constructor,section("__TEXT, initcode")));

static void last_kernel_constructor(void)
{
    iokit_post_constructor_init();
}

__asm__(".zerofill __LAST, __last, _last_kernel_symbol, 0");
