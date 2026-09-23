package defpackage;

import java.util.Arrays;
import java.util.zip.ZipException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class j0 implements dc1 {
    public long d;
    public byte[] e;
    public byte[] f;

    @Override // defpackage.dc1
    public final gc1 b() {
        return d();
    }

    @Override // defpackage.dc1
    public final byte[] c() {
        if (this.f == null) {
            g();
        }
        byte[] bArr = this.f;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    @Override // defpackage.dc1
    public final gc1 d() {
        if (this.f == null) {
            g();
        }
        byte[] bArr = this.f;
        return new gc1(bArr != null ? bArr.length : 0);
    }

    @Override // defpackage.dc1
    public final void e(byte[] bArr, int i, int i2) throws ZipException {
        if (i2 < 5) {
            throw new ZipException("UniCode path extra data must have at least 5 bytes.");
        }
        byte b = bArr[i];
        if (b != 1) {
            throw new ZipException(gg0.b(b, "Unsupported version [", "] for UniCode path extra data."));
        }
        this.d = a40.r(bArr, i + 1, 4);
        int i3 = i2 - 5;
        byte[] bArr2 = new byte[i3];
        this.e = bArr2;
        System.arraycopy(bArr, i + 5, bArr2, 0, i3);
        this.f = null;
    }

    @Override // defpackage.dc1
    public final byte[] f() {
        return c();
    }

    public final void g() {
        byte[] bArr = this.e;
        if (bArr == null) {
            return;
        }
        byte[] bArr2 = new byte[bArr.length + 5];
        this.f = bArr2;
        bArr2[0] = 1;
        System.arraycopy(ec1.a(this.d), 0, this.f, 1, 4);
        byte[] bArr3 = this.e;
        System.arraycopy(bArr3, 0, this.f, 5, bArr3.length);
    }
}
