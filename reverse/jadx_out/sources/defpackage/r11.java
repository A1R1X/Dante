package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class r11 {
    public final t11 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final String f;
    public final boolean g;
    public final boolean h;

    public r11(t11 t11Var, long j, long j2, long j3, long j4, String str, boolean z, boolean z2) {
        this.a = t11Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = str;
        this.g = z;
        this.h = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r11)) {
            return false;
        }
        r11 r11Var = (r11) obj;
        return this.a == r11Var.a && this.b == r11Var.b && this.c == r11Var.c && this.d == r11Var.d && this.e == r11Var.e && a40.a(this.f, r11Var.f) && this.g == r11Var.g && this.h == r11Var.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + c40.h(c40.g(c40.f(c40.f(c40.f(c40.f(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Outcome(state=");
        sb.append(this.a);
        sb.append(", stalledForMs=");
        sb.append(this.b);
        sb.append(", deltaTxBytes=");
        sb.append(this.c);
        sb.append(", deltaRxBytes=");
        sb.append(this.d);
        sb.append(", windowMs=");
        sb.append(this.e);
        sb.append(", reason=");
        sb.append(this.f);
        sb.append(", shouldForceHandshake=");
        sb.append(this.g);
        sb.append(", forceBudgetJustExhausted=");
        return c40.m(sb, this.h, ')');
    }
}
