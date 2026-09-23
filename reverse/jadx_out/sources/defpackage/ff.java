package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ff {
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;

    public ff(int i, String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ff)) {
            return false;
        }
        ff ffVar = (ff) obj;
        return this.a.equals(ffVar.a) && this.b == ffVar.b && this.c.equals(ffVar.c) && this.d.equals(ffVar.d) && this.e.equals(ffVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + c40.g(c40.g(c40.e(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImportedEndpoint(host=");
        sb.append(this.a);
        sb.append(", port=");
        sb.append(this.b);
        sb.append(", mode=");
        sb.append(this.c);
        sb.append(", engine=");
        sb.append(this.d);
        sb.append(", preferredSni=");
        return c40.l(sb, this.e, ')');
    }
}
