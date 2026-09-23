package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class j81 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final double f;
    public final long g;
    public final long h;

    public j81(int i, int i2, int i3, int i4, int i5, double d, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = d;
        this.g = j;
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j81)) {
            return false;
        }
        j81 j81Var = (j81) obj;
        return this.a == j81Var.a && this.b == j81Var.b && this.c == j81Var.c && this.d == j81Var.d && this.e == j81Var.e && Double.compare(this.f, j81Var.f) == 0 && this.g == j81Var.g && this.h == j81Var.h;
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + c40.f((Double.hashCode(this.f) + c40.e(this.e, c40.e(this.d, c40.e(this.c, c40.e(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31)) * 31, 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WarpPortStat(port=");
        sb.append(this.a);
        sb.append(", successCount=");
        sb.append(this.b);
        sb.append(", failureCount=");
        sb.append(this.c);
        sb.append(", probeCount=");
        sb.append(this.d);
        sb.append(", pingSuccesses=");
        sb.append(this.e);
        sb.append(", avgPingMs=");
        sb.append(this.f);
        sb.append(", lastSuccessAt=");
        sb.append(this.g);
        sb.append(", lastCheckedAt=");
        return gg0.h(sb, this.h, ')');
    }
}
