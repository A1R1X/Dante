package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class fk0 {
    public final List a;
    public final List b;
    public final boolean c;

    public fk0(List list, List list2, boolean z) {
        this.a = list;
        this.b = list2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fk0)) {
            return false;
        }
        fk0 fk0Var = (fk0) obj;
        return a40.a(this.a, fk0Var.a) && a40.a(this.b, fk0Var.b) && this.c == fk0Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + c40.i(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserDnsPlan(upstreams=");
        sb.append(this.a);
        sb.append(", bypass=");
        sb.append(this.b);
        sb.append(", ownerRuleActive=");
        return c40.m(sb, this.c, ')');
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ fk0() {
        au auVar = au.d;
        this(auVar, auVar, false);
    }
}
