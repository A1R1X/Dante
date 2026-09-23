package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class w80 {
    public static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(w80.class, Object.class, "_cur");
    private volatile Object _cur = new y80(8, false);

    public final boolean a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            y80 y80Var = (y80) atomicReferenceFieldUpdater.get(this);
            int iA = y80Var.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                y80 y80VarC = y80Var.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, y80Var, y80VarC) && atomicReferenceFieldUpdater.get(this) == y80Var) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            y80 y80Var = (y80) atomicReferenceFieldUpdater.get(this);
            if (y80Var.b()) {
                return;
            }
            y80 y80VarC = y80Var.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, y80Var, y80VarC) && atomicReferenceFieldUpdater.get(this) == y80Var) {
            }
        }
    }

    public final int c() {
        y80 y80Var = (y80) a.get(this);
        y80Var.getClass();
        long j = y80.f.get(y80Var);
        return 1073741823 & (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j)));
    }

    public final Object d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            y80 y80Var = (y80) atomicReferenceFieldUpdater.get(this);
            Object objD = y80Var.d();
            if (objD != y80.g) {
                return objD;
            }
            y80 y80VarC = y80Var.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, y80Var, y80VarC) && atomicReferenceFieldUpdater.get(this) == y80Var) {
            }
        }
    }
}
