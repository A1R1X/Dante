package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class lf {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final double g;
    public final double h;
    public final long i;
    public final long j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final String q;

    public lf(int i, int i2, int i3, int i4, int i5, int i6, double d, double d2, long j, long j2, int i7, int i8, int i9, int i10, int i11, int i12, String str) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = d;
        this.h = d2;
        this.i = j;
        this.j = j2;
        this.k = i7;
        this.l = i8;
        this.m = i9;
        this.n = i10;
        this.o = i11;
        this.p = i12;
        this.q = str;
    }

    public static lf a(lf lfVar, int i, int i2, int i3, int i4, int i5, int i6, double d, double d2, long j, long j2, int i7, int i8, int i9, int i10, int i11, int i12, String str, int i13) {
        int i14 = (i13 & 2) != 0 ? lfVar.b : i2;
        int i15 = (i13 & 4) != 0 ? lfVar.c : i3;
        int i16 = (i13 & 8) != 0 ? lfVar.d : i4;
        int i17 = (i13 & 16) != 0 ? lfVar.e : i5;
        double d3 = (i13 & 64) != 0 ? lfVar.g : d;
        double d4 = (i13 & 128) != 0 ? lfVar.h : d2;
        long j3 = (i13 & 256) != 0 ? lfVar.i : j;
        long j4 = (i13 & 512) != 0 ? lfVar.j : j2;
        int i18 = (i13 & 1024) != 0 ? lfVar.k : i7;
        int i19 = (i13 & 2048) != 0 ? lfVar.l : i8;
        int i20 = (i13 & 4096) != 0 ? lfVar.m : i9;
        int i21 = (i13 & 8192) != 0 ? lfVar.n : i10;
        int i22 = (i13 & 16384) != 0 ? lfVar.o : i11;
        int i23 = (32768 & i13) != 0 ? lfVar.p : i12;
        String str2 = (i13 & 65536) != 0 ? lfVar.q : str;
        str2.getClass();
        return new lf(i, i14, i15, i16, i17, i6, d3, d4, j3, j4, i18, i19, i20, i21, i22, i23, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lf)) {
            return false;
        }
        lf lfVar = (lf) obj;
        return this.a == lfVar.a && this.b == lfVar.b && this.c == lfVar.c && this.d == lfVar.d && this.e == lfVar.e && this.f == lfVar.f && Double.compare(this.g, lfVar.g) == 0 && Double.compare(this.h, lfVar.h) == 0 && this.i == lfVar.i && this.j == lfVar.j && this.k == lfVar.k && this.l == lfVar.l && this.m == lfVar.m && this.n == lfVar.n && this.o == lfVar.o && this.p == lfVar.p && a40.a(this.q, lfVar.q);
    }

    public final int hashCode() {
        return this.q.hashCode() + c40.e(this.p, c40.e(this.o, c40.e(this.n, c40.e(this.m, c40.e(this.l, c40.e(this.k, c40.f(c40.f((Double.hashCode(this.h) + ((Double.hashCode(this.g) + c40.e(this.f, c40.e(this.e, c40.e(this.d, c40.e(this.c, c40.e(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31)) * 31)) * 31, 31, this.i), 31, this.j), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StrategyStats(attempts=");
        sb.append(this.a);
        sb.append(", successes=");
        sb.append(this.b);
        sb.append(", stableSuccesses=");
        sb.append(this.c);
        sb.append(", handshakes=");
        sb.append(this.d);
        sb.append(", failures=");
        sb.append(this.e);
        sb.append(", consecutiveFailures=");
        sb.append(this.f);
        sb.append(", avgSuccessMs=");
        sb.append(this.g);
        sb.append(", avgStableMs=");
        sb.append(this.h);
        sb.append(", lastSuccessAt=");
        sb.append(this.i);
        sb.append(", lastFailureAt=");
        sb.append(this.j);
        sb.append(", validatedNoTrafficFailures=");
        sb.append(this.k);
        sb.append(", controlPlaneOnlyFailures=");
        sb.append(this.l);
        sb.append(", noInboundAfterHandshakeFailures=");
        sb.append(this.m);
        sb.append(", noTrafficFailures=");
        sb.append(this.n);
        sb.append(", engineCrashFailures=");
        sb.append(this.o);
        sb.append(", underlyingLossFailures=");
        sb.append(this.p);
        sb.append(", lastFailureReason=");
        return c40.l(sb, this.q, ')');
    }

    public /* synthetic */ lf() {
        this(0, 0, 0, 0, 0, 0, 0.0d, 0.0d, 0L, 0L, 0, 0, 0, 0, 0, 0, "");
    }
}
