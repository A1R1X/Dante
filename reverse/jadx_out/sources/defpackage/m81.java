package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class m81 {
    public final String A;
    public final List B;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final String g;
    public final long h;
    public final long i;
    public final long j;
    public final int k;
    public final int l;
    public final String m;
    public final boolean n;
    public final boolean o;
    public final int p;
    public final int q;
    public final double r;
    public final long s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final long x;
    public final long y;
    public final long z;

    public /* synthetic */ m81(String str, String str2, String str3, String str4, int i, String str5, String str6, long j, long j2, int i2, int i3, String str7, boolean z, int i4, int i5, double d, long j3, int i6, String str8, List list, int i7) {
        this(str, str2, str3, str4, i, str5, str6, j, j2, 0L, (i7 & 1024) != 0 ? Integer.MAX_VALUE : i2, (i7 & 2048) != 0 ? 1 : i3, (i7 & 4096) != 0 ? "default" : str7, false, (i7 & 16384) != 0 ? false : z, (32768 & i7) != 0 ? 0 : i4, (65536 & i7) != 0 ? 0 : i5, (131072 & i7) != 0 ? 0.0d : d, (262144 & i7) != 0 ? 0L : j3, (524288 & i7) != 0 ? 0 : i6, 0, 0, 0, 0L, 0L, 0L, (67108864 & i7) != 0 ? "" : str8, (i7 & 134217728) != 0 ? au.d : list);
    }

    public static m81 a(m81 m81Var, String str, String str2, String str3, String str4, int i, String str5, String str6, long j, long j2, long j3, int i2, String str7, boolean z, int i3, int i4, double d, long j4, int i5, int i6, int i7, int i8, long j5, long j6, long j7, String str8, List list, int i9) {
        String str9 = (i9 & 1) != 0 ? m81Var.a : str;
        String str10 = (i9 & 2) != 0 ? m81Var.b : str2;
        String str11 = (i9 & 4) != 0 ? m81Var.c : str3;
        String str12 = (i9 & 8) != 0 ? m81Var.d : str4;
        int i10 = (i9 & 16) != 0 ? m81Var.e : i;
        String str13 = (i9 & 32) != 0 ? m81Var.f : str5;
        String str14 = (i9 & 64) != 0 ? m81Var.g : str6;
        long j8 = (i9 & 128) != 0 ? m81Var.h : j;
        long j9 = (i9 & 256) != 0 ? m81Var.i : j2;
        long j10 = (i9 & 512) != 0 ? m81Var.j : j3;
        int i11 = m81Var.k;
        int i12 = (i9 & 2048) != 0 ? m81Var.l : i2;
        String str15 = (i9 & 4096) != 0 ? m81Var.m : str7;
        boolean z2 = m81Var.n;
        boolean z3 = (i9 & 16384) != 0 ? m81Var.o : z;
        int i13 = (32768 & i9) != 0 ? m81Var.p : i3;
        int i14 = (65536 & i9) != 0 ? m81Var.q : i4;
        double d2 = (131072 & i9) != 0 ? m81Var.r : d;
        long j11 = (i9 & 262144) != 0 ? m81Var.s : j4;
        int i15 = (i9 & 524288) != 0 ? m81Var.t : i5;
        int i16 = (i9 & 1048576) != 0 ? m81Var.u : i6;
        int i17 = (i9 & 2097152) != 0 ? m81Var.v : i7;
        int i18 = (i9 & 4194304) != 0 ? m81Var.w : i8;
        long j12 = (i9 & 8388608) != 0 ? m81Var.x : j5;
        long j13 = (i9 & 16777216) != 0 ? m81Var.y : j6;
        long j14 = (i9 & 33554432) != 0 ? m81Var.z : j7;
        String str16 = (i9 & 67108864) != 0 ? m81Var.A : str8;
        List list2 = (i9 & 134217728) != 0 ? m81Var.B : list;
        m81Var.getClass();
        str9.getClass();
        str10.getClass();
        str11.getClass();
        str12.getClass();
        str13.getClass();
        str14.getClass();
        str15.getClass();
        str16.getClass();
        list2.getClass();
        return new m81(str9, str10, str11, str12, i10, str13, str14, j8, j9, j10, i11, i12, str15, z2, z3, i13, i14, d2, j11, i15, i16, i17, i18, j12, j13, j14, str16, list2);
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final boolean d() {
        return this.n;
    }

    public final int e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m81)) {
            return false;
        }
        m81 m81Var = (m81) obj;
        return a40.a(this.a, m81Var.a) && a40.a(this.b, m81Var.b) && a40.a(this.c, m81Var.c) && a40.a(this.d, m81Var.d) && this.e == m81Var.e && a40.a(this.f, m81Var.f) && a40.a(this.g, m81Var.g) && this.h == m81Var.h && this.i == m81Var.i && this.j == m81Var.j && this.k == m81Var.k && this.l == m81Var.l && a40.a(this.m, m81Var.m) && this.n == m81Var.n && this.o == m81Var.o && this.p == m81Var.p && this.q == m81Var.q && Double.compare(this.r, m81Var.r) == 0 && this.s == m81Var.s && this.t == m81Var.t && this.u == m81Var.u && this.v == m81Var.v && this.w == m81Var.w && this.x == m81Var.x && this.y == m81Var.y && this.z == m81Var.z && a40.a(this.A, m81Var.A) && a40.a(this.B, m81Var.B);
    }

    public final int f() {
        return this.l;
    }

    public final boolean g() {
        return this.o;
    }

    public final int hashCode() {
        return this.B.hashCode() + c40.g(c40.f(c40.f(c40.f(c40.e(this.w, c40.e(this.v, c40.e(this.u, c40.e(this.t, c40.f((Double.hashCode(this.r) + c40.e(this.q, c40.e(this.p, c40.h(c40.h(c40.g(c40.e(this.l, c40.e(this.k, c40.f(c40.f(c40.f(c40.g(c40.g(c40.e(this.e, c40.g(c40.g(c40.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31), 31), 31, this.m), 31, this.n), 31, this.o), 31), 31)) * 31, 31, this.s), 31), 31), 31), 31), 31, this.x), 31, this.y), 31, this.z), 31, this.A);
    }

    public final String toString() {
        return "WarpVerifiedConfig(id=" + this.a + ", engine=" + this.b + ", mode=" + this.c + ", host=" + this.d + ", port=" + this.e + ", endpointSource=" + this.f + ", rawConfig=" + this.g + ", createdAt=" + this.h + ", lastVerifiedAt=" + this.i + ", promotedAt=" + this.j + ", seedOrder=" + this.k + ", successCount=" + this.l + ", scope=" + this.m + ", manual=" + this.n + ", userImported=" + this.o + ", qualityProbeCount=" + this.p + ", qualityPingSuccesses=" + this.q + ", qualityAvgPingMs=" + this.r + ", qualityLastCheckedAt=" + this.s + ", qualityFailureCount=" + this.t + ", churnWindows=" + this.u + ", churnRekeys=" + this.v + ", holdWindows=" + this.w + ", holdStallMs=" + this.x + ", holdSpanMs=" + this.y + ", holdCheckedAt=" + this.z + ", preferredSni=" + this.A + ", preferredPorts=" + this.B + ')';
    }

    public m81(String str, String str2, String str3, String str4, int i, String str5, String str6, long j, long j2, long j3, int i2, int i3, String str7, boolean z, boolean z2, int i4, int i5, double d, long j4, int i6, int i7, int i8, int i9, long j5, long j6, long j7, String str8, List list) {
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = str5;
        this.g = str6;
        this.h = j;
        this.i = j2;
        this.j = j3;
        this.k = i2;
        this.l = i3;
        this.m = str7;
        this.n = z;
        this.o = z2;
        this.p = i4;
        this.q = i5;
        this.r = d;
        this.s = j4;
        this.t = i6;
        this.u = i7;
        this.v = i8;
        this.w = i9;
        this.x = j5;
        this.y = j6;
        this.z = j7;
        this.A = str8;
        this.B = list;
    }
}
