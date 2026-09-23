package defpackage;

import java.io.InputStream;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class wb1 extends bb {
    public final /* synthetic */ yb1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb1(yb1 yb1Var, InputStream inputStream, long j) {
        super(inputStream, j, true);
        this.h = yb1Var;
    }

    @Override // defpackage.bb, defpackage.bn0, java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f;
        if (j >= 0 && j() >= j) {
            return -1;
        }
        int i3 = super.read(bArr, i, (int) (j >= 0 ? Math.min(i2, j - j()) : i2));
        if (i3 != -1) {
            long j2 = i3;
            yb1 yb1Var = this.h;
            yb1Var.h(j2);
            yb1Var.k.e += j2;
        }
        return i3;
    }

    @Override // defpackage.bb, defpackage.bn0, java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        long j = this.f;
        if (j >= 0 && j() >= j) {
            return -1;
        }
        int i = super.read();
        if (i != -1) {
            yb1 yb1Var = this.h;
            yb1Var.h(1L);
            yb1Var.k.e++;
        }
        return i;
    }
}
