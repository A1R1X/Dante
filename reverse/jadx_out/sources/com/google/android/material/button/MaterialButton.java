package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import defpackage.a40;
import defpackage.c;
import defpackage.g81;
import defpackage.gu0;
import defpackage.hu0;
import defpackage.k;
import defpackage.kn0;
import defpackage.l4;
import defpackage.s7;
import defpackage.sn0;
import defpackage.sr;
import defpackage.su0;
import defpackage.tq0;
import defpackage.ua0;
import defpackage.va0;
import defpackage.w41;
import defpackage.wa;
import defpackage.wa0;
import defpackage.ym;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class MaterialButton extends l4 implements Checkable, su0 {
    public static final int[] u = {R.attr.state_checkable};
    public static final int[] v = {R.attr.state_checked};
    public final wa0 g;
    public final LinkedHashSet h;
    public ua0 i;
    public PorterDuff.Mode j;
    public ColorStateList k;
    public Drawable l;
    public String m;
    public int n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public boolean s;
    public int t;

    public MaterialButton(Context context, AttributeSet attributeSet) {
        super(ym.S(context, attributeSet, go.kiberportal.gojni.R.attr.materialButtonStyle, go.kiberportal.gojni.R.style.Widget_MaterialComponents_Button), attributeSet, go.kiberportal.gojni.R.attr.materialButtonStyle);
        this.h = new LinkedHashSet();
        this.r = false;
        this.s = false;
        Context context2 = getContext();
        TypedArray typedArrayW = a40.w(context2, attributeSet, kn0.j, go.kiberportal.gojni.R.attr.materialButtonStyle, go.kiberportal.gojni.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.q = typedArrayW.getDimensionPixelSize(12, 0);
        int i = typedArrayW.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.j = sn0.J(i, mode);
        this.k = c.t(getContext(), typedArrayW, 14);
        this.l = c.u(getContext(), typedArrayW, 10);
        this.t = typedArrayW.getInteger(11, 1);
        this.n = typedArrayW.getDimensionPixelSize(13, 0);
        wa0 wa0Var = new wa0(this, hu0.b(context2, attributeSet, go.kiberportal.gojni.R.attr.materialButtonStyle, go.kiberportal.gojni.R.style.Widget_MaterialComponents_Button).a());
        this.g = wa0Var;
        wa0Var.c = typedArrayW.getDimensionPixelOffset(1, 0);
        wa0Var.d = typedArrayW.getDimensionPixelOffset(2, 0);
        wa0Var.e = typedArrayW.getDimensionPixelOffset(3, 0);
        wa0Var.f = typedArrayW.getDimensionPixelOffset(4, 0);
        if (typedArrayW.hasValue(8)) {
            int dimensionPixelSize = typedArrayW.getDimensionPixelSize(8, -1);
            wa0Var.g = dimensionPixelSize;
            float f = dimensionPixelSize;
            gu0 gu0VarE = wa0Var.b.e();
            gu0VarE.e = new k(f);
            gu0VarE.f = new k(f);
            gu0VarE.g = new k(f);
            gu0VarE.h = new k(f);
            wa0Var.c(gu0VarE.a());
            wa0Var.p = true;
        }
        wa0Var.h = typedArrayW.getDimensionPixelSize(20, 0);
        wa0Var.i = sn0.J(typedArrayW.getInt(7, -1), mode);
        wa0Var.j = c.t(getContext(), typedArrayW, 6);
        wa0Var.k = c.t(getContext(), typedArrayW, 19);
        wa0Var.l = c.t(getContext(), typedArrayW, 16);
        wa0Var.q = typedArrayW.getBoolean(5, false);
        wa0Var.t = typedArrayW.getDimensionPixelSize(9, 0);
        wa0Var.r = typedArrayW.getBoolean(21, true);
        WeakHashMap weakHashMap = w41.a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayW.hasValue(0)) {
            wa0Var.o = true;
            setSupportBackgroundTintList(wa0Var.j);
            setSupportBackgroundTintMode(wa0Var.i);
        } else {
            wa0Var.e();
        }
        setPaddingRelative(paddingStart + wa0Var.c, paddingTop + wa0Var.e, paddingEnd + wa0Var.d, paddingBottom + wa0Var.f);
        typedArrayW.recycle();
        setCompoundDrawablePadding(this.q);
        c(this.l != null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(fMax);
    }

    public final boolean a() {
        wa0 wa0Var = this.g;
        return (wa0Var == null || wa0Var.o) ? false : true;
    }

    public final void b() {
        int i = this.t;
        if (i == 1 || i == 2) {
            setCompoundDrawablesRelative(this.l, null, null, null);
            return;
        }
        if (i == 3 || i == 4) {
            setCompoundDrawablesRelative(null, null, this.l, null);
        } else if (i == 16 || i == 32) {
            setCompoundDrawablesRelative(null, this.l, null, null);
        }
    }

    public final void c(boolean z) {
        Drawable drawable = this.l;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.l = drawableMutate;
            sr.h(drawableMutate, this.k);
            PorterDuff.Mode mode = this.j;
            if (mode != null) {
                sr.i(this.l, mode);
            }
            int intrinsicWidth = this.n;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.l.getIntrinsicWidth();
            }
            int intrinsicHeight = this.n;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.l.getIntrinsicHeight();
            }
            Drawable drawable2 = this.l;
            int i = this.o;
            int i2 = this.p;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.l.setVisible(true, z);
        }
        if (z) {
            b();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i3 = this.t;
        if (((i3 == 1 || i3 == 2) && drawable3 != this.l) || (((i3 == 3 || i3 == 4) && drawable5 != this.l) || ((i3 == 16 || i3 == 32) && drawable4 != this.l))) {
            b();
        }
    }

    public final void d(int i, int i2) {
        if (this.l == null || getLayout() == null) {
            return;
        }
        int i3 = this.t;
        if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 4) {
            if (i3 == 16 || i3 == 32) {
                this.o = 0;
                if (i3 == 16) {
                    this.p = 0;
                    c(false);
                    return;
                }
                int intrinsicHeight = this.n;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.l.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i2 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.q) - getPaddingBottom()) / 2);
                if (this.p != iMax) {
                    this.p = iMax;
                    c(false);
                    return;
                }
                return;
            }
            return;
        }
        this.p = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i4 = this.t;
        if (i4 == 1 || i4 == 3 || ((i4 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i4 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.o = 0;
            c(false);
            return;
        }
        int intrinsicWidth = this.n;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.l.getIntrinsicWidth();
        }
        int textLayoutWidth = i - getTextLayoutWidth();
        WeakHashMap weakHashMap = w41.a;
        int paddingEnd = (((textLayoutWidth - getPaddingEnd()) - intrinsicWidth) - this.q) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            paddingEnd /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.t == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.o != paddingEnd) {
            this.o = paddingEnd;
            c(false);
        }
    }

    public String getA11yClassName() {
        if (!TextUtils.isEmpty(this.m)) {
            return this.m;
        }
        wa0 wa0Var = this.g;
        return ((wa0Var == null || !wa0Var.q) ? Button.class : CompoundButton.class).getName();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (a()) {
            return this.g.g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.l;
    }

    public int getIconGravity() {
        return this.t;
    }

    public int getIconPadding() {
        return this.q;
    }

    public int getIconSize() {
        return this.n;
    }

    public ColorStateList getIconTint() {
        return this.k;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.j;
    }

    public int getInsetBottom() {
        return this.g.f;
    }

    public int getInsetTop() {
        return this.g.e;
    }

    public ColorStateList getRippleColor() {
        if (a()) {
            return this.g.l;
        }
        return null;
    }

    public hu0 getShapeAppearanceModel() {
        if (a()) {
            return this.g.b;
        }
        s7.q("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
        return null;
    }

    public ColorStateList getStrokeColor() {
        if (a()) {
            return this.g.k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (a()) {
            return this.g.h;
        }
        return 0;
    }

    @Override // defpackage.l4
    public ColorStateList getSupportBackgroundTintList() {
        return a() ? this.g.j : super.getSupportBackgroundTintList();
    }

    @Override // defpackage.l4
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return a() ? this.g.i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.r;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (a()) {
            wa.x(this, this.g.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        wa0 wa0Var = this.g;
        if (wa0Var != null && wa0Var.q) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, u);
        }
        if (this.r) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, v);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // defpackage.l4, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.r);
    }

    @Override // defpackage.l4, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        wa0 wa0Var = this.g;
        accessibilityNodeInfo.setCheckable(wa0Var != null && wa0Var.q);
        accessibilityNodeInfo.setChecked(this.r);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // defpackage.l4, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof va0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        va0 va0Var = (va0) parcelable;
        super.onRestoreInstanceState(va0Var.d);
        setChecked(va0Var.f);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        va0 va0Var = new va0(super.onSaveInstanceState());
        va0Var.f = this.r;
        return va0Var;
    }

    @Override // defpackage.l4, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.g.r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.l != null) {
            if (this.l.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.m = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!a()) {
            super.setBackgroundColor(i);
            return;
        }
        wa0 wa0Var = this.g;
        if (wa0Var.b(false) != null) {
            wa0Var.b(false).setTint(i);
        }
    }

    @Override // defpackage.l4, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!a()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        wa0 wa0Var = this.g;
        wa0Var.o = true;
        MaterialButton materialButton = wa0Var.a;
        materialButton.setSupportBackgroundTintList(wa0Var.j);
        materialButton.setSupportBackgroundTintMode(wa0Var.i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // defpackage.l4, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? wa.i(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (a()) {
            this.g.q = z;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        wa0 wa0Var = this.g;
        if (wa0Var == null || !wa0Var.q || !isEnabled() || this.r == z) {
            return;
        }
        this.r = z;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
            boolean z2 = this.r;
            if (!materialButtonToggleGroup.i) {
                materialButtonToggleGroup.b(getId(), z2);
            }
        }
        if (this.s) {
            return;
        }
        this.s = true;
        Iterator it = this.h.iterator();
        if (!it.hasNext()) {
            this.s = false;
        } else {
            it.next().getClass();
            s7.m();
        }
    }

    public void setCornerRadius(int i) {
        if (a()) {
            wa0 wa0Var = this.g;
            if (wa0Var.p && wa0Var.g == i) {
                return;
            }
            wa0Var.g = i;
            wa0Var.p = true;
            float f = i;
            gu0 gu0VarE = wa0Var.b.e();
            gu0VarE.e = new k(f);
            gu0VarE.f = new k(f);
            gu0VarE.g = new k(f);
            gu0VarE.h = new k(f);
            wa0Var.c(gu0VarE.a());
        }
    }

    public void setCornerRadiusResource(int i) {
        if (a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (a()) {
            this.g.b(false).i(f);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.l != drawable) {
            this.l = drawable;
            c(true);
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.t != i) {
            this.t = i;
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.q != i) {
            this.q = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? wa.i(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            s7.h("iconSize cannot be less than 0");
        } else if (this.n != i) {
            this.n = i;
            c(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.k != colorStateList) {
            this.k = colorStateList;
            c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.j != mode) {
            this.j = mode;
            c(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(ym.r(getContext(), i));
    }

    public void setInsetBottom(int i) {
        wa0 wa0Var = this.g;
        wa0Var.d(wa0Var.e, i);
    }

    public void setInsetTop(int i) {
        wa0 wa0Var = this.g;
        wa0Var.d(i, wa0Var.f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(ua0 ua0Var) {
        this.i = ua0Var;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        ua0 ua0Var = this.i;
        if (ua0Var != null) {
            ((MaterialButtonToggleGroup) ((g81) ua0Var).e).invalidate();
        }
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (a()) {
            wa0 wa0Var = this.g;
            MaterialButton materialButton = wa0Var.a;
            if (wa0Var.l != colorStateList) {
                wa0Var.l = colorStateList;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(tq0.a(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i) {
        if (a()) {
            setRippleColor(ym.r(getContext(), i));
        }
    }

    @Override // defpackage.su0
    public void setShapeAppearanceModel(hu0 hu0Var) {
        if (a()) {
            this.g.c(hu0Var);
        } else {
            s7.q("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (a()) {
            wa0 wa0Var = this.g;
            wa0Var.n = z;
            wa0Var.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (a()) {
            wa0 wa0Var = this.g;
            if (wa0Var.k != colorStateList) {
                wa0Var.k = colorStateList;
                wa0Var.f();
            }
        }
    }

    public void setStrokeColorResource(int i) {
        if (a()) {
            setStrokeColor(ym.r(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (a()) {
            wa0 wa0Var = this.g;
            if (wa0Var.h != i) {
                wa0Var.h = i;
                wa0Var.f();
            }
        }
    }

    public void setStrokeWidthResource(int i) {
        if (a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // defpackage.l4
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!a()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        wa0 wa0Var = this.g;
        if (wa0Var.j != colorStateList) {
            wa0Var.j = colorStateList;
            if (wa0Var.b(false) != null) {
                sr.h(wa0Var.b(false), wa0Var.j);
            }
        }
    }

    @Override // defpackage.l4
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!a()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        wa0 wa0Var = this.g;
        if (wa0Var.i != mode) {
            wa0Var.i = mode;
            if (wa0Var.b(false) == null || wa0Var.i == null) {
                return;
            }
            sr.i(wa0Var.b(false), wa0Var.i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.g.r = z;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.r);
    }
}
