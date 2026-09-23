package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class t61 extends c {
    public final int u;
    public final int v;
    public final int w;
    public final h61 x;

    public t61(int i, int i2, int i3, h61 h61Var) {
        this.u = i;
        this.v = i2;
        this.w = i3;
        this.x = h61Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t61)) {
            return false;
        }
        t61 t61Var = (t61) obj;
        return this.u == t61Var.u && this.v == t61Var.v && this.w == t61Var.w && this.x.equals(t61Var.x);
    }

    public final int hashCode() {
        return this.x.hashCode() + c40.e(this.w, c40.e(this.v, Integer.hashCode(this.u) * 31, 31), 31);
    }

    public final String toString() {
        return "Updated(added=" + this.u + ", removed=" + this.v + ", total=" + this.w + ", stats=" + this.x + ')';
    }
}
