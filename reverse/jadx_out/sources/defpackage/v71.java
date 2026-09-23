package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class v71 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;

    public v71(String str, String str2, String str3, int i, String str4, String str5) {
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = str4;
        this.f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v71)) {
            return false;
        }
        v71 v71Var = (v71) obj;
        return this.a.equals(v71Var.a) && this.b.equals(v71Var.b) && this.c.equals(v71Var.c) && this.d == v71Var.d && a40.a(this.e, v71Var.e) && this.f.equals(v71Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + c40.g(c40.e(this.d, c40.g(c40.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParsedUserWarpConfig(engine=");
        sb.append(this.a);
        sb.append(", mode=");
        sb.append(this.b);
        sb.append(", host=");
        sb.append(this.c);
        sb.append(", port=");
        sb.append(this.d);
        sb.append(", rawConfig=");
        sb.append(this.e);
        sb.append(", preferredSni=");
        return c40.l(sb, this.f, ')');
    }
}
