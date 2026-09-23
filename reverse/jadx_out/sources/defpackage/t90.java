package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class t90 {
    public final String a;
    public final String b;

    public t90(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t90)) {
            return false;
        }
        t90 t90Var = (t90) obj;
        return this.a.equals(t90Var.a) && this.b.equals(t90Var.b);
    }

    public final int hashCode() {
        return c40.g(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TraceInfo(ip=");
        sb.append(this.a);
        sb.append(", country=");
        return gg0.i(sb, this.b, ", colo=)");
    }
}
