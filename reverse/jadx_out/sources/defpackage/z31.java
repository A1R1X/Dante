package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class z31 {
    public final List a;
    public final List b;

    public z31(List list, List list2) {
        this.a = list;
        this.b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z31)) {
            return false;
        }
        z31 z31Var = (z31) obj;
        return a40.a(this.a, z31Var.a) && a40.a(this.b, z31Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ResolvedCandidates(autoStart=" + this.a + ", background=" + this.b + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ z31() {
        au auVar = au.d;
        this(auVar, auVar);
    }
}
