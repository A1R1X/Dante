package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class a80 extends z30 {
    public final String l;
    public final int m;
    public final int n;
    public final int o;

    public a80(int i, int i2, int i3, String str) {
        str.getClass();
        this.l = str;
        this.m = i;
        this.n = i2;
        this.o = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a80)) {
            return false;
        }
        a80 a80Var = (a80) obj;
        return a40.a(this.l, a80Var.l) && this.m == a80Var.m && this.n == a80Var.n && this.o == a80Var.o;
    }

    public final String f0() {
        return this.l + ':' + this.m;
    }

    public final int hashCode() {
        return Integer.hashCode(this.o) + c40.e(this.n, c40.e(this.m, this.l.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Switch(host=");
        sb.append(this.l);
        sb.append(", port=");
        sb.append(this.m);
        sb.append(", ordinal=");
        sb.append(this.n);
        sb.append(", remaining=");
        return gg0.f(sb, this.o, ')');
    }
}
