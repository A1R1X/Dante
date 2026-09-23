package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class k81 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;
    public final long e;

    public k81(String str, String str2, int i, int i2, long j) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k81)) {
            return false;
        }
        k81 k81Var = (k81) obj;
        return a40.a(this.a, k81Var.a) && a40.a(this.b, k81Var.b) && this.c == k81Var.c && this.d == k81Var.d && this.e == k81Var.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + c40.e(this.d, c40.e(this.c, c40.g(this.a.hashCode() * 31, 31, this.b), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Progress(state=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", done=");
        sb.append(this.c);
        sb.append(", total=");
        sb.append(this.d);
        sb.append(", atMs=");
        return gg0.h(sb, this.e, ')');
    }

    public /* synthetic */ k81() {
        this("idle", "", 0, 0, 0L);
    }
}
