package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class vq {
    public final List a;
    public final nq b;
    public final boolean c;

    public vq(List list, nq nqVar, boolean z) {
        nqVar.getClass();
        this.a = list;
        this.b = nqVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vq)) {
            return false;
        }
        vq vqVar = (vq) obj;
        return this.a.equals(vqVar.a) && this.b == vqVar.b && this.c == vqVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DnsRuleSet(rules=");
        sb.append(this.a);
        sb.append(", routeMode=");
        sb.append(this.b);
        sb.append(", enabled=");
        return c40.m(sb, this.c, ')');
    }
}
