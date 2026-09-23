package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class uf0 {
    public final List a;
    public final Integer b;

    public /* synthetic */ uf0(Integer num, int i) {
        this(au.d, (i & 2) != 0 ? null : num);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uf0)) {
            return false;
        }
        uf0 uf0Var = (uf0) obj;
        return a40.a(this.a, uf0Var.a) && a40.a(this.b, uf0Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "DiscoveryResult(endpoints=" + this.a + ", apiCode=" + this.b + ')';
    }

    public uf0(List list, Integer num) {
        this.a = list;
        this.b = num;
    }
}
