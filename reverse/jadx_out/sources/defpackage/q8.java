package defpackage;

import java.nio.charset.Charset;
import java.util.zip.CRC32;
import java.util.zip.ZipException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class q8 implements dc1, Cloneable {
    public static final gc1 j = new gc1(30062);
    public int d;
    public int e;
    public int f;
    public String g;
    public boolean h;
    public CRC32 i;

    @Override // defpackage.dc1
    public final gc1 a() {
        return j;
    }

    @Override // defpackage.dc1
    public final gc1 b() {
        return new gc1(this.g.getBytes(Charset.defaultCharset()).length + 14);
    }

    @Override // defpackage.dc1
    public final byte[] c() {
        return f();
    }

    public final Object clone() {
        try {
            q8 q8Var = (q8) super.clone();
            q8Var.i = new CRC32();
            return q8Var;
        } catch (CloneNotSupportedException e) {
            throw new UnsupportedOperationException(e);
        }
    }

    @Override // defpackage.dc1
    public final gc1 d() {
        return b();
    }

    @Override // defpackage.dc1
    public final void e(byte[] bArr, int i, int i2) throws ZipException {
        if (i2 < 14) {
            throw new ZipException(gg0.b(i2, "The length is too short, only ", " bytes, expected at least 14"));
        }
        long jR = a40.r(bArr, i, 4);
        int i3 = i2 - 4;
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i + 4, bArr2, 0, i3);
        this.i.reset();
        this.i.update(bArr2);
        long value = this.i.getValue();
        if (jR != value) {
            throw new ZipException("Bad CRC checksum, expected " + Long.toHexString(jR) + " instead of " + Long.toHexString(value));
        }
        int iR = (int) a40.r(bArr2, 0, 2);
        int iR2 = (int) a40.r(bArr2, 2, 4);
        if (iR2 < 0 || iR2 > i2 - 14) {
            throw new ZipException(gg0.b(iR2, "Bad symbolic link name length ", " in ASI extra field"));
        }
        this.e = (int) a40.r(bArr2, 6, 2);
        this.f = (int) a40.r(bArr2, 8, 2);
        if (iR2 == 0) {
            this.g = "";
        } else {
            byte[] bArr3 = new byte[iR2];
            System.arraycopy(bArr2, 10, bArr3, 0, iR2);
            this.g = new String(bArr3, Charset.defaultCharset());
        }
        this.h = (iR & 16384) != 0;
        this.d = g(this.d);
        this.d = g(iR);
    }

    @Override // defpackage.dc1
    public final byte[] f() {
        int i = b().d;
        int i2 = i - 4;
        byte[] bArr = new byte[i2];
        byte[] bArr2 = new byte[2];
        a40.J(2, this.d, bArr2);
        System.arraycopy(bArr2, 0, bArr, 0, 2);
        byte[] bytes = this.g.getBytes(Charset.defaultCharset());
        System.arraycopy(ec1.a(bytes.length), 0, bArr, 2, 4);
        byte[] bArr3 = new byte[2];
        a40.J(2, this.e, bArr3);
        System.arraycopy(bArr3, 0, bArr, 6, 2);
        byte[] bArr4 = new byte[2];
        a40.J(2, this.f, bArr4);
        System.arraycopy(bArr4, 0, bArr, 8, 2);
        System.arraycopy(bytes, 0, bArr, 10, bytes.length);
        this.i.reset();
        this.i.update(bArr);
        long value = this.i.getValue();
        byte[] bArr5 = new byte[i];
        System.arraycopy(ec1.a(value), 0, bArr5, 0, 4);
        System.arraycopy(bArr, 0, bArr5, 4, i2);
        return bArr5;
    }

    public final int g(int i) {
        return (!this.g.isEmpty() ? 40960 : (this.h && this.g.isEmpty()) ? 16384 : 32768) | (i & 4095);
    }
}
