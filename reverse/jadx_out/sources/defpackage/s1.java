package defpackage;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class s1 extends cx {
    public final /* synthetic */ int m = 0;
    public final /* synthetic */ View n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.n = actionMenuItemView;
    }

    @Override // defpackage.cx
    public final wu0 b() {
        u1 u1Var;
        int i = this.m;
        View view = this.n;
        switch (i) {
            case 0:
                t1 t1Var = ((ActionMenuItemView) view).p;
                if (t1Var == null || (u1Var = ((v1) t1Var).a.w) == null) {
                    return null;
                }
                return u1Var.a();
            default:
                u1 u1Var2 = ((x1) view).g.v;
                if (u1Var2 == null) {
                    return null;
                }
                return u1Var2.a();
        }
    }

    @Override // defpackage.cx
    public final boolean c() {
        wu0 wu0VarB;
        int i = this.m;
        View view = this.n;
        switch (i) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                sb0 sb0Var = actionMenuItemView.n;
                if (sb0Var == null || !sb0Var.a(actionMenuItemView.k) || (wu0VarB = b()) == null || !wu0VarB.b()) {
                }
                break;
            default:
                ((x1) view).g.l();
                break;
        }
        return true;
    }

    @Override // defpackage.cx
    public boolean d() {
        switch (this.m) {
            case 1:
                y1 y1Var = ((x1) this.n).g;
                if (y1Var.x != null) {
                    return false;
                }
                y1Var.d();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(x1 x1Var, x1 x1Var2) {
        super(x1Var2);
        this.n = x1Var;
    }
}
