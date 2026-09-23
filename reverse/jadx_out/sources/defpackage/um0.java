package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class um0 {
    public final String a;
    public final int b;
    public final long c;

    public um0(int i, long j, String str) {
        this.a = str;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof um0)) {
            return false;
        }
        um0 um0Var = (um0) obj;
        return this.a.equals(um0Var.a) && this.b == um0Var.b && this.c == um0Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + c40.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RunLease(owner=");
        sb.append(this.a);
        sb.append(", priority=");
        sb.append(this.b);
        sb.append(", heartbeatAt=");
        return gg0.h(sb, this.c, ')');
    }
}
