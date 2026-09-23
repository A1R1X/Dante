package defpackage;

import java.io.IOException;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class a31 extends ph {
    public final byte[] d;
    public final la e;
    public final int f;
    public int g;
    public byte h;
    public int i;
    public int j;
    public final int[] k;
    public final byte[] l;
    public final byte[] m;
    public int n;
    public final boolean[] o;

    public a31(wb1 wb1Var) {
        int[] iArr;
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        this.d = new byte[1];
        this.f = -1;
        this.g = 9;
        this.i = -1;
        this.e = new la(wb1Var, byteOrder);
        this.f = 256;
        if (this.g > 13) {
            s7.h("maxCodeSize 13 is out of bounds.");
            throw null;
        }
        this.k = new int[8192];
        this.l = new byte[8192];
        this.m = new byte[8192];
        this.n = 8192;
        int i = 0;
        while (true) {
            iArr = this.k;
            if (i >= 256) {
                break;
            }
            iArr[i] = -1;
            this.l[i] = (byte) i;
            i++;
        }
        this.o = new boolean[iArr.length];
        for (int i2 = 0; i2 < 256; i2++) {
            this.o[i2] = true;
        }
        this.j = this.f + 1;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.e.close();
    }

    public final int e(int i, byte b) {
        boolean[] zArr;
        int i2 = this.j;
        while (true) {
            zArr = this.o;
            if (i2 >= 8192 || !zArr[i2]) {
                break;
            }
            i2++;
        }
        this.j = i2;
        if (i2 < 8192) {
            this.k[i2] = i;
            this.l[i2] = b;
            this.j = i2 + 1;
        } else {
            i2 = -1;
        }
        if (i2 >= 0) {
            zArr[i2] = true;
        }
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int iMin;
        int i3;
        boolean z;
        ?? r16;
        int iMin2;
        ?? r4 = 0;
        if (i2 == 0) {
            return 0;
        }
        byte[] bArr2 = this.m;
        int length = bArr2.length - this.n;
        if (length > 0) {
            iMin = Math.min(length, i2);
            System.arraycopy(bArr2, this.n, bArr, i, iMin);
            this.n += iMin;
        } else {
            iMin = 0;
        }
        while (true) {
            int i4 = i2 - iMin;
            if (i4 <= 0) {
                break;
            }
            int i5 = this.g;
            if (i5 > 31) {
                int i6 = r4;
                s7.h("Code size must not be bigger than 31");
                return i6;
            }
            la laVar = this.e;
            int iE = (int) laVar.e(i5);
            int i7 = -1;
            if (iE < 0) {
                r16 = r4;
            } else {
                int[] iArr = this.k;
                int i8 = this.f;
                boolean[] zArr = this.o;
                boolean z2 = r4;
                if (iE != i8) {
                    if (zArr[iE]) {
                        z = z2 ? 1 : 0;
                    } else {
                        int i9 = this.i;
                        if (i9 == -1) {
                            s7.x("The first code can't be a reference to its preceding code");
                            return z2 ? 1 : 0;
                        }
                        iE = e(i9, this.h);
                        z = true;
                    }
                    for (int i10 = iE; i10 >= 0; i10 = iArr[i10]) {
                        int i11 = this.n - 1;
                        this.n = i11;
                        bArr2[i11] = this.l[i10];
                    }
                    int i12 = this.i;
                    if (i12 != -1 && !z) {
                        e(i12, bArr2[this.n]);
                    }
                    this.i = iE;
                    i7 = this.n;
                    this.h = bArr2[i7];
                    r16 = z2;
                } else {
                    int i13 = this.g;
                    if (i13 > 31) {
                        s7.h("Code size must not be bigger than 31");
                        return z2 ? 1 : 0;
                    }
                    int iE2 = (int) laVar.e(i13);
                    if (iE2 < 0) {
                        s7.x("Unexpected EOF;");
                        return z2 ? 1 : 0;
                    }
                    if (iE2 == 1) {
                        int i14 = this.g;
                        if (i14 >= 13) {
                            s7.x("Attempt to increase code size beyond maximum");
                            return z2 ? 1 : 0;
                        }
                        this.g = i14 + 1;
                    } else {
                        if (iE2 != 2) {
                            s7.x(c40.k("Invalid clear code subcode ", iE2));
                            return z2 ? 1 : 0;
                        }
                        boolean[] zArr2 = new boolean[8192];
                        for (int i15 = z2 ? 1 : 0; i15 < zArr.length; i15++) {
                            if (zArr[i15] && (i3 = iArr[i15]) != -1) {
                                zArr2[i3] = true;
                            }
                        }
                        for (int i16 = i8 + 1; i16 < 8192; i16++) {
                            if (!zArr2[i16]) {
                                zArr[i16] = z2;
                                iArr[i16] = -1;
                            }
                        }
                        this.j = i8 + 1;
                    }
                    i7 = z2 ? 1 : 0;
                    r16 = z2;
                }
            }
            if (i7 < 0) {
                if (iMin > 0) {
                    break;
                }
                return i7;
            }
            int i17 = i + iMin;
            int length2 = bArr2.length - this.n;
            if (length2 > 0) {
                iMin2 = Math.min(length2, i4);
                System.arraycopy(bArr2, this.n, bArr, i17, iMin2);
                this.n += iMin2;
            } else {
                iMin2 = r16;
            }
            iMin += iMin2;
            r4 = r16;
        }
        return iMin;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] bArr = this.d;
        int i = read(bArr);
        return i < 0 ? i : bArr[0] & 255;
    }
}
