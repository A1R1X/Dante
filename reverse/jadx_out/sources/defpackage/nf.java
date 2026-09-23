package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class nf {
    public final String a;
    public final List b;
    public final String c;
    public final String d;

    public nf(String str, String str2, String str3, List list) {
        list.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = list;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nf)) {
            return false;
        }
        nf nfVar = (nf) obj;
        return this.a.equals(nfVar.a) && a40.a(this.b, nfVar.b) && a40.a(this.c, nfVar.c) && a40.a(this.d, nfVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + c40.g(c40.i(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VpnDnsProfile(label=");
        sb.append(this.a);
        sb.append(", servers=");
        sb.append(this.b);
        sb.append(", operaBootstrapResolvers=");
        sb.append(this.c);
        sb.append(", operaBootstrapLabel=");
        return c40.l(sb, this.d, ')');
    }
}
