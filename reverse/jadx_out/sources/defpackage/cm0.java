package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class cm0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final double g;

    public cm0(String str, String str2, String str3, String str4, String str5, int i, double d) {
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
        this.f = i;
        this.g = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cm0)) {
            return false;
        }
        cm0 cm0Var = (cm0) obj;
        return a40.a(this.a, cm0Var.a) && a40.a(this.b, cm0Var.b) && a40.a(this.c, cm0Var.c) && a40.a(this.d, cm0Var.d) && a40.a(this.e, cm0Var.e) && this.f == cm0Var.f && Double.compare(this.g, cm0Var.g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.g) + c40.e(this.f, c40.g(c40.g(c40.g(c40.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31);
    }

    public final String toString() {
        return "Server(name=" + this.a + ", country=" + this.b + ", city=" + this.c + ", entryIp=" + this.d + ", peerPublicKey=" + this.e + ", load=" + this.f + ", score=" + this.g + ')';
    }
}
