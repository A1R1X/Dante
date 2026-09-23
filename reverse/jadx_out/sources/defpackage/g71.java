package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class g71 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;

    public g71(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = str10;
        this.k = str11;
    }

    public final String a() {
        return this.h;
    }

    public final String b() {
        return this.i;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.d;
    }

    public final String e() {
        return this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g71)) {
            return false;
        }
        g71 g71Var = (g71) obj;
        return a40.a(this.a, g71Var.a) && a40.a(this.b, g71Var.b) && a40.a(this.c, g71Var.c) && a40.a(this.d, g71Var.d) && a40.a(this.e, g71Var.e) && a40.a(this.f, g71Var.f) && a40.a(this.g, g71Var.g) && a40.a(this.h, g71Var.h) && a40.a(this.i, g71Var.i) && a40.a(this.j, g71Var.j) && a40.a(this.k, g71Var.k);
    }

    public final String f() {
        return this.f;
    }

    public final int hashCode() {
        int iG = c40.g(c40.g(c40.g(c40.g(c40.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
        String str = this.g;
        int iHashCode = (iG + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.h;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.k;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WarpConfig(privateKey=");
        sb.append(this.a);
        sb.append(", publicKey=");
        sb.append(this.b);
        sb.append(", ipv4=");
        sb.append(this.c);
        sb.append(", ipv6=");
        sb.append(this.d);
        sb.append(", peerPublicKey=");
        sb.append(this.e);
        sb.append(", peerEndpoint=");
        sb.append(this.f);
        sb.append(", reserved=");
        sb.append(this.g);
        sb.append(", accessToken=");
        sb.append(this.h);
        sb.append(", deviceId=");
        sb.append(this.i);
        sb.append(", license=");
        sb.append(this.j);
        sb.append(", masqueConfigJson=");
        return c40.l(sb, this.k, ')');
    }
}
