package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class g40 extends w40 {
    public static final AtomicIntegerFieldUpdater i = AtomicIntegerFieldUpdater.newUpdater(g40.class, "_invoked");
    private volatile int _invoked;
    public final cz h;

    public g40(cz czVar) {
        this.h = czVar;
    }

    @Override // defpackage.cz
    public final /* bridge */ /* synthetic */ Object h(Object obj) {
        q((Throwable) obj);
        return r21.a;
    }

    @Override // defpackage.y40
    public final void q(Throwable th) {
        if (i.compareAndSet(this, 0, 1)) {
            this.h.h(th);
        }
    }
}
