package defpackage;

import android.view.WindowInsets;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class j91 extends i91 {
    public t30 m;

    public j91(q91 q91Var, WindowInsets windowInsets) {
        super(q91Var, windowInsets);
        this.m = null;
    }

    @Override // defpackage.n91
    public q91 b() {
        return q91.g(null, this.c.consumeStableInsets());
    }

    @Override // defpackage.n91
    public q91 c() {
        return q91.g(null, this.c.consumeSystemWindowInsets());
    }

    @Override // defpackage.n91
    public final t30 h() {
        if (this.m == null) {
            WindowInsets windowInsets = this.c;
            this.m = t30.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.m;
    }

    @Override // defpackage.n91
    public boolean m() {
        return this.c.isConsumed();
    }

    @Override // defpackage.n91
    public void q(t30 t30Var) {
        this.m = t30Var;
    }
}
