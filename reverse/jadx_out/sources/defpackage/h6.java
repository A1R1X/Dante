package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import go.kiberportal.gojni.R;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class h6 extends g70 implements j6 {
    public CharSequence F;
    public e6 G;
    public final Rect H;
    public int I;
    public final /* synthetic */ k6 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(k6 k6Var, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.J = k6Var;
        this.H = new Rect();
        this.r = k6Var;
        this.B = true;
        this.C.setFocusable(true);
        this.s = new f6(0, this);
    }

    @Override // defpackage.j6
    public final void g(CharSequence charSequence) {
        this.F = charSequence;
    }

    @Override // defpackage.j6
    public final void l(int i) {
        this.I = i;
    }

    @Override // defpackage.j6
    public final void n(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        u5 u5Var = this.C;
        boolean zIsShowing = u5Var.isShowing();
        s();
        u5Var.setInputMethodMode(2);
        d();
        es esVar = this.f;
        esVar.setChoiceMode(1);
        esVar.setTextDirection(i);
        esVar.setTextAlignment(i2);
        k6 k6Var = this.J;
        int selectedItemPosition = k6Var.getSelectedItemPosition();
        es esVar2 = this.f;
        if (u5Var.isShowing() && esVar2 != null) {
            esVar2.setListSelectionHidden(false);
            esVar2.setSelection(selectedItemPosition);
            if (esVar2.getChoiceMode() != 0) {
                esVar2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = k6Var.getViewTreeObserver()) == null) {
            return;
        }
        b6 b6Var = new b6(1, this);
        viewTreeObserver.addOnGlobalLayoutListener(b6Var);
        u5Var.setOnDismissListener(new g6(this, b6Var));
    }

    @Override // defpackage.j6
    public final CharSequence p() {
        return this.F;
    }

    @Override // defpackage.g70, defpackage.j6
    public final void q(ListAdapter listAdapter) {
        super.q(listAdapter);
        this.G = (e6) listAdapter;
    }

    public final void s() {
        int i;
        u5 u5Var = this.C;
        Drawable background = u5Var.getBackground();
        k6 k6Var = this.J;
        Rect rect = k6Var.k;
        if (background != null) {
            background.getPadding(rect);
            boolean z = t51.a;
            i = k6Var.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = k6Var.getPaddingLeft();
        int paddingRight = k6Var.getPaddingRight();
        int width = k6Var.getWidth();
        int i2 = k6Var.j;
        if (i2 == -2) {
            int iA = k6Var.a(this.G, u5Var.getBackground());
            int i3 = (k6Var.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iA > i3) {
                iA = i3;
            }
            r(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i2);
        }
        boolean z2 = t51.a;
        this.i = k6Var.getLayoutDirection() == 1 ? (((width - paddingRight) - this.h) - this.I) + i : paddingLeft + this.I + i;
    }
}
