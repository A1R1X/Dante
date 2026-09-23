package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class oa0 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public oa0(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = z7;
        this.h = z8;
    }

    public final boolean a() {
        return this.c;
    }

    public final boolean b() {
        return this.d;
    }

    public final boolean c() {
        return this.b;
    }

    public final boolean d() {
        return this.b || this.c || this.d;
    }

    public final boolean e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oa0)) {
            return false;
        }
        oa0 oa0Var = (oa0) obj;
        return this.a == oa0Var.a && this.b == oa0Var.b && this.c == oa0Var.c && this.d == oa0Var.d && this.e == oa0Var.e && this.f == oa0Var.f && this.g == oa0Var.g && this.h == oa0Var.h;
    }

    public final boolean f() {
        return this.e;
    }

    public final boolean g() {
        return this.h;
    }

    public final boolean h() {
        return this.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + c40.h(c40.h(c40.h(c40.h(c40.h(c40.h(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Decision(masqueFirst=");
        sb.append(this.a);
        sb.append(", deferForUserImported=");
        sb.append(this.b);
        sb.append(", deferForMessenger=");
        sb.append(this.c);
        sb.append(", deferForOrdinaryWifi=");
        sb.append(this.d);
        sb.append(", skipForCooldown=");
        sb.append(this.e);
        sb.append(", brokenDespiteExplicitChoice=");
        sb.append(this.f);
        sb.append(", thoroughRegistration=");
        sb.append(this.g);
        sb.append(", thoroughCandidateScan=");
        return c40.m(sb, this.h, ')');
    }
}
