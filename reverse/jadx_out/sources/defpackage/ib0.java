package defpackage;

import android.view.View;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ib0 implements ve0 {
    public final View d;
    public int e;
    public int f;

    public ib0(View view, int i, int i2) {
        this.e = i;
        this.d = view;
        this.f = i2;
    }

    @Override // defpackage.ve0
    public q91 g(View view, q91 q91Var) {
        int i = q91Var.a.f(7).b;
        int i2 = this.e;
        View view2 = this.d;
        if (i2 >= 0) {
            view2.getLayoutParams().height = i2 + i;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.f + i, view2.getPaddingRight(), view2.getPaddingBottom());
        return q91Var;
    }

    public ib0(View view) {
        this.d = view;
    }
}
