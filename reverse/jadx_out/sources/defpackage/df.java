package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class df {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final int g;
    public final long h;
    public final String i;
    public final String j;
    public final List k;
    public final int l;

    public df(String str, String str2, String str3, int i, String str4, String str5, int i2, long j, String str6, String str7, List list, int i3) {
        str.getClass();
        str2.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = str4;
        this.f = str5;
        this.g = i2;
        this.h = j;
        this.i = str6;
        this.j = str7;
        this.k = list;
        this.l = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof df)) {
            return false;
        }
        df dfVar = (df) obj;
        return a40.a(this.a, dfVar.a) && a40.a(this.b, dfVar.b) && this.c.equals(dfVar.c) && this.d == dfVar.d && this.e.equals(dfVar.e) && a40.a(this.f, dfVar.f) && this.g == dfVar.g && this.h == dfVar.h && this.i.equals(dfVar.i) && this.j.equals(dfVar.j) && this.k.equals(dfVar.k) && this.l == dfVar.l;
    }

    public final int hashCode() {
        return Integer.hashCode(this.l) + c40.i(this.k, c40.g(c40.g(c40.f(c40.e(this.g, c40.g(c40.g(c40.e(this.d, c40.g(c40.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31, this.e), 31, this.f), 31), 31, this.h), 31, this.i), 31, this.j), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BundledWarpSeed(engine=");
        sb.append(this.a);
        sb.append(", mode=");
        sb.append(this.b);
        sb.append(", host=");
        sb.append(this.c);
        sb.append(", port=");
        sb.append(this.d);
        sb.append(", endpointSource=");
        sb.append(this.e);
        sb.append(", rawConfig=");
        sb.append(this.f);
        sb.append(", successCount=");
        sb.append(this.g);
        sb.append(", lastVerifiedAt=");
        sb.append(this.h);
        sb.append(", scope=");
        sb.append(this.i);
        sb.append(", preferredSni=");
        sb.append(this.j);
        sb.append(", preferredPorts=");
        sb.append(this.k);
        sb.append(", seedOrder=");
        return gg0.f(sb, this.l, ')');
    }
}
