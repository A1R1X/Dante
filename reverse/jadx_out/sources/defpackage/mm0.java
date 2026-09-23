package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class mm0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final int g;
    public final String h;
    public final int i;
    public final String j;
    public final int k;
    public final int l;
    public final int m;
    public final String n;
    public final long o;

    public mm0(String str, String str2, String str3, String str4, int i, String str5, int i2, String str6, int i3, String str7, int i4, int i5, int i6, String str8, long j) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = str5;
        this.g = i2;
        this.h = str6;
        this.i = i3;
        this.j = str7;
        this.k = i4;
        this.l = i5;
        this.m = i6;
        this.n = str8;
        this.o = j;
    }

    public static mm0 a(mm0 mm0Var, int i, String str) {
        String str2 = mm0Var.a;
        String str3 = mm0Var.b;
        String str4 = mm0Var.c;
        String str5 = mm0Var.d;
        int i2 = mm0Var.e;
        String str6 = mm0Var.f;
        int i3 = mm0Var.i;
        String str7 = mm0Var.j;
        int i4 = mm0Var.k;
        int i5 = mm0Var.l;
        int i6 = mm0Var.m;
        String str8 = mm0Var.n;
        long j = mm0Var.o;
        mm0Var.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        return new mm0(str2, str3, str4, str5, i2, str6, i, str, i3, str7, i4, i5, i6, str8, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mm0)) {
            return false;
        }
        mm0 mm0Var = (mm0) obj;
        return a40.a(this.a, mm0Var.a) && a40.a(this.b, mm0Var.b) && a40.a(this.c, mm0Var.c) && a40.a(this.d, mm0Var.d) && this.e == mm0Var.e && a40.a(this.f, mm0Var.f) && this.g == mm0Var.g && this.h.equals(mm0Var.h) && this.i == mm0Var.i && this.j.equals(mm0Var.j) && this.k == mm0Var.k && this.l == mm0Var.l && this.m == mm0Var.m && this.n.equals(mm0Var.n) && this.o == mm0Var.o;
    }

    public final int hashCode() {
        return Long.hashCode(this.o) + c40.g(c40.e(this.m, c40.e(this.l, c40.e(this.k, c40.g(c40.e(this.i, c40.g(c40.e(this.g, c40.g(c40.e(this.e, c40.g(c40.g(c40.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31), 31, this.f), 31), 31, this.h), 31), 31, this.j), 31), 31), 31), 31, this.n);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProtonProfile(serverName=");
        sb.append(this.a);
        sb.append(", country=");
        sb.append(this.b);
        sb.append(", city=");
        sb.append(this.c);
        sb.append(", entryIp=");
        sb.append(this.d);
        sb.append(", port=");
        sb.append(this.e);
        sb.append(", peerPublicKey=");
        sb.append(this.f);
        sb.append(", pingMs=");
        sb.append(this.g);
        sb.append(", pingSource=");
        sb.append(this.h);
        sb.append(", load=");
        sb.append(this.i);
        sb.append(", sni=");
        sb.append(this.j);
        sb.append(", junkCount=");
        sb.append(this.k);
        sb.append(", junkMin=");
        sb.append(this.l);
        sb.append(", junkMax=");
        sb.append(this.m);
        sb.append(", i1=");
        sb.append(this.n);
        sb.append(", createdAt=");
        return gg0.h(sb, this.o, ')');
    }
}
