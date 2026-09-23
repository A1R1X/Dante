package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class hf {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final double e;
    public final long f;
    public final long g;

    public hf(int i, int i2, int i3, int i4, double d, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = d;
        this.f = j;
        this.g = j2;
    }

    public static hf a(hf hfVar, int i, int i2, int i3, int i4, double d, long j, long j2, int i5) {
        if ((i5 & 2) != 0) {
            i2 = hfVar.b;
        }
        return new hf(i, i2, (i5 & 4) != 0 ? hfVar.c : i3, i4, (i5 & 16) != 0 ? hfVar.e : d, (i5 & 32) != 0 ? hfVar.f : j, (i5 & 64) != 0 ? hfVar.g : j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hf)) {
            return false;
        }
        hf hfVar = (hf) obj;
        return this.a == hfVar.a && this.b == hfVar.b && this.c == hfVar.c && this.d == hfVar.d && Double.compare(this.e, hfVar.e) == 0 && this.f == hfVar.f && this.g == hfVar.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + c40.f((Double.hashCode(this.e) + c40.e(this.d, c40.e(this.c, c40.e(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OperaRegistrationPlanStats(attempts=");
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

    public /* synthetic */ hf() {
        this(0, 0, 0, 0, 0.0d, 0L, 0L);
    }
}
