package defpackage;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class j51 extends rk {
    public ib0 a;

    @Override // defpackage.rk
    public boolean g(CoordinatorLayout coordinatorLayout, View view, int i) {
        r(coordinatorLayout, view, i);
        if (this.a == null) {
            this.a = new ib0(view);
        }
        ib0 ib0Var = this.a;
        View view2 = ib0Var.d;
        ib0Var.e = view2.getTop();
        ib0Var.f = view2.getLeft();
        ib0 ib0Var2 = this.a;
        View view3 = ib0Var2.d;
        int top = 0 - (view3.getTop() - ib0Var2.e);
        WeakHashMap weakHashMap = w41.a;
        view3.offsetTopAndBottom(top);
        view3.offsetLeftAndRight(0 - (view3.getLeft() - ib0Var2.f));
        return true;
    }

    public void r(CoordinatorLayout coordinatorLayout, View view, int i) {
        coordinatorLayout.q(view, i);
    }
}
