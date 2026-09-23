package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class hk0 {
    public final gk0 a;
    public final long b;

    public hk0(gk0 gk0Var, long j) {
        this.a = gk0Var;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hk0)) {
            return false;
        }
        hk0 hk0Var = (hk0) obj;
        return this.a == hk0Var.a && this.b == hk0Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VlessSessionResult(outcome=");
        sb.append(this.a);
        sb.append(", uptimeMs=");
        return gg0.h(sb, this.b, ')');
    }
}
