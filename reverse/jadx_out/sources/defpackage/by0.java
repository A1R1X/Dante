package defpackage;

import java.util.Locale;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class by0 {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final String e;
    public final int f;
    public final int g;

    public by0(String str, String str2, boolean z, int i, String str3, int i2) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = str3;
        this.f = i2;
        Locale locale = Locale.US;
        String strN = c40.n(locale, str2, locale);
        this.g = pw0.l0(strN, "INT", false) ? 3 : (pw0.l0(strN, "CHAR", false) || pw0.l0(strN, "CLOB", false) || pw0.l0(strN, "TEXT", false)) ? 2 : pw0.l0(strN, "BLOB", false) ? 5 : (pw0.l0(strN, "REAL", false) || pw0.l0(strN, "FLOA", false) || pw0.l0(strN, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof by0)) {
                return false;
            }
            by0 by0Var = (by0) obj;
            String str = by0Var.e;
            int i = by0Var.f;
            if (this.d != by0Var.d || !this.a.equals(by0Var.a) || this.c != by0Var.c) {
                return false;
            }
            String str2 = this.e;
            int i2 = this.f;
            if (i2 == 1 && i == 2 && str2 != null && !c.q(str2, str)) {
                return false;
            }
            if (i2 == 2 && i == 1 && str != null && !c.q(str, str2)) {
                return false;
            }
            if (i2 != 0 && i2 == i) {
                if (str2 != null) {
                    if (!c.q(str2, str)) {
                        return false;
                    }
                } else if (str != null) {
                    return false;
                }
            }
            if (this.g != by0Var.g) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.g) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Column{name='");
        sb.append(this.a);
        sb.append("', type='");
        sb.append(this.b);
        sb.append("', affinity='");
        sb.append(this.g);
        sb.append("', notNull=");
        sb.append(this.c);
        sb.append(", primaryKeyPosition=");
        sb.append(this.d);
        sb.append(", defaultValue='");
        String str = this.e;
        if (str == null) {
            str = "undefined";
        }
        return gg0.i(sb, str, "'}");
    }
}
