package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.button.MaterialButton;
import go.kiberportal.gojni.R;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class wa0 {
    public final MaterialButton a;
    public hu0 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public PorterDuff.Mode i;
    public ColorStateList j;
    public ColorStateList k;
    public ColorStateList l;
    public mb0 m;
    public boolean q;
    public RippleDrawable s;
    public int t;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean r = true;

    public wa0(MaterialButton materialButton, hu0 hu0Var) {
        this.a = materialButton;
        this.b = hu0Var;
    }

    public final su0 a() {
        RippleDrawable rippleDrawable = this.s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        int numberOfLayers = this.s.getNumberOfLayers();
        RippleDrawable rippleDrawable2 = this.s;
        return numberOfLayers > 2 ? (su0) rippleDrawable2.getDrawable(2) : (su0) rippleDrawable2.getDrawable(1);
    }

    public final mb0 b(boolean z) {
        RippleDrawable rippleDrawable = this.s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (mb0) ((LayerDrawable) ((InsetDrawable) this.s.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    public final void c(hu0 hu0Var) {
        this.b = hu0Var;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(hu0Var);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(hu0Var);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(hu0Var);
        }
    }

    public final void d(int i, int i2) {
        WeakHashMap weakHashMap = w41.a;
        MaterialButton materialButton = this.a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i3 = this.e;
        int i4 = this.f;
        this.f = i2;
        this.e = i;
        if (!this.o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i) - i3, paddingEnd, (paddingBottom + i2) - i4);
    }

    public final void e() {
        mb0 mb0Var = new mb0(this.b);
        MaterialButton materialButton = this.a;
        mb0Var.h(materialButton.getContext());
        sr.h(mb0Var, this.j);
        PorterDuff.Mode mode = this.i;
        if (mode != null) {
            sr.i(mb0Var, mode);
        }
        float f = this.h;
        ColorStateList colorStateList = this.k;
        mb0Var.d.j = f;
        mb0Var.invalidateSelf();
        lb0 lb0Var = mb0Var.d;
        if (lb0Var.d != colorStateList) {
            lb0Var.d = colorStateList;
            mb0Var.onStateChange(mb0Var.getState());
        }
        mb0 mb0Var2 = new mb0(this.b);
        mb0Var2.setTint(0);
        float f2 = this.h;
        int iD = this.n ? jc1.D(materialButton, R.attr.colorSurface) : 0;
        mb0Var2.d.j = f2;
        mb0Var2.invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iD);
        lb0 lb0Var2 = mb0Var2.d;
        if (lb0Var2.d != colorStateListValueOf) {
            lb0Var2.d = colorStateListValueOf;
            mb0Var2.onStateChange(mb0Var2.getState());
        }
        mb0 mb0Var3 = new mb0(this.b);
        this.m = mb0Var3;
        sr.g(mb0Var3, -1);
        RippleDrawable rippleDrawable = new RippleDrawable(tq0.a(this.l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{mb0Var2, mb0Var}), this.c, this.e, this.d, this.f), this.m);
        this.s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        mb0 mb0VarB = b(false);
        if (mb0VarB != null) {
            mb0VarB.i(this.t);
            mb0VarB.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        mb0 mb0VarB = b(false);
        mb0 mb0VarB2 = b(true);
        if (mb0VarB != null) {
            float f = this.h;
            ColorStateList colorStateList = this.k;
            mb0VarB.d.j = f;
            mb0VarB.invalidateSelf();
            lb0 lb0Var = mb0VarB.d;
            if (lb0Var.d != colorStateList) {
                lb0Var.d = colorStateList;
                mb0VarB.onStateChange(mb0VarB.getState());
            }
            if (mb0VarB2 != null) {
                float f2 = this.h;
                int iD = this.n ? jc1.D(this.a, R.attr.colorSurface) : 0;
                mb0VarB2.d.j = f2;
                mb0VarB2.invalidateSelf();
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iD);
                lb0 lb0Var2 = mb0VarB2.d;
                if (lb0Var2.d != colorStateListValueOf) {
                    lb0Var2.d = colorStateListValueOf;
                    mb0VarB2.onStateChange(mb0VarB2.getState());
                }
            }
        }
    }
}
