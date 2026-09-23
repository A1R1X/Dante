package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class d81 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final long g;

    public d81(String str, String str2, String str3, String str4, String str5, String str6, long j) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d81)) {
            return false;
        }
        d81 d81Var = (d81) obj;
        return a40.a(this.a, d81Var.a) && a40.a(this.b, d81Var.b) && a40.a(this.c, d81Var.c) && a40.a(this.d, d81Var.d) && a40.a(this.e, d81Var.e) && this.f.equals(d81Var.f) && this.g == d81Var.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + c40.g(c40.g(c40.g(c40.g(c40.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Identity(privateKey=");
        sb.append(this.a);
        sb.append(", publicKey=");
        sb.append(this.b);
        sb.append(", ipv4=");
        sb.append(this.c);
        sb.append(", ipv6=");
        sb.append(this.d);
        sb.append(", peerPublicKey=");
        sb.append(this.e);
        sb.append(", reserved=");
        sb.append(this.f);
        sb.append(", createdAt=");
        return gg0.h(sb, this.g, ')');
    }
}
