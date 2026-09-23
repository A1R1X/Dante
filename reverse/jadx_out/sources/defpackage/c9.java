package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class c9 {
    public final String a;
    public final int b;
    public final String c;
    public final int d;
    public final boolean e;

    public c9(String str, int i, String str2, int i2, boolean z) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = i2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c9)) {
            return false;
        }
        c9 c9Var = (c9) obj;
        return a40.a(this.a, c9Var.a) && this.b == c9Var.b && this.c.equals(c9Var.c) && this.d == c9Var.d && this.e == c9Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + c40.e(this.d, c40.g(c40.e(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Profile(id=");
        sb.append(this.a);
        sb.append(", score=");
        sb.append(this.b);
        sb.append(", adaptedSni=");
        sb.append(this.c);
        sb.append(", attempts=");
        sb.append(this.d);
        sb.append(", quicI1=");
        return c40.m(sb, this.e, ')');
    }
}
