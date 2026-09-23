package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ef {
    public final String a;
    public final String b;
    public final String c;
    public final long d;

    public ef(String str, String str2, long j, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ef)) {
            return false;
        }
        ef efVar = (ef) obj;
        return a40.a(this.a, efVar.a) && a40.a(this.b, efVar.b) && a40.a(this.c, efVar.c) && this.d == efVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + c40.g(c40.g(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExitObservation(country=");
        sb.append(this.a);
        sb.append(", colo=");
        sb.append(this.b);
        sb.append(", ip=");
        sb.append(this.c);
        sb.append(", observedAt=");
        return gg0.h(sb, this.d, ')');
    }

    public /* synthetic */ ef() {
        this("", "", 0L, "");
    }
}
