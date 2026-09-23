package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class jg0 extends bt {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jg0(oo0 oo0Var, int i) {
        super(oo0Var);
        this.d = i;
    }

    @Override // defpackage.bt
    public final int b(View view) {
        int iD;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                po0 po0Var = (po0) view.getLayoutParams();
                ((oo0) obj).getClass();
                iD = oo0.D(view);
                i = ((ViewGroup.MarginLayoutParams) po0Var).rightMargin;
                break;
            default:
                po0 po0Var2 = (po0) view.getLayoutParams();
                ((oo0) obj).getClass();
                iD = oo0.y(view);
                i = ((ViewGroup.MarginLayoutParams) po0Var2).bottomMargin;
                break;
        }
        return iD + i;
    }

    @Override // defpackage.bt
    public final int c(View view) {
        int iC;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                po0 po0Var = (po0) view.getLayoutParams();
                ((oo0) obj).getClass();
                iC = oo0.C(view) + ((ViewGroup.MarginLayoutParams) po0Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) po0Var).rightMargin;
                break;
            default:
                po0 po0Var2 = (po0) view.getLayoutParams();
                ((oo0) obj).getClass();
                iC = oo0.B(view) + ((ViewGroup.MarginLayoutParams) po0Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) po0Var2).bottomMargin;
                break;
        }
        return iC + i;
    }

    @Override // defpackage.bt
    public final int d(View view) {
        int iB;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                po0 po0Var = (po0) view.getLayoutParams();
                ((oo0) obj).getClass();
                iB = oo0.B(view) + ((ViewGroup.MarginLayoutParams) po0Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) po0Var).bottomMargin;
                break;
            default:
                po0 po0Var2 = (po0) view.getLayoutParams();
                ((oo0) obj).getClass();
                iB = oo0.C(view) + ((ViewGroup.MarginLayoutParams) po0Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) po0Var2).rightMargin;
                break;
        }
        return iB + i;
    }

    @Override // defpackage.bt
    public final int e(View view) {
        int iA;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                po0 po0Var = (po0) view.getLayoutParams();
                ((oo0) obj).getClass();
                iA = oo0.A(view);
                i = ((ViewGroup.MarginLayoutParams) po0Var).leftMargin;
                break;
            default:
                po0 po0Var2 = (po0) view.getLayoutParams();
                ((oo0) obj).getClass();
                iA = oo0.E(view);
                i = ((ViewGroup.MarginLayoutParams) po0Var2).topMargin;
                break;
        }
        return iA - i;
    }

    @Override // defpackage.bt
    public final int f() {
        switch (this.d) {
            case 0:
                return ((oo0) this.b).n;
            default:
                return ((oo0) this.b).o;
        }
    }

    @Override // defpackage.bt
    public final int g() {
        int i;
        int iJ;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                oo0 oo0Var = (oo0) obj;
                i = oo0Var.n;
                iJ = oo0Var.J();
                break;
            default:
                oo0 oo0Var2 = (oo0) obj;
                i = oo0Var2.o;
                iJ = oo0Var2.H();
                break;
        }
        return i - iJ;
    }

    @Override // defpackage.bt
    public final int h() {
        switch (this.d) {
            case 0:
                return ((oo0) this.b).J();
            default:
                return ((oo0) this.b).H();
        }
    }

    @Override // defpackage.bt
    public final int i() {
        switch (this.d) {
            case 0:
                return ((oo0) this.b).l;
            default:
                return ((oo0) this.b).m;
        }
    }

    @Override // defpackage.bt
    public final int j() {
        switch (this.d) {
            case 0:
                return ((oo0) this.b).m;
            default:
                return ((oo0) this.b).l;
        }
    }

    @Override // defpackage.bt
    public final int k() {
        switch (this.d) {
            case 0:
                return ((oo0) this.b).I();
            default:
                return ((oo0) this.b).K();
        }
    }

    @Override // defpackage.bt
    public final int l() {
        int I;
        int iJ;
        int i = this.d;
        Object obj = this.b;
        switch (i) {
            case 0:
                oo0 oo0Var = (oo0) obj;
                I = oo0Var.n - oo0Var.I();
                iJ = oo0Var.J();
                break;
            default:
                oo0 oo0Var2 = (oo0) obj;
                I = oo0Var2.o - oo0Var2.K();
                iJ = oo0Var2.H();
                break;
        }
        return I - iJ;
    }

    @Override // defpackage.bt
    public final int m(View view) {
        int i = this.d;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Rect rect = (Rect) obj;
                ((oo0) obj2).O(rect, view);
                return rect.right;
            default:
                Rect rect2 = (Rect) obj;
                ((oo0) obj2).O(rect2, view);
                return rect2.bottom;
        }
    }

    @Override // defpackage.bt
    public final int n(View view) {
        int i = this.d;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Rect rect = (Rect) obj;
                ((oo0) obj2).O(rect, view);
                return rect.left;
            default:
                Rect rect2 = (Rect) obj;
                ((oo0) obj2).O(rect2, view);
                return rect2.top;
        }
    }

    @Override // defpackage.bt
    public final void o(int i) {
        switch (this.d) {
            case 0:
                ((oo0) this.b).S(i);
                break;
            default:
                ((oo0) this.b).T(i);
                break;
        }
    }
}
