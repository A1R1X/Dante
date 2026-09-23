package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class qg0 extends q60 {
    public final /* synthetic */ rg0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg0(rg0 rg0Var, Context context) {
        super(context);
        this.q = rg0Var;
    }

    @Override // defpackage.q60
    public final float d(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // defpackage.q60
    public final int e(int i) {
        return Math.min(100, super.e(i));
    }

    @Override // defpackage.q60
    public final void h(View view, zo0 zo0Var) {
        rg0 rg0Var = this.q;
        int[] iArrA = rg0Var.a(rg0Var.a.getLayoutManager(), view);
        int i = iArrA[0];
        int i2 = iArrA[1];
        int iCeil = (int) Math.ceil(e(Math.max(Math.abs(i), Math.abs(i2))) / 0.3356d);
        if (iCeil > 0) {
            zo0Var.a = i;
            zo0Var.b = i2;
            zo0Var.c = iCeil;
            zo0Var.e = this.j;
            zo0Var.f = true;
        }
    }
}
