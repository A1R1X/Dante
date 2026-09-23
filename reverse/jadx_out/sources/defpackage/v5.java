package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import go.kiberportal.gojni.R;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class v5 extends RadioButton implements tz0 {
    public final p4 d;
    public final r2 e;
    public final r6 f;
    public p5 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        rz0.a(context);
        jz0.a(this, getContext());
        p4 p4Var = new p4(this);
        this.d = p4Var;
        p4Var.d(attributeSet, R.attr.radioButtonStyle);
        r2 r2Var = new r2(this);
        this.e = r2Var;
        r2Var.l(attributeSet, R.attr.radioButtonStyle);
        r6 r6Var = new r6(this);
        this.f = r6Var;
        r6Var.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().b(attributeSet, R.attr.radioButtonStyle);
    }

    private p5 getEmojiTextViewHelper() {
        if (this.g == null) {
            this.g = new p5(this);
        }
        return this.g;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        r2 r2Var = this.e;
        if (r2Var != null) {
            r2Var.a();
        }
        r6 r6Var = this.f;
        if (r6Var != null) {
            r6Var.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        r2 r2Var = this.e;
        if (r2Var != null) {
            return r2Var.h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        r2 r2Var = this.e;
        if (r2Var != null) {
            return r2Var.i();
        }
        return null;
    }

    @Override // defpackage.tz0
    public ColorStateList getSupportButtonTintList() {
        p4 p4Var = this.d;
        if (p4Var != null) {
            return (ColorStateList) p4Var.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        p4 p4Var = this.d;
        if (p4Var != null) {
            return (PorterDuff.Mode) p4Var.b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        r2 r2Var = this.e;
        if (r2Var != null) {
            r2Var.n();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        r2 r2Var = this.e;
        if (r2Var != null) {
            r2Var.o(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        p4 p4Var = this.d;
        if (p4Var != null) {
            if (p4Var.e) {
                p4Var.e = false;
            } else {
                p4Var.e = true;
                p4Var.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        r6 r6Var = this.f;
        if (r6Var != null) {
            r6Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        r6 r6Var = this.f;
        if (r6Var != null) {
            r6Var.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        r2 r2Var = this.e;
        if (r2Var != null) {
            r2Var.t(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        r2 r2Var = this.e;
        if (r2Var != null) {
            r2Var.u(mode);
        }
    }

    @Override // defpackage.tz0
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        p4 p4Var = this.d;
        if (p4Var != null) {
            p4Var.a = colorStateList;
            p4Var.c = true;
            p4Var.a();
        }
    }

    @Override // defpackage.tz0
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        p4 p4Var = this.d;
        if (p4Var != null) {
            p4Var.b = mode;
            p4Var.d = true;
            p4Var.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        r6 r6Var = this.f;
        r6Var.l(colorStateList);
        r6Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        r6 r6Var = this.f;
        r6Var.m(mode);
        r6Var.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(wa.i(getContext(), i));
    }
}
