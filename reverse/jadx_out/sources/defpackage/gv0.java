package defpackage;

import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class gv0 {
    public final String a;
    public final iv0 b;
    public final List c;
    public final hv0 d;
    public final int e;
    public final int f;
    public final Set g;
    public final List h;

    public gv0(String str, iv0 iv0Var, List list, hv0 hv0Var, int i, int i2, List list2, int i3) {
        list2 = (i3 & 128) != 0 ? au.d : list2;
        this.a = str;
        this.b = iv0Var;
        this.c = list;
        this.d = hv0Var;
        this.e = i;
        this.f = i2;
        this.g = du.d;
        this.h = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gv0)) {
            return false;
        }
        gv0 gv0Var = (gv0) obj;
        return a40.a(this.a, gv0Var.a) && this.b == gv0Var.b && a40.a(this.c, gv0Var.c) && a40.a(this.d, gv0Var.d) && this.e == gv0Var.e && this.f == gv0Var.f && a40.a(this.g, gv0Var.g) && a40.a(this.h, gv0Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + c40.e(this.f, c40.e(this.e, (this.d.hashCode() + c40.i(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31)) * 31, 31), 31)) * 31);
    }

    public final String toString() {
        return "Inputs(mode=" + this.a + ", regime=" + this.b + ", customHosts=" + this.c + ", pools=" + this.d + ", seed=" + this.e + ", attempt=" + this.f + ", blockedHosts=" + this.g + ", preferredHosts=" + this.h + ')';
    }
}
