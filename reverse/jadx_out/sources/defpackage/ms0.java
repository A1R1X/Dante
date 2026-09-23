package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ms0 {
    public final long a;
    public long b;
    public long c;
    public int d;
    public int e;

    public ms0(long j) {
        this.a = j;
        this.b = j;
    }

    public final ns0 a(long j) {
        long j2 = j - this.b;
        if (j2 < 0) {
            j2 = 0;
        }
        int i = this.d;
        long j3 = j - this.a;
        return new ns0(i, this.e, j3 < 0 ? 0L : j3, Math.max(this.c, j2));
    }
}
