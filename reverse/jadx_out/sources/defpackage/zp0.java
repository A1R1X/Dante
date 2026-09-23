package defpackage;

import java.util.zip.ZipException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class zp0 implements dc1 {
    public static final gc1 g = new gc1(41246);
    public short d;
    public boolean e;
    public int f;

    @Override // defpackage.dc1
    public final gc1 a() {
        return g;
    }

    @Override // defpackage.dc1
    public final gc1 b() {
        return new gc1(this.f + 2);
    }

    @Override // defpackage.dc1
    public final byte[] c() {
        byte[] bArr = new byte[2];
        a40.J(2, (this.e ? Short.MIN_VALUE : (short) 0) | this.d, bArr);
        return bArr;
    }

    @Override // defpackage.dc1
    public final gc1 d() {
        return new gc1(2);
    }

    @Override // defpackage.dc1
    public final void e(byte[] bArr, int i, int i2) throws ZipException {
        if (i2 < 2) {
            throw new ZipException(c40.k("Too short content for ResourceAlignmentExtraField (0xa11e): ", i2));
        }
        int iR = (int) a40.r(bArr, i, 2);
        this.d = (short) (iR & 32767);
        this.e = (iR & 32768) != 0;
        this.f = i2 - 2;
    }

    @Override // defpackage.dc1
    public final byte[] f() {
        byte[] bArr = new byte[this.f + 2];
        a40.J(2, (this.e ? Short.MIN_VALUE : (short) 0) | this.d, bArr);
        return bArr;
    }
}
