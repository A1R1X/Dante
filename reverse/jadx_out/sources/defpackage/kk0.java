package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class kk0 {
    public final String a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final long g;
    public final long h;
    public final int i;
    public final int j;
    public final double k;

    public kk0(String str, String str2, int i, String str3, String str4, String str5, long j, long j2, int i2, int i3, double d) {
        str.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = j;
        this.h = j2;
        this.i = i2;
        this.j = i3;
        this.k = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kk0)) {
            return false;
        }
        kk0 kk0Var = (kk0) obj;
        return a40.a(this.a, kk0Var.a) && this.b.equals(kk0Var.b) && this.c == kk0Var.c && this.d.equals(kk0Var.d) && this.e.equals(kk0Var.e) && a40.a(this.f, kk0Var.f) && this.g == kk0Var.g && this.h == kk0Var.h && this.i == kk0Var.i && this.j == kk0Var.j && Double.compare(this.k, kk0Var.k) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.k) + c40.e(this.j, c40.e(this.i, c40.f(c40.f(c40.g(c40.g(c40.g(c40.e(this.c, c40.g(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31), 31);
    }

    public final String toString() {
        return "WarpQualityDiagnosticEntry(mode=" + this.a + ", host=" + this.b + ", port=" + this.c + ", endpointSource=" + this.d + ", sni=" + this.e + ", outcome=" + this.f + ", attemptDurationMs=" + this.g + ", stableDurationMs=" + this.h + ", probeCount=" + this.i + ", pingSuccesses=" + this.j + ", avgPingMs=" + this.k + ')';
    }
}
