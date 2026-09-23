package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class pq0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final Integer i;
    public final String j;

    public pq0(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, String str9) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = num;
        this.j = str9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pq0)) {
            return false;
        }
        pq0 pq0Var = (pq0) obj;
        return a40.a(this.a, pq0Var.a) && a40.a(this.b, pq0Var.b) && a40.a(this.c, pq0Var.c) && a40.a(this.d, pq0Var.d) && a40.a(this.e, pq0Var.e) && a40.a(this.f, pq0Var.f) && a40.a(this.g, pq0Var.g) && a40.a(this.h, pq0Var.h) && a40.a(this.i, pq0Var.i) && a40.a(this.j, pq0Var.j);
    }

    public final int hashCode() {
        int iG = c40.g(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iG + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.h;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.i;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.j;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestartSession(kind=");
        sb.append(this.a);
        sb.append(", region=");
        sb.append(this.b);
        sb.append(", privateKey=");
        sb.append(this.c);
        sb.append(", ipv4=");
        sb.append(this.d);
        sb.append(", ipv6=");
        sb.append(this.e);
        sb.append(", peerPublicKey=");
        sb.append(this.f);
        sb.append(", peerEndpoint=");
        sb.append(this.g);
        sb.append(", reserved=");
        sb.append(this.h);
        sb.append(", savedPort=");
        sb.append(this.i);
        sb.append(", savedProto=");
        return c40.l(sb, this.j, ')');
    }

    public /* synthetic */ pq0(String str) {
        this("opera", str, null, null, null, null, null, null, null, null);
    }
}
