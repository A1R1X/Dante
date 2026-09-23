package defpackage;

import androidx.work.OverwritingInputMerger;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class la1 {
    public static final String y = sb.i("WorkSpec");
    public final String a;
    public int b;
    public final String c;
    public final String d;
    public pm e;
    public final pm f;
    public final long g;
    public long h;
    public long i;
    public vj j;
    public final int k;
    public int l;
    public long m;
    public long n;
    public final long o;
    public final long p;
    public boolean q;
    public final int r;
    public final int s;
    public final int t;
    public long u;
    public int v;
    public final int w;
    public String x;

    public /* synthetic */ la1(String str, int i, String str2, String str3, pm pmVar, pm pmVar2, long j, long j2, long j3, vj vjVar, int i2, int i3, long j4, long j5, long j6, long j7, boolean z, int i4, int i5, long j8, int i6, int i7, String str4, int i8) {
        this(str, (i8 & 2) != 0 ? 1 : i, str2, (i8 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3, (i8 & 16) != 0 ? pm.b : pmVar, (i8 & 32) != 0 ? pm.b : pmVar2, (i8 & 64) != 0 ? 0L : j, (i8 & 128) != 0 ? 0L : j2, (i8 & 256) != 0 ? 0L : j3, (i8 & 512) != 0 ? vj.j : vjVar, (i8 & 1024) != 0 ? 0 : i2, (i8 & 2048) != 0 ? 1 : i3, (i8 & 4096) != 0 ? 30000L : j4, (i8 & 8192) != 0 ? -1L : j5, (i8 & 16384) == 0 ? j6 : 0L, (32768 & i8) != 0 ? -1L : j7, (65536 & i8) != 0 ? false : z, (131072 & i8) != 0 ? 1 : i4, (262144 & i8) != 0 ? 0 : i5, 0, (1048576 & i8) != 0 ? Long.MAX_VALUE : j8, (2097152 & i8) != 0 ? 0 : i6, (4194304 & i8) != 0 ? -256 : i7, (i8 & 8388608) != 0 ? null : str4);
    }

    public static la1 b(la1 la1Var, String str, int i, String str2, pm pmVar, int i2, long j, int i3, int i4, long j2, int i5, int i6) {
        String str3 = (i6 & 1) != 0 ? la1Var.a : str;
        int i7 = (i6 & 2) != 0 ? la1Var.b : i;
        String str4 = (i6 & 4) != 0 ? la1Var.c : str2;
        String str5 = la1Var.d;
        pm pmVar2 = (i6 & 16) != 0 ? la1Var.e : pmVar;
        pm pmVar3 = la1Var.f;
        long j3 = la1Var.g;
        long j4 = la1Var.h;
        long j5 = la1Var.i;
        vj vjVar = la1Var.j;
        int i8 = (i6 & 1024) != 0 ? la1Var.k : i2;
        int i9 = la1Var.l;
        long j6 = la1Var.m;
        long j7 = (i6 & 8192) != 0 ? la1Var.n : j;
        long j8 = la1Var.o;
        long j9 = la1Var.p;
        boolean z = la1Var.q;
        int i10 = la1Var.r;
        int i11 = (i6 & 262144) != 0 ? la1Var.s : i3;
        int i12 = (i6 & 524288) != 0 ? la1Var.t : i4;
        long j10 = (i6 & 1048576) != 0 ? la1Var.u : j2;
        int i13 = (i6 & 2097152) != 0 ? la1Var.v : i5;
        int i14 = la1Var.w;
        String str6 = la1Var.x;
        la1Var.getClass();
        str3.getClass();
        if (i7 == 0) {
            throw null;
        }
        str4.getClass();
        str5.getClass();
        pmVar2.getClass();
        pmVar3.getClass();
        vjVar.getClass();
        if (i9 == 0 || i10 == 0) {
            throw null;
        }
        return new la1(str3, i7, str4, str5, pmVar2, pmVar3, j3, j4, j5, vjVar, i8, i9, j6, j7, j8, j9, z, i10, i11, i12, j10, i13, i14, str6);
    }

    public final long a() {
        int i = this.b;
        int i2 = this.k;
        boolean z = i == 1 && i2 > 0;
        int i3 = this.l;
        long j = this.m;
        long j2 = this.n;
        boolean zD = d();
        long j3 = this.i;
        long j4 = this.h;
        long j5 = this.u;
        if (i3 == 0) {
            throw null;
        }
        int i4 = this.s;
        if (j5 != Long.MAX_VALUE && zD) {
            if (i4 != 0) {
                long j6 = j2 + 900000;
                if (j5 < j6) {
                    return j6;
                }
            }
            return j5;
        }
        if (z) {
            long jScalb = i3 == 2 ? j * i2 : (long) Math.scalb(j, i2 - 1);
            if (jScalb > 18000000) {
                jScalb = 18000000;
            }
            return j2 + jScalb;
        }
        long j7 = this.g;
        if (zD) {
            long j8 = i4 == 0 ? j2 + j7 : j2 + j4;
            return (j3 == j4 || i4 != 0) ? j8 : (j4 - j3) + j8;
        }
        if (j2 == -1) {
            return Long.MAX_VALUE;
        }
        return j2 + j7;
    }

    public final boolean c() {
        return !a40.a(vj.j, this.j);
    }

    public final boolean d() {
        return this.h != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof la1)) {
            return false;
        }
        la1 la1Var = (la1) obj;
        return a40.a(this.a, la1Var.a) && this.b == la1Var.b && a40.a(this.c, la1Var.c) && a40.a(this.d, la1Var.d) && a40.a(this.e, la1Var.e) && a40.a(this.f, la1Var.f) && this.g == la1Var.g && this.h == la1Var.h && this.i == la1Var.i && a40.a(this.j, la1Var.j) && this.k == la1Var.k && this.l == la1Var.l && this.m == la1Var.m && this.n == la1Var.n && this.o == la1Var.o && this.p == la1Var.p && this.q == la1Var.q && this.r == la1Var.r && this.s == la1Var.s && this.t == la1Var.t && this.u == la1Var.u && this.v == la1Var.v && this.w == la1Var.w && a40.a(this.x, la1Var.x);
    }

    public final int hashCode() {
        int iE = c40.e(this.w, c40.e(this.v, c40.f(c40.e(this.t, c40.e(this.s, (gg0.u(this.r) + c40.h(c40.f(c40.f(c40.f(c40.f((gg0.u(this.l) + c40.e(this.k, (this.j.hashCode() + c40.f(c40.f(c40.f((this.f.hashCode() + ((this.e.hashCode() + c40.g(c40.g((gg0.u(this.b) + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d)) * 31)) * 31, 31, this.g), 31, this.h), 31, this.i)) * 31, 31)) * 31, 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q)) * 31, 31), 31), 31, this.u), 31), 31);
        String str = this.x;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return c40.l(new StringBuilder("{WorkSpec: "), this.a, '}');
    }

    public la1(String str, int i, String str2, String str3, pm pmVar, pm pmVar2, long j, long j2, long j3, vj vjVar, int i2, int i3, long j4, long j5, long j6, long j7, boolean z, int i4, int i5, int i6, long j8, int i7, int i8, String str4) {
        str.getClass();
        if (i == 0) {
            throw null;
        }
        str2.getClass();
        str3.getClass();
        pmVar.getClass();
        pmVar2.getClass();
        vjVar.getClass();
        if (i3 != 0 && i4 != 0) {
            this.a = str;
            this.b = i;
            this.c = str2;
            this.d = str3;
            this.e = pmVar;
            this.f = pmVar2;
            this.g = j;
            this.h = j2;
            this.i = j3;
            this.j = vjVar;
            this.k = i2;
            this.l = i3;
            this.m = j4;
            this.n = j5;
            this.o = j6;
            this.p = j7;
            this.q = z;
            this.r = i4;
            this.s = i5;
            this.t = i6;
            this.u = j8;
            this.v = i7;
            this.w = i8;
            this.x = str4;
            return;
        }
        throw null;
    }
}
