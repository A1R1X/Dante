package defpackage;

import android.util.Base64;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class hm0 {
    public static final SecureRandom a = new SecureRandom();

    public static String a(String str) {
        String strD = gg0.d(str, str);
        if (strD.length() < 9) {
            return strD.length() == 0 ? "пусто" : strD;
        }
        return pw0.J0(strD, 4) + (char) 8230 + pw0.K0(strD, 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v26 */
    public static byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3) throws y7 {
        char c;
        int iMax;
        int i;
        boolean z;
        fh0 fh0Var;
        byte[] bArr4;
        int i2;
        int i3;
        int i4;
        int i5;
        zc zcVar;
        byte[] bArr5;
        int i6;
        byte[] bArr6;
        int i7;
        int i8;
        byte[] bArr7;
        zc zcVar2;
        int i9;
        boolean z2;
        byte[] bArr8;
        fh0 fh0Var2;
        int i10;
        byte[] bArr9;
        int i11;
        byte[] bArr10 = new byte[12];
        for (int i12 = 0; i12 < 8; i12++) {
            bArr10[i12 + 4] = (byte) 0;
        }
        zc zcVar3 = new zc();
        g81 g81Var = new g81(bArr.length, bArr);
        byte[] bArrN = z30.n(bArr10);
        byte[] bArrN2 = z30.n(bArr3);
        byte[] bArrN3 = z30.n(bArrN);
        int length = bArrN3.length;
        new gq(14);
        byte[] bArr11 = new byte[length];
        System.arraycopy(bArrN3, 0, bArr11, 0, length);
        zcVar3.g = z30.n(bArrN2);
        byte[] bArr12 = null;
        if (32 != ((byte[]) g81Var.e).length) {
            s7.h("Key must be 256 bits");
            return null;
        }
        if (12 != bArrN3.length) {
            s7.h("Nonce must be 96 bits");
            return null;
        }
        int i13 = zcVar3.j;
        byte[] bArr13 = zcVar3.c;
        byte[] bArr14 = zcVar3.d;
        if (i13 != 0 && Arrays.equals(bArr14, bArrN3) && Arrays.equals(bArr13, (byte[]) g81Var.e)) {
            s7.h("cannot reuse nonce for ChaCha20Poly1305 encryption");
            return null;
        }
        byte[] bArr15 = (byte[]) g81Var.e;
        if (bArr15.length != 32) {
            s7.h("len");
            return null;
        }
        System.arraycopy(bArr15, 0, bArr13, 0, 32);
        System.arraycopy(bArrN3, 0, bArr14, 0, 12);
        ad adVar = zcVar3.a;
        adVar.getClass();
        int[] iArr = adVar.c;
        if (length != 12) {
            s7.h("ChaCha7539 requires exactly 12 bytes of IV");
            return null;
        }
        byte[] bArr16 = (byte[]) g81Var.e;
        if (bArr16 != null) {
            c = '\f';
            if (bArr16.length != 32) {
                s7.h("ChaCha7539 requires 256 bit key");
                return null;
            }
            int length2 = (bArr16.length - 16) / 4;
            int[] iArr2 = ad.j;
            iArr[0] = iArr2[length2];
            iArr[1] = iArr2[length2 + 1];
            iArr[2] = iArr2[length2 + 2];
            iArr[3] = iArr2[length2 + 3];
            int i14 = 0;
            for (int i15 = 0; i15 < 8; i15++) {
                iArr[4 + i15] = sn0.A(i14, bArr16);
                i14 += 4;
            }
        } else {
            c = '\f';
        }
        int i16 = 0;
        for (int i17 = 0; i17 < 3; i17++) {
            iArr[13 + i17] = sn0.A(i16, bArr11);
            i16 += 4;
        }
        int length3 = bArr16.length;
        ((am) bm.a.get()).getClass();
        adVar.b = 0;
        adVar.g = 0;
        adVar.h = 0;
        adVar.i = 0;
        iArr[c] = 0;
        adVar.a(adVar.e);
        adVar.f = true;
        zcVar3.j = 1;
        zcVar3.c(true, false);
        int iMax2 = Math.max(0, bArr2.length) + zcVar3.k;
        int i18 = zcVar3.j;
        if (i18 == 1 || i18 == 2 || i18 == 3) {
            iMax = iMax2 + 16;
        } else {
            if (i18 != 5 && i18 != 6 && i18 != 7) {
                throw new IllegalStateException();
            }
            iMax = Math.max(0, iMax2 - 16);
        }
        byte[] bArr17 = new byte[iMax];
        int length4 = bArr2.length;
        if (length4 < 0) {
            s7.h("'len' cannot be negative");
            return null;
        }
        if (bArr2.length - length4 < 0) {
            throw new qm("Input buffer too short");
        }
        int i19 = zcVar3.j;
        byte[] bArr18 = zc.l;
        fh0 fh0Var3 = zcVar3.b;
        switch (i19) {
            case 1:
            case 2:
                i = 16;
                z = true;
                int i20 = ((int) zcVar3.h) & 15;
                if (i20 != 0) {
                    fh0Var3.d(bArr18, 0, 16 - i20);
                }
                zcVar3.j = 3;
                break;
            case 3:
            case 7:
                i = 16;
                z = true;
                break;
            case 4:
                s7.q("ChaCha20Poly1305 cannot be reused for encryption");
                return null;
            case 5:
            case 6:
                i = 16;
                z = true;
                int i21 = ((int) zcVar3.h) & 15;
                if (i21 != 0) {
                    fh0Var3.d(bArr18, 0, 16 - i21);
                }
                zcVar3.j = 7;
                break;
            default:
                throw new IllegalStateException();
        }
        int i22 = zcVar3.j;
        byte[] bArr19 = zcVar3.e;
        int i23 = 64;
        if (i22 == 3) {
            byte[] bArr20 = bArr18;
            fh0Var = fh0Var3;
            bArr4 = null;
            byte[] bArr21 = bArr17;
            int i24 = i;
            if (zcVar3.k != 0) {
                int i25 = 0;
                while (true) {
                    if (length4 > 0) {
                        length4--;
                        int i26 = zcVar3.k;
                        int i27 = i25 + 1;
                        bArr19[i26] = bArr2[i25];
                        int i28 = i26 + 1;
                        zcVar3.k = i28;
                        if (i28 == 64) {
                            zcVar3.b(0, 64, 0, bArr19, bArr21);
                            fh0Var.d(bArr21, 0, 64);
                            zcVar3.k = 0;
                            i2 = length4;
                            i4 = 64;
                            i3 = i27;
                        } else {
                            i25 = i27;
                        }
                    } else {
                        i2 = length4;
                        i3 = i25;
                        i4 = 0;
                    }
                }
            } else {
                i2 = length4;
                i3 = 0;
                i4 = 0;
            }
            while (i2 >= 64) {
                zc zcVar4 = zcVar3;
                int i29 = i24;
                byte[] bArr22 = bArr21;
                zcVar4.b(i3, 64, i4, bArr2, bArr22);
                fh0Var.d(bArr22, i4, 64);
                i3 += 64;
                i2 -= 64;
                i4 += 64;
                zcVar3 = zcVar4;
                iMax = iMax;
                bArr20 = bArr20;
                bArr21 = bArr22;
                i24 = i29;
            }
            zc zcVar5 = zcVar3;
            i5 = iMax;
            zcVar = zcVar5;
            bArr5 = bArr20;
            i6 = i24;
            bArr6 = bArr21;
            i7 = 3;
            i8 = 7;
            if (i2 > 0) {
                System.arraycopy(bArr2, i3, bArr19, 0, i2);
                zcVar.k = i2;
            }
        } else {
            if (i22 != 7) {
                throw new IllegalStateException();
            }
            int i30 = 0;
            int i31 = 0;
            while (i30 < length4) {
                int i32 = zcVar3.k;
                bArr19[i32] = bArr2[i30];
                int i33 = i32 + 1;
                zcVar3.k = i33;
                byte[] bArr23 = bArr12;
                if (i33 == bArr19.length) {
                    fh0Var3.d(bArr19, 0, i23);
                    bArr8 = bArr18;
                    fh0Var2 = fh0Var3;
                    i10 = i23;
                    bArr9 = bArr17;
                    i11 = i;
                    zcVar3.b(0, 64, i31, bArr19, bArr9);
                    System.arraycopy(bArr19, i10, bArr19, 0, i11);
                    zcVar3.k = i11;
                    i31 += 64;
                } else {
                    bArr8 = bArr18;
                    fh0Var2 = fh0Var3;
                    i10 = i23;
                    bArr9 = bArr17;
                    i11 = i;
                }
                i30++;
                bArr18 = bArr8;
                i = i11;
                bArr17 = bArr9;
                i23 = i10;
                fh0Var3 = fh0Var2;
                bArr12 = bArr23;
            }
            fh0Var = fh0Var3;
            bArr4 = bArr12;
            i5 = iMax;
            zcVar = zcVar3;
            i6 = i;
            bArr5 = bArr18;
            i4 = i31;
            bArr6 = bArr17;
            i7 = 3;
            i8 = 7;
        }
        if (i4 < 0) {
            s7.h("'outOff' cannot be negative");
            return bArr4;
        }
        switch (zcVar.j) {
            case 1:
            case 2:
                int i34 = ((int) zcVar.h) & 15;
                if (i34 != 0) {
                    fh0Var.d(bArr5, 0, 16 - i34);
                }
                zcVar.j = i7;
                break;
            case 3:
            case 7:
                break;
            case 4:
                s7.q("ChaCha20Poly1305 cannot be reused for encryption");
                return bArr4;
            case 5:
            case 6:
                int i35 = ((int) zcVar.h) & 15;
                if (i35 != 0) {
                    fh0Var.d(bArr5, 0, 16 - i35);
                }
                zcVar.j = i8;
                break;
            default:
                throw new IllegalStateException();
        }
        byte[] bArr24 = zcVar.f;
        Arrays.fill(bArr24, (byte) 0);
        int i36 = zcVar.j;
        if (i36 == i7) {
            int i37 = i4;
            bArr7 = bArr6;
            int i38 = zcVar.k;
            if (i37 > i5 - (i38 + 16)) {
                throw new kg0("Output buffer too short");
            }
            if (i38 > 0) {
                i9 = i6;
                zc zcVar6 = zcVar;
                zcVar6.b(0, i38, i37, bArr19, bArr7);
                zcVar2 = zcVar6;
                fh0Var.d(bArr7, i37, zcVar2.k);
            } else {
                zcVar2 = zcVar;
                i9 = i6;
            }
            zcVar2.a(4);
            System.arraycopy(bArr24, 0, bArr7, i37 + zcVar2.k, i9);
            z2 = true;
        } else {
            if (i36 != i8) {
                throw new IllegalStateException();
            }
            int i39 = zcVar.k;
            if (i39 < i6) {
                throw new y7("data too short", 1);
            }
            int i40 = i39 - 16;
            if (i4 > i5 - i40) {
                throw new kg0("Output buffer too short");
            }
            if (i40 > 0) {
                fh0Var.d(bArr19, 0, i40);
                bArr7 = bArr6;
                zcVar.b(0, i40, i4, bArr19, bArr7);
            } else {
                bArr7 = bArr6;
            }
            zcVar.a(8);
            if (bArr24.length - i6 < 0) {
                throw new IndexOutOfBoundsException("'aOff' value invalid for specified length");
            }
            if (i40 > bArr19.length - i6) {
                throw new IndexOutOfBoundsException("'bOff' value invalid for specified length");
            }
            int i41 = 0;
            char c2 = 0;
            while (i41 < i6) {
                ?? r3 = c2 | (bArr24[i41] ^ bArr19[i40 + i41]);
                i41++;
                c2 = r3;
            }
            if (c2 != 0) {
                throw new y7("mac check in ChaCha20Poly1305 failed", z ? 1 : 0);
            }
            z2 = z;
            zcVar2 = zcVar;
        }
        zcVar2.c(false, z2);
        return bArr7;
    }

    public static byte[] c(String str, String str2) throws y7 {
        byte[] bArr = new byte[32];
        SecureRandom secureRandom = a;
        secureRandom.nextBytes(bArr);
        bArr[0] = (byte) (bArr[0] & 248);
        byte b = (byte) (bArr[31] & 127);
        bArr[31] = b;
        bArr[31] = (byte) (b | 64);
        byte[] bArrDecode = Base64.decode(str, 0);
        bArrDecode.getClass();
        byte[] bArrDecode2 = Base64.decode(str2, 0);
        bArrDecode2.getClass();
        byte[] bArr2 = new byte[4];
        secureRandom.nextBytes(bArr2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = (jCurrentTimeMillis / 1000) + 4611686018427387914L;
        int i = (int) ((jCurrentTimeMillis % 1000) * 1000000);
        byte[] bArr3 = new byte[12];
        for (int i2 = 0; i2 < 8; i2++) {
            bArr3[i2] = (byte) ((j >> ((7 - i2) * 8)) & 255);
        }
        for (int i3 = 0; i3 < 4; i3++) {
            bArr3[i3 + 8] = (byte) ((i >> ((3 - i3) * 8)) & 255);
        }
        if (bArrDecode.length != 32 || bArrDecode2.length != 32) {
            s7.h("ключи должны быть 32-байтными");
            return null;
        }
        byte[] bArr4 = new byte[32];
        wa.u(bArrDecode, bArr4);
        Charset charset = rd.a;
        byte[] bytes = "Noise_IKpsk2_25519_ChaCha20Poly1305_BLAKE2s".getBytes(charset);
        bytes.getClass();
        byte[] bArrE = e(bytes);
        byte[] bytes2 = "WireGuard v1 zx2c4 Jason@zx2c4.com".getBytes(charset);
        bytes2.getClass();
        byte[] bArrE2 = e(e(bArrE, bytes2), bArrDecode2);
        byte[] bArr5 = new byte[32];
        wa.u(bArr, bArr5);
        byte[] bArr6 = (byte[]) g(bArrE, bArr5, 1).get(0);
        byte[] bArrE3 = e(bArrE2, bArr5);
        byte[] bArr7 = new byte[32];
        wa.t(bArr, bArrDecode2, bArr7);
        ArrayList arrayListG = g(bArr6, bArr7, 2);
        byte[] bArr8 = (byte[]) arrayListG.get(0);
        byte[] bArrB = b((byte[]) arrayListG.get(1), bArr4, bArrE3);
        byte[] bArrE4 = e(bArrE3, bArrB);
        byte[] bArr9 = new byte[32];
        wa.t(bArrDecode, bArrDecode2, bArr9);
        ArrayList arrayListG2 = g(bArr8, bArr9, 2);
        byte[] bArrW = o8.W(o8.W(o8.W(o8.W(new byte[]{1, 0, 0, 0}, bArr2), bArr5), bArrB), b((byte[]) arrayListG2.get(1), bArr3, bArrE4));
        byte[] bytes3 = "mac1----".getBytes(charset);
        bytes3.getClass();
        byte[] bArrE5 = e(bytes3, bArrDecode2);
        na naVar = new na();
        naVar.b = 0;
        naVar.c = null;
        naVar.d = null;
        naVar.e = null;
        naVar.f = 1;
        naVar.g = 1;
        naVar.h = null;
        naVar.i = 0;
        naVar.j = new int[16];
        naVar.k = null;
        naVar.l = 0;
        naVar.m = 0;
        naVar.n = 0;
        naVar.o = 0;
        naVar.a = 16;
        ((am) bm.a.get()).getClass();
        naVar.d(null, null, bArrE5);
        naVar.update(bArrW, 0, bArrW.length);
        byte[] bArr10 = new byte[16];
        naVar.c(0, bArr10);
        return o8.W(o8.W(bArrW, bArr10), new byte[16]);
    }

    public static byte[] d(String str) {
        str.getClass();
        String strX0 = pw0.x0(pw0.L0(pw0.x0(pw0.L0(pw0.y0(pw0.x0(pw0.L0(str).toString(), "<"), ">")).toString(), "b")).toString(), "0x");
        if (strX0.length() == 0 || strX0.length() % 2 != 0) {
            return null;
        }
        try {
            int length = strX0.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                String strSubstring = strX0.substring(i2, i2 + 2);
                z30.j(16);
                bArr[i] = (byte) Integer.parseInt(strSubstring, 16);
            }
            return bArr;
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] e(byte[]... bArr) {
        na naVar = new na();
        for (byte[] bArr2 : bArr) {
            naVar.update(bArr2, 0, bArr2.length);
        }
        byte[] bArr3 = new byte[32];
        naVar.c(0, bArr3);
        return bArr3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static byte[] f(byte[] bArr, byte[] bArr2) {
        na naVar = new na();
        k00 k00Var = new k00();
        k00Var.a = naVar;
        k00Var.b = 32;
        k00Var.c = 64;
        k00Var.f = new byte[64];
        k00Var.g = new byte[64 + 32];
        g81 g81Var = new g81(bArr.length, bArr);
        byte[] bArr3 = k00Var.g;
        byte[] bArr4 = k00Var.f;
        na naVar2 = k00Var.a;
        naVar2.e();
        byte[] bArr5 = (byte[]) g81Var.e;
        int length = bArr5.length;
        int i = k00Var.c;
        if (length > i) {
            naVar2.update(bArr5, 0, length);
            naVar2.c(0, bArr4);
            length = k00Var.b;
        } else {
            System.arraycopy(bArr5, 0, bArr4, 0, length);
        }
        while (length < bArr4.length) {
            bArr4[length] = 0;
            length++;
        }
        System.arraycopy(bArr4, 0, bArr3, 0, i);
        for (int i2 = 0; i2 < i; i2++) {
            bArr4[i2] = (byte) (bArr4[i2] ^ 54);
        }
        for (int i3 = 0; i3 < i; i3++) {
            bArr3[i3] = (byte) (bArr3[i3] ^ 92);
        }
        naVar2.update(bArr4, 0, bArr4.length);
        k00Var.a.update(bArr2, 0, bArr2.length);
        byte[] bArr6 = new byte[32];
        na naVar3 = k00Var.a;
        byte[] bArr7 = k00Var.g;
        int i4 = k00Var.c;
        naVar3.c(i4, bArr7);
        cr0 cr0Var = k00Var.e;
        if (cr0Var != null) {
            ((cr0) naVar3).e(cr0Var);
            naVar3.update(bArr7, i4, naVar3.a);
        } else {
            naVar3.update(bArr7, 0, bArr7.length);
        }
        naVar3.c(0, bArr6);
        while (i4 < bArr7.length) {
            bArr7[i4] = 0;
            i4++;
        }
        cr0 cr0Var2 = k00Var.d;
        if (cr0Var2 != null) {
            ((cr0) naVar3).e(cr0Var2);
        } else {
            byte[] bArr8 = k00Var.f;
            naVar3.update(bArr8, 0, bArr8.length);
        }
        return bArr6;
    }

    public static ArrayList g(byte[] bArr, byte[] bArr2, int i) {
        byte[] bArrF = f(bArr, bArr2);
        ArrayList arrayList = new ArrayList(i);
        byte[] bArrF2 = new byte[0];
        if (1 <= i) {
            int i2 = 1;
            while (true) {
                bArrF2 = f(bArrF, o8.W(bArrF2, new byte[]{(byte) i2}));
                arrayList.add(bArrF2);
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0212 A[PHI: r10 r19
      0x0212: PHI (r10v2 int) = (r10v1 int), (r10v1 int), (r10v3 int) binds: [B:87:0x01d6, B:89:0x01de, B:91:0x01f1] A[DONT_GENERATE, DONT_INLINE]
      0x0212: PHI (r19v2 long) = (r19v1 long), (r19v1 long), (r19v4 long) binds: [B:87:0x01d6, B:89:0x01de, B:91:0x01f1] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int h(java.lang.String r23, java.lang.String r24, java.lang.String r25, int r26, java.lang.String r27, int r28, int r29, int r30, defpackage.cz r31, java.lang.String r32, defpackage.k7 r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 669
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm0.h(java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, int, int, int, cz, java.lang.String, k7):int");
    }

    public static String j(String str) {
        Object rq0Var;
        byte[] bArrDecode;
        try {
            bArrDecode = Base64.decode(str, 0);
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (bArrDecode.length != 32) {
            throw new IllegalArgumentException("приватный ключ должен быть 32 байта");
        }
        byte[] bArr = new byte[32];
        wa.u(bArrDecode, bArr);
        rq0Var = Base64.encodeToString(bArr, 2);
        if (rq0Var instanceof rq0) {
            rq0Var = "";
        }
        return (String) rq0Var;
    }
}
