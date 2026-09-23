package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class qj0 {
    public final String a;
    public final int b;
    public final ck0 c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public qj0(String str, int i, ck0 ck0Var, String str2, String str3, String str4, String str5) {
        str.getClass();
        ck0Var.getClass();
        this.a = str;
        this.b = i;
        this.c = ck0Var;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
    }

    public static qj0 a(qj0 qj0Var, int i, ck0 ck0Var, String str, String str2, String str3, String str4, int i2) {
        int i3 = i;
        String str5 = qj0Var.a;
        if ((i2 & 2) != 0) {
            i3 = qj0Var.b;
        }
        if ((i2 & 4) != 0) {
            ck0Var = qj0Var.c;
        }
        if ((i2 & 8) != 0) {
            str = qj0Var.d;
        }
        if ((i2 & 16) != 0) {
            str2 = qj0Var.e;
        }
        if ((i2 & 32) != 0) {
            str3 = qj0Var.f;
        }
        if ((i2 & 64) != 0) {
            str4 = qj0Var.g;
        }
        String str6 = str4;
        str5.getClass();
        ck0Var.getClass();
        str.getClass();
        String str7 = str3;
        String str8 = str2;
        String str9 = str;
        return new qj0(str5, i3, ck0Var, str9, str8, str7, str6);
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.d;
    }

    public final String d() {
        return this.e;
    }

    public final ck0 e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qj0)) {
            return false;
        }
        qj0 qj0Var = (qj0) obj;
        return a40.a(this.a, qj0Var.a) && this.b == qj0Var.b && a40.a(this.c, qj0Var.c) && a40.a(this.d, qj0Var.d) && a40.a(this.e, qj0Var.e) && a40.a(this.f, qj0Var.f) && a40.a(this.g, qj0Var.g);
    }

    public final int f() {
        return this.b;
    }

    public final String g() {
        return this.f;
    }

    public final int hashCode() {
        int iG = c40.g((this.c.hashCode() + c40.e(this.b, this.a.hashCode() * 31, 31)) * 31, 31, this.d);
        String str = this.e;
        int iHashCode = (iG + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConnectionAttempt(endpointHost=");
        sb.append(this.a);
        sb.append(", port=");
        sb.append(this.b);
        sb.append(", mode=");
        sb.append(this.c);
        sb.append(", endpointSource=");
        sb.append(this.d);
        sb.append(", importedConfigHost=");
        sb.append(this.e);
        sb.append(", strategyScope=");
        sb.append(this.f);
        sb.append(", preferredSni=");
        return c40.l(sb, this.g, ')');
    }

    public /* synthetic */ qj0(String str, int i, ck0 ck0Var, String str2, String str3, String str4, int i2) {
        this(str, i, ck0Var, str2, (String) null, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : str4);
    }
}
