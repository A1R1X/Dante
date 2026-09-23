package defpackage;

import java.io.Closeable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class lq0 implements Closeable {
    public final l5 d;
    public final xl0 e;
    public final String f;
    public final int g;
    public final p00 h;
    public final t00 i;
    public final oq0 j;
    public final lq0 k;
    public final lq0 l;
    public final lq0 m;
    public final long n;
    public final long o;
    public final qu p;

    public lq0(l5 l5Var, xl0 xl0Var, String str, int i, p00 p00Var, t00 t00Var, oq0 oq0Var, lq0 lq0Var, lq0 lq0Var2, lq0 lq0Var3, long j, long j2, qu quVar) {
        l5Var.getClass();
        xl0Var.getClass();
        str.getClass();
        this.d = l5Var;
        this.e = xl0Var;
        this.f = str;
        this.g = i;
        this.h = p00Var;
        this.i = t00Var;
        this.j = oq0Var;
        this.k = lq0Var;
        this.l = lq0Var2;
        this.m = lq0Var3;
        this.n = j;
        this.o = j2;
        this.p = quVar;
    }

    public static String e(lq0 lq0Var, String str) {
        lq0Var.getClass();
        str.getClass();
        String strA = lq0Var.i.a(str);
        if (strA == null) {
            return null;
        }
        return strA;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        oq0 oq0Var = this.j;
        if (oq0Var != null) {
            oq0Var.close();
        } else {
            s7.q("response is not eligible for a body and must not be closed");
        }
    }

    public final boolean h() {
        int i = this.g;
        return 200 <= i && i < 300;
    }

    public final kq0 j() {
        kq0 kq0Var = new kq0();
        kq0Var.a = this.d;
        kq0Var.b = this.e;
        kq0Var.c = this.g;
        kq0Var.d = this.f;
        kq0Var.e = this.h;
        kq0Var.f = this.i.c();
        kq0Var.g = this.j;
        kq0Var.h = this.k;
        kq0Var.i = this.l;
        kq0Var.j = this.m;
        kq0Var.k = this.n;
        kq0Var.l = this.o;
        kq0Var.m = this.p;
        return kq0Var;
    }

    public final String toString() {
        return "Response{protocol=" + this.e + ", code=" + this.g + ", message=" + this.f + ", url=" + ((d20) this.d.b) + '}';
    }
}
