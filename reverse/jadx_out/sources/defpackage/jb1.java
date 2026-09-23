package defpackage;

import java.util.Arrays;
import java.util.zip.ZipException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class jb1 extends ng0 {
    public static final gc1 g = new gc1(23);
    public int f;

    public static void h(int i, int i2, int i3, String str) throws ZipException {
        if (i2 + i <= i3) {
            return;
        }
        throw new ZipException("Invalid X0017_StrongEncryptionHeader: " + str + " " + i + " doesn't fit into " + i3 + " bytes of data at position " + i2);
    }

    @Override // defpackage.ng0, defpackage.dc1
    public final void e(byte[] bArr, int i, int i2) throws ZipException {
        super.e(bArr, i, i2);
        g(4, i2);
        int iR = (int) a40.r(bArr, i, 2);
        h(iR, 4, i2, "ivSize");
        int i3 = i + 4;
        g(i3, iR);
        Arrays.copyOfRange(bArr, i3, iR);
        int i4 = iR + 16;
        g(i4, i2);
        int i5 = i + iR;
        a40.r(bArr, i5 + 6, 2);
        a40.r(bArr, i5 + 10, 2);
        a40.r(bArr, i5 + 12, 2);
        int iR2 = (int) a40.r(bArr, i5 + 14, 2);
        h(iR2, i4, i2, "erdSize");
        int i6 = i5 + 16;
        g(i6, iR2);
        Arrays.copyOfRange(bArr, i6, iR2);
        int i7 = iR + 20 + iR2;
        g(i7, i2);
        if (a40.r(bArr, i6 + iR2, 4) == 0) {
            g(i7 + 2, i2);
            int iR3 = (int) a40.r(bArr, i5 + 20 + iR2, 2);
            h(iR3, iR + 22 + iR2, i2, "vSize");
            if (iR3 < 4) {
                throw new ZipException(gg0.b(iR3, "Invalid X0017_StrongEncryptionHeader: vSize ", " is too small to hold CRC"));
            }
            int i8 = i5 + 22 + iR2;
            int i9 = iR3 - 4;
            g(i8, i9);
            Arrays.copyOfRange(bArr, i8, i9);
            int i10 = (i8 + iR3) - 4;
            g(i10, 4);
            Arrays.copyOfRange(bArr, i10, 4);
            return;
        }
        g(i7 + 6, i2);
        int i11 = i5 + 22 + iR2;
        this.f = (int) a40.r(bArr, i11, 2);
        int i12 = i5 + 24 + iR2;
        int iR4 = (int) a40.r(bArr, i12, 2);
        if (iR4 < this.f) {
            throw new ZipException("Invalid X0017_StrongEncryptionHeader: resize " + iR4 + " is too small to hold hashSize" + this.f);
        }
        h(iR4, iR + 24 + iR2, i2, "resize");
        Arrays.copyOfRange(bArr, i12, this.f);
        int i13 = this.f;
        Arrays.copyOfRange(bArr, i12 + i13, iR4 - i13);
        g(iR + 26 + iR2 + iR4 + 2, i2);
        int iR5 = (int) a40.r(bArr, i5 + 26 + iR2 + iR4, 2);
        if (iR5 < 4) {
            throw new ZipException(gg0.b(iR5, "Invalid X0017_StrongEncryptionHeader: vSize ", " is too small to hold CRC"));
        }
        h(iR5, iR + 22 + iR2 + iR4, i2, "vSize");
        int i14 = i11 + iR4;
        Arrays.copyOfRange(bArr, i14, iR5 - 4);
        Arrays.copyOfRange(bArr, (i14 + iR5) - 4, 4);
    }
}
