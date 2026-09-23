package defpackage;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class l50 extends InputStream {
    public final h8 d;
    public DataInputStream e;
    public k50 f;
    public qn0 g;
    public n50 h;
    public int i = 0;
    public boolean j = false;
    public boolean k = true;
    public boolean l = true;
    public boolean m = false;
    public IOException n = null;
    public final byte[] o = new byte[1];

    public l50(InputStream inputStream, int i, h8 h8Var) {
        inputStream.getClass();
        this.d = h8Var;
        this.e = new DataInputStream(inputStream);
        this.g = new qn0(h8Var);
        this.f = new k50(h(i), h8Var);
    }

    public static int h(int i) {
        if (i >= 4096 && i <= 2147483632) {
            return (i + 15) & (-16);
        }
        s7.h(c40.k("Unsupported dictionary size ", i));
        return 0;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        DataInputStream dataInputStream = this.e;
        if (dataInputStream == null) {
            throw new qs("Stream closed");
        }
        IOException iOException = this.n;
        if (iOException != null) {
            throw iOException;
        }
        boolean z = this.j;
        int i = this.i;
        return z ? i : Math.min(i, dataInputStream.available());
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.e != null) {
            k50 k50Var = this.f;
            if (k50Var != null) {
                byte[] bArr = k50Var.a;
                h8 h8Var = this.d;
                h8Var.b(bArr);
                this.f = null;
                h8Var.b(this.g.c);
                this.g = null;
            }
            try {
                this.e.close();
            } finally {
                this.e = null;
            }
        }
    }

    public final void e() throws IOException {
        int unsignedByte = this.e.readUnsignedByte();
        if (unsignedByte == 0) {
            this.m = true;
            k50 k50Var = this.f;
            if (k50Var != null) {
                byte[] bArr = k50Var.a;
                h8 h8Var = this.d;
                h8Var.b(bArr);
                this.f = null;
                h8Var.b(this.g.c);
                this.g = null;
                return;
            }
            return;
        }
        if (unsignedByte >= 224 || unsignedByte == 1) {
            this.l = true;
            this.k = false;
            k50 k50Var2 = this.f;
            k50Var2.c = 0;
            k50Var2.d = 0;
            k50Var2.e = 0;
            k50Var2.f = 0;
            k50Var2.a[k50Var2.b - 1] = 0;
        } else if (this.k) {
            throw new ql();
        }
        if (unsignedByte < 128) {
            if (unsignedByte > 2) {
                throw new ql();
            }
            this.j = false;
            this.i = this.e.readUnsignedShort() + 1;
            return;
        }
        this.j = true;
        int i = (unsignedByte & 31) << 16;
        this.i = i;
        this.i = this.e.readUnsignedShort() + 1 + i;
        int unsignedShort = this.e.readUnsignedShort();
        int i2 = unsignedShort + 1;
        if (unsignedByte >= 192) {
            this.l = false;
            int unsignedByte2 = this.e.readUnsignedByte();
            if (unsignedByte2 > 224) {
                throw new ql();
            }
            int i3 = unsignedByte2 / 45;
            int i4 = unsignedByte2 - (i3 * 45);
            int i5 = i4 / 9;
            int i6 = i4 - (i5 * 9);
            if (i6 + i5 > 4) {
                throw new ql();
            }
            this.h = new n50(this.f, this.g, i6, i5, i3);
        } else {
            if (this.l) {
                throw new ql();
            }
            if (unsignedByte >= 160) {
                this.h.b();
            }
        }
        qn0 qn0Var = this.g;
        DataInputStream dataInputStream = this.e;
        qn0Var.getClass();
        if (i2 < 5) {
            throw new ql();
        }
        if (dataInputStream.readUnsignedByte() != 0) {
            throw new ql();
        }
        qn0Var.b = dataInputStream.readInt();
        qn0Var.a = -1;
        int i7 = unsignedShort - 4;
        byte[] bArr2 = qn0Var.c;
        int length = bArr2.length - i7;
        qn0Var.d = length;
        dataInputStream.readFully(bArr2, length, i7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b2, code lost:
    
        return r1;
     */
    @Override // java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int read(byte[] r8, int r9, int r10) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 194
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l50.read(byte[], int, int):int");
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.o;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
}
