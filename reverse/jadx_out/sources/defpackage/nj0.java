package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class nj0 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final boolean i;

    public nj0(String str, String str2, String str3, int i, String str4, String str5, String str6, String str7, boolean z) {
        str2.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nj0)) {
            return false;
        }
        nj0 nj0Var = (nj0) obj;
        return this.a.equals(nj0Var.a) && a40.a(this.b, nj0Var.b) && this.c.equals(nj0Var.c) && this.d == nj0Var.d && this.e.equals(nj0Var.e) && a40.a(this.f, nj0Var.f) && this.g.equals(nj0Var.g) && a40.a(this.h, nj0Var.h) && this.i == nj0Var.i;
    }

    public final int hashCode() {
        int iG = c40.g(c40.g(c40.g(c40.e(this.d, c40.g(c40.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31, this.e), 31, this.f), 31, this.g);
        String str = this.h;
        return Boolean.hashCode(this.i) + ((iG + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActiveWarpQualityTarget(engine=");
        sb.append(this.a);
        sb.append(", mode=");
        sb.append(this.b);
        sb.append(", host=");
        sb.append(this.c);
        sb.append(", port=");
        sb.append(this.d);
        sb.append(", endpointSource=");
        sb.append(this.e);
        sb.append(", rawConfig=");
        sb.append(this.f);
        sb.append(", scope=");
        sb.append(this.g);
        sb.append(", importedConfigHost=");
        sb.append(this.h);
        sb.append(", preferImportedRawIdentity=");
        return c40.m(sb, this.i, ')');
    }
}
