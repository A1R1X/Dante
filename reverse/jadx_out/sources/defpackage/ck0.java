package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ck0 {
    public final String a;
    public final String b;
    public final boolean c;
    public final String d;
    public final List e;
    public final boolean f;
    public final String g;
    public final String h;
    public final Boolean i;
    public final String j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;

    public /* synthetic */ ck0(String str, String str2, String str3, List list, boolean z, String str4, String str5, String str6, boolean z2, boolean z3, boolean z4, boolean z5, int i) {
        this(str, (i & 2) != 0 ? "wireguard" : str2, false, str3, list, (i & 32) != 0 ? false : z, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : Boolean.FALSE, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? false : z2, (i & 2048) != 0 ? false : z3, (i & 4096) != 0 ? false : z4, (i & 8192) != 0 ? false : z5);
    }

    public static ck0 a(ck0 ck0Var, String str, String str2, String str3, List list, boolean z, String str4, String str5, boolean z2, boolean z3, boolean z4, boolean z5, int i) {
        Boolean bool = Boolean.FALSE;
        String str6 = (i & 1) != 0 ? ck0Var.a : str;
        String str7 = (i & 2) != 0 ? ck0Var.b : str2;
        boolean z6 = (i & 4) != 0 ? ck0Var.c : false;
        String str8 = (i & 8) != 0 ? ck0Var.d : str3;
        List list2 = (i & 16) != 0 ? ck0Var.e : list;
        boolean z7 = (i & 32) != 0 ? ck0Var.f : z;
        String str9 = ck0Var.g;
        String str10 = (i & 128) != 0 ? ck0Var.h : str4;
        if ((i & 256) != 0) {
            bool = ck0Var.i;
        }
        Boolean bool2 = bool;
        String str11 = (i & 512) != 0 ? ck0Var.j : str5;
        boolean z8 = (i & 1024) != 0 ? ck0Var.k : z2;
        boolean z9 = (i & 2048) != 0 ? ck0Var.l : z3;
        boolean z10 = (i & 4096) != 0 ? ck0Var.m : z4;
        boolean z11 = (i & 8192) != 0 ? ck0Var.n : z5;
        ck0Var.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        list2.getClass();
        return new ck0(str6, str7, z6, str8, list2, z7, str9, str10, bool2, str11, z8, z9, z10, z11);
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final boolean d() {
        return this.m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ck0)) {
            return false;
        }
        ck0 ck0Var = (ck0) obj;
        return a40.a(this.a, ck0Var.a) && a40.a(this.b, ck0Var.b) && this.c == ck0Var.c && a40.a(this.d, ck0Var.d) && a40.a(this.e, ck0Var.e) && this.f == ck0Var.f && a40.a(this.g, ck0Var.g) && a40.a(this.h, ck0Var.h) && a40.a(this.i, ck0Var.i) && a40.a(this.j, ck0Var.j) && this.k == ck0Var.k && this.l == ck0Var.l && this.m == ck0Var.m && this.n == ck0Var.n;
    }

    public final int hashCode() {
        int iH = c40.h(c40.i(this.e, c40.g(c40.h(c40.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31), 31, this.f);
        String str = this.g;
        int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.h;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.i;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.j;
        return Boolean.hashCode(this.n) + c40.h(c40.h(c40.h((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.k), 31, this.l), 31, this.m);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransportMode(name=");
        sb.append(this.a);
        sb.append(", engine=");
        sb.append(this.b);
        sb.append(", useFakePackets=");
        sb.append(this.c);
        sb.append(", reservedMode=");
        sb.append(this.d);
        sb.append(", preferredPorts=");
        sb.append(this.e);
        sb.append(", restrictToPreferredPorts=");
        sb.append(this.f);
        sb.append(", masqueSni=");
        sb.append(this.g);
        sb.append(", portalModeOverride=");
        sb.append(this.h);
        sb.append(", fakePacketsOverride=");
        sb.append(this.i);
        sb.append(", reservedModeOverride=");
        sb.append(this.j);
        sb.append(", preferImportedRawDns=");
        sb.append(this.k);
        sb.append(", preferImportedRawMtu=");
        sb.append(this.l);
        sb.append(", preferImportedRawIdentity=");
        sb.append(this.m);
        sb.append(", omitReservedLineIfMissingInImport=");
        return c40.m(sb, this.n, ')');
    }

    public ck0(String str, String str2, boolean z, String str3, List list, boolean z2, String str4, String str5, Boolean bool, String str6, boolean z3, boolean z4, boolean z5, boolean z6) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = str3;
        this.e = list;
        this.f = z2;
        this.g = str4;
        this.h = str5;
        this.i = bool;
        this.j = str6;
        this.k = z3;
        this.l = z4;
        this.m = z5;
        this.n = z6;
    }
}
