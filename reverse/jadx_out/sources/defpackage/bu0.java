package defpackage;

import java.io.IOException;
import java.util.BitSet;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class bu0 {
    public int a;
    public long b;
    public long c;
    public long d;
    public long e;
    public int f;
    public BitSet g;
    public int h;
    public int i;

    public final void a(int i) throws IOException {
        int i2 = this.i;
        if (i2 > 0 && this.f == 0) {
            s7.x("archive with entries but no folders");
        } else {
            if (i2 > this.e) {
                s7.x("archive doesn't contain enough substreams for entries");
                return;
            }
            long jB = b() / 1024;
            if (i < jB) {
                throw new qs(i, jB);
            }
        }
    }

    public final long b() {
        int i = this.a;
        int i2 = this.f;
        long j = (this.b * 22) + (i2 * 30) + (i * 16) + (i / 8);
        long j2 = this.c;
        return ((this.h * 100) + (j2 * 8) + (((this.d - j2) + i2) * 8) + ((j2 - i2) * 16) + j + (r10 * 4) + (i * 8) + (i2 * 8)) * 2;
    }

    public final String toString() {
        return "Archive with " + this.h + " entries in " + this.f + " folders. Estimated size " + (b() / 1024) + " kB.";
    }
}
