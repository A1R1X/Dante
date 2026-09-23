package defpackage;

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class ry0 {
    public static final String a;
    public static final long b;
    public static final int c;
    public static final int d;
    public static final long e;
    public static final vs f;
    public static final sb g;
    public static final sb h;

    static {
        String property;
        int i = ay0.a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        a = property;
        b = jc1.m0("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i2 = ay0.a;
        if (i2 < 2) {
            i2 = 2;
        }
        c = jc1.n0(i2, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        d = jc1.n0(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        e = TimeUnit.SECONDS.toNanos(jc1.m0("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f = vs.i;
        g = new sb(0, 9);
        h = new sb(1, 9);
    }
}
