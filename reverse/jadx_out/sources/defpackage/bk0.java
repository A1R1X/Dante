package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class bk0 {
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;

    public bk0(int i, String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bk0)) {
            return false;
        }
        bk0 bk0Var = (bk0) obj;
        return this.a.equals(bk0Var.a) && this.b == bk0Var.b && this.c.equals(bk0Var.c) && this.d.equals(bk0Var.d) && this.e.equals(bk0Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + c40.g(c40.g(c40.e(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StableSuccessSnapshot(host=");
        sb.append(this.a);
        sb.append(", port=");
        sb.append(this.b);
        sb.append(", protocol=");
        sb.append(this.c);
        sb.append(", mode=");
        sb.append(this.d);
        sb.append(", networkSignature=");
        return c40.l(sb, this.e, ')');
    }
}
