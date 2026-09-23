package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class tv0 {
    public final int a;
    public final Set b;
    public final String c;

    public tv0(int i, Set set, String str) {
        this.a = i;
        this.b = set;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tv0)) {
            return false;
        }
        tv0 tv0Var = (tv0) obj;
        return this.a == tv0Var.a && this.b.equals(tv0Var.b) && this.c.equals(tv0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SplitTunnelSnapshot(mode=");
        sb.append(this.a);
        sb.append(", apps=");
        sb.append(this.b);
        sb.append(", targetPackage=");
        return c40.l(sb, this.c, ')');
    }
}
