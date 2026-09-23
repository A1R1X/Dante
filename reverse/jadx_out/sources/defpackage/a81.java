package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class a81 {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final long g;
    public final int h;

    public a81(String str, int i, int i2, int i3, int i4, int i5, long j, int i6) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = j;
        this.h = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a81)) {
            return false;
        }
        a81 a81Var = (a81) obj;
        return a40.a(this.a, a81Var.a) && this.b == a81Var.b && this.c == a81Var.c && this.d == a81Var.d && this.e == a81Var.e && this.f == a81Var.f && this.g == a81Var.g && this.h == a81Var.h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + c40.f(c40.e(this.f, c40.e(this.e, c40.e(this.d, c40.e(this.c, c40.e(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WarpGeneratedProfile(host=");
        sb.append(this.a);
        sb.append(", port=");
        sb.append(this.b);
        sb.append(", rttMs=");
        sb.append(this.c);
        sb.append(", junkCount=");
        sb.append(this.d);
        sb.append(", junkMin=");
        sb.append(this.e);
        sb.append(", junkMax=");
        sb.append(this.f);
        sb.append(", createdAt=");
        sb.append(this.g);
        sb.append(", failures=");
        return gg0.f(sb, this.h, ')');
    }
}
