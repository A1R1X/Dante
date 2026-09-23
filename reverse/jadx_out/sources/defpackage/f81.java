package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class f81 {
    public final d81 a;
    public final List b;
    public final c81 c;
    public final e81 d;

    public f81(d81 d81Var, List list, c81 c81Var, e81 e81Var) {
        list.getClass();
        this.a = d81Var;
        this.b = list;
        this.c = c81Var;
        this.d = e81Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f81)) {
            return false;
        }
        f81 f81Var = (f81) obj;
        return a40.a(this.a, f81Var.a) && a40.a(this.b, f81Var.b) && a40.a(this.c, f81Var.c) && a40.a(this.d, f81Var.d);
    }

    public final int hashCode() {
        d81 d81Var = this.a;
        int i = c40.i(this.b, (d81Var == null ? 0 : d81Var.hashCode()) * 31, 31);
        c81 c81Var = this.c;
        return this.d.hashCode() + ((i + (c81Var != null ? c81Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Snapshot(identity=" + this.a + ", profiles=" + this.b + ", exit=" + this.c + ", options=" + this.d + ')';
    }

    public /* synthetic */ f81() {
        this(null, au.d, null, new e81(false, false));
    }
}
