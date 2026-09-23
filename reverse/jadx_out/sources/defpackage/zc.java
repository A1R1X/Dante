package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class zc {
    public static final byte[] l = new byte[15];
    public final ad a;
    public final fh0 b;
    public final byte[] c;
    public final byte[] d;
    public final byte[] e;
    public final byte[] f;
    public byte[] g;
    public long h;
    public long i;
    public int j;
    public int k;

    public zc() {
        fh0 fh0Var = new fh0();
        this.c = new byte[32];
        this.d = new byte[12];
        this.e = new byte[80];
        this.f = new byte[16];
        this.j = 0;
        ad adVar = new ad();
        adVar.b = 0;
        adVar.c = new int[16];
        adVar.d = new int[16];
        adVar.e = new byte[64];
        adVar.f = false;
        adVar.a = 20;
        this.a = adVar;
        this.b = fh0Var;
    }

    public final void a(int i) {
        int i2 = ((int) this.i) & 15;
        fh0 fh0Var = this.b;
        if (i2 != 0) {
            fh0Var.d(l, 0, 16 - i2);
        }
        byte[] bArr = new byte[16];
        long j = this.h;
        sn0.u(bArr, (int) (j & 4294967295L), 0);
        sn0.u(bArr, (int) (j >>> 32), 4);
        long j2 = this.i;
        sn0.u(bArr, (int) (j2 & 4294967295L), 8);
        sn0.u(bArr, (int) (j2 >>> 32), 12);
        fh0Var.d(bArr, 0, 16);
        byte[] bArr2 = this.f;
        if (16 > bArr2.length) {
            throw new kg0("Output buffer is too short.");
        }
        if (fh0Var.o > 0) {
            fh0Var.c();
        }
        int i3 = fh0Var.q;
        int i4 = fh0Var.p;
        int i5 = i3 + (i4 >>> 26);
        int i6 = fh0Var.r + (i5 >>> 26);
        int i7 = fh0Var.s + (i6 >>> 26);
        int i8 = i6 & 67108863;
        int i9 = fh0Var.t + (i7 >>> 26);
        int i10 = i7 & 67108863;
        int i11 = ((i9 >>> 26) * 5) + (i4 & 67108863);
        int i12 = i9 & 67108863;
        int i13 = (i5 & 67108863) + (i11 >>> 26);
        int i14 = i11 & 67108863;
        int i15 = i14 + 5;
        int i16 = i13 + (i15 >>> 26);
        int i17 = i8 + (i16 >>> 26);
        int i18 = i10 + (i17 >>> 26);
        int i19 = (i12 + (i18 >>> 26)) - 67108864;
        int i20 = (i19 >>> 31) - 1;
        int i21 = ~i20;
        fh0Var.p = (i14 & i21) | (i15 & 67108863 & i20);
        fh0Var.q = (i13 & i21) | (i16 & 67108863 & i20);
        fh0Var.r = (i8 & i21) | (i17 & 67108863 & i20);
        fh0Var.s = (i18 & 67108863 & i20) | (i10 & i21);
        fh0Var.t = (i12 & i21) | (i19 & i20);
        long j3 = (((r3 << 26) | r15) & 4294967295L) + (fh0Var.j & 4294967295L);
        long j4 = (((r13 >>> 12) | (r11 << 14)) & 4294967295L) + (fh0Var.l & 4294967295L);
        sn0.u(bArr2, (int) j3, 0);
        long j5 = (((r3 >>> 6) | (r13 << 20)) & 4294967295L) + (fh0Var.k & 4294967295L) + (j3 >>> 32);
        sn0.u(bArr2, (int) j5, 4);
        long j6 = j4 + (j5 >>> 32);
        sn0.u(bArr2, (int) j6, 8);
        sn0.u(bArr2, (int) ((((r11 >>> 18) | (r5 << 8)) & 4294967295L) + (fh0Var.m & 4294967295L) + (j6 >>> 32)), 12);
        fh0Var.o = 0;
        fh0Var.t = 0;
        fh0Var.s = 0;
        fh0Var.r = 0;
        fh0Var.q = 0;
        fh0Var.p = 0;
        this.j = i;
    }

    public final void b(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        if (i3 > bArr2.length - i2) {
            throw new kg0("Output buffer too short");
        }
        this.a.b(i, i2, i3, bArr, bArr2);
        long j = this.i;
        long j2 = i2;
        if (Long.MIN_VALUE + j <= (-9223371761976868928L) - j2) {
            this.i = j + j2;
        } else {
            s7.q("Limit exceeded");
        }
    }

    public final void c(boolean z, boolean z2) {
        fh0 fh0Var = this.b;
        Arrays.fill(this.e, (byte) 0);
        if (z) {
            Arrays.fill(this.f, (byte) 0);
        }
        this.h = 0L;
        this.i = 0L;
        this.k = 0;
        switch (this.j) {
            case 1:
            case 5:
                break;
            case 2:
            case 3:
            case 4:
                this.j = 4;
                return;
            case 6:
            case 7:
            case 8:
                this.j = 5;
                break;
            default:
                throw new IllegalStateException();
        }
        if (z2) {
            ad adVar = this.a;
            adVar.b = 0;
            adVar.g = 0;
            adVar.h = 0;
            adVar.i = 0;
            adVar.c[12] = 0;
            adVar.a(adVar.e);
        }
        byte[] bArr = new byte[64];
        try {
            this.a.b(0, 64, 0, bArr, bArr);
            fh0Var.a(new g81(32, bArr));
            Arrays.fill(bArr, (byte) 0);
            byte[] bArr2 = this.g;
            if (bArr2 != null) {
                int length = bArr2.length;
                if (length < 0) {
                    s7.h("'len' cannot be negative");
                    return;
                }
                if (bArr2.length - length < 0) {
                    throw new qm("Input buffer too short");
                }
                int i = this.j;
                if (i == 1) {
                    this.j = 2;
                } else if (i != 2) {
                    if (i == 4) {
                        s7.q("ChaCha20Poly1305 cannot be reused for encryption");
                        return;
                    } else if (i == 5) {
                        this.j = 6;
                    } else if (i != 6) {
                        throw new IllegalStateException();
                    }
                }
                if (length > 0) {
                    long j = this.h;
                    long j2 = length;
                    if (Long.MIN_VALUE + j > Long.MAX_VALUE - j2) {
                        s7.q("Limit exceeded");
                    } else {
                        this.h = j + j2;
                        fh0Var.d(bArr2, 0, length);
                    }
                }
            }
        } catch (Throwable th) {
            Arrays.fill(bArr, (byte) 0);
            throw th;
        }
    }
}
