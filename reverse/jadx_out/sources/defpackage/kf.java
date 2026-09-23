package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class kf {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final double e;
    public final long f;
    public final long g;

    public kf(int i, int i2, int i3, int i4, double d, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = d;
        this.f = j;
        this.g = j2;
    }

    public static kf a(kf kfVar, int i, int i2, int i3, int i4, double d, long j, long j2, int i5) {
        if ((i5 & 2) != 0) {
            i2 = kfVar.b;
        }
        return new kf(i, i2, (i5 & 4) != 0 ? kfVar.c : i3, i4, (i5 & 16) != 0 ? kfVar.e : d, (i5 & 32) != 0 ? kfVar.f : j, (i5 & 64) != 0 ? kfVar.g : j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kf)) {
            return false;
        }
        kf kfVar = (kf) obj;
        return this.a == kfVar.a && this.b == kfVar.b && this.c == kfVar.c && this.d == kfVar.d && Double.compare(this.e, kfVar.e) == 0 && this.f == kfVar.f && this.g == kfVar.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + c40.f((Double.hashCode(this.e) + c40.e(this.d, c40.e(this.c, c40.e(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RegistrationRouteStats(attempts=");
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

    public /* synthetic */ kf() {
        this(0, 0, 0, 0, 0.0d, 0L, 0L);
    }
}
