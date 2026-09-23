package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ba0 {
    public final aa0 a = aa0.d;
    public final String b = "";
    public final String c = "Обновления в этой сборке выдаёт F-Droid";

    public ba0(int i) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ba0)) {
            return false;
        }
        ba0 ba0Var = (ba0) obj;
        return this.a == ba0Var.a && a40.a(this.b, ba0Var.b) && a40.a(this.c, ba0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + c40.g(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ManualUpdateCheckResult(kind=");
        sb.append(this.a);
        sb.append(", version=");
        sb.append(this.b);
        sb.append(", message=");
        return c40.l(sb, this.c, ')');
    }
}
