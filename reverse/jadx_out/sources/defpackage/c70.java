package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class c70 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ g70 e;

    public /* synthetic */ c70(g70 g70Var, int i) {
        this.d = i;
        this.e = g70Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.d;
        g70 g70Var = this.e;
        switch (i) {
            case 0:
                es esVar = g70Var.f;
                if (esVar != null) {
                    esVar.setListSelectionHidden(true);
                    esVar.requestLayout();
                    break;
                }
                break;
            default:
                es esVar2 = g70Var.f;
                if (esVar2 != null && esVar2.isAttachedToWindow() && g70Var.f.getCount() > g70Var.f.getChildCount() && g70Var.f.getChildCount() <= g70Var.p) {
                    g70Var.C.setInputMethodMode(2);
                    g70Var.d();
                    break;
                }
                break;
        }
    }
}
