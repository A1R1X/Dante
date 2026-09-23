package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class p80 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public p80(long j, String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p80)) {
            return false;
        }
        p80 p80Var = (p80) obj;
        return this.a == p80Var.a && a40.a(this.b, p80Var.b) && a40.a(this.c, p80Var.c) && a40.a(this.d, p80Var.d) && a40.a(this.e, p80Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + c40.g(c40.g(c40.g(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocalProxyUnauthorizedAttempt(observedAt=");
        sb.append(this.a);
        sb.append(", protocol=");
        sb.append(this.b);
        sb.append(", packageName=");
        sb.append(this.c);
        sb.append(", appLabel=");
        sb.append(this.d);
        sb.append(", reason=");
        return c40.l(sb, this.e, ')');
    }
}
