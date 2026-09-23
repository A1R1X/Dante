package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class bf {
    public final String a;
    public final String b;
    public final af c;
    public final long d;

    public bf(String str, String str2, af afVar, long j) {
        this.a = str;
        this.b = str2;
        this.c = afVar;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bf)) {
            return false;
        }
        bf bfVar = (bf) obj;
        return this.a.equals(bfVar.a) && this.b.equals(bfVar.b) && a40.a(this.c, bfVar.c) && this.d == bfVar.d;
    }

    public final int hashCode() {
        int iG = c40.g(this.a.hashCode() * 31, 31, this.b);
        af afVar = this.c;
        return Long.hashCode(this.d) + ((iG + (afVar == null ? 0 : afVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AwgI1Pending(profileId=");
        sb.append(this.a);
        sb.append(", sni=");
        sb.append(this.b);
        sb.append(", previous=");
        sb.append(this.c);
        sb.append(", assignedAt=");
        return gg0.h(sb, this.d, ')');
    }
}
