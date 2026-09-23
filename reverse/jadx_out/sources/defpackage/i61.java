package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class i61 {
    public final String a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final String g;

    public i61(String str, int i, long j, long j2, long j3, long j4, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = j4;
        this.g = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i61)) {
            return false;
        }
        i61 i61Var = (i61) obj;
        return a40.a(this.a, i61Var.a) && this.b == i61Var.b && this.c == i61Var.c && this.d == i61Var.d && this.e == i61Var.e && this.f == i61Var.f && a40.a(this.g, i61Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + c40.f(c40.f(c40.f(c40.f(c40.e(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata(title=");
        sb.append(this.a);
        sb.append(", updateIntervalHours=");
        sb.append(this.b);
        sb.append(", uploadBytes=");
        sb.append(this.c);
        sb.append(", downloadBytes=");
        sb.append(this.d);
        sb.append(", totalBytes=");
        sb.append(this.e);
        sb.append(", expireAtSeconds=");
        sb.append(this.f);
        sb.append(", webPageUrl=");
        return c40.l(sb, this.g, ')');
    }
}
