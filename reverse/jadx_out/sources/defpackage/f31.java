package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class f31 {
    public final e31 a;
    public final String b;
    public final int c;
    public final long d;
    public final long e;
    public final String f;

    public f31(e31 e31Var, String str, int i, long j, long j2, String str2) {
        str.getClass();
        this.a = e31Var;
        this.b = str;
        this.c = i;
        this.d = j;
        this.e = j2;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f31)) {
            return false;
        }
        f31 f31Var = (f31) obj;
        return this.a == f31Var.a && a40.a(this.b, f31Var.b) && this.c == f31Var.c && this.d == f31Var.d && this.e == f31Var.e && this.f.equals(f31Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + c40.f(c40.f(c40.e(this.c, c40.g(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UpdateDownloadProgress(state=");
        sb.append(this.a);
        sb.append(", version=");
        sb.append(this.b);
        sb.append(", progressPercent=");
        sb.append(this.c);
        sb.append(", downloadedBytes=");
        sb.append(this.d);
        sb.append(", totalBytes=");
        sb.append(this.e);
        sb.append(", statusLabel=");
        return c40.l(sb, this.f, ')');
    }
}
