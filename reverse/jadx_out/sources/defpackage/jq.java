package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class jq {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final String d;
    public final String e;

    public jq(boolean z, boolean z2, boolean z3, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = str;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jq)) {
            return false;
        }
        jq jqVar = (jq) obj;
        return this.a == jqVar.a && this.b == jqVar.b && this.c == jqVar.c && a40.a(this.d, jqVar.d) && a40.a(this.e, jqVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + c40.g(c40.h(c40.h(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DnsAppOverrideStatus(configured=");
        sb.append(this.a);
        sb.append(", active=");
        sb.append(this.b);
        sb.append(", waitingForExclusiveMode=");
        sb.append(this.c);
        sb.append(", packageName=");
        sb.append(this.d);
        sb.append(", appLabel=");
        return c40.l(sb, this.e, ')');
    }
}
