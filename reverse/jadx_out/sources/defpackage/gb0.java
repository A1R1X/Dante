package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import go.kiberportal.gojni.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class gb0 extends n4 {
    public static final int[] B = {R.attr.state_indeterminate};
    public static final int[] C = {R.attr.state_error};
    public static final int[][] D = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public static final int E = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    public final eb0 A;
    public final LinkedHashSet h;
    public final LinkedHashSet i;
    public ColorStateList j;
    public boolean k;
    public boolean l;
    public boolean m;
    public CharSequence n;
    public Drawable o;
    public Drawable p;
    public boolean q;
    public ColorStateList r;
    public ColorStateList s;
    public PorterDuff.Mode t;
    public int u;
    public int[] v;
    public boolean w;
    public CharSequence x;
    public CompoundButton.OnCheckedChangeListener y;
    public final q3 z;

    public gb0(Context context, AttributeSet attributeSet) {
        super(ym.S(context, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, R.attr.checkboxStyle);
        this.h = new LinkedHashSet();
        this.i = new LinkedHashSet();
        Context context2 = getContext();
        q3 q3Var = new q3(context2);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = iq0.a;
        Drawable drawableA = cq0.a(resources, R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        q3Var.d = drawableA;
        drawableA.setCallback(q3Var.i);
        new p3(q3Var.d.getConstantState());
        this.z = q3Var;
        this.A = new eb0(this);
        Context context3 = getContext();
        this.o = oh.a(this);
        this.r = getSuperButtonTintList();
        setSupportButtonTintList(null);
        a40.f(context3, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        int[] iArr = kn0.n;
        a40.g(context3, attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context3.obtainStyledAttributes(attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        ga1 ga1Var = new ga1(context3, typedArrayObtainStyledAttributes);
        this.p = ga1Var.o(2);
        if (this.o != null && z11.K(context3, R.attr.isMaterial3Theme, false)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            if (resourceId == E && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.o = wa.i(context3, R.drawable.mtrl_checkbox_button);
                this.q = true;
                if (this.p == null) {
                    this.p = wa.i(context3, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.s = c.s(context3, ga1Var, 3);
        this.t = sn0.J(typedArrayObtainStyledAttributes.getInt(4, -1), PorterDuff.Mode.SRC_IN);
        this.k = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.l = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.m = typedArrayObtainStyledAttributes.getBoolean(9, false);
        this.n = typedArrayObtainStyledAttributes.getText(8);
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            setCheckedState(typedArrayObtainStyledAttributes.getInt(7, 0));
        }
        ga1Var.z();
        a();
    }

    private String getButtonStateDescription() {
        int i = this.u;
        return i == 1 ? getResources().getString(R.string.mtrl_checkbox_state_description_checked) : i == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.j == null) {
            int iD = jc1.D(this, R.attr.colorControlActivated);
            int iD2 = jc1.D(this, R.attr.colorError);
            int iD3 = jc1.D(this, R.attr.colorSurface);
            int iD4 = jc1.D(this, R.attr.colorOnSurface);
            this.j = new ColorStateList(D, new int[]{jc1.N(iD3, iD2, 1.0f), jc1.N(iD3, iD, 1.0f), jc1.N(iD3, iD4, 0.54f), jc1.N(iD3, iD4, 0.38f), jc1.N(iD3, iD4, 0.38f)});
        }
        return this.j;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.r;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public final void a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        m1 m1Var;
        Drawable drawableMutate = this.o;
        ColorStateList colorStateList3 = this.r;
        PorterDuff.Mode modeB = nh.b(this);
        if (drawableMutate == null) {
            drawableMutate = null;
        } else if (colorStateList3 != null) {
            drawableMutate = drawableMutate.mutate();
            if (modeB != null) {
                sr.i(drawableMutate, modeB);
            }
        }
        this.o = drawableMutate;
        Drawable drawableMutate2 = this.p;
        ColorStateList colorStateList4 = this.s;
        PorterDuff.Mode mode = this.t;
        if (drawableMutate2 == null) {
            drawableMutate2 = null;
        } else if (colorStateList4 != null) {
            drawableMutate2 = drawableMutate2.mutate();
            if (mode != null) {
                sr.i(drawableMutate2, mode);
            }
        }
        this.p = drawableMutate2;
        if (this.q) {
            q3 q3Var = this.z;
            if (q3Var != null) {
                o3 o3Var = q3Var.e;
                Drawable drawable = q3Var.d;
                eb0 eb0Var = this.A;
                if (drawable != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    if (eb0Var.a == null) {
                        eb0Var.a = new m3(eb0Var);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(eb0Var.a);
                }
                ArrayList arrayList = q3Var.h;
                if (arrayList != null && eb0Var != null) {
                    arrayList.remove(eb0Var);
                    if (q3Var.h.size() == 0 && (m1Var = q3Var.g) != null) {
                        o3Var.b.removeListener(m1Var);
                        q3Var.g = null;
                    }
                }
                Drawable drawable2 = q3Var.d;
                if (drawable2 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable2;
                    if (eb0Var.a == null) {
                        eb0Var.a = new m3(eb0Var);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(eb0Var.a);
                } else if (eb0Var != null) {
                    if (q3Var.h == null) {
                        q3Var.h = new ArrayList();
                    }
                    if (!q3Var.h.contains(eb0Var)) {
                        q3Var.h.add(eb0Var);
                        if (q3Var.g == null) {
                            q3Var.g = new m1(1, q3Var);
                        }
                        o3Var.b.addListener(q3Var.g);
                    }
                }
            }
            Drawable drawable3 = this.o;
            if ((drawable3 instanceof AnimatedStateListDrawable) && q3Var != null) {
                ((AnimatedStateListDrawable) drawable3).addTransition(R.id.checked, R.id.unchecked, q3Var, false);
                ((AnimatedStateListDrawable) this.o).addTransition(R.id.indeterminate, R.id.unchecked, q3Var, false);
            }
        }
        Drawable drawable4 = this.o;
        if (drawable4 != null && (colorStateList2 = this.r) != null) {
            sr.h(drawable4, colorStateList2);
        }
        Drawable drawable5 = this.p;
        if (drawable5 != null && (colorStateList = this.s) != null) {
            sr.h(drawable5, colorStateList);
        }
        Drawable drawable6 = this.o;
        Drawable drawable7 = this.p;
        if (drawable6 == null) {
            drawable6 = drawable7;
        } else if (drawable7 != null) {
            int intrinsicWidth = drawable7.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable6.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable7.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable6.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable6.getIntrinsicWidth() || intrinsicHeight > drawable6.getIntrinsicHeight()) {
                float f = intrinsicWidth / intrinsicHeight;
                if (f >= drawable6.getIntrinsicWidth() / drawable6.getIntrinsicHeight()) {
                    int intrinsicWidth2 = drawable6.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth2 / f);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable6.getIntrinsicHeight();
                    intrinsicWidth = (int) (f * intrinsicHeight);
                }
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable6, drawable7});
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable6 = layerDrawable;
        }
        super.setButtonDrawable(drawable6);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.o;
    }

    public Drawable getButtonIconDrawable() {
        return this.p;
    }

    public ColorStateList getButtonIconTintList() {
        return this.s;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.t;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.r;
    }

    public int getCheckedState() {
        return this.u;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.n;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.u == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.k && this.r == null && this.s == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrCopyOf;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, B);
        }
        if (this.m) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, C);
        }
        int i2 = 0;
        while (true) {
            if (i2 >= iArrOnCreateDrawableState.length) {
                iArrCopyOf = Arrays.copyOf(iArrOnCreateDrawableState, iArrOnCreateDrawableState.length + 1);
                iArrCopyOf[iArrOnCreateDrawableState.length] = 16842912;
                break;
            }
            int i3 = iArrOnCreateDrawableState[i2];
            if (i3 == 16842912) {
                iArrCopyOf = iArrOnCreateDrawableState;
                break;
            }
            if (i3 == 0) {
                iArrCopyOf = (int[]) iArrOnCreateDrawableState.clone();
                iArrCopyOf[i2] = 16842912;
                break;
            }
            i2++;
        }
        this.v = iArrCopyOf;
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawableA;
        if (!this.l || !TextUtils.isEmpty(getText()) || (drawableA = oh.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableA.getIntrinsicWidth()) / 2) * (sn0.x(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableA.getBounds();
            sr.f(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.m) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.n));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof fb0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        fb0 fb0Var = (fb0) parcelable;
        super.onRestoreInstanceState(fb0Var.getSuperState());
        setCheckedState(fb0Var.d);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        fb0 fb0Var = new fb0(super.onSaveInstanceState());
        fb0Var.d = getCheckedState();
        return fb0Var;
    }

    @Override // defpackage.n4, android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(wa.i(getContext(), i));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.p = drawable;
        a();
    }

    public void setButtonIconDrawableResource(int i) {
        setButtonIconDrawable(wa.i(getContext(), i));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.s == colorStateList) {
            return;
        }
        this.s = colorStateList;
        a();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.t == mode) {
            return;
        }
        this.t = mode;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.r == colorStateList) {
            return;
        }
        this.r = colorStateList;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        a();
    }

    public void setCenterIfNoTextEnabled(boolean z) {
        this.l = z;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedState(z ? 1 : 0);
    }

    public void setCheckedState(int i) {
        AutofillManager autofillManager;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.u != i) {
            this.u = i;
            super.setChecked(i == 1);
            refreshDrawableState();
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30 && this.x == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.w) {
                return;
            }
            this.w = true;
            LinkedHashSet linkedHashSet = this.i;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    s7.m();
                    return;
                }
            }
            if (this.u != 2 && (onCheckedChangeListener = this.y) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (i2 >= 26 && (autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class)) != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.w = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.n = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i) {
        setErrorAccessibilityLabel(i != 0 ? getResources().getText(i) : null);
    }

    public void setErrorShown(boolean z) {
        if (this.m == z) {
            return;
        }
        this.m = z;
        refreshDrawableState();
        Iterator it = this.h.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            s7.m();
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.y = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.x = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.k = z;
        if (z) {
            nh.c(this, getMaterialThemeColorsTintList());
        } else {
            nh.c(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // defpackage.n4, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.o = drawable;
        this.q = false;
        a();
    }
}
