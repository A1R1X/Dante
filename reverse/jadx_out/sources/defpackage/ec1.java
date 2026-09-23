package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ec1 implements Cloneable, Serializable {
    public final long d;

    public ec1(int i, byte[] bArr) {
        this.d = a40.r(bArr, i, 4);
    }

    public static byte[] a(long j) {
        byte[] bArr = new byte[4];
        a40.J(4, j, bArr);
        return bArr;
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new UnsupportedOperationException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ec1) {
            return this.d == ((ec1) obj).d;
        }
        return false;
    }

    public final int hashCode() {
        return (int) this.d;
    }

    public final String toString() {
        return "ZipLong value: " + this.d;
    }

    public ec1(long j) {
        this.d = j;
    }
}
