package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class n80 {
    public final Integer a;
    public final String b;
    public final String c;

    public n80(Integer num, String str, String str2) {
        str2.getClass();
        this.a = num;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n80)) {
            return false;
        }
        n80 n80Var = (n80) obj;
        return this.a.equals(n80Var.a) && this.b.equals(n80Var.b) && a40.a(this.c, n80Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + c40.g(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocalProxyOwnerInfo(uid=");
        sb.append(this.a);
        sb.append(", packageName=");
        sb.append(this.b);
        sb.append(", appLabel=");
        return c40.l(sb, this.c, ')');
    }
}
