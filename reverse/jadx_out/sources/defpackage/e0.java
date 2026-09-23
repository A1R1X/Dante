package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class e0 extends z30 {
    @Override // defpackage.z30
    public final void V(f0 f0Var, f0 f0Var2) {
        f0Var.b = f0Var2;
    }

    @Override // defpackage.z30
    public final void W(f0 f0Var, Thread thread) {
        f0Var.a = thread;
    }

    @Override // defpackage.z30
    public final boolean f(g0 g0Var, c0 c0Var, c0 c0Var2) {
        synchronized (g0Var) {
            try {
                if (g0Var.e != c0Var) {
                    return false;
                }
                g0Var.e = c0Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.z30
    public final boolean g(g0 g0Var, Object obj, Object obj2) {
        synchronized (g0Var) {
            try {
                if (g0Var.d != obj) {
                    return false;
                }
                g0Var.d = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.z30
    public final boolean h(g0 g0Var, f0 f0Var, f0 f0Var2) {
        synchronized (g0Var) {
            try {
                if (g0Var.f != f0Var) {
                    return false;
                }
                g0Var.f = f0Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
