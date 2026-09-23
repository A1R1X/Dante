package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class cf {
    public final g71 a;
    public final Integer b;
    public final String c;
    public final String d;
    public final String e;

    public cf(g71 g71Var, Integer num, String str, String str2, String str3) {
        this.a = g71Var;
        this.b = num;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cf)) {
            return false;
        }
        cf cfVar = (cf) obj;
        return this.a.equals(cfVar.a) && a40.a(this.b, cfVar.b) && a40.a(this.c, cfVar.c) && a40.a(this.d, cfVar.d) && a40.a(this.e, cfVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BootstrapSeed(config=");
        sb.append(this.a);
        sb.append(", lastSuccessPort=");
        sb.append(this.b);
        sb.append(", lastSuccessProtocol=");
        sb.append(this.c);
        sb.append(", lastSuccessEndpoint=");
        sb.append(this.d);
        sb.append(", lastSuccessMode=");
        return c40.l(sb, this.e, ')');
    }
}
