package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class y21 implements dc1 {
    public gc1 d;
    public byte[] e;
    public byte[] f;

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
        byte[] bArr = this.f;
        return bArr != null ? ic1.a(bArr) : ic1.a(this.e);
    }

    @Override // defpackage.dc1
    public final gc1 d() {
        byte[] bArr = this.f;
        return bArr != null ? new gc1(bArr.length) : b();
    }

    @Override // defpackage.dc1
    public final void e(byte[] bArr, int i, int i2) {
        this.e = ic1.a(Arrays.copyOfRange(bArr, i, i2 + i));
    }

    @Override // defpackage.dc1
    public final byte[] f() {
        return ic1.a(this.e);
    }
}
