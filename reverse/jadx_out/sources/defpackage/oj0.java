package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class oj0 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final af f;

    public oj0(String str, String str2, String str3, int i, String str4, af afVar) {
        str.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = str4;
        this.f = afVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oj0)) {
            return false;
        }
        oj0 oj0Var = (oj0) obj;
        return a40.a(this.a, oj0Var.a) && this.b.equals(oj0Var.b) && a40.a(this.c, oj0Var.c) && this.d == oj0Var.d && this.e.equals(oj0Var.e) && a40.a(this.f, oj0Var.f);
    }

    public final int hashCode() {
        int iG = c40.g(c40.e(this.d, c40.g(c40.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31, this.e);
        af afVar = this.f;
        return iG + (afVar == null ? 0 : afVar.hashCode());
    }

    public final String toString() {
        return "AdaptationI1Candidate(profileId=" + this.a + ", attemptKey=" + this.b + ", host=" + this.c + ", port=" + this.d + ", sni=" + this.e + ", previous=" + this.f + ')';
    }
}
