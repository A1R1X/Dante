package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class yf0 {
    public final String a;
    public final String b;
    public final xf0 c;
    public final String d;
    public final String e;

    public yf0(String str, String str2, xf0 xf0Var, String str3, String str4) {
        str.getClass();
        xf0Var.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = xf0Var;
        this.d = str3;
        this.e = str4;
    }

    public final xf0 a() {
        return this.c;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yf0)) {
            return false;
        }
        yf0 yf0Var = (yf0) obj;
        return a40.a(this.a, yf0Var.a) && a40.a(this.b, yf0Var.b) && a40.a(this.c, yf0Var.c) && a40.a(this.d, yf0Var.d) && a40.a(this.e, yf0Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.e.hashCode() + c40.g((this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OperaLaunchPlan(fakeSni=");
        sb.append(this.a);
        sb.append(", endpointOverride=");
        sb.append(this.b);
        sb.append(", apiProfile=");
        sb.append(this.c);
        sb.append(", apiRelay=");
        sb.append(this.d);
        sb.append(", apiProxy=");
        return c40.l(sb, this.e, ')');
    }
}
