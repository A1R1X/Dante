package defpackage;

import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class fb1 {
    public static final String a = sb.i("WorkerWrapper");

    public static final Object a(i70 i70Var, r70 r70Var, mx0 mx0Var) {
        Object obj;
        try {
            int i = 0;
            if (!i70Var.isDone()) {
                mc mcVar = new mc(1, wa.k(mx0Var));
                mcVar.r();
                i70Var.a(new yz0(i70Var, mcVar, i), kp.d);
                mcVar.t(new l00(r70Var, 2, i70Var));
                return mcVar.q();
            }
            while (true) {
                try {
                    obj = i70Var.get();
                    break;
                } catch (InterruptedException unused) {
                    i = 1;
                } catch (Throwable th) {
                    if (i != 0) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (i != 0) {
                Thread.currentThread().interrupt();
            }
            return obj;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            cause.getClass();
            throw cause;
        }
    }
}
