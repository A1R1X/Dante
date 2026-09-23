package defpackage;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import java.util.zip.ZipException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class yb1 extends z7 {
    public static final byte[] u = ec1.a(67324752);
    public static final byte[] v = ec1.a(33639248);
    public static final byte[] w = ec1.a(134695760);
    public static final byte[] x = {65, 80, 75, 32, 83, 105, 103, 32, 66, 108, 111, 99, 107, 32, 52, 50};
    public static final BigInteger y = BigInteger.valueOf(Long.MAX_VALUE);
    public final td0 g;
    public final boolean h;
    public final Inflater i;
    public final ByteBuffer j;
    public xb1 k;
    public boolean l;
    public boolean m;
    public ByteArrayInputStream n;
    public final byte[] o;
    public final byte[] p;
    public final byte[] q;
    public final byte[] r;
    public final byte[] s;
    public int t;

    /* JADX WARN: Illegal instructions before constructor call */
    public yb1(BufferedInputStream bufferedInputStream) {
        String strName = StandardCharsets.UTF_8.name();
        super(bufferedInputStream, strName);
        this.i = new Inflater(true);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(512);
        this.j = byteBufferAllocate;
        this.o = new byte[30];
        this.p = new byte[1024];
        this.q = new byte[2];
        this.r = new byte[4];
        this.s = new byte[16];
        ((FilterInputStream) this).in = new PushbackInputStream(bufferedInputStream, byteBufferAllocate.capacity());
        this.g = cc1.a(strName);
        this.h = true;
        byteBufferAllocate.limit(0);
    }

    public static boolean C(int i, byte[] bArr) {
        byte[] bArr2 = zb1.d;
        if (i < bArr2.length) {
            return false;
        }
        return p(bArr2, bArr) || p(zb1.f, bArr) || p(zb1.e, bArr) || p(ec1.a(808471376L), bArr);
    }

    public static boolean p(byte[] bArr, byte[] bArr2) {
        for (int i = 0; i < bArr.length; i++) {
            if (bArr2[i] != bArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.z7
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public vb1 j() {
        return B();
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0444  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.vb1 B() {
        /*
            Method dump skipped, instructions count: 1113
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb1.B():vb1");
    }

    public final void D(byte[] bArr, int i, int i2) throws IOException {
        if (i < 0) {
            throw new IOException(String.format("Negative offset %,d into buffer", Integer.valueOf(i)));
        }
        ((PushbackInputStream) ((FilterInputStream) this).in).unread(bArr, i, i2);
        l(i2);
    }

    public final void E() throws IOException {
        byte[] bArr = this.r;
        G(0, bArr);
        ec1 ec1Var = new ec1(0, bArr);
        if (134695760 == ec1Var.d) {
            G(0, bArr);
            ec1Var = new ec1(0, bArr);
        }
        this.k.a.setCrc(ec1Var.d);
        byte[] bArr2 = this.s;
        G(0, bArr2);
        long jR = a40.r(bArr2, 8, 4);
        if (jR != 33639248 && jR != 67324752) {
            long jLongValue = ac1.b(0, bArr2).longValue();
            if (jLongValue < 0) {
                throw new ZipException("broken archive, entry with negative compressed size");
            }
            this.k.a.setCompressedSize(jLongValue);
            long jLongValue2 = ac1.b(8, bArr2).longValue();
            if (jLongValue2 < 0) {
                throw new ZipException("broken archive, entry with negative size");
            }
            this.k.a.setSize(jLongValue2);
            return;
        }
        D(bArr2, 8, 8);
        long jR2 = a40.r(bArr2, 0, 4);
        if (jR2 < 0) {
            throw new ZipException("broken archive, entry with negative compressed size");
        }
        this.k.a.setCompressedSize(jR2);
        long jR3 = a40.r(bArr2, 4, 4);
        if (jR3 < 0) {
            throw new ZipException("broken archive, entry with negative size");
        }
        this.k.a.setSize(jR3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        r4 = r1 - r5;
        java.lang.System.arraycopy(r2, r5, r2, 0, r4);
        G(r4, r2);
        java.lang.System.arraycopy(r2, 0, r0, 0, r1);
        G(r1, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        r1 = defpackage.a40.r(r0, 0, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        if (r1 == 134695760) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if (r1 != 808471376) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != 134695760) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        java.lang.System.arraycopy(r0, 4, r0, 0, r0.length - 4);
        G(r0.length - 4, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007b, code lost:
    
        throw new defpackage.d31("Unsupported feature " + defpackage.c31.i + " used in archive.");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean F() throws java.io.IOException {
        /*
            r14 = this;
            byte[] r0 = r14.o
            r1 = 30
            r2 = 22
            int r1 = java.lang.Math.min(r1, r2)
            byte[] r2 = new byte[r1]
            r3 = 0
            r14.G(r3, r2)
            r4 = r3
        L11:
            r5 = r3
        L12:
            r6 = 4092(0xffc, float:5.734E-42)
            if (r4 > r6) goto L90
            int r7 = r1 + (-4)
            if (r5 > r7) goto L90
            r6 = 4
            long r7 = defpackage.a40.r(r2, r5, r6)     // Catch: java.io.EOFException -> La5
            r9 = 67324752(0x4034b50, double:3.3262847E-316)
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r10 = 808471376(0x30304b50, double:3.994379325E-315)
            r12 = 134695760(0x8074b50, double:6.65485477E-316)
            if (r9 != 0) goto L2d
            goto L36
        L2d:
            int r9 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r9 != 0) goto L32
            goto L36
        L32:
            int r9 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r9 != 0) goto L7c
        L36:
            int r4 = r1 - r5
            java.lang.System.arraycopy(r2, r5, r2, r3, r4)     // Catch: java.io.EOFException -> La5
            r14.G(r4, r2)     // Catch: java.io.EOFException -> La5
            java.lang.System.arraycopy(r2, r3, r0, r3, r1)     // Catch: java.io.EOFException -> La5
            r14.G(r1, r0)     // Catch: java.io.EOFException -> La5
            long r1 = defpackage.a40.r(r0, r3, r6)
            int r4 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r4 == 0) goto L61
            int r4 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            r5 = 1
            if (r4 != 0) goto L52
            goto L56
        L52:
            int r1 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r1 != 0) goto L60
        L56:
            int r1 = r0.length
            int r1 = r1 - r6
            java.lang.System.arraycopy(r0, r6, r0, r3, r1)
            int r1 = r0.length
            int r1 = r1 - r6
            r14.G(r1, r0)
        L60:
            return r5
        L61:
            d31 r14 = new d31
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported feature "
            r0.<init>(r1)
            c31 r1 = defpackage.c31.i
            r0.append(r1)
            java.lang.String r1 = " used in archive."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r14.<init>(r0)
            throw r14
        L7c:
            byte[] r9 = defpackage.zb1.f     // Catch: java.io.EOFException -> La5
            long r9 = defpackage.a40.r(r9, r3, r6)     // Catch: java.io.EOFException -> La5
            int r6 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r6 != 0) goto L8b
            int r1 = r1 - r5
            r14.D(r2, r5, r1)     // Catch: java.io.EOFException -> La5
            return r3
        L8b:
            int r5 = r5 + 1
            int r4 = r4 + 1
            goto L12
        L90:
            if (r4 >= r6) goto L9d
            int r5 = r1 + (-3)
            r6 = 3
            java.lang.System.arraycopy(r2, r5, r2, r3, r6)     // Catch: java.io.EOFException -> La5
            r14.G(r6, r2)     // Catch: java.io.EOFException -> La5
            goto L11
        L9d:
            java.util.zip.ZipException r14 = new java.util.zip.ZipException     // Catch: java.io.EOFException -> La5
            java.lang.String r0 = "Cannot find zip signature within the first 4096 bytes"
            r14.<init>(r0)     // Catch: java.io.EOFException -> La5
            throw r14     // Catch: java.io.EOFException -> La5
        La5:
            java.util.zip.ZipException r14 = new java.util.zip.ZipException
            java.lang.String r0 = "Cannot find zip signature within the file"
            r14.<init>(r0)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb1.F():boolean");
    }

    public final void G(int i, byte[] bArr) throws IOException {
        int length = bArr.length - i;
        int iA = s20.a(((FilterInputStream) this).in, bArr, i, length);
        h(iA);
        if (iA >= length) {
            return;
        }
        s7.a();
    }

    public final int H() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        if (i != -1) {
            h(1L);
        }
        return i;
    }

    public final void I(long j) throws IOException {
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        while (j2 < j) {
            long length = j - j2;
            InputStream inputStream = ((FilterInputStream) this).in;
            byte[] bArr = this.p;
            if (bArr.length <= length) {
                length = bArr.length;
            }
            int i = inputStream.read(bArr, 0, (int) length);
            if (i == -1) {
                return;
            }
            long j3 = i;
            h(j3);
            j2 += j3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0067, code lost:
    
        defpackage.s7.x("Truncated ZIP file");
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006c, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a A[PHI: r3
      0x001a: PHI (r3v2 int) = (r3v1 int), (r3v9 int) binds: [B:6:0x0012, B:8:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J() throws java.io.IOException {
        /*
            r7 = this;
            int r0 = r7.t
            if (r0 <= 0) goto Le
            long r0 = (long) r0
            r2 = 46
            long r0 = r0 * r2
            r2 = 30
            long r0 = r0 - r2
            r7.I(r0)
        Le:
            r0 = 0
            r1 = -1
            r2 = r0
            r3 = r1
        L12:
            if (r2 != 0) goto L1a
            int r3 = r7.H()
            if (r3 <= r1) goto L67
        L1a:
            byte[] r2 = defpackage.zb1.f
            r4 = r2[r0]
            if (r3 != r4) goto L6d
            int r3 = r7.H()
            r4 = 1
            r5 = r2[r4]
            if (r3 == r5) goto L31
            if (r3 == r1) goto L67
            r2 = r2[r0]
            if (r3 != r2) goto L6d
        L2f:
            r2 = r4
            goto L12
        L31:
            int r3 = r7.H()
            r5 = 2
            r6 = r2[r5]
            if (r3 == r6) goto L41
            if (r3 == r1) goto L67
            r2 = r2[r0]
            if (r3 != r2) goto L6d
            goto L2f
        L41:
            int r3 = r7.H()
            if (r3 == r1) goto L67
            r6 = 3
            r6 = r2[r6]
            if (r3 != r6) goto L62
            r1 = 16
            r7.I(r1)
            byte[] r1 = r7.q
            r7.G(r0, r1)
            long r0 = defpackage.a40.r(r1, r0, r5)
            int r0 = (int) r0
            if (r0 < 0) goto L67
            long r0 = (long) r0
            r7.I(r0)
            return
        L62:
            r2 = r2[r0]
            if (r3 != r2) goto L6d
            goto L2f
        L67:
            java.lang.String r7 = "Truncated ZIP file"
            defpackage.s7.x(r7)
            return
        L6d:
            r2 = r0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb1.J():void");
    }

    public final boolean K(vb1 vb1Var) {
        int i;
        if (vb1Var.getCompressedSize() != -1 || (i = vb1Var.d) == 8) {
            return true;
        }
        fc1 fc1Var = fc1.e;
        if (i == 9) {
            return true;
        }
        boolean z = vb1Var.j.e;
        return false;
    }

    public final boolean L(vb1 vb1Var) {
        int i;
        if (!vb1Var.j.e || (i = vb1Var.d) == 8) {
            return true;
        }
        fc1 fc1Var = fc1.e;
        return i == 9;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.l) {
            return;
        }
        this.l = true;
        try {
            ((FilterInputStream) this).in.close();
        } finally {
            this.i.end();
        }
    }

    @Override // defpackage.z7
    public final boolean e(x7 x7Var) {
        if (x7Var instanceof vb1) {
            vb1 vb1Var = (vb1) x7Var;
            int i = ic1.b;
            if (!vb1Var.j.f && ic1.d(vb1Var) && L(vb1Var) && K(vb1Var)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0120  */
    @Override // java.io.FilterInputStream, java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int read(byte[] r20, int r21, int r22) throws java.util.zip.DataFormatException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 783
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb1.read(byte[], int, int):int");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws DataFormatException, IOException {
        long j2 = 0;
        if (j < 0) {
            s7.h("Negative skip value");
            return 0L;
        }
        while (j2 < j) {
            long length = j - j2;
            byte[] bArr = this.p;
            if (bArr.length <= length) {
                length = bArr.length;
            }
            int i = read(bArr, 0, (int) length);
            if (i == -1) {
                break;
            }
            j2 += i;
        }
        return j2;
    }

    public final void z() throws EOFException {
        long compressedSize = this.k.a.getCompressedSize() - this.k.e;
        while (compressedSize > 0) {
            long j = ((FilterInputStream) this).in.read(this.j.array(), 0, (int) Math.min(this.j.capacity(), compressedSize));
            if (j < 0) {
                throw new EOFException("Truncated ZIP entry: ".concat(ym.D(this.k.a.getName())));
            }
            h(j);
            compressedSize -= j;
        }
    }
}
