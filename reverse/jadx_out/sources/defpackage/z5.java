package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import go.kiberportal.gojni.R;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class z5 extends mo {
    public final y5 g;
    public Drawable h;
    public ColorStateList i;
    public PorterDuff.Mode j;
    public boolean k;
    public boolean l;

    public z5(y5 y5Var) {
        super(y5Var);
        this.i = null;
        this.j = null;
        this.k = false;
        this.l = false;
        this.g = y5Var;
    }

    @Override // defpackage.mo
    public final void g(AttributeSet attributeSet, int i) {
        super.g(attributeSet, R.attr.seekBarStyle);
        y5 y5Var = this.g;
        Context context = y5Var.getContext();
        int[] iArr = ln0.g;
        ga1 ga1VarV = ga1.v(context, attributeSet, iArr, R.attr.seekBarStyle);
        TypedArray typedArray = (TypedArray) ga1VarV.b;
        w41.k(y5Var, y5Var.getContext(), iArr, attributeSet, (TypedArray) ga1VarV.b, R.attr.seekBarStyle);
        Drawable drawableP = ga1VarV.p(0);
        if (drawableP != null) {
            y5Var.setThumb(drawableP);
        }
        Drawable drawableO = ga1VarV.o(1);
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.h = drawableO;
        if (drawableO != null) {
            drawableO.setCallback(y5Var);
            tr.b(drawableO, y5Var.getLayoutDirection());
            if (drawableO.isStateful()) {
                drawableO.setState(y5Var.getDrawableState());
            }
            q();
        }
        y5Var.invalidate();
        if (typedArray.hasValue(3)) {
            this.j = yr.c(typedArray.getInt(3, -1), this.j);
            this.l = true;
        }
        if (typedArray.hasValue(2)) {
            this.i = ga1VarV.n(2);
            this.k = true;
        }
        ga1VarV.z();
        q();
    }

    public final void q() {
        Drawable drawable = this.h;
        if (drawable != null) {
            if (this.k || this.l) {
                Drawable drawableMutate = drawable.mutate();
                this.h = drawableMutate;
                if (this.k) {
                    sr.h(drawableMutate, this.i);
                }
                if (this.l) {
                    sr.i(this.h, this.j);
                }
                if (this.h.isStateful()) {
                    this.h.setState(this.g.getDrawableState());
                }
            }
        }
    }

    public final void r(Canvas canvas) {
        if (this.h != null) {
            int max = this.g.getMax();
            if (max > 1) {
                int intrinsicWidth = this.h.getIntrinsicWidth();
                int intrinsicHeight = this.h.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.h.setBounds(-i, -i2, i, i2);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.h.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
