package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class mr {
    public final boolean a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final String f;
    public final iq g;

    public /* synthetic */ mr() {
        this(false, "", "", "", true, "auto", new iq(false, "", "", "", "", "", true));
    }

    public static mr a(mr mrVar, boolean z, String str, String str2, boolean z2, String str3, iq iqVar, int i) {
        if ((i & 1) != 0) {
            z = mrVar.a;
        }
        boolean z3 = z;
        if ((i & 2) != 0) {
            str = mrVar.b;
        }
        String str4 = str;
        String str5 = (i & 4) != 0 ? mrVar.c : "";
        if ((i & 8) != 0) {
            str2 = mrVar.d;
        }
        String str6 = str2;
        if ((i & 16) != 0) {
            z2 = mrVar.e;
        }
        mrVar.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        return new mr(z3, str4, str5, str6, z2, str3, iqVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mr)) {
            return false;
        }
        mr mrVar = (mr) obj;
        return this.a == mrVar.a && a40.a(this.b, mrVar.b) && a40.a(this.c, mrVar.c) && a40.a(this.d, mrVar.d) && this.e == mrVar.e && a40.a(this.f, mrVar.f) && a40.a(this.g, mrVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + c40.g(c40.h(c40.g(c40.g(c40.g(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        return "DnsSettingsConfig(globalEnabled=" + this.a + ", globalPrimaryDns=" + this.b + ", globalSecondaryDns=" + this.c + ", globalEncryptedFallback=" + this.d + ", allowPlainFallback=" + this.e + ", routeMode=" + this.f + ", appOverride=" + this.g + ')';
    }

    public mr(boolean z, String str, String str2, String str3, boolean z2, String str4, iq iqVar) {
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = z2;
        this.f = str4;
        this.g = iqVar;
    }
}
