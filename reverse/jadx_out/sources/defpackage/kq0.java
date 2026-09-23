package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class kq0 {
    public l5 a;
    public xl0 b;
    public String d;
    public p00 e;
    public oq0 g;
    public lq0 h;
    public lq0 i;
    public lq0 j;
    public long k;
    public long l;
    public qu m;
    public int c = -1;
    public s00 f = new s00();

    public static void b(lq0 lq0Var, String str) {
        if (lq0Var != null) {
            if (lq0Var.j != null) {
                s7.c(str.concat(".body != null"));
                return;
            }
            if (lq0Var.k != null) {
                s7.c(str.concat(".networkResponse != null"));
            } else if (lq0Var.l != null) {
                s7.c(str.concat(".cacheResponse != null"));
            } else {
                if (lq0Var.m == null) {
                    return;
                }
                s7.c(str.concat(".priorResponse != null"));
            }
        }
    }

    public final lq0 a() {
        int i = this.c;
        if (i < 0) {
            s7.v("code < 0: ", this.c);
            return null;
        }
        l5 l5Var = this.a;
        if (l5Var == null) {
            s7.q("request == null");
            return null;
        }
        xl0 xl0Var = this.b;
        if (xl0Var == null) {
            s7.q("protocol == null");
            return null;
        }
        String str = this.d;
        if (str != null) {
            return new lq0(l5Var, xl0Var, str, i, this.e, this.f.b(), this.g, this.h, this.i, this.j, this.k, this.l, this.m);
        }
        s7.q("message == null");
        return null;
    }
}
