package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class c81 {
    public final String a;
    public final String b;
    public final long c;

    public c81(String str, String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c81)) {
            return false;
        }
        c81 c81Var = (c81) obj;
        return this.a.equals(c81Var.a) && this.b.equals(c81Var.b) && this.c == c81Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + c40.g(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Exit(country=");
        sb.append(this.a);
        sb.append(", colo=");
        sb.append(this.b);
        sb.append(", checkedAt=");
        return gg0.h(sb, this.c, ')');
    }
}
