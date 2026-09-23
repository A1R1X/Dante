package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class rj0 {
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public rj0(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rj0)) {
            return false;
        }
        rj0 rj0Var = (rj0) obj;
        return this.a.equals(rj0Var.a) && this.b.equals(rj0Var.b) && this.c == rj0Var.c && this.d == rj0Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + c40.e(this.c, c40.g(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControlProbeVariant(name=");
        sb.append(this.a);
        sb.append(", i1=");
        sb.append(this.b);
        sb.append(", junk=");
        sb.append(this.c);
        sb.append(", isolate=");
        return c40.m(sb, this.d, ')');
    }
}
