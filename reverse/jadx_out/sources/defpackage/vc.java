package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class vc implements Runnable {
    public final /* synthetic */ wc d;
    public final /* synthetic */ xb0 e;
    public final /* synthetic */ tb0 f;
    public final /* synthetic */ g81 g;

    public vc(g81 g81Var, wc wcVar, xb0 xb0Var, tb0 tb0Var) {
        this.g = g81Var;
        this.d = wcVar;
        this.e = xb0Var;
        this.f = tb0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xc xcVar = (xc) this.g.e;
        wc wcVar = this.d;
        if (wcVar != null) {
            xcVar.C = true;
            wcVar.b.c(false);
            xcVar.C = false;
        }
        xb0 xb0Var = this.e;
        if (xb0Var.isEnabled() && xb0Var.hasSubMenu()) {
            this.f.q(xb0Var, null, 4);
        }
    }
}
