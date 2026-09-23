package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class af {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final int e;

    public af(int i, long j, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof af)) {
            return false;
        }
        af afVar = (af) obj;
        return this.a.equals(afVar.a) && this.b.equals(afVar.b) && this.c.equals(afVar.c) && this.d == afVar.d && this.e == afVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + c40.f(c40.g(c40.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AwgI1Override(profileId=");
        sb.append(this.a);
        sb.append(", sni=");
        sb.append(this.b);
        sb.append(", i1=");
        sb.append(this.c);
        sb.append(", updatedAt=");
        sb.append(this.d);
        sb.append(", attempts=");
        return gg0.f(sb, this.e, ')');
    }
}
