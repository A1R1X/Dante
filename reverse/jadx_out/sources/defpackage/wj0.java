package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class wj0 {
    public final List a;
    public final Integer b;
    public final String c;
    public final boolean d;
    public final String e;
    public final List f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;

    public wj0(List list, Integer num, String str, boolean z, String str2, List list2, String str3, String str4, String str5, String str6) {
        list2.getClass();
        this.a = list;
        this.b = num;
        this.c = str;
        this.d = z;
        this.e = str2;
        this.f = list2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wj0)) {
            return false;
        }
        wj0 wj0Var = (wj0) obj;
        return a40.a(this.a, wj0Var.a) && a40.a(this.b, wj0Var.b) && a40.a(this.c, wj0Var.c) && this.d == wj0Var.d && a40.a(this.e, wj0Var.e) && a40.a(this.f, wj0Var.f) && a40.a(this.g, wj0Var.g) && a40.a(this.h, wj0Var.h) && a40.a(this.i, wj0Var.i) && a40.a(this.j, wj0Var.j);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        int iH = c40.h((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
        String str2 = this.e;
        int i = c40.i(this.f, (iH + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.g;
        int iHashCode3 = (i + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.i;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.j;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImportedInterfaceOverrides(dnsServers=");
        sb.append(this.a);
        sb.append(", mtu=");
        sb.append(this.b);
        sb.append(", reserved=");
        sb.append(this.c);
        sb.append(", hasReservedLine=");
        sb.append(this.d);
        sb.append(", privateKey=");
        sb.append(this.e);
        sb.append(", addresses=");
        sb.append(this.f);
        sb.append(", peerPublicKey=");
        sb.append(this.g);
        sb.append(", peerPresharedKey=");
        sb.append(this.h);
        sb.append(", peerPersistentKeepalive=");
        sb.append(this.i);
        sb.append(", peerAdvancedSecurity=");
        return c40.l(sb, this.j, ')');
    }
}
