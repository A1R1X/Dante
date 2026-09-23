package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class uj0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;

    public uj0(String str, String str2, String str3, String str4, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uj0)) {
            return false;
        }
        uj0 uj0Var = (uj0) obj;
        return a40.a(this.a, uj0Var.a) && a40.a(this.b, uj0Var.b) && a40.a(this.c, uj0Var.c) && a40.a(this.d, uj0Var.d) && this.e == uj0Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + c40.g(c40.g(c40.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExitSnapshot(ipv4=");
        sb.append(this.a);
        sb.append(", ipv6=");
        sb.append(this.b);
        sb.append(", country=");
        sb.append(this.c);
        sb.append(", colo=");
        sb.append(this.d);
        sb.append(", measured=");
        return c40.m(sb, this.e, ')');
    }
}
