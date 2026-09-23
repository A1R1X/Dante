package defpackage;

import android.widget.AbsListView;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class e70 implements AbsListView.OnScrollListener {
    public final /* synthetic */ g70 a;

    public e70(g70 g70Var) {
        this.a = g70Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        g70 g70Var = this.a;
        c70 c70Var = g70Var.u;
        u5 u5Var = g70Var.C;
        if (i != 1 || u5Var.getInputMethodMode() == 2 || u5Var.getContentView() == null) {
            return;
        }
        g70Var.y.removeCallbacks(c70Var);
        c70Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
