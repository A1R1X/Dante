package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class fn extends uu implements Executor {
    public static final fn f = new fn();
    public static final fl g;

    static {
        fl j60Var = s21.f;
        int i = ay0.a;
        if (64 >= i) {
            i = 64;
        }
        int iN0 = jc1.n0(i, 12, "kotlinx.coroutines.io.parallelism");
        j60Var.getClass();
        if (iN0 < 1) {
            s7.c(c40.k("Expected positive parallelism level, but got ", iN0));
            return;
        }
        if (iN0 < ry0.d) {
            if (iN0 < 1) {
                s7.c(c40.k("Expected positive parallelism level, but got ", iN0));
                return;
            }
            j60Var = new j60(j60Var, iN0);
        }
        g = j60Var;
    }

    @Override // defpackage.fl
    public final void A(bl blVar, Runnable runnable) {
        g.A(blVar, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        z(yt.d, runnable);
    }

    @Override // defpackage.fl
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // defpackage.fl
    public final void z(bl blVar, Runnable runnable) {
        g.z(blVar, runnable);
    }
}
