package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class rg0 extends qo0 {
    public RecyclerView a;
    public final ev0 b = new ev0(this);
    public jg0 c;
    public jg0 d;

    public static int b(View view, bt btVar) {
        return ((btVar.c(view) / 2) + btVar.e(view)) - ((btVar.l() / 2) + btVar.k());
    }

    public static View c(oo0 oo0Var, bt btVar) {
        int iV = oo0Var.v();
        View view = null;
        if (iV == 0) {
            return null;
        }
        int iL = (btVar.l() / 2) + btVar.k();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iV; i2++) {
            View viewU = oo0Var.u(i2);
            int iAbs = Math.abs(((btVar.c(viewU) / 2) + btVar.e(viewU)) - iL);
            if (iAbs < i) {
                view = viewU;
                i = iAbs;
            }
        }
        return view;
    }

    public final int[] a(oo0 oo0Var, View view) {
        int[] iArr = new int[2];
        if (oo0Var.d()) {
            iArr[0] = b(view, d(oo0Var));
        } else {
            iArr[0] = 0;
        }
        if (oo0Var.e()) {
            iArr[1] = b(view, e(oo0Var));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    public final bt d(oo0 oo0Var) {
        jg0 jg0Var = this.d;
        if (jg0Var == null || ((oo0) jg0Var.b) != oo0Var) {
            this.d = new jg0(oo0Var, 0);
        }
        return this.d;
    }

    public final bt e(oo0 oo0Var) {
        jg0 jg0Var = this.c;
        if (jg0Var == null || ((oo0) jg0Var.b) != oo0Var) {
            this.c = new jg0(oo0Var, 1);
        }
        return this.c;
    }

    public final void f() {
        oo0 layoutManager;
        RecyclerView recyclerView = this.a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        View viewC = layoutManager.e() ? c(layoutManager, e(layoutManager)) : layoutManager.d() ? c(layoutManager, d(layoutManager)) : null;
        if (viewC == null) {
            return;
        }
        int[] iArrA = a(layoutManager, viewC);
        int i = iArrA[0];
        if (i == 0 && iArrA[1] == 0) {
            return;
        }
        this.a.d0(i, iArrA[1], false);
    }
}
