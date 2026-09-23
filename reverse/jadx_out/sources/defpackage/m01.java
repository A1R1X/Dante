package defpackage;

import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class m01 {
    public static final List f = jg.c0("192.0.2.", "198.51.100.", "203.0.113.", "0.0.0.0", "2001:db8:", "2001:0db8:");
    public static final Set g = qs0.V("obfs4", "obfs3", "obfs2", "webtunnel", "snowflake", "meek", "meek_lite", "meek-azure", "conjure", "scramblesuit", "dnstt", "vanilla");
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public m01(String str, String str2, String str3, String str4, String str5) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public final String a() {
        String str = this.d;
        int length = str.length();
        String str2 = this.a;
        if (length > 0) {
            return str2 + '|' + str;
        }
        return str2 + '|' + this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m01)) {
            return false;
        }
        m01 m01Var = (m01) obj;
        return this.a.equals(m01Var.a) && a40.a(this.b, m01Var.b) && this.c.equals(m01Var.c) && this.d.equals(m01Var.d) && this.e.equals(m01Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + c40.g(c40.g(c40.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TorBridge(transport=");
        sb.append(this.a);
        sb.append(", line=");
        sb.append(this.b);
        sb.append(", endpoint=");
        sb.append(this.c);
        sb.append(", fingerprint=");
        sb.append(this.d);
        sb.append(", url=");
        return c40.l(sb, this.e, ')');
    }
}
