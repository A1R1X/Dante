package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class bc {
    public Object a;
    public ec b;
    public xp0 c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        ec ecVar = this.b;
        if (ecVar != null) {
            dc dcVar = ecVar.e;
            dcVar.getClass();
            if (obj == null) {
                obj = g0.j;
            }
            if (g0.i.g(dcVar, null, obj)) {
                g0.c(dcVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void b(Throwable th) {
        this.d = true;
        ec ecVar = this.b;
        if (ecVar == null || !ecVar.e.i(th)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        xp0 xp0Var;
        ec ecVar = this.b;
        if (ecVar != null) {
            dc dcVar = ecVar.e;
            if (!dcVar.isDone()) {
                dcVar.i(new a0("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, 1));
            }
        }
        if (this.d || (xp0Var = this.c) == null) {
            return;
        }
        xp0Var.j(null);
    }
}
