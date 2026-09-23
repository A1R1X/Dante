package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class nb1 extends on0 implements Serializable {
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;

    public nb1(int i, int i2) {
        int i3 = ~i;
        this.e = i;
        this.f = i2;
        this.g = 0;
        this.h = 0;
        this.i = i3;
        this.j = (i << 10) ^ (i2 >>> 4);
        if ((i | i2 | i3) == 0) {
            s7.h("Initial state must have at least one non-zero element.");
            throw null;
        }
        for (int i4 = 0; i4 < 64; i4++) {
            c();
        }
    }

    @Override // defpackage.on0
    public final int a(int i) {
        return (c() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // defpackage.on0
    public final int c() {
        int i = this.e;
        int i2 = i ^ (i >>> 2);
        this.e = this.f;
        this.f = this.g;
        this.g = this.h;
        int i3 = this.i;
        this.h = i3;
        int i4 = ((i2 ^ (i2 << 1)) ^ i3) ^ (i3 << 4);
        this.i = i4;
        int i5 = this.j + 362437;
        this.j = i5;
        return i4 + i5;
    }
}
