package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class h20 extends z11 {
    public final long l;
    public long m;
    public final /* synthetic */ i20 n;

    public h20(i20 i20Var, long j) {
        this.n = i20Var;
        this.l = j;
    }

    @Override // defpackage.z11
    public final int D(byte[] bArr, int i, int i2) throws IOException {
        i20 i20Var = this.n;
        g gVar = i20Var.h;
        int i3 = 0;
        if (i2 == 0) {
            return 0;
        }
        int iMin = (int) Math.min(this.l - this.m, i2);
        while (i3 < iMin) {
            int i4 = 1;
            if (i20Var.f.g > 0) {
                byte bL = (byte) i20.l(r3, 8);
                int i5 = i + i3;
                byte[] bArr2 = (byte[]) gVar.c;
                int i6 = gVar.a;
                bArr2[i6] = bL;
                int i7 = 65535 & (i6 + 1);
                if (!gVar.b && i7 < i6) {
                    gVar.b = true;
                }
                gVar.a = i7;
                bArr[i5] = bL;
            } else {
                int i8 = i + i3;
                int i9 = i20Var.g.read(bArr, i8, iMin - i3);
                if (i9 == -1) {
                    throw new EOFException("Truncated Deflate64 Stream");
                }
                for (int i10 = i8; i10 < i8 + i9; i10++) {
                    byte b = bArr[i10];
                    byte[] bArr3 = (byte[]) gVar.c;
                    int i11 = gVar.a;
                    bArr3[i11] = b;
                    int i12 = (i11 + 1) & 65535;
                    if (!gVar.b && i12 < i11) {
                        gVar.b = true;
                    }
                    gVar.a = i12;
                }
                i4 = i9;
            }
            this.m += i4;
            i3 += i4;
        }
        return iMin;
    }

    @Override // defpackage.z11
    public final int O() {
        return this.m < this.l ? 2 : 1;
    }

    @Override // defpackage.z11
    public final int b() {
        long j = this.l - this.m;
        la laVar = this.n.f;
        return (int) Math.min(j, ((laVar.d.available() * 8) + laVar.g) / 8);
    }

    @Override // defpackage.z11
    public final boolean w() {
        return this.m < this.l;
    }
}
