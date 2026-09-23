package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ek0 {
    public final long a;
    public final long b;
    public final long c;

    public ek0(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ek0)) {
            return false;
        }
        ek0 ek0Var = (ek0) obj;
        return this.a == ek0Var.a && this.b == ek0Var.b && this.c == ek0Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + c40.f(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TunnelStats(lastHandshakeTimeSec=");
        sb.append(this.a);
        sb.append(", rxBytes=");
        sb.append(this.b);
        sb.append(", txBytes=");
        return gg0.h(sb, this.c, ')');
    }
}
