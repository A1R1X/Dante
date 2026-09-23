package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class da {
    public final g81 a;
    public int b = 0;
    public int c = -1;
    public int d = -1;

    public da(g81 g81Var) {
        this.a = g81Var;
    }

    public final void a() {
        zh zhVar = (zh) this.a.e;
        int i = this.b;
        if (i == 0) {
            return;
        }
        if (i == 1) {
            zhVar.a.e(this.c, this.d);
        } else if (i == 2) {
            zhVar.a.f(this.c, this.d);
        } else if (i == 3) {
            zhVar.a.d(this.c, this.d);
        }
        this.b = 0;
    }
}
