package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class pj0 {
    public final long a;
    public final long b;
    public final long c;
    public final int d;
    public final long e;

    public pj0(long j, long j2, long j3, int i, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = i;
        this.e = j4;
    }

    public final long a() {
        return this.b;
    }

    public final int b() {
        return this.d;
    }

    public final long c() {
        return this.e;
    }

    public final long d() {
        return this.a;
    }

    public final long e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pj0)) {
            return false;
        }
        pj0 pj0Var = (pj0) obj;
        return this.a == pj0Var.a && this.b == pj0Var.b && this.c == pj0Var.c && this.d == pj0Var.d && this.e == pj0Var.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + c40.e(this.d, c40.f(c40.f(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AttemptBudget(noHandshakeTimeoutMs=");
        sb.append(this.a);
        sb.append(", handshakeTimeoutMs=");
        sb.append(this.b);
        sb.append(", noInboundAfterHandshakeTimeoutMs=");
        sb.append(this.c);
        sb.append(", maxConnectivityProbeAttempts=");
        sb.append(this.d);
        sb.append(", minProbeSpacingMs=");
        return gg0.h(sb, this.e, ')');
    }
}
