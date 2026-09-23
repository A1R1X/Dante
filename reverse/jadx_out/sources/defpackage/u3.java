package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class u3 {
    public final String a;
    public final String b;
    public final String c;

    public u3(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u3)) {
            return false;
        }
        u3 u3Var = (u3) obj;
        return a40.a(this.a, u3Var.a) && a40.a(this.b, u3Var.b) && a40.a(this.c, u3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + c40.g(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ApkUpdateMetadata(version=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", sha256=");
        return c40.l(sb, this.c, ')');
    }
}
