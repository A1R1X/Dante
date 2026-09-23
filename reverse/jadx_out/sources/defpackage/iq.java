package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class iq {
    public final boolean a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;

    public iq(boolean z, String str, String str2, String str3, String str4, String str5, boolean z2) {
        str.getClass();
        str2.getClass();
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iq)) {
            return false;
        }
        iq iqVar = (iq) obj;
        return this.a == iqVar.a && a40.a(this.b, iqVar.b) && a40.a(this.c, iqVar.c) && this.d.equals(iqVar.d) && this.e.equals(iqVar.e) && this.f.equals(iqVar.f) && this.g == iqVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + c40.g(c40.g(c40.g(c40.g(c40.g(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DnsAppOverride(enabled=");
        sb.append(this.a);
        sb.append(", packageName=");
        sb.append(this.b);
        sb.append(", appLabel=");
        sb.append(this.c);
        sb.append(", primaryDns=");
        sb.append(this.d);
        sb.append(", secondaryDns=");
        sb.append(this.e);
        sb.append(", encryptedFallback=");
        sb.append(this.f);
        sb.append(", allowPlainFallback=");
        return c40.m(sb, this.g, ')');
    }
}
