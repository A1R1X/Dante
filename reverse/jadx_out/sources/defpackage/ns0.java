package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ns0 {
    public final int a;
    public final long b;
    public final long c;
    public final int d;

    public ns0(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ns0)) {
            return false;
        }
        ns0 ns0Var = (ns0) obj;
        return this.a == ns0Var.a && this.b == ns0Var.b && this.c == ns0Var.c && this.d == ns0Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + c40.f(c40.f(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Window(probeCount=");
        sb.append(this.a);
        sb.append(", spanMs=");
        sb.append(this.b);
        sb.append(", worstStallMs=");
        sb.append(this.c);
        sb.append(", skippedProbes=");
        return gg0.f(sb, this.d, ')');
    }
}
