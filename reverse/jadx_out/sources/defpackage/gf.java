package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class gf {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final double e;
    public final long f;
    public final long g;

    public gf(int i, int i2, int i3, int i4, double d, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = d;
        this.f = j;
        this.g = j2;
    }

    public static gf a(gf gfVar, int i, int i2, int i3, int i4, double d, long j, long j2, int i5) {
        if ((i5 & 2) != 0) {
            i2 = gfVar.b;
        }
        return new gf(i, i2, (i5 & 4) != 0 ? gfVar.c : i3, i4, (i5 & 16) != 0 ? gfVar.e : d, (i5 & 32) != 0 ? gfVar.f : j, (i5 & 64) != 0 ? gfVar.g : j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gf)) {
            return false;
        }
        gf gfVar = (gf) obj;
        return this.a == gfVar.a && this.b == gfVar.b && this.c == gfVar.c && this.d == gfVar.d && Double.compare(this.e, gfVar.e) == 0 && this.f == gfVar.f && this.g == gfVar.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + c40.f((Double.hashCode(this.e) + c40.e(this.d, c40.e(this.c, c40.e(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OperaLaunchPlanStats(attempts=");
        sb.append(this.a);
        sb.append(", successes=");
        sb.append(this.b);
        sb.append(", failures=");
        sb.append(this.c);
        sb.append(", consecutiveFailures=");
        sb.append(this.d);
        sb.append(", avgSuccessMs=");
        sb.append(this.e);
        sb.append(", lastSuccessAt=");
        sb.append(this.f);
        sb.append(", lastFailureAt=");
        return gg0.h(sb, this.g, ')');
    }

    public /* synthetic */ gf() {
        this(0, 0, 0, 0, 0.0d, 0L, 0L);
    }
}
