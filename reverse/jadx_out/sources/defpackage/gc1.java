package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class gc1 implements Cloneable, Serializable {
    public final int d;

    public gc1(int i, byte[] bArr) {
        this.d = (int) a40.r(bArr, i, 2);
    }

    public final byte[] a() {
        byte[] bArr = new byte[2];
        a40.J(2, this.d, bArr);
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
        if (obj instanceof gc1) {
            return this.d == ((gc1) obj).d;
        }
        return false;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        return "ZipShort value: " + this.d;
    }

    public gc1(int i) {
        this.d = i;
    }
}
