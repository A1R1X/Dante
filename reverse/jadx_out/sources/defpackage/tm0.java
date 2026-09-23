package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class tm0 {
    public final String a;
    public final int b;
    public final int c;
    public final int d;

    public tm0(int i, int i2, int i3, String str) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tm0)) {
            return false;
        }
        tm0 tm0Var = (tm0) obj;
        return this.a.equals(tm0Var.a) && this.b == tm0Var.b && this.c == tm0Var.c && this.d == tm0Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + c40.e(this.c, c40.e(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProbeState(state=");
        sb.append(this.a);
        sb.append(", total=");
        sb.append(this.b);
        sb.append(", done=");
        sb.append(this.c);
        sb.append(", alive=");
        return gg0.f(sb, this.d, ')');
    }
}
