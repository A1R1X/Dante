package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class l11 {
    public final int a;
    public final String b;
    public final long c;

    public l11(int i, long j, String str) {
        this.a = i;
        this.b = str;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l11)) {
            return false;
        }
        l11 l11Var = (l11) obj;
        return this.a == l11Var.a && this.b.equals(l11Var.b) && this.c == l11Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + c40.g(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransportLatencySample(latencyMs=");
        sb.append(this.a);
        sb.append(", transport=");
        sb.append(this.b);
        sb.append(", observedAt=");
        return gg0.h(sb, this.c, ')');
    }
}
