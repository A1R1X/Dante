package defpackage;

import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.util.Arrays;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class gy0 extends FilterInputStream {
    public byte[] d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    public long i;

    public gy0(BufferedInputStream bufferedInputStream) {
        super(bufferedInputStream);
        this.d = new byte[1024];
        this.e = -1;
        this.f = 1024;
        this.g = 1024;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        int i = this.g;
        int i2 = this.f;
        return i < i2 ? i2 - i : ((FilterInputStream) this).in.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (((FilterInputStream) this).in == null || ((FilterInputStream) this).in == System.in) {
            return;
        }
        ((FilterInputStream) this).in.close();
    }

    public final void e(boolean z) {
        int i;
        int i2;
        if (((FilterInputStream) this).in == null) {
            s7.x("Input buffer is closed");
            return;
        }
        if (!this.h || this.e == -1) {
            h(this.d, 0, this.f);
            this.i += this.f;
        } else {
            h(this.d, 0, 4);
            this.i += 4;
            int iR = (int) a40.r(this.d, 0, 4);
            if ((iR & 1) == 1) {
                int i3 = iR >> 1;
                int i4 = (iR >> 4) & 268435455;
                byte[] bArrB = s20.b(((FilterInputStream) this).in, i4);
                if (bArrB.length < i4) {
                    throw new vu0();
                }
                this.i += i4;
                if (z) {
                    int i5 = i3 & 3;
                    int[] iArrV = gg0.v(4);
                    int length = iArrV.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length) {
                            i = 1;
                            break;
                        }
                        i = iArrV[i6];
                        if (i == 1) {
                            i2 = -1;
                        } else if (i == 2) {
                            i2 = 0;
                        } else if (i == 3) {
                            i2 = 1;
                        } else {
                            if (i != 4) {
                                throw null;
                            }
                            i2 = 2;
                        }
                        if (i2 == i5) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                    int iU = gg0.u(i);
                    if (iU != 1) {
                        if (iU == 2) {
                            throw new b40("BZLIB2");
                        }
                        if (iU == 3) {
                            throw new b40("LZO");
                        }
                        throw new b40("this file uses an unsupported compression algorithm.");
                    }
                    Inflater inflater = new Inflater();
                    try {
                        try {
                            inflater.setInput(bArrB, 0, bArrB.length);
                            if (inflater.inflate(this.d) != this.f) {
                                throw new vu0();
                            }
                        } catch (DataFormatException e) {
                            throw new qs("Bad data", e);
                        }
                    } finally {
                        inflater.end();
                    }
                } else {
                    Arrays.fill(this.d, (byte) 0);
                }
            } else {
                h(this.d, 0, this.f);
                this.i += this.f;
            }
        }
        this.e++;
        this.g = 0;
    }

    public final void h(byte[] bArr, int i, int i2) throws vu0 {
        if (s20.a(((FilterInputStream) this).in, bArr, i, i2) < i2) {
            throw new vu0();
        }
    }

    public final byte[] j() {
        byte[] bArr = new byte[1024];
        if (-1 != read(bArr, 0, 1024)) {
            return bArr;
        }
        throw new vu0();
    }

    public final void l(int i, boolean z) {
        this.h = z;
        if (i < 1) {
            s7.x(gg0.b(i, "Block with ", " records found, must be at least 1"));
            return;
        }
        int i2 = i * 1024;
        this.f = i2;
        if (i2 < 1) {
            s7.r("Block size cannot be less than or equal to 0: ", this.f);
            return;
        }
        byte[] bArr = this.d;
        byte[] bArr2 = new byte[i2];
        this.d = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, 1024);
        h(this.d, 1024, this.f - 1024);
        this.e = 0;
        this.g = 1024;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = 0;
        if (i2 == 0) {
            return 0;
        }
        if (i2 % 1024 != 0) {
            s7.h("All reads must be multiple of record size (1024 bytes.");
            return 0;
        }
        while (i3 < i2) {
            if (this.g == this.f) {
                try {
                    e(true);
                } catch (vu0 unused) {
                    return -1;
                }
            }
            int i4 = this.g;
            int i5 = (i4 + i2) - i3;
            int i6 = this.f;
            int i7 = i5 <= i6 ? i2 - i3 : i6 - i4;
            System.arraycopy(this.d, i4, bArr, i, i7);
            this.g += i7;
            i3 += i7;
            i += i7;
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) {
        long j2 = 0;
        if (j % 1024 != 0) {
            s7.h("All reads must be multiple of record size (1024 bytes.");
            return 0L;
        }
        while (j2 < j) {
            int i = this.g;
            int i2 = this.f;
            if (i == i2) {
                try {
                    e(j - j2 < ((long) i2));
                } catch (vu0 unused) {
                    return -1L;
                }
            }
            int i3 = this.g;
            long j3 = j - j2;
            long j4 = i3 + j3;
            int i4 = this.f;
            if (j4 > i4) {
                j3 = i4 - i3;
            }
            this.g = c.h(i3, j3);
            j2 += j3;
        }
        return j2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        throw new IllegalArgumentException("All reads must be multiple of record size (1024 bytes.");
    }
}
