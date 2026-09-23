package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class zn extends ph {
    public InputStream d;
    public i20 e;
    public final byte[] f;

    public zn(InputStream inputStream) {
        i20 i20Var = new i20(inputStream);
        this.f = new byte[1];
        this.e = i20Var;
        this.d = inputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        i20 i20Var = this.e;
        if (i20Var != null) {
            return i20Var.e.b();
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        try {
            i20 i20Var = this.e;
            byte[] bArr = r20.a;
            if (i20Var != null) {
                try {
                    i20Var.close();
                } catch (IOException unused) {
                }
            }
            this.e = null;
        } finally {
            InputStream inputStream = this.d;
            if (inputStream != null) {
                inputStream.close();
                this.d = null;
            }
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        i20 i20Var = this.e;
        if (i20Var == null) {
            return -1;
        }
        try {
            int iH = i20Var.h(bArr, i, i2);
            this.e.f.d.j();
            if (iH == -1) {
                i20 i20Var2 = this.e;
                byte[] bArr2 = r20.a;
                if (i20Var2 != null) {
                    try {
                        i20Var2.close();
                    } catch (IOException unused) {
                    }
                }
                this.e = null;
            }
            return iH;
        } catch (RuntimeException e) {
            throw new IOException("Invalid Deflate64 input", e);
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] bArr;
        int i;
        do {
            bArr = this.f;
            i = read(bArr);
            if (i == -1) {
                return -1;
            }
        } while (i == 0);
        if (i == 1) {
            return bArr[0] & 255;
        }
        s7.q(c40.k("Invalid return value from read: ", i));
        return 0;
    }
}
