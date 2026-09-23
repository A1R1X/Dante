package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class n61 extends jc1 {
    public final ArrayList g;
    public final i61 h;
    public final o61 i;
    public final long j;
    public final h61 k;

    public n61(ArrayList arrayList, i61 i61Var, o61 o61Var, long j, h61 h61Var) {
        this.g = arrayList;
        this.h = i61Var;
        this.i = o61Var;
        this.j = j;
        this.k = h61Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n61)) {
            return false;
        }
        n61 n61Var = (n61) obj;
        return this.g.equals(n61Var.g) && this.h.equals(n61Var.h) && this.i.equals(n61Var.i) && this.j == n61Var.j && this.k.equals(n61Var.k);
    }

    public final int hashCode() {
        return this.k.hashCode() + c40.f((this.i.hashCode() + ((this.h.hashCode() + (this.g.hashCode() * 31)) * 31)) * 31, 31, this.j);
    }

    public final String toString() {
        return "Ok(configs=" + this.g + ", metadata=" + this.h + ", validators=" + this.i + ", bytesRead=" + this.j + ", stats=" + this.k + ')';
    }
}
