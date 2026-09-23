package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class q01 {
    public final List a;
    public final long b;
    public final String c;
    public final String d;

    public q01(List list, long j, String str, String str2) {
        list.getClass();
        this.a = list;
        this.b = j;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q01)) {
            return false;
        }
        q01 q01Var = (q01) obj;
        return a40.a(this.a, q01Var.a) && this.b == q01Var.b && this.c.equals(q01Var.c) && this.d.equals(q01Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + c40.g(c40.f(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(bridges=");
        sb.append(this.a);
        sb.append(", updatedAtMs=");
        sb.append(this.b);
        sb.append(", source=");
        sb.append(this.c);
        sb.append(", lastError=");
        return c40.l(sb, this.d, ')');
    }
}
