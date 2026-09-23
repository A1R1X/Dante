package defpackage;

import java.math.BigInteger;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ak0 {
    public final BigInteger a;
    public final int b;
    public final int c;

    public ak0(BigInteger bigInteger, int i, int i2) {
        this.a = bigInteger;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ak0)) {
            return false;
        }
        ak0 ak0Var = (ak0) obj;
        return this.a.equals(ak0Var.a) && this.b == ak0Var.b && this.c == ak0Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + c40.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoutePrefix(address=");
        sb.append(this.a);
        sb.append(", prefixLength=");
        sb.append(this.b);
        sb.append(", totalBits=");
        return gg0.f(sb, this.c, ')');
    }
}
