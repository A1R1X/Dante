package defpackage;

import java.util.zip.ZipException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class rb1 implements dc1 {
    public static final gc1 h = new gc1(1);
    public ac1 d;
    public ac1 e;
    public ac1 f;
    public ec1 g;

    @Override // defpackage.dc1
    public final gc1 a() {
        return h;
    }

    @Override // defpackage.dc1
    public final gc1 b() {
        return new gc1(this.d != null ? 16 : 0);
    }

    @Override // defpackage.dc1
    public final byte[] c() {
        int i;
        byte[] bArr = new byte[d().d];
        ac1 ac1Var = this.d;
        if (ac1Var != null) {
            System.arraycopy(ac1Var.a(), 0, bArr, 0, 8);
            i = 8;
        } else {
            i = 0;
        }
        ac1 ac1Var2 = this.e;
        if (ac1Var2 != null) {
            System.arraycopy(ac1Var2.a(), 0, bArr, i, 8);
            i += 8;
        }
        ac1 ac1Var3 = this.f;
        if (ac1Var3 != null) {
            System.arraycopy(ac1Var3.a(), 0, bArr, i, 8);
            i += 8;
        }
        ec1 ec1Var = this.g;
        if (ec1Var != null) {
            System.arraycopy(ec1.a(ec1Var.d), 0, bArr, i, 4);
        }
        return bArr;
    }

    @Override // defpackage.dc1
    public final gc1 d() {
        return new gc1((this.d != null ? 8 : 0) + (this.e != null ? 8 : 0) + (this.f == null ? 0 : 8) + (this.g != null ? 4 : 0));
    }

    @Override // defpackage.dc1
    public final void e(byte[] bArr, int i, int i2) throws ZipException {
        if (i2 == 0) {
            return;
        }
        if (i2 < 16) {
            throw new ZipException("Zip64 extended information must contain both size values in the local file header.");
        }
        this.d = new ac1(i, bArr);
        this.e = new ac1(i + 8, bArr);
        int i3 = i + 16;
        int i4 = i2 - 16;
        if (i4 >= 8) {
            this.f = new ac1(i3, bArr);
            i3 = i + 24;
            i4 = i2 - 24;
        }
        if (i4 >= 4) {
            this.g = new ec1(i3, bArr);
        }
    }

    @Override // defpackage.dc1
    public final byte[] f() {
        int i;
        ac1 ac1Var = this.d;
        if (ac1Var == null && this.e == null) {
            return a40.a;
        }
        if (ac1Var == null || this.e == null) {
            s7.h("Zip64 extended information must contain both size values in the local file header.");
            return null;
        }
        byte[] bArr = new byte[16];
        if (ac1Var != null) {
            System.arraycopy(ac1Var.a(), 0, bArr, 0, 8);
            i = 8;
        } else {
            i = 0;
        }
        ac1 ac1Var2 = this.e;
        if (ac1Var2 != null) {
            System.arraycopy(ac1Var2.a(), 0, bArr, i, 8);
        }
        return bArr;
    }
}
