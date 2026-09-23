package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class r00 {
    public static final rb d;
    public static final rb e;
    public static final rb f;
    public static final rb g;
    public static final rb h;
    public static final rb i;
    public final rb a;
    public final rb b;
    public final int c;

    static {
        rb rbVar = rb.g;
        d = vs.l(":");
        e = vs.l(":status");
        f = vs.l(":method");
        g = vs.l(":path");
        h = vs.l(":scheme");
        i = vs.l(":authority");
    }

    public r00(rb rbVar, rb rbVar2) {
        rbVar.getClass();
        rbVar2.getClass();
        this.a = rbVar;
        this.b = rbVar2;
        this.c = rbVar2.b() + rbVar.b() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r00)) {
            return false;
        }
        r00 r00Var = (r00) obj;
        return a40.a(this.a, r00Var.a) && a40.a(this.b, r00Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a.i() + ": " + this.b.i();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r00(String str, String str2) {
        this(vs.l(str), vs.l(str2));
        str.getClass();
        str2.getClass();
        rb rbVar = rb.g;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r00(rb rbVar, String str) {
        this(rbVar, vs.l(str));
        rbVar.getClass();
        str.getClass();
        rb rbVar2 = rb.g;
    }
}
