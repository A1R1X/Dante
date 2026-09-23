package defpackage;

import android.view.ActionProvider;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class yb0 implements ActionProvider.VisibilityListener {
    public g81 a;
    public final ActionProvider b;

    public yb0(bc0 bc0Var, ActionProvider actionProvider) {
        this.b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        g81 g81Var = this.a;
        if (g81Var != null) {
            tb0 tb0Var = ((xb0) g81Var.e).n;
            tb0Var.h = true;
            tb0Var.p(true);
        }
    }
}
