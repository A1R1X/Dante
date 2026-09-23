package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class uz0 {
    public final int a;
    public final String b;
    public final String c;

    public uz0(int i, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uz0)) {
            return false;
        }
        uz0 uz0Var = (uz0) obj;
        return this.a == uz0Var.a && a40.a(this.b, uz0Var.b) && a40.a(this.c, uz0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + c40.g(c40.e(this.a, -558695901, 31), 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Endpoint(localHost=127.0.0.1, localPort=");
        sb.append(this.a);
        sb.append(", user=");
        sb.append(this.b);
        sb.append(", password=");
        return c40.l(sb, this.c, ')');
    }
}
