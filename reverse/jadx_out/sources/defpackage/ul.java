package defpackage;

import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ul extends z7 {
    public static final /* synthetic */ int r = 0;
    public boolean g;
    public tl h;
    public long i;
    public boolean j;
    public final byte[] k;
    public long l;
    public final byte[] m;
    public final byte[] n;
    public final byte[] o;
    public final int p;
    public final td0 q;

    public ul(BufferedInputStream bufferedInputStream, String str) {
        super(bufferedInputStream, str);
        this.k = new byte[4096];
        this.m = new byte[2];
        this.n = new byte[4];
        this.o = new byte[6];
        ((FilterInputStream) this).in = bufferedInputStream;
        this.p = 512;
        this.q = cc1.a(str);
    }

    public final long A(int i, boolean z) {
        return vl.a(F(i), z);
    }

    public final String B(int i) throws EOFException {
        byte[] bArrF = F(i - 1);
        if (((FilterInputStream) this).in.read() != -1) {
            return this.q.b(bArrF);
        }
        s7.a();
        return null;
    }

    public final int C(byte[] bArr, int i, int i2) throws IOException {
        int iA = s20.a(((FilterInputStream) this).in, bArr, i, i2);
        h(iA);
        if (iA >= i2) {
            return iA;
        }
        s7.a();
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.tl D(boolean r12) throws java.io.IOException {
        /*
            r11 = this;
            r0 = 1
            if (r12 == 0) goto La
            tl r12 = new tl
            r1 = 2
            r12.<init>(r1)
            goto Lf
        La:
            tl r12 = new tl
            r12.<init>(r0)
        Lf:
            r1 = 8
            r2 = 16
            r11.z(r1, r2)
            long r3 = r11.z(r1, r2)
            java.lang.String r5 = defpackage.vl.a
            r5 = 61440(0xf000, double:3.03554E-319)
            long r5 = r5 & r3
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L29
            r12.c(r3)
        L29:
            r11.z(r1, r2)
            r11.z(r1, r2)
            r11.z(r1, r2)
            r11.z(r1, r2)
            long r3 = r11.z(r1, r2)
            r12.d(r3)
            long r3 = r12.h
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            r4 = 0
            if (r3 < 0) goto Lba
            r11.z(r1, r2)
            r12.a()
            r11.z(r1, r2)
            r12.a()
            r11.z(r1, r2)
            r12.a()
            r11.z(r1, r2)
            r12.a()
            long r9 = r11.z(r1, r2)
            int r3 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r3 < 0) goto Lb4
            long r1 = r11.z(r1, r2)
            r12.a()
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r6
            r12.g = r1
            int r1 = (int) r9
            java.lang.String r1 = r11.B(r1)
            r12.j = r1
            if (r5 != 0) goto L92
            java.lang.String r2 = "TRAILER!!!"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L84
            goto L92
        L84:
            java.lang.String r12 = defpackage.ym.D(r1)
            java.lang.String r0 = " Occurred at byte: "
            long r1 = r11.e
            java.lang.String r11 = "Mode 0 only allowed in the trailer. Found entry name: "
            defpackage.s7.k(r11, r12, r0, r1)
            return r4
        L92:
            r1 = 1
            long r9 = r9 - r1
            r1 = 0
            int r2 = r12.f
            if (r2 != 0) goto L9b
            goto Lab
        L9b:
            int r3 = r12.e
            int r3 = r3 + r0
            java.lang.String r0 = r12.j
            if (r0 == 0) goto La6
            int r3 = defpackage.c.h(r3, r9)
        La6:
            int r3 = r3 % r2
            if (r3 <= 0) goto Lab
            int r2 = r2 - r3
            goto Lac
        Lab:
            r2 = r1
        Lac:
            if (r2 <= 0) goto Lb3
            byte[] r0 = r11.n
            r11.C(r0, r1, r2)
        Lb3:
            return r12
        Lb4:
            java.lang.String r11 = "Found illegal entry with negative name length"
            defpackage.s7.x(r11)
            return r4
        Lba:
            java.lang.String r11 = "Found illegal entry with negative length"
            defpackage.s7.x(r11)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul.D(boolean):tl");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.tl E(boolean r11) throws java.io.IOException {
        /*
            r10 = this;
            tl r0 = new tl
            r1 = 8
            r0.<init>(r1)
            r1 = 2
            r10.A(r1, r11)
            r0.b()
            r10.A(r1, r11)
            long r2 = r10.A(r1, r11)
            r4 = 61440(0xf000, double:3.03554E-319)
            long r4 = r4 & r2
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L22
            r0.c(r2)
        L22:
            r10.A(r1, r11)
            r10.A(r1, r11)
            r10.A(r1, r11)
            r10.A(r1, r11)
            r0.b()
            r2 = 4
            r10.A(r2, r11)
            long r8 = r10.A(r1, r11)
            int r1 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            r3 = 0
            if (r1 < 0) goto L94
            long r1 = r10.A(r2, r11)
            r0.d(r1)
            long r1 = r0.h
            int r11 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r11 < 0) goto L8e
            int r11 = (int) r8
            java.lang.String r11 = r10.B(r11)
            r0.j = r11
            if (r4 != 0) goto L6b
            java.lang.String r1 = "TRAILER!!!"
            boolean r1 = r11.equals(r1)
            if (r1 == 0) goto L5d
            goto L6b
        L5d:
            java.lang.String r11 = defpackage.ym.D(r11)
            java.lang.String r0 = "Occurred at byte: "
            long r1 = r10.e
            java.lang.String r10 = "Mode 0 only allowed in the trailer. Found entry: "
            defpackage.s7.k(r10, r11, r0, r1)
            return r3
        L6b:
            r1 = 1
            long r8 = r8 - r1
            r11 = 0
            int r1 = r0.f
            if (r1 != 0) goto L74
            goto L85
        L74:
            int r2 = r0.e
            int r2 = r2 + 1
            java.lang.String r3 = r0.j
            if (r3 == 0) goto L80
            int r2 = defpackage.c.h(r2, r8)
        L80:
            int r2 = r2 % r1
            if (r2 <= 0) goto L85
            int r1 = r1 - r2
            goto L86
        L85:
            r1 = r11
        L86:
            if (r1 <= 0) goto L8d
            byte[] r2 = r10.n
            r10.C(r2, r11, r1)
        L8d:
            return r0
        L8e:
            java.lang.String r10 = "Found illegal entry with negative length"
            defpackage.s7.x(r10)
            return r3
        L94:
            java.lang.String r10 = "Found illegal entry with negative name length"
            defpackage.s7.x(r10)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul.E(boolean):tl");
    }

    public final byte[] F(int i) throws EOFException {
        byte[] bArrB = s20.b(((FilterInputStream) this).in, i);
        h(bArrB.length);
        if (bArrB.length >= i) {
            return bArrB;
        }
        s7.a();
        return null;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        p();
        return this.j ? 0 : 1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.g) {
            return;
        }
        ((FilterInputStream) this).in.close();
        this.g = true;
    }

    @Override // defpackage.z7
    public final x7 j() throws IOException {
        String str;
        p();
        if (this.h != null) {
            while (skip(2147483647L) == 2147483647L) {
            }
        }
        byte[] bArr = this.m;
        C(bArr, 0, bArr.length);
        if (vl.a(bArr, false) == 29127) {
            this.h = E(false);
        } else if (vl.a(bArr, true) == 29127) {
            this.h = E(true);
        } else {
            int length = bArr.length;
            byte[] bArr2 = this.o;
            System.arraycopy(bArr, 0, bArr2, 0, length);
            C(bArr2, bArr.length, this.n.length);
            str = new String(bArr2, StandardCharsets.US_ASCII);
            switch (str) {
                case "070701":
                    this.h = D(false);
                    break;
                case "070702":
                    this.h = D(true);
                    break;
                case "070707":
                    tl tlVar = new tl((short) 4);
                    z(6, 8);
                    tlVar.b();
                    z(6, 8);
                    long jZ = z(6, 8);
                    long j = 61440 & jZ;
                    if (j != 0) {
                        tlVar.c(jZ);
                    }
                    z(6, 8);
                    z(6, 8);
                    z(6, 8);
                    z(6, 8);
                    tlVar.b();
                    z(11, 8);
                    long jZ2 = z(6, 8);
                    if (jZ2 < 0) {
                        s7.x("Found illegal entry with negative name length");
                        return null;
                    }
                    tlVar.d(z(11, 8));
                    if (tlVar.h < 0) {
                        s7.x("Found illegal entry with negative length");
                        return null;
                    }
                    String strB = B((int) jZ2);
                    tlVar.j = strB;
                    if (j == 0 && !strB.equals("TRAILER!!!")) {
                        s7.k("Mode 0 only allowed in the trailer. Found entry: ", ym.D(strB), " Occurred at byte: ", this.e);
                        return null;
                    }
                    this.h = tlVar;
                    break;
                    break;
                default:
                    StringBuilder sbK = gg0.k("Unknown magic [", str, "]. Occurred at byte: ");
                    sbK.append(this.e);
                    throw new IOException(sbK.toString());
            }
        }
        this.i = 0L;
        this.j = false;
        this.l = 0L;
        if (!this.h.j.equals("TRAILER!!!")) {
            return this.h;
        }
        this.j = true;
        long j2 = this.e;
        long j3 = this.p;
        long j4 = j2 % j3;
        long j5 = j4 == 0 ? 0L : j3 - j4;
        while (j5 > 0) {
            long jSkip = skip(j3 - j4);
            if (jSkip <= 0) {
                return null;
            }
            j5 -= jSkip;
        }
        return null;
    }

    public final void p() throws IOException {
        if (this.g) {
            s7.x("Stream closed");
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        p();
        if (i < 0 || i2 < 0 || i > bArr.length - i2) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return 0;
        }
        tl tlVar = this.h;
        if (tlVar == null || this.j) {
            return -1;
        }
        long j = this.i;
        long j2 = tlVar.h;
        if (j != j2) {
            int iMin = (int) Math.min(i2, j2 - j);
            if (iMin < 0) {
                return -1;
            }
            int iC = C(bArr, i, iMin);
            if (this.h.d == 2) {
                for (int i4 = 0; i4 < iC; i4++) {
                    this.l = (this.l + (bArr[i4] & 255)) & 4294967295L;
                }
            }
            if (iC > 0) {
                this.i += iC;
            }
            return iC;
        }
        int i5 = tlVar.f;
        int i6 = (i5 != 0 && (i3 = (int) (j2 % ((long) i5))) > 0) ? i5 - i3 : 0;
        if (i6 > 0) {
            C(this.n, 0, i6);
        }
        this.j = true;
        tl tlVar2 = this.h;
        if (tlVar2.d != 2) {
            return -1;
        }
        long j3 = this.l;
        tlVar2.a();
        if (j3 == (tlVar2.g & 4294967295L)) {
            return -1;
        }
        s7.b(this.e, "CRC Error. Occurred at byte: ");
        return 0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        if (j < 0) {
            s7.h("Negative skip length");
            return 0L;
        }
        p();
        int iMin = (int) Math.min(j, 2147483647L);
        int i = 0;
        while (true) {
            if (i >= iMin) {
                break;
            }
            int length = iMin - i;
            byte[] bArr = this.k;
            if (length > bArr.length) {
                length = bArr.length;
            }
            int i2 = read(bArr, 0, length);
            if (i2 == -1) {
                this.j = true;
                break;
            }
            i += i2;
        }
        return i;
    }

    public final long z(int i, int i2) {
        return z11.B(new String(F(i), StandardCharsets.US_ASCII), i2);
    }
}
