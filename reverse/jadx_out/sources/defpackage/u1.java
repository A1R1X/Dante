package defpackage;

import android.content.Context;
import android.view.View;
import go.kiberportal.gojni.R;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class u1 extends ec0 {
    public final /* synthetic */ int l = 1;
    public final /* synthetic */ y1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(y1 y1Var, Context context, yw0 yw0Var, View view) {
        super(context, yw0Var, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = y1Var;
        if ((yw0Var.A.x & 32) != 32) {
            View view2 = y1Var.l;
            this.e = view2 == null ? (View) y1Var.k : view2;
        }
        g81 g81Var = y1Var.z;
        this.h = g81Var;
        cc0 cc0Var = this.i;
        if (cc0Var != null) {
            cc0Var.e(g81Var);
        }
    }

    @Override // defpackage.ec0
    public final void c() {
        int i = this.l;
        y1 y1Var = this.m;
        switch (i) {
            case 0:
                y1Var.w = null;
                super.c();
                break;
            default:
                tb0 tb0Var = y1Var.f;
                if (tb0Var != null) {
                    tb0Var.c(true);
                }
                y1Var.v = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(y1 y1Var, Context context, tb0 tb0Var, View view) {
        super(context, tb0Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = y1Var;
        this.f = 8388613;
        g81 g81Var = y1Var.z;
        this.h = g81Var;
        cc0 cc0Var = this.i;
        if (cc0Var != null) {
            cc0Var.e(g81Var);
        }
    }
}
