package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class n7 {
    public final o7 a;
    public final String b;
    public final String c;

    public n7(o7 o7Var, String str, String str2, int i) {
        o7Var = (i & 1) != 0 ? null : o7Var;
        str = (i & 2) != 0 ? "" : str;
        str2 = (i & 4) != 0 ? "" : str2;
        this.a = o7Var;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n7)) {
            return false;
        }
        n7 n7Var = (n7) obj;
        return a40.a(this.a, n7Var.a) && this.b.equals(n7Var.b) && this.c.equals(n7Var.c);
    }

    public final int hashCode() {
        o7 o7Var = this.a;
        return this.c.hashCode() + c40.g((o7Var == null ? 0 : o7Var.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DownloadedApkValidationResult(parsedApk=");
        sb.append(this.a);
        sb.append(", failureReason=");
        sb.append(this.b);
        sb.append(", actualSha256=");
        return c40.l(sb, this.c, ')');
    }
}
