package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class mo0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ oo0 b;

    public /* synthetic */ mo0(oo0 oo0Var, int i) {
        this.a = i;
        this.b = oo0Var;
    }

    public final int a(View view) {
        int iD;
        int i;
        switch (this.a) {
            case 0:
                po0 po0Var = (po0) view.getLayoutParams();
                iD = oo0.D(view);
                i = ((ViewGroup.MarginLayoutParams) po0Var).rightMargin;
                break;
            default:
                po0 po0Var2 = (po0) view.getLayoutParams();
                iD = oo0.y(view);
                i = ((ViewGroup.MarginLayoutParams) po0Var2).bottomMargin;
                break;
        }
        return iD + i;
    }

    public final int b(View view) {
        int iA;
        int i;
        switch (this.a) {
            case 0:
                po0 po0Var = (po0) view.getLayoutParams();
                iA = oo0.A(view);
                i = ((ViewGroup.MarginLayoutParams) po0Var).leftMargin;
                break;
            default:
                po0 po0Var2 = (po0) view.getLayoutParams();
                iA = oo0.E(view);
                i = ((ViewGroup.MarginLayoutParams) po0Var2).topMargin;
                break;
        }
        return iA - i;
    }

    public final int c() {
        int i;
        int iJ;
        int i2 = this.a;
        oo0 oo0Var = this.b;
        switch (i2) {
            case 0:
                i = oo0Var.n;
                iJ = oo0Var.J();
                break;
            default:
                i = oo0Var.o;
                iJ = oo0Var.H();
                break;
        }
        return i - iJ;
    }

    public final int d() {
        int i = this.a;
        oo0 oo0Var = this.b;
        switch (i) {
            case 0:
                return oo0Var.I();
            default:
                return oo0Var.K();
        }
    }
}
