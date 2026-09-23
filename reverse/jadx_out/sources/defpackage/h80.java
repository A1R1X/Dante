package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class h80 {
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;

    public h80(int i, String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h80)) {
            return false;
        }
        h80 h80Var = (h80) obj;
        return a40.a(this.a, h80Var.a) && this.b == h80Var.b && a40.a(this.c, h80Var.c) && this.d.equals(h80Var.d) && this.e.equals(h80Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + c40.g(c40.g(c40.e(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParsedHttpTarget(host=");
        sb.append(this.a);
        sb.append(", port=");
        sb.append(this.b);
        sb.append(", hostHeader=");
        sb.append(this.c);
        sb.append(", absoluteUrl=");
        sb.append(this.d);
        sb.append(", originForm=");
        return c40.l(sb, this.e, ')');
    }
}
