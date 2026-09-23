package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class mf {
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public mf(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    public static mf a(mf mfVar, int i, int i2, long j, long j2, int i3) {
        if ((i3 & 1) != 0) {
            i = mfVar.a;
        }
        int i4 = i;
        if ((i3 & 2) != 0) {
            i2 = mfVar.b;
        }
        int i5 = i2;
        if ((i3 & 4) != 0) {
            j = mfVar.c;
        }
        long j3 = j;
        if ((i3 & 8) != 0) {
            j2 = mfVar.d;
        }
        return new mf(i4, i5, j3, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mf)) {
            return false;
        }
        mf mfVar = (mf) obj;
        return this.a == mfVar.a && this.b == mfVar.b && this.c == mfVar.c && this.d == mfVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + c40.f(c40.e(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrafficMaskStats(successes=");
        sb.append(this.a);
        sb.append(", failures=");
        sb.append(this.b);
        sb.append(", lastSuccessAt=");
        sb.append(this.c);
        sb.append(", lastFailureAt=");
        return gg0.h(sb, this.d, ')');
    }
}
