package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ls0 {
    public final int a;
    public final long b;
    public final long c;

    public ls0(int i, long j, long j2) {
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ls0)) {
            return false;
        }
        ls0 ls0Var = (ls0) obj;
        return this.a == ls0Var.a && this.b == ls0Var.b && this.c == ls0Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + c40.f(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Accumulated(windows=");
        sb.append(this.a);
        sb.append(", stallMs=");
        sb.append(this.b);
        sb.append(", spanMs=");
        return gg0.h(sb, this.c, ')');
    }
}
