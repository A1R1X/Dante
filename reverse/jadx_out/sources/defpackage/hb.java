package defpackage;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class hb implements pb, ob, Cloneable, ByteChannel {
    public as0 d;
    public long e;

    public final rb A(int i) {
        if (i == 0) {
            return rb.g;
        }
        wa.d(this.e, 0L, i);
        as0 as0Var = this.d;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            as0Var.getClass();
            int i5 = as0Var.c;
            int i6 = as0Var.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            as0Var = as0Var.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        as0 as0Var2 = this.d;
        int i7 = 0;
        while (i2 < i) {
            as0Var2.getClass();
            bArr[i7] = as0Var2.a;
            i2 += as0Var2.c - as0Var2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = as0Var2.b;
            as0Var2.d = true;
            i7++;
            as0Var2 = as0Var2.f;
        }
        return new ds0(bArr, iArr);
    }

    public final as0 B(int i) {
        if (i < 1 || i > 8192) {
            s7.h("unexpected capacity");
            return null;
        }
        as0 as0Var = this.d;
        if (as0Var == null) {
            as0 as0VarB = cs0.b();
            this.d = as0VarB;
            as0VarB.g = as0VarB;
            as0VarB.f = as0VarB;
            return as0VarB;
        }
        as0 as0Var2 = as0Var.g;
        as0Var2.getClass();
        if (as0Var2.c + i <= 8192 && as0Var2.e) {
            return as0Var2;
        }
        as0 as0VarB2 = cs0.b();
        as0Var2.b(as0VarB2);
        return as0VarB2;
    }

    public final void C(int i, byte[] bArr) {
        bArr.getClass();
        long j = i;
        wa.d(bArr.length, 0L, j);
        int i2 = 0;
        while (i2 < i) {
            as0 as0VarB = B(1);
            int iMin = Math.min(i - i2, 8192 - as0VarB.c);
            int i3 = i2 + iMin;
            o8.M(as0VarB.c, i2, i3, bArr, as0VarB.a);
            as0VarB.c += iMin;
            i2 = i3;
        }
        this.e += j;
    }

    public final void D(nv0 nv0Var) {
        nv0Var.getClass();
        while (nv0Var.b(8192L, this) != -1) {
        }
    }

    public final void E(int i) {
        as0 as0VarB = B(1);
        byte[] bArr = as0VarB.a;
        int i2 = as0VarB.c;
        as0VarB.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.e++;
    }

    public final void F(long j) {
        if (j == 0) {
            E(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        as0 as0VarB = B(i);
        byte[] bArr = as0VarB.a;
        int i2 = as0VarB.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = b.a[(int) (15 & j)];
            j >>>= 4;
        }
        as0VarB.c += i;
        this.e += i;
    }

    public final void G(int i) {
        as0 as0VarB = B(4);
        byte[] bArr = as0VarB.a;
        int i2 = as0VarB.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        as0VarB.c = i2 + 4;
        this.e += 4;
    }

    public final void H(int i) {
        as0 as0VarB = B(2);
        byte[] bArr = as0VarB.a;
        int i2 = as0VarB.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        as0VarB.c = i2 + 2;
        this.e += 2;
    }

    public final void I(int i, int i2, String str) {
        char cCharAt;
        str.getClass();
        if (i < 0) {
            s7.c(c40.k("beginIndex < 0: ", i));
            return;
        }
        if (i2 < i) {
            s7.c(c40.j(i2, i, "endIndex < beginIndex: ", " < "));
            return;
        }
        if (i2 > str.length()) {
            s7.j("endIndex > string.length: ", i2, " > ", str.length());
            return;
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                as0 as0VarB = B(1);
                byte[] bArr = as0VarB.a;
                int i3 = as0VarB.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = as0VarB.c;
                int i6 = (i3 + i) - i5;
                as0VarB.c = i5 + i6;
                this.e += i6;
            } else {
                if (cCharAt2 < 2048) {
                    as0 as0VarB2 = B(2);
                    byte[] bArr2 = as0VarB2.a;
                    int i7 = as0VarB2.c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    as0VarB2.c = i7 + 2;
                    this.e += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    as0 as0VarB3 = B(3);
                    byte[] bArr3 = as0VarB3.a;
                    int i8 = as0VarB3.c;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    as0VarB3.c = i8 + 3;
                    this.e += 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        E(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        as0 as0VarB4 = B(4);
                        byte[] bArr4 = as0VarB4.a;
                        int i11 = as0VarB4.c;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        as0VarB4.c = i11 + 4;
                        this.e += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    public final void J(String str) {
        str.getClass();
        I(0, str.length(), str);
    }

    public final void K(int i) {
        String str;
        if (i < 128) {
            E(i);
            return;
        }
        if (i < 2048) {
            as0 as0VarB = B(2);
            byte[] bArr = as0VarB.a;
            int i2 = as0VarB.c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            as0VarB.c = i2 + 2;
            this.e += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            E(63);
            return;
        }
        if (i < 65536) {
            as0 as0VarB2 = B(3);
            byte[] bArr2 = as0VarB2.a;
            int i3 = as0VarB2.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            as0VarB2.c = i3 + 3;
            this.e += 3;
            return;
        }
        if (i <= 1114111) {
            as0 as0VarB3 = B(4);
            byte[] bArr3 = as0VarB3.a;
            int i4 = as0VarB3.c;
            bArr3[i4] = (byte) ((i >> 18) | 240);
            bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
            bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
            bArr3[i4 + 3] = (byte) ((i & 63) | 128);
            as0VarB3.c = i4 + 4;
            this.e += 4;
            return;
        }
        StringBuilder sb = new StringBuilder("Unexpected code point: 0x");
        if (i != 0) {
            char[] cArr = c.d;
            int i5 = 0;
            char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
            while (i5 < 8 && cArr2[i5] == '0') {
                i5++;
            }
            if (i5 < 0) {
                throw new IndexOutOfBoundsException(gg0.b(i5, "startIndex: ", ", endIndex: 8, size: 8"));
            }
            if (i5 > 8) {
                s7.h(gg0.b(i5, "startIndex: ", " > endIndex: 8"));
                return;
            }
            str = new String(cArr2, i5, 8 - i5);
        } else {
            str = "0";
        }
        sb.append(str);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // defpackage.nv0
    public final qz0 a() {
        return qz0.d;
    }

    @Override // defpackage.nv0
    public final long b(long j, hb hbVar) {
        hbVar.getClass();
        if (j < 0) {
            s7.n(j, "byteCount < 0: ");
            return 0L;
        }
        long j2 = this.e;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        hbVar.k(j, this);
        return j;
    }

    @Override // defpackage.ob
    public final /* bridge */ /* synthetic */ ob c(long j) {
        F(j);
        return this;
    }

    public final Object clone() {
        hb hbVar = new hb();
        if (this.e == 0) {
            return hbVar;
        }
        as0 as0Var = this.d;
        as0Var.getClass();
        as0 as0VarC = as0Var.c();
        hbVar.d = as0VarC;
        as0VarC.g = as0VarC;
        as0VarC.f = as0VarC;
        for (as0 as0Var2 = as0Var.f; as0Var2 != as0Var; as0Var2 = as0Var2.f) {
            as0 as0Var3 = as0VarC.g;
            as0Var3.getClass();
            as0Var2.getClass();
            as0Var3.b(as0Var2.c());
        }
        hbVar.e = this.e;
        return hbVar;
    }

    @Override // defpackage.pb
    public final rb d(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            s7.n(j, "byteCount: ");
            return null;
        }
        if (this.e < j) {
            s7.a();
            return null;
        }
        if (j < 4096) {
            return new rb(p(j));
        }
        rb rbVarA = A((int) j);
        skip(j);
        return rbVarA;
    }

    public final void e(hb hbVar, long j, long j2) {
        hbVar.getClass();
        long j3 = j;
        wa.d(this.e, j3, j2);
        if (j2 == 0) {
            return;
        }
        hbVar.e += j2;
        as0 as0Var = this.d;
        while (true) {
            as0Var.getClass();
            long j4 = as0Var.c - as0Var.b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            as0Var = as0Var.f;
        }
        long j5 = j2;
        while (j5 > 0) {
            as0Var.getClass();
            as0 as0VarC = as0Var.c();
            int i = as0VarC.b + ((int) j3);
            as0VarC.b = i;
            as0VarC.c = Math.min(i + ((int) j5), as0VarC.c);
            as0 as0Var2 = hbVar.d;
            if (as0Var2 == null) {
                as0VarC.g = as0VarC;
                as0VarC.f = as0VarC;
                hbVar.d = as0VarC;
            } else {
                as0 as0Var3 = as0Var2.g;
                as0Var3.getClass();
                as0Var3.b(as0VarC);
            }
            j5 -= as0VarC.c - as0VarC.b;
            as0Var = as0Var.f;
            j3 = 0;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hb)) {
            return false;
        }
        long j = this.e;
        hb hbVar = (hb) obj;
        if (j != hbVar.e) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        as0 as0Var = this.d;
        as0Var.getClass();
        as0 as0Var2 = hbVar.d;
        as0Var2.getClass();
        int i = as0Var.b;
        int i2 = as0Var2.b;
        long j2 = 0;
        while (j2 < this.e) {
            long jMin = Math.min(as0Var.c - i, as0Var2.c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (as0Var.a[i] != as0Var2.a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == as0Var.c) {
                as0Var = as0Var.f;
                as0Var.getClass();
                i = as0Var.b;
            }
            if (i2 == as0Var2.c) {
                as0Var2 = as0Var2.f;
                as0Var2.getClass();
                i2 = as0Var2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // defpackage.pb
    public final String g() {
        return m(Long.MAX_VALUE);
    }

    public final boolean h() {
        return this.e == 0;
    }

    public final int hashCode() {
        as0 as0Var = this.d;
        if (as0Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = as0Var.c;
            for (int i3 = as0Var.b; i3 < i2; i3++) {
                i = (i * 31) + as0Var.a[i3];
            }
            as0Var = as0Var.f;
            as0Var.getClass();
        } while (as0Var != this.d);
        return i;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final byte j(long j) {
        wa.d(this.e, j, 1L);
        as0 as0Var = this.d;
        as0Var.getClass();
        long j2 = this.e;
        if (j2 - j < j) {
            while (j2 > j) {
                as0Var = as0Var.g;
                as0Var.getClass();
                j2 -= as0Var.c - as0Var.b;
            }
            return as0Var.a[(int) ((as0Var.b + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = as0Var.c;
            int i2 = as0Var.b;
            long j4 = (i - i2) + j3;
            if (j4 > j) {
                return as0Var.a[(int) ((i2 + j) - j3)];
            }
            as0Var = as0Var.f;
            as0Var.getClass();
            j3 = j4;
        }
    }

    @Override // defpackage.cv0
    public final void k(long j, hb hbVar) {
        as0 as0VarB;
        hbVar.getClass();
        if (hbVar == this) {
            s7.h("source == this");
            return;
        }
        wa.d(hbVar.e, 0L, j);
        while (j > 0) {
            as0 as0Var = hbVar.d;
            as0Var.getClass();
            int i = as0Var.c;
            as0 as0Var2 = hbVar.d;
            as0Var2.getClass();
            long j2 = i - as0Var2.b;
            int i2 = 0;
            if (j < j2) {
                as0 as0Var3 = this.d;
                as0 as0Var4 = as0Var3 != null ? as0Var3.g : null;
                if (as0Var4 != null && as0Var4.e) {
                    if ((as0Var4.c + j) - (as0Var4.d ? 0 : as0Var4.b) <= 8192) {
                        as0 as0Var5 = hbVar.d;
                        as0Var5.getClass();
                        as0Var5.d(as0Var4, (int) j);
                        hbVar.e -= j;
                        this.e += j;
                        return;
                    }
                }
                as0 as0Var6 = hbVar.d;
                as0Var6.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > as0Var6.c - as0Var6.b) {
                    s7.h("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    as0VarB = as0Var6.c();
                } else {
                    as0VarB = cs0.b();
                    byte[] bArr = as0Var6.a;
                    byte[] bArr2 = as0VarB.a;
                    int i4 = as0Var6.b;
                    o8.O(bArr, bArr2, 0, i4, i4 + i3, 2);
                }
                as0VarB.c = as0VarB.b + i3;
                as0Var6.b += i3;
                as0 as0Var7 = as0Var6.g;
                as0Var7.getClass();
                as0Var7.b(as0VarB);
                hbVar.d = as0VarB;
            }
            as0 as0Var8 = hbVar.d;
            as0Var8.getClass();
            long j3 = as0Var8.c - as0Var8.b;
            hbVar.d = as0Var8.a();
            as0 as0Var9 = this.d;
            if (as0Var9 == null) {
                this.d = as0Var8;
                as0Var8.g = as0Var8;
                as0Var8.f = as0Var8;
            } else {
                as0 as0Var10 = as0Var9.g;
                as0Var10.getClass();
                as0Var10.b(as0Var8);
                as0 as0Var11 = as0Var8.g;
                if (as0Var11 == as0Var8) {
                    s7.q("cannot compact");
                    return;
                }
                as0Var11.getClass();
                if (as0Var11.e) {
                    int i5 = as0Var8.c - as0Var8.b;
                    as0 as0Var12 = as0Var8.g;
                    as0Var12.getClass();
                    int i6 = 8192 - as0Var12.c;
                    as0 as0Var13 = as0Var8.g;
                    as0Var13.getClass();
                    if (!as0Var13.d) {
                        as0 as0Var14 = as0Var8.g;
                        as0Var14.getClass();
                        i2 = as0Var14.b;
                    }
                    if (i5 <= i6 + i2) {
                        as0 as0Var15 = as0Var8.g;
                        as0Var15.getClass();
                        as0Var8.d(as0Var15, i5);
                        as0Var8.a();
                        cs0.a(as0Var8);
                    }
                }
            }
            hbVar.e -= j3;
            this.e += j3;
            j -= j3;
        }
    }

    public final long l(byte b, long j, long j2) {
        as0 as0Var;
        long j3 = 0;
        if (0 > j || j > j2) {
            throw new IllegalArgumentException(("size=" + this.e + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        long j4 = this.e;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (as0Var = this.d) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                as0Var = as0Var.g;
                as0Var.getClass();
                j4 -= as0Var.c - as0Var.b;
            }
            while (j4 < j2) {
                byte[] bArr = as0Var.a;
                int iMin = (int) Math.min(as0Var.c, (as0Var.b + j2) - j4);
                for (int i = (int) ((as0Var.b + j) - j4); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return (i - as0Var.b) + j4;
                    }
                }
                j4 += as0Var.c - as0Var.b;
                as0Var = as0Var.f;
                as0Var.getClass();
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = (as0Var.c - as0Var.b) + j3;
            if (j5 > j) {
                break;
            }
            as0Var = as0Var.f;
            as0Var.getClass();
            j3 = j5;
        }
        while (j3 < j2) {
            byte[] bArr2 = as0Var.a;
            int iMin2 = (int) Math.min(as0Var.c, (as0Var.b + j2) - j3);
            for (int i2 = (int) ((as0Var.b + j) - j3); i2 < iMin2; i2++) {
                if (bArr2[i2] == b) {
                    return (i2 - as0Var.b) + j3;
                }
            }
            j3 += as0Var.c - as0Var.b;
            as0Var = as0Var.f;
            as0Var.getClass();
            j = j3;
        }
        return -1L;
    }

    @Override // defpackage.pb
    public final String m(long j) throws EOFException {
        if (j < 0) {
            s7.n(j, "limit < 0: ");
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jL = l((byte) 10, 0L, j2);
        if (jL != -1) {
            return b.a(jL, this);
        }
        if (j2 < this.e && j(j2 - 1) == 13 && j(j2) == 10) {
            return b.a(j2, this);
        }
        hb hbVar = new hb();
        e(hbVar, 0L, Math.min(32L, this.e));
        throw new EOFException("\\n not found: limit=" + Math.min(this.e, j) + " content=" + hbVar.d(hbVar.e).c() + (char) 8230);
    }

    @Override // defpackage.pb
    public final int o(ig0 ig0Var) throws EOFException {
        ig0Var.getClass();
        int iB = b.b(this, ig0Var, false);
        if (iB == -1) {
            return -1;
        }
        skip(ig0Var.d[iB].b());
        return iB;
    }

    public final byte[] p(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            s7.n(j, "byteCount: ");
            return null;
        }
        if (this.e < j) {
            s7.a();
            return null;
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = read(bArr, i2, i - i2);
            if (i3 == -1) {
                s7.a();
                return null;
            }
            i2 += i3;
        }
        return bArr;
    }

    public final int read(byte[] bArr, int i, int i2) {
        wa.d(bArr.length, i, i2);
        as0 as0Var = this.d;
        if (as0Var == null) {
            return -1;
        }
        int iMin = Math.min(i2, as0Var.c - as0Var.b);
        byte[] bArr2 = as0Var.a;
        int i3 = as0Var.b;
        o8.M(i, i3, i3 + iMin, bArr2, bArr);
        int i4 = as0Var.b + iMin;
        as0Var.b = i4;
        this.e -= iMin;
        if (i4 == as0Var.c) {
            this.d = as0Var.a();
            cs0.a(as0Var);
        }
        return iMin;
    }

    @Override // defpackage.pb
    public final byte readByte() {
        if (this.e == 0) {
            s7.a();
            return (byte) 0;
        }
        as0 as0Var = this.d;
        as0Var.getClass();
        int i = as0Var.b;
        int i2 = as0Var.c;
        int i3 = i + 1;
        byte b = as0Var.a[i];
        this.e--;
        if (i3 != i2) {
            as0Var.b = i3;
            return b;
        }
        this.d = as0Var.a();
        cs0.a(as0Var);
        return b;
    }

    @Override // defpackage.pb
    public final int readInt() throws EOFException {
        if (this.e < 4) {
            s7.a();
            return 0;
        }
        as0 as0Var = this.d;
        as0Var.getClass();
        int i = as0Var.b;
        int i2 = as0Var.c;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = as0Var.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.e -= 4;
        if (i5 != i2) {
            as0Var.b = i5;
            return i6;
        }
        this.d = as0Var.a();
        cs0.a(as0Var);
        return i6;
    }

    @Override // defpackage.pb
    public final short readShort() throws EOFException {
        if (this.e < 2) {
            s7.a();
            return (short) 0;
        }
        as0 as0Var = this.d;
        as0Var.getClass();
        int i = as0Var.b;
        int i2 = as0Var.c;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = as0Var.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.e -= 2;
        if (i5 == i2) {
            this.d = as0Var.a();
            cs0.a(as0Var);
        } else {
            as0Var.b = i5;
        }
        return (short) i6;
    }

    @Override // defpackage.pb
    public final void s(long j) throws EOFException {
        if (this.e >= j) {
            return;
        }
        s7.a();
    }

    @Override // defpackage.pb
    public final void skip(long j) throws EOFException {
        while (j > 0) {
            as0 as0Var = this.d;
            if (as0Var == null) {
                s7.a();
                return;
            }
            int iMin = (int) Math.min(j, as0Var.c - as0Var.b);
            long j2 = iMin;
            this.e -= j2;
            j -= j2;
            int i = as0Var.b + iMin;
            as0Var.b = i;
            if (i == as0Var.c) {
                this.d = as0Var.a();
                cs0.a(as0Var);
            }
        }
    }

    @Override // defpackage.ob
    public final /* bridge */ /* synthetic */ ob t(String str) {
        J(str);
        return this;
    }

    public final String toString() {
        long j = this.e;
        if (j <= 2147483647L) {
            return A((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.e).toString());
    }

    @Override // defpackage.ob
    public final ob v(rb rbVar) {
        rbVar.getClass();
        rbVar.j(this, rbVar.b());
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a6 A[EDGE_INSN: B:44:0x00a6->B:38:0x00a6 BREAK  A[LOOP:0: B:5:0x000c->B:46:?], SYNTHETIC] */
    @Override // defpackage.pb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long w() throws java.io.EOFException {
        /*
            r15 = this;
            long r0 = r15.e
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lad
            r0 = 0
            r1 = r0
            r6 = r1
            r4 = r2
        Lc:
            as0 r7 = r15.d
            r7.getClass()
            byte[] r8 = r7.a
            int r9 = r7.b
            int r10 = r7.c
        L17:
            if (r9 >= r10) goto L92
            r11 = r8[r9]
            r12 = 48
            if (r11 < r12) goto L26
            r12 = 57
            if (r11 > r12) goto L26
            int r12 = r11 + (-48)
            goto L3b
        L26:
            r12 = 97
            if (r11 < r12) goto L31
            r12 = 102(0x66, float:1.43E-43)
            if (r11 > r12) goto L31
            int r12 = r11 + (-87)
            goto L3b
        L31:
            r12 = 65
            if (r11 < r12) goto L6a
            r12 = 70
            if (r11 > r12) goto L6a
            int r12 = r11 + (-55)
        L3b:
            r13 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r13 = r13 & r4
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 != 0) goto L4b
            r11 = 4
            long r4 = r4 << r11
            long r11 = (long) r12
            long r4 = r4 | r11
            int r9 = r9 + 1
            int r1 = r1 + 1
            goto L17
        L4b:
            hb r15 = new hb
            r15.<init>()
            r15.F(r4)
            r15.E(r11)
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            long r1 = r15.e
            java.nio.charset.Charset r3 = defpackage.rd.a
            java.lang.String r15 = r15.z(r1, r3)
            java.lang.String r1 = "Number too large: "
            java.lang.String r15 = r1.concat(r15)
            r0.<init>(r15)
            throw r0
        L6a:
            r6 = 1
            if (r1 == 0) goto L6e
            goto L92
        L6e:
            java.lang.NumberFormatException r15 = new java.lang.NumberFormatException
            char[] r1 = defpackage.c.d
            int r2 = r11 >> 4
            r2 = r2 & 15
            char r2 = r1[r2]
            r3 = r11 & 15
            char r1 = r1[r3]
            r3 = 2
            char[] r3 = new char[r3]
            r3[r0] = r2
            r3[r6] = r1
            java.lang.String r0 = new java.lang.String
            r0.<init>(r3)
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r0 = r1.concat(r0)
            r15.<init>(r0)
            throw r15
        L92:
            if (r9 != r10) goto L9e
            as0 r8 = r7.a()
            r15.d = r8
            defpackage.cs0.a(r7)
            goto La0
        L9e:
            r7.b = r9
        La0:
            if (r6 != 0) goto La6
            as0 r7 = r15.d
            if (r7 != 0) goto Lc
        La6:
            long r2 = r15.e
            long r0 = (long) r1
            long r2 = r2 - r0
            r15.e = r2
            return r4
        Lad:
            defpackage.s7.a()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb.w():long");
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            as0 as0VarB = B(1);
            int iMin = Math.min(i, 8192 - as0VarB.c);
            byteBuffer.get(as0VarB.a, as0VarB.c, iMin);
            i -= iMin;
            as0VarB.c += iMin;
        }
        this.e += iRemaining;
        return iRemaining;
    }

    @Override // defpackage.ob
    public final /* bridge */ /* synthetic */ ob writeByte(int i) {
        E(i);
        return this;
    }

    @Override // defpackage.ob
    public final /* bridge */ /* synthetic */ ob writeInt(int i) {
        G(i);
        return this;
    }

    @Override // defpackage.ob
    public final /* bridge */ /* synthetic */ ob writeShort(int i) {
        H(i);
        return this;
    }

    @Override // defpackage.pb
    public final String x(Charset charset) {
        return z(this.e, charset);
    }

    @Override // defpackage.pb
    public final InputStream y() {
        return new gb(this, 0);
    }

    public final String z(long j, Charset charset) throws EOFException {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            s7.n(j, "byteCount: ");
            return null;
        }
        if (this.e < j) {
            s7.a();
            return null;
        }
        if (j == 0) {
            return "";
        }
        as0 as0Var = this.d;
        as0Var.getClass();
        int i = as0Var.b;
        if (i + j > as0Var.c) {
            return new String(p(j), charset);
        }
        int i2 = (int) j;
        String str = new String(as0Var.a, i, i2, charset);
        int i3 = as0Var.b + i2;
        as0Var.b = i3;
        this.e -= j;
        if (i3 == as0Var.c) {
            this.d = as0Var.a();
            cs0.a(as0Var);
        }
        return str;
    }

    @Override // defpackage.ob
    public final ob write(byte[] bArr) {
        C(bArr.length, bArr);
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        as0 as0Var = this.d;
        if (as0Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), as0Var.c - as0Var.b);
        byteBuffer.put(as0Var.a, as0Var.b, iMin);
        int i = as0Var.b + iMin;
        as0Var.b = i;
        this.e -= iMin;
        if (i == as0Var.c) {
            this.d = as0Var.a();
            cs0.a(as0Var);
        }
        return iMin;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, defpackage.cv0
    public final void close() {
    }

    @Override // defpackage.ob, defpackage.cv0, java.io.Flushable
    public final void flush() {
    }
}
