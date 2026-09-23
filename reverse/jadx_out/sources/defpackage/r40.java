package defpackage;

import java.util.zip.ZipException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class r40 implements dc1 {
    public static final gc1 d = new gc1(51966);
    public static final gc1 e = new gc1(0);

    @Override // defpackage.dc1
    public final gc1 a() {
        return d;
    }

    @Override // defpackage.dc1
    public final gc1 b() {
        return e;
    }

    @Override // defpackage.dc1
    public final byte[] c() {
        return a40.a;
    }

    @Override // defpackage.dc1
    public final gc1 d() {
        return e;
    }

    @Override // defpackage.dc1
    public final void e(byte[] bArr, int i, int i2) throws ZipException {
        if (i2 != 0) {
            throw new ZipException("JarMarker doesn't expect any data");
        }
    }

    @Override // defpackage.dc1
    public final byte[] f() {
        return a40.a;
    }
}
