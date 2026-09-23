package defpackage;

import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class yz0 implements Runnable {
    public final /* synthetic */ int d;
    public final i70 e;
    public final mc f;

    public /* synthetic */ yz0(i70 i70Var, mc mcVar, int i) {
        this.d = i;
        this.e = i70Var;
        this.f = mcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.d;
        mc mcVar = this.f;
        i70 i70Var = this.e;
        switch (i) {
            case 0:
                if (i70Var.isCancelled()) {
                    mcVar.n(null);
                    return;
                }
                boolean z = false;
                while (true) {
                    try {
                        try {
                            Object obj = i70Var.get();
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                            mcVar.f(obj);
                            return;
                        } catch (ExecutionException e) {
                            Throwable cause = e.getCause();
                            cause.getClass();
                            mcVar.f(new rq0(cause));
                            return;
                        }
                    } catch (InterruptedException unused) {
                        z = true;
                    } catch (Throwable th) {
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                }
            default:
                if (i70Var.isCancelled()) {
                    mcVar.n(null);
                    return;
                }
                try {
                    mcVar.f(g0.f(i70Var));
                    return;
                } catch (ExecutionException e2) {
                    Throwable cause2 = e2.getCause();
                    if (cause2 != null) {
                        mcVar.f(new rq0(cause2));
                        return;
                    } else {
                        j50 j50Var = new j50();
                        a40.E(j50Var, a40.class.getName());
                        throw j50Var;
                    }
                }
        }
    }
}
