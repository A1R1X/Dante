package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class pm0 {
    public final List a;
    public final String b;
    public final boolean c;

    public pm0(List list, String str, boolean z) {
        this.a = list;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pm0)) {
            return false;
        }
        pm0 pm0Var = (pm0) obj;
        return this.a.equals(pm0Var.a) && this.b.equals(pm0Var.b) && this.c == pm0Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + c40.g(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Outcome(profiles=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", ready=");
        return c40.m(sb, this.c, ')');
    }
}
