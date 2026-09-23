package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class wu {
    public final String a;
    public final String b;
    public final String c;

    public wu(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wu)) {
            return false;
        }
        wu wuVar = (wu) obj;
        return this.a.equals(wuVar.a) && this.b.equals(wuVar.b) && this.c.equals(wuVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + c40.g(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Observation(ip=");
        sb.append(this.a);
        sb.append(", ipVersion=");
        sb.append(this.b);
        sb.append(", country=");
        return c40.l(sb, this.c, ')');
    }
}
