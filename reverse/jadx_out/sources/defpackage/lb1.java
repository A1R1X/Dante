package defpackage;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.zip.ZipException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class lb1 implements dc1, Cloneable, Serializable {
    public static final gc1 g = new gc1(30837);
    public static final gc1 h = new gc1(0);
    public static final BigInteger i = BigInteger.valueOf(1000);
    public int d;
    public BigInteger e;
    public BigInteger f;

    public static byte[] g(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length && bArr[i3] == 0; i3++) {
            i2++;
        }
        int iMax = Math.max(1, bArr.length - i2);
        byte[] bArr2 = new byte[iMax];
        int length2 = iMax - (bArr.length - i2);
        System.arraycopy(bArr, i2, bArr2, length2, iMax - length2);
        return bArr2;
    }

    @Override // defpackage.dc1
    public final gc1 a() {
        return g;
    }

    @Override // defpackage.dc1
    public final gc1 b() {
        byte[] bArrG = g(this.e.toByteArray());
        int length = bArrG == null ? 0 : bArrG.length;
        byte[] bArrG2 = g(this.f.toByteArray());
        return new gc1(length + 3 + (bArrG2 != null ? bArrG2.length : 0));
    }

    @Override // defpackage.dc1
    public final byte[] c() {
        return a40.a;
    }

    public final Object clone() {
        return super.clone();
    }

    @Override // defpackage.dc1
    public final gc1 d() {
        return h;
    }

    @Override // defpackage.dc1
    public final void e(byte[] bArr, int i2, int i3) throws ZipException {
        BigInteger bigInteger = i;
        this.e = bigInteger;
        this.f = bigInteger;
        if (i3 < 3) {
            throw new ZipException(gg0.b(i3, "X7875_NewUnix length is too short, only ", " bytes"));
        }
        int i4 = i2 + 1;
        int i5 = bArr[i2];
        int i6 = ic1.b;
        if (i5 < 0) {
            i5 += 256;
        }
        this.d = i5;
        int i7 = i2 + 2;
        int i8 = bArr[i4];
        if (i8 < 0) {
            i8 += 256;
        }
        int i9 = i8 + 3;
        if (i9 > i3) {
            throw new ZipException("X7875_NewUnix invalid: uidSize " + i8 + " doesn't fit into " + i3 + " bytes");
        }
        int i10 = i8 + i7;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i7, i10);
        ic1.c(bArrCopyOfRange);
        this.e = new BigInteger(1, bArrCopyOfRange);
        int i11 = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            i12 += 256;
        }
        if (i9 + i12 <= i3) {
            byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i11, i12 + i11);
            ic1.c(bArrCopyOfRange2);
            this.f = new BigInteger(1, bArrCopyOfRange2);
        } else {
            throw new ZipException("X7875_NewUnix invalid: gidSize " + i12 + " doesn't fit into " + i3 + " bytes");
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lb1) {
            lb1 lb1Var = (lb1) obj;
            if (this.d == lb1Var.d && this.e.equals(lb1Var.e) && this.f.equals(lb1Var.f)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.dc1
    public final byte[] f() {
        byte[] byteArray = this.e.toByteArray();
        byte[] byteArray2 = this.f.toByteArray();
        byte[] bArrG = g(byteArray);
        int length = bArrG != null ? bArrG.length : 0;
        byte[] bArrG2 = g(byteArray2);
        int length2 = bArrG2 != null ? bArrG2.length : 0;
        int i2 = length + 3;
        byte[] bArr = new byte[i2 + length2];
        if (bArrG != null) {
            ic1.c(bArrG);
        }
        if (bArrG2 != null) {
            ic1.c(bArrG2);
        }
        bArr[0] = ic1.e(this.d);
        bArr[1] = ic1.e(length);
        if (bArrG != null) {
            System.arraycopy(bArrG, 0, bArr, 2, length);
        }
        bArr[2 + length] = ic1.e(length2);
        if (bArrG2 != null) {
            System.arraycopy(bArrG2, 0, bArr, i2, length2);
        }
        return bArr;
    }

    public final int hashCode() {
        return this.f.hashCode() ^ (Integer.rotateLeft(this.e.hashCode(), 16) ^ (this.d * (-1234567)));
    }

    public final String toString() {
        return "0x7875 Zip Extra Field: UID=" + this.e + " GID=" + this.f;
    }
}
