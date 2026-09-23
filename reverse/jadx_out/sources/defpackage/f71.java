package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class f71 {
    public final String a;
    public final String b;
    public final b71 c;
    public final b71 d;
    public final boolean e;
    public final wf0 f;
    public final boolean g;
    public final int h;
    public final int i;
    public final long j;
    public final Integer k;
    public final wf0 l;
    public final int m;
    public final int n;
    public final long o;
    public final Integer p;
    public final d71 q;
    public final wf0 r;
    public final long s;
    public final long t;

    public f71(String str, String str2, b71 b71Var, b71 b71Var2, boolean z, wf0 wf0Var, boolean z2, int i, int i2, long j, Integer num, wf0 wf0Var2, int i3, int i4, long j2, Integer num2, d71 d71Var, wf0 wf0Var3, long j3, long j4) {
        this.a = str;
        this.b = str2;
        this.c = b71Var;
        this.d = b71Var2;
        this.e = z;
        this.f = wf0Var;
        this.g = z2;
        this.h = i;
        this.i = i2;
        this.j = j;
        this.k = num;
        this.l = wf0Var2;
        this.m = i3;
        this.n = i4;
        this.o = j2;
        this.p = num2;
        this.q = d71Var;
        this.r = wf0Var3;
        this.s = j3;
        this.t = j4;
    }

    public final boolean a() {
        return this.e;
    }

    public final int b() {
        return this.h;
    }

    public final wf0 c() {
        return this.f;
    }

    public final int d() {
        return this.i;
    }

    public final Integer e() {
        return this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f71)) {
            return false;
        }
        f71 f71Var = (f71) obj;
        return this.a.equals(f71Var.a) && this.b.equals(f71Var.b) && this.c == f71Var.c && this.d == f71Var.d && this.e == f71Var.e && this.f == f71Var.f && this.g == f71Var.g && this.h == f71Var.h && this.i == f71Var.i && this.j == f71Var.j && this.k.equals(f71Var.k) && this.l == f71Var.l && this.m == f71Var.m && this.n == f71Var.n && this.o == f71Var.o && this.p.equals(f71Var.p) && this.q == f71Var.q && this.r == f71Var.r && this.s == f71Var.s && this.t == f71Var.t;
    }

    public final long f() {
        return this.j;
    }

    public final String g() {
        return this.a;
    }

    public final String h() {
        return this.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.t) + c40.f((this.r.hashCode() + ((this.q.hashCode() + ((this.p.hashCode() + c40.f(c40.e(this.n, c40.e(this.m, c40.h((this.l.hashCode() + ((this.k.hashCode() + c40.f(c40.e(this.i, c40.e(this.h, c40.h((this.f.hashCode() + c40.h((this.d.hashCode() + ((this.c.hashCode() + c40.g(this.a.hashCode() * 31, 31, this.b)) * 31)) * 31, 31, this.e)) * 31, 31, this.g), 31), 31), 31, this.j)) * 31)) * 31, 31, true), 31), 31), 31, this.o)) * 31)) * 31)) * 31, 31, this.s);
    }

    public final b71 i() {
        return this.c;
    }

    public final b71 j() {
        return this.d;
    }

    public final long k() {
        return this.t;
    }

    public final int l() {
        return this.m;
    }

    public final wf0 m() {
        return this.l;
    }

    public final int n() {
        return this.n;
    }

    public final Integer o() {
        return this.p;
    }

    public final long p() {
        return this.o;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RegistrationProfile(id=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", primaryCountryStrategy=");
        sb.append(this.c);
        sb.append(", retryCountryStrategy=");
        sb.append(this.d);
        sb.append(", allowFastProxyOnRestrictedMobile=");
        sb.append(this.e);
        sb.append(", fastMaskHostPolicy=");
        sb.append(this.f);
        sb.append(", fastSkipHostlessCandidate=");
        sb.append(this.g);
        sb.append(", fastMaskHostAttempts=");
        sb.append(this.h);
        sb.append(", fastMaskRotation=");
        sb.append(this.i);
        sb.append(", fastReadyTimeoutMs=");
        sb.append(this.j);
        sb.append(", fastMaxLaunchPlans=");
        sb.append(this.k);
        sb.append(", retryMaskHostPolicy=");
        sb.append(this.l);
        sb.append(", retrySkipHostlessCandidate=true, retryMaskHostAttempts=");
        sb.append(this.m);
        sb.append(", retryMaskRotation=");
        sb.append(this.n);
        sb.append(", retryReadyTimeoutMs=");
        sb.append(this.o);
        sb.append(", retryMaxLaunchPlans=");
        sb.append(this.p);
        sb.append(", directStageOrder=");
        sb.append(this.q);
        sb.append(", directMaskHostPolicy=");
        sb.append(this.r);
        sb.append(", directTimeoutSeconds=");
        sb.append(this.s);
        sb.append(", retryDirectTimeoutSeconds=");
        return gg0.h(sb, this.t, ')');
    }
}
