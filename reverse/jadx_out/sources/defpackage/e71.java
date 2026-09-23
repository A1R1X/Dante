package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class e71 {
    public final g71 a;
    public final Exception b;
    public final boolean c;
    public final boolean d;

    public e71(g71 g71Var, Exception exc, boolean z, boolean z2, int i) {
        g71Var = (i & 1) != 0 ? null : g71Var;
        exc = (i & 2) != 0 ? null : exc;
        z2 = (i & 8) != 0 ? false : z2;
        this.a = g71Var;
        this.b = exc;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e71)) {
            return false;
        }
        e71 e71Var = (e71) obj;
        return a40.a(this.a, e71Var.a) && a40.a(this.b, e71Var.b) && this.c == e71Var.c && this.d == e71Var.d;
    }

    public final int hashCode() {
        g71 g71Var = this.a;
        int iHashCode = (g71Var == null ? 0 : g71Var.hashCode()) * 31;
        Exception exc = this.b;
        return Boolean.hashCode(this.d) + c40.h((iHashCode + (exc != null ? exc.hashCode() : 0)) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProxyRegistrationResult(config=");
        sb.append(this.a);
        sb.append(", lastException=");
        sb.append(this.b);
        sb.append(", stopManaged=");
        sb.append(this.c);
        sb.append(", blockSignalObserved=");
        return c40.m(sb, this.d, ')');
    }
}
