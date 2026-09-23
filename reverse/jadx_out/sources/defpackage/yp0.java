package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class yp0 {
    public final g71 a;
    public final String b;
    public final boolean c;

    public yp0(g71 g71Var, String str, boolean z) {
        this.a = g71Var;
        this.b = str;
        this.c = z;
    }

    public final g71 a() {
        return this.a;
    }

    public final boolean b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yp0)) {
            return false;
        }
        yp0 yp0Var = (yp0) obj;
        return this.a.equals(yp0Var.a) && this.b.equals(yp0Var.b) && this.c == yp0Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + c40.g(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResolvedWarpConfig(config=");
        sb.append(this.a);
        sb.append(", source=");
        sb.append(this.b);
        sb.append(", persisted=");
        return c40.m(sb, this.c, ')');
    }
}
