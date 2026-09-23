package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import go.kiberportal.gojni.R;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class o4 extends CheckedTextView {
    public final p4 d;
    public final r2 e;
    public final r6 f;
    public p5 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        rz0.a(context);
        jz0.a(this, getContext());
        r6 r6Var = new r6(this);
        this.f = r6Var;
        r6Var.f(attributeSet, R.attr.checkedTextViewStyle);
        r6Var.b();
        r2 r2Var = new r2(this);
        this.e = r2Var;
        r2Var.l(attributeSet, R.attr.checkedTextViewStyle);
        this.d = new p4(this);
        Context context2 = getContext();
        int[] iArr = ln0.l;
        ga1 ga1VarV = ga1.v(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) ga1VarV.b;
        w41.k(this, getContext(), iArr, attributeSet, (TypedArray) ga1VarV.b, R.attr.checkedTextViewStyle);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(wa.i(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(wa.i(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                setCheckMarkTintList(ga1VarV.n(2));
            }
            if (typedArray.hasValue(3)) {
                setCheckMarkTintMode(yr.c(typedArray.getInt(3, -1), null));
            }
            ga1VarV.z();
            getEmojiTextViewHelper().b(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            ga1VarV.z();
            throw th;
        }
    }

    private p5 getEmojiTextViewHelper() {
        if (this.g == null) {
            this.g = new p5(this);
        }
        return this.g;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        r6 r6Var = this.f;
        if (r6Var != null) {
            r6Var.b();
        }
        r2 r2Var = this.e;
        if (r2Var != null) {
            r2Var.a();
        }
        p4 p4Var = this.d;
        if (p4Var != null) {
            p4Var.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return sn0.X(super.getCustomSelectionActionModeCallback());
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

    public ColorStateList getSupportCheckMarkTintList() {
        p4 p4Var = this.d;
        if (p4Var != null) {
            return (ColorStateList) p4Var.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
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

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        c.G(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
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

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        p4 p4Var = this.d;
        if (p4Var != null) {
            if (p4Var.e) {
                p4Var.e = false;
            } else {
                p4Var.e = true;
                p4Var.b();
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(sn0.Z(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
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

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        p4 p4Var = this.d;
        if (p4Var != null) {
            p4Var.a = colorStateList;
            p4Var.c = true;
            p4Var.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        p4 p4Var = this.d;
        if (p4Var != null) {
            p4Var.b = mode;
            p4Var.d = true;
            p4Var.b();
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

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        r6 r6Var = this.f;
        if (r6Var != null) {
            r6Var.g(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(wa.i(getContext(), i));
    }
}
