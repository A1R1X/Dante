package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class tj0 {
    public final String a;
    public final Integer b;
    public final String c;

    public tj0(Integer num, String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tj0)) {
            return false;
        }
        tj0 tj0Var = (tj0) obj;
        return a40.a(this.a, tj0Var.a) && a40.a(this.b, tj0Var.b) && this.c.equals(tj0Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return this.c.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EndpointCandidate(host=");
        sb.append(this.a);
        sb.append(", preferredPort=");
        sb.append(this.b);
        sb.append(", source=");
        return c40.l(sb, this.c, ')');
    }
}
