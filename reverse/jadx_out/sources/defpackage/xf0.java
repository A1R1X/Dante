package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class xf0 {
    public final String a;
    public final String b;
    public final String c = "se0316";
    public final String d = "Stable 114.0.5282.21";
    public final String e = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/128.0.0.0 Safari/537.36 OPR/114.0.0.0";

    public xf0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xf0)) {
            return false;
        }
        xf0 xf0Var = (xf0) obj;
        return this.a.equals(xf0Var.a) && this.b.equals(xf0Var.b) && this.c.equals(xf0Var.c) && this.d.equals(xf0Var.d) && this.e.equals(xf0Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + c40.g(c40.g(c40.g(this.a.hashCode() * 31, 961, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OperaApiProfile(id=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", apiAddress=null, clientType=");
        sb.append(this.c);
        sb.append(", clientVersion=");
        sb.append(this.d);
        sb.append(", userAgent=");
        return c40.l(sb, this.e, ')');
    }
}
