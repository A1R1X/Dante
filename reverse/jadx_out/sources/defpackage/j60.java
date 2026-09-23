package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class j60 extends fl implements ao {
    public static final AtomicIntegerFieldUpdater k = AtomicIntegerFieldUpdater.newUpdater(j60.class, "runningWorkers");
    public final fl f;
    public final int g;
    public final /* synthetic */ ao h;
    public final w80 i;
    public final Object j;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public j60(fl flVar, int i) {
        this.f = flVar;
        this.g = i;
        ao aoVar = flVar instanceof ao ? (ao) flVar : null;
        this.h = aoVar == null ? dn.a : aoVar;
        this.i = new w80();
        this.j = new Object();
    }

    @Override // defpackage.fl
    public final void A(bl blVar, Runnable runnable) {
        Runnable runnableC;
        this.i.a(runnable);
        if (k.get(this) >= this.g || !D() || (runnableC = C()) == null) {
            return;
        }
        this.f.A(this, new w1(this, 9, runnableC));
    }

    public final Runnable C() {
        while (true) {
            Runnable runnable = (Runnable) this.i.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.j) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = k;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.i.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean D() {
        synchronized (this.j) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = k;
            if (atomicIntegerFieldUpdater.get(this) >= this.g) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // defpackage.ao
    public final void e(long j, mc mcVar) {
        this.h.e(j, mcVar);
    }

    @Override // defpackage.fl
    public final void z(bl blVar, Runnable runnable) {
        Runnable runnableC;
        this.i.a(runnable);
        if (k.get(this) >= this.g || !D() || (runnableC = C()) == null) {
            return;
        }
        this.f.z(this, new w1(this, 9, runnableC));
    }
}
