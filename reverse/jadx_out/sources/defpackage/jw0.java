package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class jw0 implements Runnable {
    public final kl0 d;
    public final iw0 e;
    public final boolean f;
    public final int g;

    public jw0(kl0 kl0Var, iw0 iw0Var, boolean z, int i) {
        kl0Var.getClass();
        iw0Var.getClass();
        this.d = kl0Var;
        this.e = iw0Var;
        this.f = z;
        this.g = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zD;
        eb1 eb1VarB;
        boolean z = this.f;
        kl0 kl0Var = this.d;
        iw0 iw0Var = this.e;
        if (z) {
            int i = this.g;
            kl0Var.getClass();
            String str = iw0Var.a.a;
            synchronized (kl0Var.k) {
                eb1VarB = kl0Var.b(str);
            }
            zD = kl0.d(str, eb1VarB, i);
        } else {
            int i2 = this.g;
            kl0Var.getClass();
            String str2 = iw0Var.a.a;
            synchronized (kl0Var.k) {
                try {
                    if (kl0Var.f.get(str2) != null) {
                        sb.g().c(kl0.l, "Ignored stopWork. WorkerWrapper " + str2 + " is in foreground");
                    } else {
                        Set set = (Set) kl0Var.h.get(str2);
                        if (set != null && set.contains(iw0Var)) {
                            zD = kl0.d(str2, kl0Var.b(str2), i2);
                        }
                    }
                    zD = false;
                } finally {
                }
            }
        }
        sb.g().c(sb.i("StopWorkRunnable"), "StopWorkRunnable for " + this.e.a.a + "; Processor.stopWork = " + zD);
    }
}
