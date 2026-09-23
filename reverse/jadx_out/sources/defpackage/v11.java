package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class v11 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public v11(String str, String str2, String str3, String str4, String str5, long j) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v11)) {
            return false;
        }
        v11 v11Var = (v11) obj;
        return this.a.equals(v11Var.a) && this.b.equals(v11Var.b) && this.c.equals(v11Var.c) && this.d.equals(v11Var.d) && this.e.equals(v11Var.e) && this.f == v11Var.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + c40.g(c40.g(c40.g(c40.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TunnelUiSnapshot(ipv4=");
        sb.append(this.a);
        sb.append(", ipv6=");
        sb.append(this.b);
        sb.append(", country=");
        sb.append(this.c);
        sb.append(", backend=");
        sb.append(this.d);
        sb.append(", transport=");
        sb.append(this.e);
        sb.append(", observedAt=");
        return gg0.h(sb, this.f, ')');
    }
}
