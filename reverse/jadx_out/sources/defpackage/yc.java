package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class yc {
    public static final yc c = new yc(ig.P0(new ArrayList()), null);
    public final Set a;
    public final z11 b;

    public yc(Set set, z11 z11Var) {
        this.a = set;
        this.b = z11Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yc)) {
            return false;
        }
        yc ycVar = (yc) obj;
        return ycVar.a.equals(this.a) && a40.a(ycVar.b, this.b);
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() + 1517) * 41;
        z11 z11Var = this.b;
        return iHashCode + (z11Var != null ? z11Var.hashCode() : 0);
    }
}
