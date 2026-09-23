package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class xj0 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;
    public final String f;
    public final String g;
    public final String h;
    public final List i;

    public xj0(String str, String str2, String str3, List list, List list2, String str4, String str5, String str6, List list3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = list2;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = list3;
    }

    public final String a() {
        return this.f;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xj0)) {
            return false;
        }
        xj0 xj0Var = (xj0) obj;
        return this.a.equals(xj0Var.a) && a40.a(this.b, xj0Var.b) && a40.a(this.c, xj0Var.c) && this.d.equals(xj0Var.d) && this.e.equals(xj0Var.e) && this.f.equals(xj0Var.f) && this.g.equals(xj0Var.g) && this.h.equals(xj0Var.h) && this.i.equals(xj0Var.i);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return this.i.hashCode() + c40.g(c40.g(c40.g(c40.i(this.e, c40.i(this.d, (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31), 31, this.f), 31, this.g), 31, this.h);
    }

    public final String toString() {
        return "MasqueIdentity(privateKey=" + this.a + ", endpointV4=" + this.b + ", endpointV6=" + this.c + ", endpointV4Candidates=" + this.d + ", endpointV6Candidates=" + this.e + ", endpointPubKey=" + this.f + ", ipv4=" + this.g + ", ipv6=" + this.h + ", ports=" + this.i + ')';
    }
}
