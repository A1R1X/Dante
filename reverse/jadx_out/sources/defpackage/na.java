package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class na implements cv {
    public static final int[] p = {1779033703, -1150833019, 1013904242, -1521486534, 1359893119, -1694144372, 528734635, 1541459225};
    public static final byte[][] q = {new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}, new byte[]{14, 10, 4, 8, 9, 15, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3}, new byte[]{11, 8, 12, 0, 5, 2, 15, 13, 10, 14, 3, 6, 7, 1, 9, 4}, new byte[]{7, 9, 3, 1, 13, 12, 11, 14, 2, 6, 5, 10, 4, 0, 15, 8}, new byte[]{9, 0, 5, 7, 2, 4, 10, 15, 14, 1, 11, 12, 6, 8, 3, 13}, new byte[]{2, 12, 6, 10, 0, 11, 8, 3, 4, 13, 7, 5, 15, 14, 1, 9}, new byte[]{12, 5, 1, 15, 14, 13, 4, 10, 0, 7, 6, 3, 9, 2, 8, 11}, new byte[]{13, 11, 7, 14, 12, 1, 3, 9, 5, 0, 15, 4, 8, 6, 2, 10}, new byte[]{6, 15, 14, 9, 11, 3, 0, 8, 12, 2, 13, 7, 1, 4, 10, 5}, new byte[]{10, 2, 8, 4, 7, 6, 1, 5, 15, 11, 9, 14, 3, 12, 13, 0}};
    public int b = 0;
    public byte[] c = null;
    public byte[] d = null;
    public byte[] e = null;
    public int f = 1;
    public int g = 1;
    public byte[] h = null;
    public int i = 0;
    public int[] j = new int[16];
    public int[] k = null;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int a = 32;

    public na() {
        ((am) bm.a.get()).getClass();
        d(null, null, null);
    }

    public final void a(int i, int i2, int i3, int i4, int i5, int i6) {
        int[] iArr = this.j;
        int i7 = iArr[i3] + iArr[i4] + i;
        iArr[i3] = i7;
        int iRotateRight = Integer.rotateRight(iArr[i6] ^ i7, 16);
        iArr[i6] = iRotateRight;
        int i8 = iArr[i5] + iRotateRight;
        iArr[i5] = i8;
        int iRotateRight2 = Integer.rotateRight(iArr[i4] ^ i8, 12);
        iArr[i4] = iRotateRight2;
        int i9 = iArr[i3] + iRotateRight2 + i2;
        iArr[i3] = i9;
        int iRotateRight3 = Integer.rotateRight(iArr[i6] ^ i9, 8);
        iArr[i6] = iRotateRight3;
        int i10 = iArr[i5] + iRotateRight3;
        iArr[i5] = i10;
        iArr[i4] = Integer.rotateRight(iArr[i4] ^ i10, 7);
    }

    public final void b(int i, byte[] bArr) {
        na naVar = this;
        int[] iArr = naVar.k;
        int[] iArr2 = naVar.j;
        int i2 = 0;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        int length = naVar.k.length;
        int[] iArr3 = p;
        System.arraycopy(iArr3, 0, iArr2, length, 4);
        iArr2[12] = naVar.l ^ iArr3[4];
        iArr2[13] = naVar.m ^ iArr3[5];
        iArr2[14] = naVar.n ^ iArr3[6];
        iArr2[15] = naVar.o ^ iArr3[7];
        int[] iArr4 = new int[16];
        int i3 = i;
        for (int i4 = 0; i4 < 16; i4++) {
            iArr4[i4] = sn0.A(i3, bArr);
            i3 += 4;
        }
        int i5 = 0;
        while (i5 < 10) {
            byte[][] bArr2 = q;
            byte[] bArr3 = bArr2[i5];
            int i6 = i5;
            int[] iArr5 = iArr4;
            naVar.a(iArr4[bArr3[0]], iArr4[bArr3[1]], 0, 4, 8, 12);
            byte[] bArr4 = bArr2[i6];
            a(iArr5[bArr4[2]], iArr5[bArr4[3]], 1, 5, 9, 13);
            byte[] bArr5 = bArr2[i6];
            a(iArr5[bArr5[4]], iArr5[bArr5[5]], 2, 6, 10, 14);
            byte[] bArr6 = bArr2[i6];
            a(iArr5[bArr6[6]], iArr5[bArr6[7]], 3, 7, 11, 15);
            byte[] bArr7 = bArr2[i6];
            a(iArr5[bArr7[8]], iArr5[bArr7[9]], 0, 5, 10, 15);
            byte[] bArr8 = bArr2[i6];
            a(iArr5[bArr8[10]], iArr5[bArr8[11]], 1, 6, 11, 12);
            byte[] bArr9 = bArr2[i6];
            a(iArr5[bArr9[12]], iArr5[bArr9[13]], 2, 7, 8, 13);
            byte[] bArr10 = bArr2[i6];
            int i7 = iArr5[bArr10[14]];
            int i8 = iArr5[bArr10[15]];
            naVar = this;
            naVar.a(i7, i8, 3, 4, 9, 14);
            i5 = i6 + 1;
            iArr4 = iArr5;
        }
        while (true) {
            int[] iArr6 = naVar.k;
            if (i2 >= iArr6.length) {
                return;
            }
            iArr6[i2] = (iArr6[i2] ^ iArr2[i2]) ^ iArr2[i2 + 8];
            i2++;
        }
    }

    public final int c(int i, byte[] bArr) {
        int length = bArr.length;
        int i2 = this.a;
        if (i > length - i2) {
            throw new kg0("output buffer too short");
        }
        this.n = -1;
        int i3 = this.l;
        int i4 = this.i;
        int i5 = i3 + i4;
        this.l = i5;
        if (i5 < 0 && i4 > (-i5)) {
            this.m++;
        }
        b(0, this.h);
        Arrays.fill(this.h, (byte) 0);
        Arrays.fill(this.j, 0);
        int i6 = i2 >>> 2;
        int i7 = i2 & 3;
        int[] iArr = this.k;
        int i8 = i;
        for (int i9 = 0; i9 < i6; i9++) {
            sn0.u(bArr, iArr[i9], i8);
            i8 += 4;
        }
        if (i7 > 0) {
            byte[] bArr2 = new byte[4];
            sn0.u(bArr2, this.k[i6], 0);
            System.arraycopy(bArr2, 0, bArr, (i + i2) - i7, i7);
        }
        Arrays.fill(this.k, 0);
        e();
        return i2;
    }

    public final void d(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.h = new byte[64];
        if (bArr3 != null && bArr3.length > 0) {
            int length = bArr3.length;
            this.b = length;
            if (length > 32) {
                s7.h("Keys > 32 bytes are not supported");
                return;
            }
            byte[] bArr4 = new byte[length];
            this.e = bArr4;
            System.arraycopy(bArr3, 0, bArr4, 0, length);
            System.arraycopy(bArr3, 0, this.h, 0, this.b);
            this.i = 64;
        }
        if (this.k == null) {
            this.k = new int[]{iArr[0] ^ ((this.a | (this.b << 8)) | ((this.f << 16) | (this.g << 24))), iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], 0, 0};
            int[] iArr = p;
            if (bArr != null) {
                if (bArr.length != 8) {
                    s7.h("Salt length must be exactly 8 bytes");
                    return;
                }
                byte[] bArr5 = new byte[8];
                this.c = bArr5;
                System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
                int[] iArr2 = this.k;
                iArr2[4] = iArr2[4] ^ sn0.A(0, bArr);
                int[] iArr3 = this.k;
                iArr3[5] = sn0.A(4, bArr) ^ iArr3[5];
            }
            int[] iArr4 = this.k;
            iArr4[6] = iArr[6];
            iArr4[7] = iArr[7];
            if (bArr2 != null) {
                if (bArr2.length != 8) {
                    s7.h("Personalization length must be exactly 8 bytes");
                    return;
                }
                byte[] bArr6 = new byte[8];
                this.d = bArr6;
                System.arraycopy(bArr2, 0, bArr6, 0, bArr2.length);
                int[] iArr5 = this.k;
                iArr5[6] = iArr5[6] ^ sn0.A(0, bArr2);
                int[] iArr6 = this.k;
                iArr6[7] = iArr6[7] ^ sn0.A(4, bArr2);
            }
        }
    }

    public final void e() {
        this.i = 0;
        this.n = 0;
        this.o = 0;
        this.l = 0;
        this.m = 0;
        this.k = null;
        Arrays.fill(this.h, (byte) 0);
        byte[] bArr = this.e;
        if (bArr != null) {
            System.arraycopy(bArr, 0, this.h, 0, bArr.length);
            this.i = 64;
        }
        d(this.c, this.d, this.e);
    }

    @Override // defpackage.cv
    public final void update(byte[] bArr, int i, int i2) {
        int i3;
        if (bArr == null || i2 == 0) {
            return;
        }
        int i4 = this.i;
        if (i4 != 0) {
            i3 = 64 - i4;
            byte[] bArr2 = this.h;
            if (i3 >= i2) {
                System.arraycopy(bArr, i, bArr2, i4, i2);
                this.i += i2;
            }
            System.arraycopy(bArr, i, bArr2, i4, i3);
            int i5 = this.l + 64;
            this.l = i5;
            if (i5 == 0) {
                this.m++;
            }
            b(0, this.h);
            this.i = 0;
            Arrays.fill(this.h, (byte) 0);
        } else {
            i3 = 0;
        }
        int i6 = i2 + i;
        int i7 = i6 - 64;
        int i8 = i + i3;
        while (i8 < i7) {
            int i9 = this.l + 64;
            this.l = i9;
            if (i9 == 0) {
                this.m++;
            }
            b(i8, bArr);
            i8 += 64;
        }
        i2 = i6 - i8;
        System.arraycopy(bArr, i8, this.h, 0, i2);
        this.i += i2;
    }
}
