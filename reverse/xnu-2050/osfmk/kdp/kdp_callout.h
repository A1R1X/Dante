

typedef enum {
	KDP_EVENT_ENTER,
	KDP_EVENT_EXIT,
	KDP_EVENT_PANICLOG
} kdp_event_t;

typedef void (*kdp_callout_fn_t)(void *arg, kdp_event_t event);

extern void kdp_register_callout(kdp_callout_fn_t fn, void *arg);

