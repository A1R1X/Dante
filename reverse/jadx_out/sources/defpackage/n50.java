package defpackage;

import java.lang.reflect.Array;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class n50 {
    public final int a;
    public final int[] b = new int[4];
    public final sb c = new sb(8);
    public final short[][] d;
    public final short[] e;
    public final short[] f;
    public final short[] g;
    public final short[] h;
    public final short[][] i;
    public final short[][] j;
    public final short[][] k;
    public final short[] l;
    public final k50 m;
    public final pn0 n;
    public final gu o;
    public final yh p;
    public final yh q;

    public n50(k50 k50Var, pn0 pn0Var, int i, int i2, int i3) {
        Class cls = Short.TYPE;
        this.d = (short[][]) Array.newInstance((Class<?>) cls, 12, 16);
        this.e = new short[12];
        this.f = new short[12];
        this.g = new short[12];
        this.h = new short[12];
        this.i = (short[][]) Array.newInstance((Class<?>) cls, 12, 16);
        this.j = (short[][]) Array.newInstance((Class<?>) cls, 4, 64);
        this.k = new short[][]{new short[2], new short[2], new short[4], new short[4], new short[8], new short[8], new short[16], new short[16], new short[32], new short[32]};
        this.l = new short[16];
        this.a = (1 << i3) - 1;
        this.p = new yh(this);
        this.q = new yh(this);
        this.m = k50Var;
        this.n = pn0Var;
        this.o = new gu(this, i, i2);
        b();
    }

    public final void a() throws ql {
        int i;
        int iC;
        k50 k50Var = this.m;
        int i2 = k50Var.g;
        if (i2 > 0) {
            k50Var.a(k50Var.h, i2);
        }
        while (true) {
            int i3 = k50Var.d;
            int i4 = k50Var.f;
            pn0 pn0Var = this.n;
            if (i3 >= i4) {
                pn0Var.d();
                return;
            }
            int i5 = i3 & this.a;
            short[][] sArr = this.d;
            sb sbVar = this.c;
            int iA = 1;
            if (pn0Var.a(sArr[sbVar.e], i5) == 0) {
                gu guVar = this.o;
                k50 k50Var2 = ((n50) guVar.d).m;
                int i6 = k50Var2.d;
                int i7 = i6 - 1;
                if (i6 <= 0) {
                    i7 += k50Var2.b;
                }
                int i8 = k50Var2.a[i7] & 255;
                int i9 = guVar.a;
                bl0 bl0Var = ((bl0[]) guVar.c)[(i8 >> (8 - i9)) + ((i6 & guVar.b) << i9)];
                short[] sArr2 = (short[]) bl0Var.d;
                n50 n50Var = (n50) ((gu) bl0Var.e).d;
                k50 k50Var3 = n50Var.m;
                pn0 pn0Var2 = n50Var.n;
                sb sbVar2 = n50Var.c;
                if (sbVar2.e < 7) {
                    do {
                        iA = (iA << 1) | pn0Var2.a(sArr2, iA);
                    } while (iA < 256);
                } else {
                    int i10 = n50Var.b[0];
                    int i11 = k50Var3.d;
                    int i12 = (i11 - i10) - 1;
                    if (i10 >= i11) {
                        i12 += k50Var3.b;
                    }
                    int i13 = k50Var3.a[i12] & 255;
                    int i14 = 1;
                    int i15 = 256;
                    do {
                        i13 <<= 1;
                        int i16 = i13 & i15;
                        int iA2 = pn0Var2.a(sArr2, i15 + i16 + i14);
                        i14 = (i14 << 1) | iA2;
                        i15 &= (~i16) ^ (0 - iA2);
                    } while (i14 < 256);
                    iA = i14;
                }
                byte[] bArr = k50Var3.a;
                int i17 = k50Var3.d;
                int i18 = i17 + 1;
                k50Var3.d = i18;
                bArr[i17] = (byte) iA;
                if (k50Var3.e < i18) {
                    k50Var3.e = i18;
                }
                int i19 = sbVar2.e;
                if (i19 <= 3) {
                    sbVar2.e = 0;
                } else if (i19 <= 9) {
                    sbVar2.e = i19 - 3;
                } else {
                    sbVar2.e = i19 - 6;
                }
            } else {
                int iA3 = pn0Var.a(this.e, sbVar.e);
                int[] iArr = this.b;
                if (iA3 == 0) {
                    sbVar.e = sbVar.e >= 7 ? 10 : 7;
                    iArr[3] = iArr[2];
                    iArr[2] = iArr[1];
                    iArr[1] = iArr[0];
                    iC = this.p.c(i5);
                    int iB = pn0Var.b(this.j[iC < 6 ? iC - 2 : 3]);
                    if (iB < 4) {
                        iArr[0] = iB;
                    } else {
                        int i20 = iB >> 1;
                        int i21 = ((iB & 1) | 2) << (i20 - 1);
                        iArr[0] = i21;
                        if (iB < 14) {
                            short[] sArr3 = this.k[iB - 4];
                            int i22 = 1;
                            int i23 = 0;
                            int i24 = 0;
                            while (true) {
                                int iA4 = pn0Var.a(sArr3, i22);
                                i22 = (i22 << 1) | iA4;
                                int i25 = i24 + 1;
                                i23 |= iA4 << i24;
                                if (i22 >= sArr3.length) {
                                    break;
                                } else {
                                    i24 = i25;
                                }
                            }
                            iArr[0] = i21 | i23;
                        } else {
                            int i26 = i20 - 5;
                            int i27 = 0;
                            do {
                                pn0Var.d();
                                int i28 = pn0Var.a >>> 1;
                                pn0Var.a = i28;
                                int i29 = pn0Var.b;
                                int i30 = (i29 - i28) >>> 31;
                                pn0Var.b = i29 - (i28 & (i30 - 1));
                                i27 = (i27 << 1) | (1 - i30);
                                i26--;
                            } while (i26 != 0);
                            int i31 = i21 | (i27 << 4);
                            iArr[0] = i31;
                            int i32 = 1;
                            int i33 = 0;
                            int i34 = 0;
                            while (true) {
                                short[] sArr4 = this.l;
                                int iA5 = pn0Var.a(sArr4, i32);
                                i32 = (i32 << 1) | iA5;
                                int i35 = i34 + 1;
                                i33 |= iA5 << i34;
                                if (i32 >= sArr4.length) {
                                    break;
                                } else {
                                    i34 = i35;
                                }
                            }
                            iArr[0] = i31 | i33;
                        }
                    }
                } else {
                    if (pn0Var.a(this.f, sbVar.e) == 0) {
                        if (pn0Var.a(this.i[sbVar.e], i5) == 0) {
                            sbVar.e = sbVar.e >= 7 ? 11 : 9;
                        }
                        iC = iA;
                    } else {
                        if (pn0Var.a(this.g, sbVar.e) == 0) {
                            i = iArr[1];
                        } else {
                            if (pn0Var.a(this.h, sbVar.e) == 0) {
                                i = iArr[2];
                            } else {
                                i = iArr[3];
                                iArr[3] = iArr[2];
                            }
                            iArr[2] = iArr[1];
                        }
                        iArr[1] = iArr[0];
                        iArr[0] = i;
                    }
                    sbVar.e = sbVar.e < 7 ? 8 : 11;
                    iA = this.q.c(i5);
                    iC = iA;
                }
                k50Var.a(iArr[0], iC);
            }
        }
    }

    public final void b() {
        int[] iArr = this.b;
        int i = 0;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        this.c.e = 0;
        int i2 = 0;
        while (true) {
            short[][] sArr = this.d;
            if (i2 >= sArr.length) {
                break;
            }
            pn0.c(sArr[i2]);
            i2++;
        }
        pn0.c(this.e);
        pn0.c(this.f);
        pn0.c(this.g);
        pn0.c(this.h);
        int i3 = 0;
        while (true) {
            short[][] sArr2 = this.i;
            if (i3 >= sArr2.length) {
                break;
            }
            pn0.c(sArr2[i3]);
            i3++;
        }
        int i4 = 0;
        while (true) {
            short[][] sArr3 = this.j;
            if (i4 >= sArr3.length) {
                break;
            }
            pn0.c(sArr3[i4]);
            i4++;
        }
        int i5 = 0;
        while (true) {
            short[][] sArr4 = this.k;
            if (i5 >= sArr4.length) {
                break;
            }
            pn0.c(sArr4[i5]);
            i5++;
        }
        pn0.c(this.l);
        while (true) {
            bl0[] bl0VarArr = (bl0[]) this.o.c;
            if (i >= bl0VarArr.length) {
                this.p.f();
                this.q.f();
                return;
            } else {
                pn0.c((short[]) bl0VarArr[i].d);
                i++;
            }
        }
    }
}
