package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class vz0 {
    public final String a;
    public final int b;
    public final String c;
    public final boolean d;

    public vz0(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vz0)) {
            return false;
        }
        vz0 vz0Var = (vz0) obj;
        return this.a.equals(vz0Var.a) && this.b == vz0Var.b && this.c.equals(vz0Var.c) && this.d == vz0Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + c40.g(c40.e(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelayTarget(host=");
        sb.append(this.a);
        sb.append(", port=");
        sb.append(this.b);
        sb.append(", userInfo=");
        sb.append(this.c);
        sb.append(", useTls=");
        return c40.m(sb, this.d, ')');
    }
}
