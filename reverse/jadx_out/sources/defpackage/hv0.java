package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class hv0 {
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;

    public hv0(List list, List list2, List list3, List list4, List list5) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = list5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hv0)) {
            return false;
        }
        hv0 hv0Var = (hv0) obj;
        return a40.a(this.a, hv0Var.a) && a40.a(this.b, hv0Var.b) && a40.a(this.c, hv0Var.c) && a40.a(this.d, hv0Var.d) && a40.a(this.e, hv0Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + c40.i(this.d, c40.i(this.c, c40.i(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Pools(white=" + this.a + ", russia=" + this.b + ", global=" + this.c + ", provenRussia=" + this.d + ", provenGlobal=" + this.e + ')';
    }
}
