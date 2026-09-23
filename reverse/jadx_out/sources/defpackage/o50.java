package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class o50 extends InputStream {
    public static final /* synthetic */ int n = 0;
    public InputStream d;
    public final h8 e;
    public k50 f;
    public final rn0 g;
    public final n50 h;
    public long l;
    public boolean i = false;
    public boolean j = false;
    public final byte[] k = new byte[1];
    public IOException m = null;

    public o50(InputStream inputStream, long j, byte b, int i) throws b31, ql {
        h8 h8Var = h8.a;
        if (j < -1) {
            throw new b31("Uncompressed size is too big");
        }
        int i2 = b & 255;
        if (i2 > 224) {
            throw new ql("Invalid LZMA properties byte");
        }
        int i3 = i2 / 45;
        int i4 = i2 - (i3 * 45);
        int i5 = i4 / 9;
        int i6 = i4 - (i5 * 9);
        if (i < 0 || i > 2147483632) {
            throw new b31("LZMA dictionary is too big for this implementation");
        }
        if (j < -1 || i6 < 0 || i6 > 8 || i5 < 0 || i5 > 4 || i3 < 0 || i3 > 4) {
            throw new IllegalArgumentException();
        }
        this.d = inputStream;
        this.e = h8Var;
        int iE = e(i);
        if (j >= 0 && iE > j) {
            iE = e((int) j);
        }
        this.f = new k50(e(iE), h8Var);
        rn0 rn0Var = new rn0(inputStream);
        this.g = rn0Var;
        this.h = new n50(this.f, rn0Var, i6, i5, i3);
        this.l = j;
    }

    public static int e(int i) {
        if (i < 0 || i > 2147483632) {
            s7.h("LZMA dictionary is too big for this implementation");
            return 0;
        }
        if (i < 4096) {
            i = 4096;
        }
        return (i + 15) & (-16);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.d != null) {
            k50 k50Var = this.f;
            if (k50Var != null) {
                this.e.b(k50Var.a);
                this.f = null;
            }
            try {
                this.d.close();
            } finally {
                this.d = null;
            }
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        long j;
        rn0 rn0Var = this.g;
        n50 n50Var = this.h;
        if (i < 0 || i2 < 0 || (i3 = i + i2) < 0 || i3 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return 0;
        }
        if (this.d == null) {
            throw new qs("Stream closed");
        }
        IOException iOException = this.m;
        if (iOException != null) {
            throw iOException;
        }
        if (this.i) {
            return -1;
        }
        int i4 = i;
        int i5 = i2;
        int i6 = 0;
        while (i5 > 0) {
            try {
                long j2 = this.l;
                int i7 = (j2 < 0 || j2 >= ((long) i5)) ? i5 : (int) j2;
                k50 k50Var = this.f;
                int i8 = k50Var.b;
                int i9 = k50Var.d;
                if (i8 - i9 <= i7) {
                    k50Var.f = i8;
                } else {
                    k50Var.f = i9 + i7;
                }
                try {
                    n50Var.a();
                    j = -1;
                } catch (ql e) {
                    j = -1;
                    if (this.l == -1) {
                        if (n50Var.b[0] == -1) {
                            this.i = true;
                            rn0Var.d();
                        }
                    }
                    throw e;
                }
                k50 k50Var2 = this.f;
                int i10 = k50Var2.d;
                int i11 = k50Var2.c;
                int i12 = i10 - i11;
                if (i10 == k50Var2.b) {
                    k50Var2.d = 0;
                }
                System.arraycopy(k50Var2.a, i11, bArr, i4, i12);
                k50Var2.c = k50Var2.d;
                i4 += i12;
                i5 -= i12;
                i6 += i12;
                long j3 = this.l;
                if (j3 >= 0) {
                    long j4 = j3 - i12;
                    this.l = j4;
                    if (j4 == 0) {
                        this.i = true;
                    }
                }
                if (this.i) {
                    k50 k50Var3 = this.f;
                    if (k50Var3.g > 0) {
                        throw new ql();
                    }
                    if (!(rn0Var.b == 0)) {
                        if (this.l == j || !this.j) {
                            throw new ql();
                        }
                        int i13 = k50Var3.b;
                        int i14 = k50Var3.d;
                        if (i13 - i14 <= 1) {
                            k50Var3.f = i13;
                        } else {
                            k50Var3.f = i14 + 1;
                        }
                        try {
                            n50Var.a();
                        } catch (ql e2) {
                            if (!(n50Var.b[0] == -1)) {
                                throw e2;
                            }
                            rn0Var.d();
                            if (rn0Var.b == 0) {
                            }
                        }
                        throw new ql();
                    }
                    k50 k50Var4 = this.f;
                    if (k50Var4 != null) {
                        this.e.b(k50Var4.a);
                        this.f = null;
                    }
                    if (i6 == 0) {
                        return -1;
                    }
                    return i6;
                }
            } catch (IOException e3) {
                this.m = e3;
                throw e3;
            }
        }
        return i6;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.k;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
}
