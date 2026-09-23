package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class m7 {
    public final boolean a;
    public final boolean b;
    public final String c;

    public m7(boolean z, boolean z2, String str) {
        this.a = z;
        this.b = z2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m7)) {
            return false;
        }
        m7 m7Var = (m7) obj;
        return this.a == m7Var.a && this.b == m7Var.b && this.c.equals(m7Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + c40.h(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DownloadAttemptOutcome(completed=");
        sb.append(this.a);
        sb.append(", canResume=");
        sb.append(this.b);
        sb.append(", reason=");
        return c40.l(sb, this.c, ')');
    }
}
