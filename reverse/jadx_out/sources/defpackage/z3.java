package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class z3 {
    public final String a;
    public final String b;
    public final boolean c;

    public z3(String str, String str2, boolean z) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z3)) {
            return false;
        }
        z3 z3Var = (z3) obj;
        return this.a.equals(z3Var.a) && a40.a(this.b, z3Var.b) && this.c == z3Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + c40.g(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CachedEntry(packageName=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", isSystem=");
        return c40.m(sb, this.c, ')');
    }
}
