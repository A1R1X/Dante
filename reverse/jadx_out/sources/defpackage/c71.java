package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class c71 {
    public final g71 a;
    public final Exception b;

    public c71(g71 g71Var, Exception exc, int i) {
        g71Var = (i & 1) != 0 ? null : g71Var;
        exc = (i & 2) != 0 ? null : exc;
        this.a = g71Var;
        this.b = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c71)) {
            return false;
        }
        c71 c71Var = (c71) obj;
        return a40.a(this.a, c71Var.a) && a40.a(this.b, c71Var.b);
    }

    public final int hashCode() {
        g71 g71Var = this.a;
        int iHashCode = (g71Var == null ? 0 : g71Var.hashCode()) * 31;
        Exception exc = this.b;
        return iHashCode + (exc != null ? exc.hashCode() : 0);
    }

    public final String toString() {
        return "DirectRegistrationResult(config=" + this.a + ", lastException=" + this.b + ')';
    }
}
