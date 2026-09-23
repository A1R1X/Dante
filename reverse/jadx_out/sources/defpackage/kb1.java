package defpackage;

import java.io.Serializable;
import java.nio.file.attribute.FileTime;
import java.util.Arrays;
import java.util.Date;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class kb1 implements dc1, Cloneable, Serializable {
    public static final gc1 k = new gc1(21589);
    public byte d;
    public boolean e;
    public boolean f;
    public boolean g;
    public ec1 h;
    public ec1 i;
    public ec1 j;

    public static ec1 g(FileTime fileTime) {
        int i = qv.b;
        long j = fileTime.to(TimeUnit.SECONDS);
        if (-2147483648L <= j && j <= 2147483647L) {
            return new ec1(j);
        }
        throw new IllegalArgumentException("X5455 timestamps must fit in a signed 32 bit integer: " + j);
    }

    public static Date i(ec1 ec1Var) {
        if (ec1Var != null) {
            return new Date(((int) ec1Var.d) * 1000);
        }
        return null;
    }

    @Override // defpackage.dc1
    public final gc1 a() {
        return k;
    }

    @Override // defpackage.dc1
    public final gc1 b() {
        int i = 0;
        int i2 = (this.e ? 4 : 0) + 1 + ((!this.f || this.i == null) ? 0 : 4);
        if (this.g && this.j != null) {
            i = 4;
        }
        return new gc1(i2 + i);
    }

    @Override // defpackage.dc1
    public final byte[] c() {
        return Arrays.copyOf(f(), d().d);
    }

    public final Object clone() {
        return super.clone();
    }

    @Override // defpackage.dc1
    public final gc1 d() {
        return new gc1((this.e ? 4 : 0) + 1);
    }

    @Override // defpackage.dc1
    public final void e(byte[] bArr, int i, int i2) throws ZipException {
        int i3;
        int i4;
        h((byte) 0);
        this.h = null;
        this.i = null;
        this.j = null;
        if (i2 < 1) {
            throw new ZipException(gg0.b(i2, "X5455_ExtendedTimestamp too short, only ", " bytes"));
        }
        int i5 = i2 + i;
        int i6 = i + 1;
        h(bArr[i]);
        if (!this.e || (i4 = i + 5) > i5) {
            this.e = false;
        } else {
            this.h = new ec1(i6, bArr);
            i6 = i4;
        }
        if (!this.f || (i3 = i6 + 4) > i5) {
            this.f = false;
        } else {
            this.i = new ec1(i6, bArr);
            i6 = i3;
        }
        if (!this.g || i6 + 4 > i5) {
            this.g = false;
        } else {
            this.j = new ec1(i6, bArr);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kb1) {
            kb1 kb1Var = (kb1) obj;
            if ((this.d & 7) == (kb1Var.d & 7) && Objects.equals(this.h, kb1Var.h) && Objects.equals(this.i, kb1Var.i) && Objects.equals(this.j, kb1Var.j)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.dc1
    public final byte[] f() {
        ec1 ec1Var;
        ec1 ec1Var2;
        byte[] bArr = new byte[b().d];
        bArr[0] = 0;
        int i = 1;
        if (this.e) {
            bArr[0] = (byte) 1;
            System.arraycopy(ec1.a(this.h.d), 0, bArr, 1, 4);
            i = 5;
        }
        if (this.f && (ec1Var2 = this.i) != null) {
            bArr[0] = (byte) (bArr[0] | 2);
            System.arraycopy(ec1.a(ec1Var2.d), 0, bArr, i, 4);
            i += 4;
        }
        if (this.g && (ec1Var = this.j) != null) {
            bArr[0] = (byte) (bArr[0] | 4);
            System.arraycopy(ec1.a(ec1Var.d), 0, bArr, i, 4);
        }
        return bArr;
    }

    public final void h(byte b) {
        this.d = b;
        this.e = (b & 1) == 1;
        this.f = (b & 2) == 2;
        this.g = (b & 4) == 4;
    }

    public final int hashCode() {
        int iRotateLeft = (this.d & 7) * (-123);
        ec1 ec1Var = this.h;
        if (ec1Var != null) {
            iRotateLeft ^= (int) ec1Var.d;
        }
        ec1 ec1Var2 = this.i;
        if (ec1Var2 != null) {
            iRotateLeft ^= Integer.rotateLeft((int) ec1Var2.d, 11);
        }
        ec1 ec1Var3 = this.j;
        return ec1Var3 != null ? Integer.rotateLeft((int) ec1Var3.d, 22) ^ iRotateLeft : iRotateLeft;
    }

    public final String toString() {
        ec1 ec1Var;
        ec1 ec1Var2;
        ec1 ec1Var3;
        StringBuilder sb = new StringBuilder("0x5455 Zip Extra Field: Flags=");
        sb.append(Integer.toBinaryString(ic1.e(this.d)));
        sb.append(" ");
        if (this.e && (ec1Var3 = this.h) != null) {
            Date dateI = i(ec1Var3);
            sb.append(" Modify:[");
            sb.append(dateI);
            sb.append("] ");
        }
        if (this.f && (ec1Var2 = this.i) != null) {
            Date dateI2 = i(ec1Var2);
            sb.append(" Access:[");
            sb.append(dateI2);
            sb.append("] ");
        }
        if (this.g && (ec1Var = this.j) != null) {
            Date dateI3 = i(ec1Var);
            sb.append(" Create:[");
            sb.append(dateI3);
            sb.append("] ");
        }
        return sb.toString();
    }
}
