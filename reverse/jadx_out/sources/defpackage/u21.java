package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class u21 implements dc1 {
    public static final gc1 e = new gc1(44225);
    public byte[] d;

    @Override // defpackage.dc1
    public final gc1 a() {
        return e;
    }

    @Override // defpackage.dc1
    public final gc1 b() {
        byte[] bArr = this.d;
        return new gc1(bArr == null ? 0 : bArr.length);
    }

    @Override // defpackage.dc1
    public final byte[] c() {
        return ic1.a(this.d);
    }

    @Override // defpackage.dc1
    public final gc1 d() {
        return b();
    }

    @Override // defpackage.dc1
    public final void e(byte[] bArr, int i, int i2) {
        this.d = Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // defpackage.dc1
    public final byte[] f() {
        return ic1.a(this.d);
    }
}
