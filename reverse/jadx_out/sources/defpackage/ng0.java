package defpackage;

import java.util.Arrays;
import java.util.zip.ZipException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class ng0 implements dc1 {
    public final gc1 d;
    public byte[] e;

    public ng0(gc1 gc1Var) {
        this.d = gc1Var;
    }

    @Override // defpackage.dc1
    public final gc1 a() {
        return this.d;
    }

    @Override // defpackage.dc1
    public final gc1 b() {
        byte[] bArr = this.e;
        return new gc1(bArr != null ? bArr.length : 0);
    }

    @Override // defpackage.dc1
    public final byte[] c() {
        return ic1.a(this.e);
    }

    @Override // defpackage.dc1
    public final gc1 d() {
        return b();
    }

    @Override // defpackage.dc1
    public void e(byte[] bArr, int i, int i2) {
        this.e = ic1.a(Arrays.copyOfRange(bArr, i, i2 + i));
    }

    @Override // defpackage.dc1
    public final byte[] f() {
        return ic1.a(this.e);
    }

    public final void g(int i, int i2) throws ZipException {
        if (i2 >= i) {
            return;
        }
        throw new ZipException(getClass().getName() + " is too short, only " + i2 + " bytes, expected at least " + i);
    }
}
