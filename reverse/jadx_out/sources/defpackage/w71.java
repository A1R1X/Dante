package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class w71 {
    public final ArrayList a;
    public final int b;
    public final List c;
    public final List d;
    public final Double e;
    public final Double f;

    public w71(ArrayList arrayList, int i, List list, List list2, Double d, Double d2) {
        this.a = arrayList;
        this.b = i;
        this.c = list;
        this.d = list2;
        this.e = d;
        this.f = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w71)) {
            return false;
        }
        w71 w71Var = (w71) obj;
        return this.a.equals(w71Var.a) && this.b == w71Var.b && this.c.equals(w71Var.c) && this.d.equals(w71Var.d) && a40.a(this.e, w71Var.e) && a40.a(this.f, w71Var.f);
    }

    public final int hashCode() {
        int i = c40.i(this.d, c40.i(this.c, c40.e(this.b, this.a.hashCode() * 31, 31), 31), 31);
        Double d = this.e;
        int iHashCode = (i + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.f;
        return iHashCode + (d2 != null ? d2.hashCode() : 0);
    }

    public final String toString() {
        return "RenderedConfigLists(allConfigs=" + this.a + ", importedCount=" + this.b + ", builtInItems=" + this.c + ", importedItems=" + this.d + ", builtInBestAvgPing=" + this.e + ", importedBestAvgPing=" + this.f + ')';
    }
}
