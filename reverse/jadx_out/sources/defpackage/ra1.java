package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ra1 {
    public static final String e = sb.i("WorkTimer");
    public final g81 a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final Object d = new Object();

    public ra1(g81 g81Var) {
        this.a = g81Var;
    }

    public final void a(aa1 aa1Var) {
        synchronized (this.d) {
            try {
                if (((qa1) this.b.remove(aa1Var)) != null) {
                    sb.g().c(e, "Stopping timer for " + aa1Var);
                    this.c.remove(aa1Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
