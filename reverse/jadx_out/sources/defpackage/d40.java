package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class d40 {
    public final long[] a;
    public final boolean[] b;
    public final int[] c;
    public boolean d;

    public d40(int i) {
        this.a = new long[i];
        this.b = new boolean[i];
        this.c = new int[i];
    }

    public final int[] a() {
        synchronized (this) {
            try {
                if (!this.d) {
                    return null;
                }
                long[] jArr = this.a;
                int length = jArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    int i3 = i2 + 1;
                    boolean z = jArr[i] > 0;
                    boolean[] zArr = this.b;
                    boolean z2 = zArr[i2];
                    int[] iArr = this.c;
                    if (z != z2) {
                        iArr[i2] = z ? 1 : 2;
                    } else {
                        iArr[i2] = 0;
                    }
                    zArr[i2] = z;
                    i++;
                    i2 = i3;
                }
                this.d = false;
                return (int[]) this.c.clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
