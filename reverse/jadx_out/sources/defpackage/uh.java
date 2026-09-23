package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class uh {
    public final int a;
    public final int b;
    public final double c;
    public final long d;

    public uh(int i, int i2, double d, long j) {
        this.a = i;
        this.b = i2;
        this.c = d;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uh)) {
            return false;
        }
        uh uhVar = (uh) obj;
        return this.a == uhVar.a && this.b == uhVar.b && Double.compare(this.c, uhVar.c) == 0 && this.d == uhVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((Double.hashCode(this.c) + c40.e(this.b, Integer.hashCode(this.a) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConfigMetadata(probeCount=");
        sb.append(this.a);
        sb.append(", pingSuccesses=");
        sb.append(this.b);
        sb.append(", avgPingMs=");
        sb.append(this.c);
        sb.append(", lastCheckedAt=");
        return gg0.h(sb, this.d, ')');
    }
}
