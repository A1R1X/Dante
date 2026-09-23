package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class bs0 extends th implements xd0 {
    public static final AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(bs0.class, "cleanedAndPointers");
    private volatile int cleanedAndPointers;
    public final long f;

    public bs0(long j, pd pdVar, int i) {
        super(pdVar);
        this.f = j;
        this.cleanedAndPointers = i << 16;
    }

    @Override // defpackage.th
    public final boolean c() {
        return g.get(this) == f() && b() != null;
    }

    public final boolean e() {
        return g.addAndGet(this, -65536) == f() && b() != null;
    }

    public abstract int f();

    public abstract void g(int i, bl blVar);

    public final void h() {
        if (g.incrementAndGet(this) == nb.b) {
            d();
        }
    }

    public final boolean i() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        do {
            atomicIntegerFieldUpdater = g;
            i = atomicIntegerFieldUpdater.get(this);
            if (i == f() && b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 65536 + i));
        return true;
    }
}
