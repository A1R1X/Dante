package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import java.util.Arrays;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class f9 extends ph {
    public int d;
    public int e;
    public int f;
    public boolean g;
    public final sb h;
    public int i;
    public la j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public char w;
    public na1 x;

    public f9(InputStream inputStream) throws IOException {
        sb sbVar = new sb(0);
        sbVar.e = -1;
        this.h = sbVar;
        this.k = 1;
        this.j = new la(inputStream == System.in ? vf.h(inputStream) : inputStream, ByteOrder.BIG_ENDIAN);
        la laVar = this.j;
        if (laVar != null) {
            int iE = (int) laVar.e(8);
            int iE2 = (int) this.j.e(8);
            int iE3 = (int) this.j.e(8);
            if (iE != 66 || iE2 != 90 || iE3 != 104) {
                throw new IOException("Stream is not in the BZip2 format");
            }
            int iE4 = (int) this.j.e(8);
            if (iE4 < 49 || iE4 > 57) {
                s7.x("BZip2 block size is invalid");
            } else {
                this.f = iE4 - 48;
                this.n = 0;
            }
        } else {
            s7.x("No InputStream");
        }
        l();
    }

    public static int e(la laVar, int i) throws IOException {
        long jE = laVar.e(i);
        if (jE >= 0) {
            return (int) jE;
        }
        s7.x("Unexpected end of stream");
        return 0;
    }

    public static void h(int i, int i2, String str) throws IOException {
        if (i < 0) {
            s7.x(gg0.s("Corrupted input, ", str, " value negative"));
        } else {
            if (i < i2) {
                return;
            }
            s7.x(gg0.s("Corrupted input, ", str, " value too big"));
        }
    }

    public final int A() throws IOException {
        if (this.r > this.d) {
            this.k = 5;
            j();
            l();
            return z();
        }
        this.q = this.p;
        na1 na1Var = this.x;
        byte[] bArr = (byte[]) na1Var.o;
        int i = this.v;
        int i2 = bArr[i] & 255;
        this.p = i2;
        h(i, ((int[]) na1Var.n).length, "su_tPos");
        this.v = ((int[]) this.x.n)[this.v];
        this.r++;
        this.k = 6;
        this.h.j(i2);
        return i2;
    }

    public final int B() {
        if (this.s >= this.w) {
            this.r++;
            this.o = 0;
            return A();
        }
        int i = this.p;
        this.h.j(i);
        this.s++;
        this.k = 7;
        return i;
    }

    public final int C() throws IOException {
        if (this.r > this.d) {
            j();
            l();
            return z();
        }
        this.q = this.p;
        na1 na1Var = this.x;
        byte[] bArr = (byte[]) na1Var.o;
        int i = this.v;
        int i2 = bArr[i] & 255;
        h(i, ((int[]) na1Var.n).length, "su_tPos");
        this.v = ((int[]) this.x.n)[this.v];
        int i3 = this.t;
        if (i3 == 0) {
            int i4 = this.u;
            this.t = wa.i[i4] - 1;
            int i5 = i4 + 1;
            this.u = i5;
            if (i5 == 512) {
                this.u = 0;
            }
        } else {
            this.t = i3 - 1;
        }
        int i6 = i2 ^ (this.t == 1 ? 1 : 0);
        this.p = i6;
        this.r++;
        this.k = 3;
        this.h.j(i6);
        return i6;
    }

    public final int D() {
        if (this.s < this.w) {
            this.h.j(this.p);
            this.s++;
            return this.p;
        }
        this.k = 2;
        this.r++;
        this.o = 0;
        return C();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        la laVar = this.j;
        if (laVar != null) {
            try {
                laVar.close();
            } finally {
                this.x = null;
                this.j = null;
            }
        }
    }

    public final void j() throws IOException {
        int i = ~this.h.e;
        int i2 = this.l;
        if (i2 == i) {
            int i3 = this.n;
            this.n = i ^ ((i3 >>> 31) | (i3 << 1));
        } else {
            int i4 = this.m;
            this.n = ((i4 >>> 31) | (i4 << 1)) ^ i2;
            s7.x("BZip2 CRC error");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v53, types: [int] */
    /* JADX WARN: Type inference failed for: r5v27, types: [int] */
    /* JADX WARN: Type inference failed for: r5v33, types: [int] */
    public final void l() throws IOException {
        char[] cArr;
        char c;
        int i;
        char c2;
        la laVar = this.j;
        char cE = (char) e(laVar, 8);
        char cE2 = (char) e(laVar, 8);
        char cE3 = (char) e(laVar, 8);
        char cE4 = (char) e(laVar, 8);
        char cE5 = (char) e(laVar, 8);
        char cE6 = (char) e(laVar, 8);
        char c3 = 0;
        if (cE == 23 && cE2 == 'r' && cE3 == 'E' && cE4 == '8' && cE5 == 'P' && cE6 == 144) {
            int iE = e(this.j, 32);
            this.m = iE;
            this.k = 0;
            this.x = null;
            if (iE == this.n) {
                return;
            }
            s7.x("BZip2 CRC error");
            return;
        }
        if (cE != '1' || cE2 != 'A' || cE3 != 'Y' || cE4 != '&' || cE5 != 'S' || cE6 != 'Y') {
            this.k = 0;
            s7.x("Bad block header");
            return;
        }
        this.l = e(laVar, 32);
        int i2 = 1;
        this.g = e(laVar, 1) == 1;
        if (this.x == null) {
            this.x = new na1(this.f);
        }
        la laVar2 = this.j;
        this.e = e(laVar2, 24);
        la laVar3 = this.j;
        na1 na1Var = this.x;
        boolean[] zArr = (boolean[]) na1Var.a;
        byte[] bArr = (byte[]) na1Var.m;
        byte[] bArr2 = (byte[]) na1Var.c;
        byte[] bArr3 = (byte[]) na1Var.d;
        int i3 = 0;
        for (int i4 = 0; i4 < 16; i4++) {
            if (e(laVar3, 1) != 0) {
                i3 |= 1 << i4;
            }
        }
        Arrays.fill(zArr, false);
        for (int i5 = 0; i5 < 16; i5++) {
            if ((i3 & (1 << i5)) != 0) {
                int i6 = i5 << 4;
                for (int i7 = 0; i7 < 16; i7++) {
                    if (e(laVar3, 1) != 0) {
                        zArr[i6 + i7] = true;
                    }
                }
            }
        }
        na1 na1Var2 = this.x;
        boolean[] zArr2 = (boolean[]) na1Var2.a;
        byte[] bArr4 = (byte[]) na1Var2.b;
        int i8 = 0;
        int i9 = 0;
        while (i8 < 256) {
            if (zArr2[i8]) {
                c2 = c3;
                bArr4[i9] = (byte) i8;
                i9++;
            } else {
                c2 = c3;
            }
            i8++;
            c3 = c2;
        }
        char c4 = c3;
        this.i = i9;
        int i10 = i9 + 2;
        int iE2 = e(laVar3, 3);
        int iE3 = e(laVar3, 15);
        if (iE3 < 0) {
            s7.x("Corrupted input, nSelectors value negative");
            return;
        }
        h(i10, 259, "alphaSize");
        h(iE2, 7, "nGroups");
        for (int i11 = c4; i11 < iE3; i11++) {
            int i12 = c4;
            while (e(laVar3, 1) != 0) {
                i12++;
            }
            if (i11 < 18002) {
                bArr3[i11] = (byte) i12;
            }
        }
        int iMin = Math.min(iE3, 18002);
        int i13 = iE2;
        while (true) {
            i13--;
            if (i13 < 0) {
                break;
            } else {
                bArr[i13] = (byte) i13;
            }
        }
        for (int i14 = c4; i14 < iMin; i14++) {
            int i15 = bArr3[i14] & 255;
            h(i15, 6, "selectorMtf");
            byte b = bArr[i15];
            while (i15 > 0) {
                bArr[i15] = bArr[i15 - 1];
                i15--;
            }
            bArr[c4] = b;
            bArr2[i14] = b;
        }
        char[][] cArr2 = (char[][]) na1Var.l;
        for (int i16 = c4; i16 < iE2; i16++) {
            int iE4 = e(laVar3, 5);
            char[] cArr3 = cArr2[i16];
            for (int i17 = c4; i17 < i10; i17++) {
                while (e(laVar3, 1) != 0) {
                    iE4 += e(laVar3, 1) != 0 ? -1 : 1;
                }
                cArr3[i17] = (char) iE4;
            }
        }
        na1 na1Var3 = this.x;
        char[][] cArr4 = (char[][]) na1Var3.l;
        int[] iArr = (int[]) na1Var3.i;
        int[][] iArr2 = (int[][]) na1Var3.f;
        int[][] iArr3 = (int[][]) na1Var3.g;
        int[][] iArr4 = (int[][]) na1Var3.h;
        int i18 = c4;
        while (i18 < iE2) {
            char[] cArr5 = cArr4[i18];
            int i19 = i2;
            int i20 = i10;
            char c5 = c4;
            char c6 = ' ';
            while (true) {
                i20--;
                if (i20 < 0) {
                    break;
                }
                char c7 = cArr5[i20];
                if (c7 > c5) {
                    c5 = c7;
                }
                if (c7 < c6) {
                    c6 = c7;
                }
            }
            int[] iArr5 = iArr2[i18];
            int[] iArr6 = iArr3[i18];
            int[] iArr7 = iArr4[i18];
            char[] cArr6 = cArr4[i18];
            char c8 = c4;
            for (int i21 = c6; i21 <= c5; i21++) {
                int i22 = c4;
                while (i22 < i10) {
                    char c9 = c6;
                    if (cArr6[i22] == i21) {
                        iArr7[c8] = i22;
                        c8++;
                    }
                    i22++;
                    c6 = c9;
                }
            }
            char c10 = c6;
            int i23 = 23;
            while (true) {
                i23--;
                if (i23 <= 0) {
                    break;
                }
                iArr6[i23] = c4;
                iArr5[i23] = c4;
            }
            for (int i24 = c4; i24 < i10; i24++) {
                char c11 = cArr6[i24];
                h(c11, 258, "length");
                int i25 = c11 + 1;
                iArr6[i25] = iArr6[i25] + 1;
            }
            int i26 = iArr6[c4];
            for (int i27 = i19; i27 < 23; i27++) {
                i26 += iArr6[i27];
                iArr6[i27] = i26;
            }
            int i28 = iArr6[c10];
            int i29 = c4;
            char c12 = c10;
            while (c12 <= c5) {
                ?? r22 = c12 + 1;
                int i30 = iArr6[r22];
                int i31 = (i30 - i28) + i29;
                iArr5[c12] = i31 - 1;
                i29 = i31 << 1;
                c12 = r22;
                i28 = i30;
            }
            for (int i32 = c10 + 1; i32 <= c5; i32++) {
                iArr6[i32] = ((iArr5[i32 - 1] + 1) << 1) - iArr6[i32];
            }
            iArr[i18] = c10;
            i18++;
            i2 = i19;
        }
        int i33 = i2;
        na1 na1Var4 = this.x;
        byte[] bArr5 = (byte[]) na1Var4.o;
        int[] iArr8 = (int[]) na1Var4.e;
        byte[] bArr6 = (byte[]) na1Var4.c;
        byte[] bArr7 = (byte[]) na1Var4.b;
        char[] cArr7 = (char[]) na1Var4.k;
        int[] iArr9 = (int[]) na1Var4.i;
        int[][] iArr10 = (int[][]) na1Var4.f;
        int[][] iArr11 = (int[][]) na1Var4.g;
        int[][] iArr12 = (int[][]) na1Var4.h;
        int i34 = this.f * 100000;
        int i35 = 256;
        while (true) {
            i35--;
            if (i35 < 0) {
                break;
            }
            cArr7[i35] = (char) i35;
            iArr8[i35] = c4;
        }
        int i36 = this.i + 1;
        na1 na1Var5 = this.x;
        int i37 = ((byte[]) na1Var5.c)[c4] & 255;
        h(i37, 6, "zt");
        int[] iArr13 = ((int[][]) na1Var5.f)[i37];
        int i38 = ((int[]) na1Var5.i)[i37];
        h(i38, 258, "zn");
        int iE5 = e(this.j, i38);
        int i39 = i38;
        while (iE5 > iArr13[i39]) {
            int i40 = i39 + 1;
            h(i40, 258, "zn");
            i39 = i40;
            iE5 = (iE5 << 1) | e(this.j, i33);
            i33 = 1;
        }
        int i41 = iE5 - ((int[][]) na1Var5.g)[i37][i39];
        h(i41, 258, "zvec");
        int i42 = ((int[][]) na1Var5.h)[i37][i41];
        int i43 = bArr6[c4] & 255;
        h(i43, 6, "zt");
        int[] iArr14 = iArr11[i43];
        int[] iArr15 = iArr10[i43];
        int[] iArr16 = iArr12[i43];
        int i44 = iArr9[i43];
        int i45 = -1;
        int[] iArr17 = iArr16;
        int i46 = 49;
        char c13 = c4;
        while (i42 != i36) {
            int[] iArr18 = iArr9;
            int[][] iArr19 = iArr10;
            int[][] iArr20 = iArr11;
            int i47 = i36;
            if (i42 == 0 || i42 == 1) {
                int[] iArr21 = iArr14;
                int i48 = -1;
                int i49 = 1;
                while (true) {
                    if (i42 != 0) {
                        cArr = cArr7;
                        if (i42 != 1) {
                            break;
                        } else {
                            i48 += i49 << 1;
                        }
                    } else {
                        i48 += i49;
                        cArr = cArr7;
                    }
                    if (i46 == 0) {
                        ?? r5 = c13 + 1;
                        h(r5, 18002, "groupNo");
                        int i50 = bArr6[r5] & 255;
                        h(i50, 6, "zt");
                        iArr21 = iArr20[i50];
                        int[] iArr22 = iArr19[i50];
                        iArr17 = iArr12[i50];
                        i44 = iArr18[i50];
                        c13 = r5;
                        iArr15 = iArr22;
                        i46 = 49;
                    } else {
                        i46--;
                    }
                    int i51 = i44;
                    h(i51, 258, "zn");
                    i44 = i51;
                    int iE6 = e(laVar2, i51);
                    int i52 = i44;
                    while (iE6 > iArr15[i52]) {
                        int i53 = i52 + 1;
                        h(i53, 258, "zn");
                        iE6 = (iE6 << 1) | e(laVar2, 1);
                        i52 = i53;
                    }
                    int i54 = iE6 - iArr21[i52];
                    h(i54, 258, "zvec");
                    i49 <<= 1;
                    i42 = iArr17[i54];
                    cArr7 = cArr;
                }
                h(i48, ((byte[]) this.x.o).length, "s");
                char c14 = cArr[0];
                h(c14, 256, "yy");
                byte b2 = bArr7[c14];
                int i55 = b2 & 255;
                iArr8[i55] = i48 + 1 + iArr8[i55];
                int i56 = i45 + 1;
                int i57 = i56 + i48;
                h(i57, ((byte[]) this.x.o).length, "lastShadow");
                Arrays.fill(bArr5, i56, i57 + 1, b2);
                if (i57 >= i34) {
                    s7.x(c40.j(i57, i34, "Block overrun while expanding RLE in MTF, ", " exceeds "));
                    return;
                }
                i45 = i57;
                iArr9 = iArr18;
                iArr10 = iArr19;
                iArr11 = iArr20;
                i36 = i47;
                iArr14 = iArr21;
                cArr7 = cArr;
            } else {
                i45++;
                if (i45 >= i34) {
                    s7.x(c40.j(i45, i34, "Block overrun in MTF, ", " exceeds "));
                    return;
                }
                h(i42, 257, "nextSym");
                int i58 = i42 - 1;
                char c15 = cArr7[i58];
                int[] iArr23 = iArr14;
                h(c15, 256, "yy");
                byte b3 = bArr7[c15];
                int i59 = b3 & 255;
                iArr8[i59] = iArr8[i59] + 1;
                bArr5[i45] = b3;
                if (i42 <= 16) {
                    while (i58 > 0) {
                        int i60 = i58 - 1;
                        cArr7[i58] = cArr7[i60];
                        i58 = i60;
                    }
                    c = c4;
                } else {
                    c = c4;
                    System.arraycopy(cArr7, c, cArr7, 1, i58);
                }
                cArr7[c] = c15;
                if (i46 == 0) {
                    ?? r52 = c13 + 1;
                    h(r52, 18002, "groupNo");
                    int i61 = bArr6[r52] & 255;
                    h(i61, 6, "zt");
                    int[] iArr24 = iArr20[i61];
                    int[] iArr25 = iArr19[i61];
                    int[] iArr26 = iArr12[i61];
                    i = iArr18[i61];
                    c13 = r52;
                    iArr23 = iArr24;
                    iArr15 = iArr25;
                    iArr17 = iArr26;
                    i46 = 49;
                } else {
                    i46--;
                    i = i44;
                }
                h(i, 258, "zn");
                int iE7 = e(laVar2, i);
                int i62 = i;
                while (iE7 > iArr15[i62]) {
                    i62++;
                    h(i62, 258, "zn");
                    iE7 = (iE7 << 1) | e(laVar2, 1);
                }
                int i63 = iE7 - iArr23[i62];
                h(i63, 258, "zvec");
                i42 = iArr17[i63];
                i44 = i;
                iArr9 = iArr18;
                iArr10 = iArr19;
                iArr11 = iArr20;
                i36 = i47;
                iArr14 = iArr23;
            }
            c4 = 0;
        }
        this.d = i45;
        this.h.e = -1;
        this.k = 1;
    }

    public final int p() throws IOException {
        switch (this.k) {
            case 0:
                return -1;
            case 1:
                return z();
            case 2:
                throw new IllegalStateException();
            case 3:
                if (this.p != this.q) {
                    this.k = 2;
                    this.o = 1;
                    return C();
                }
                int i = this.o + 1;
                this.o = i;
                if (i < 4) {
                    this.k = 2;
                    return C();
                }
                na1 na1Var = this.x;
                byte[] bArr = (byte[]) na1Var.o;
                int i2 = this.v;
                this.w = (char) (bArr[i2] & 255);
                h(i2, ((int[]) na1Var.n).length, "su_tPos");
                this.v = ((int[]) this.x.n)[this.v];
                int i3 = this.t;
                if (i3 == 0) {
                    int i4 = this.u;
                    this.t = wa.i[i4] - 1;
                    int i5 = i4 + 1;
                    this.u = i5;
                    if (i5 == 512) {
                        this.u = 0;
                    }
                } else {
                    this.t = i3 - 1;
                }
                this.s = 0;
                this.k = 4;
                if (this.t == 1) {
                    this.w = (char) (this.w ^ 1);
                }
                return D();
            case 4:
                return D();
            case 5:
                throw new IllegalStateException();
            case 6:
                if (this.p != this.q) {
                    this.o = 1;
                    return A();
                }
                int i6 = this.o + 1;
                this.o = i6;
                if (i6 < 4) {
                    return A();
                }
                h(this.v, ((byte[]) this.x.o).length, "su_tPos");
                na1 na1Var2 = this.x;
                byte[] bArr2 = (byte[]) na1Var2.o;
                int i7 = this.v;
                this.w = (char) (bArr2[i7] & 255);
                this.v = ((int[]) na1Var2.n)[i7];
                this.s = 0;
                return B();
            case 7:
                return B();
            default:
                throw new IllegalStateException();
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (i < 0) {
            throw new IndexOutOfBoundsException(gg0.b(i, "offs(", ") < 0."));
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException(gg0.b(i2, "len(", ") < 0."));
        }
        int i3 = i + i2;
        if (i3 > bArr.length) {
            StringBuilder sb = new StringBuilder("offs(");
            sb.append(i);
            sb.append(") + len(");
            sb.append(i2);
            sb.append(") > dest.length(");
            throw new IndexOutOfBoundsException(gg0.g(sb, bArr.length, ")."));
        }
        if (this.j == null) {
            s7.x("Stream closed");
            return 0;
        }
        if (i2 == 0) {
            return 0;
        }
        int i4 = i;
        while (i4 < i3) {
            int iP = p();
            if (iP < 0) {
                break;
            }
            bArr[i4] = (byte) iP;
            i4++;
        }
        if (i4 == i) {
            return -1;
        }
        return i4 - i;
    }

    public final int z() throws IOException {
        na1 na1Var;
        if (this.k == 0 || (na1Var = this.x) == null) {
            return -1;
        }
        int[] iArr = (int[]) na1Var.j;
        int i = this.d + 1;
        int[] iArr2 = (int[]) na1Var.n;
        if (iArr2 == null || iArr2.length < i) {
            iArr2 = new int[i];
            na1Var.n = iArr2;
        }
        byte[] bArr = (byte[]) na1Var.o;
        iArr[0] = 0;
        System.arraycopy((int[]) na1Var.e, 0, iArr, 1, 256);
        int i2 = iArr[0];
        for (int i3 = 1; i3 <= 256; i3++) {
            i2 += iArr[i3];
            iArr[i3] = i2;
        }
        int i4 = this.d;
        for (int i5 = 0; i5 <= i4; i5++) {
            int i6 = bArr[i5] & 255;
            int i7 = iArr[i6];
            iArr[i6] = i7 + 1;
            h(i7, i, "tt index");
            iArr2[i7] = i5;
        }
        int i8 = this.e;
        if (i8 < 0 || i8 >= iArr2.length) {
            s7.x("Stream corrupted");
            return 0;
        }
        this.v = iArr2[i8];
        this.o = 0;
        this.r = 0;
        this.p = 256;
        if (!this.g) {
            return A();
        }
        this.t = 0;
        this.u = 0;
        return C();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.j != null) {
            return p();
        }
        s7.x("Stream closed");
        return 0;
    }
}
