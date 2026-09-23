package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class t70 {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public final Map g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final boolean m;
    public final boolean n;

    public t70(long j, boolean z, boolean z2, boolean z3, boolean z4, String str, Map map, String str2, String str3, String str4, String str5, String str6, boolean z5, boolean z6) {
        map.getClass();
        this.a = j;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = str;
        this.g = map;
        this.h = str2;
        this.i = str3;
        this.j = str4;
        this.k = str5;
        this.l = str6;
        this.m = z5;
        this.n = z6;
    }

    public final boolean a() {
        return this.m;
    }

    public final String b() {
        boolean z = this.m;
        String str = this.k;
        if (z) {
            if (pw0.s0(str)) {
                return "Технические работы. Подключение временно недоступно.";
            }
        } else if (pw0.s0(str)) {
            String str2 = this.l;
            return !pw0.s0(str2) ? str2 : "";
        }
        return str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t70)) {
            return false;
        }
        t70 t70Var = (t70) obj;
        return this.a == t70Var.a && this.b == t70Var.b && this.c == t70Var.c && this.d == t70Var.d && this.e == t70Var.e && this.f.equals(t70Var.f) && a40.a(this.g, t70Var.g) && this.h.equals(t70Var.h) && this.i.equals(t70Var.i) && this.j.equals(t70Var.j) && this.k.equals(t70Var.k) && this.l.equals(t70Var.l) && this.m == t70Var.m && this.n == t70Var.n;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.n) + c40.h(c40.g(c40.g(c40.g(c40.g(c40.g((this.g.hashCode() + c40.g(c40.h(c40.h(c40.h(c40.h(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f)) * 31, 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(revision=");
        sb.append(this.a);
        sb.append(", enableWarp=");
        sb.append(this.b);
        sb.append(", enableMasque=");
        sb.append(this.c);
        sb.append(", enableConnect=");
        sb.append(this.d);
        sb.append(", enableGate=");
        sb.append(this.e);
        sb.append(", defaultOperaRegion=");
        sb.append(this.f);
        sb.append(", operaRegions=");
        sb.append(this.g);
        sb.append(", labelIdle=");
        sb.append(this.h);
        sb.append(", labelConnecting=");
        sb.append(this.i);
        sb.append(", labelConnected=");
        sb.append(this.j);
        sb.append(", banner=");
        sb.append(this.k);
        sb.append(", notice=");
        sb.append(this.l);
        sb.append(", maintenance=");
        sb.append(this.m);
        sb.append(", backgroundIssuance=");
        return c40.m(sb, this.n, ')');
    }
}
