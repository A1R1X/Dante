package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import defpackage.a40;
import defpackage.az0;
import defpackage.bz0;
import defpackage.c;
import defpackage.e11;
import defpackage.e2;
import defpackage.em;
import defpackage.fm;
import defpackage.fu;
import defpackage.g30;
import defpackage.g81;
import defpackage.ga1;
import defpackage.gg0;
import defpackage.gu0;
import defpackage.gv;
import defpackage.gw0;
import defpackage.h30;
import defpackage.hg;
import defpackage.hu;
import defpackage.hu0;
import defpackage.ja;
import defpackage.jc1;
import defpackage.k;
import defpackage.kc;
import defpackage.kk;
import defpackage.kn0;
import defpackage.lb0;
import defpackage.m5;
import defpackage.mb0;
import defpackage.ms;
import defpackage.n41;
import defpackage.po;
import defpackage.r3;
import defpackage.ra;
import defpackage.rg;
import defpackage.s7;
import defpackage.sa;
import defpackage.sn0;
import defpackage.sr;
import defpackage.ta0;
import defpackage.uy0;
import defpackage.v6;
import defpackage.vs;
import defpackage.vy0;
import defpackage.w41;
import defpackage.wa;
import defpackage.wq0;
import defpackage.xy0;
import defpackage.yk;
import defpackage.ym;
import defpackage.yr;
import defpackage.yy0;
import defpackage.z11;
import defpackage.z8;
import defpackage.zy0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final int[][] F0 = {new int[]{R.attr.state_pressed}, new int[0]};
    public gv A;
    public boolean A0;
    public ColorStateList B;
    public ValueAnimator B0;
    public ColorStateList C;
    public boolean C0;
    public ColorStateList D;
    public boolean D0;
    public ColorStateList E;
    public boolean E0;
    public boolean F;
    public CharSequence G;
    public boolean H;
    public mb0 I;
    public mb0 J;
    public StateListDrawable K;
    public boolean L;
    public mb0 M;
    public mb0 N;
    public hu0 O;
    public boolean P;
    public final int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int a0;
    public final Rect b0;
    public final Rect c0;
    public final FrameLayout d;
    public final RectF d0;
    public final gw0 e;
    public Typeface e0;
    public final hu f;
    public ColorDrawable f0;
    public EditText g;
    public int g0;
    public CharSequence h;
    public final LinkedHashSet h0;
    public int i;
    public ColorDrawable i0;
    public int j;
    public int j0;
    public int k;
    public Drawable k0;
    public int l;
    public ColorStateList l0;
    public final h30 m;
    public ColorStateList m0;
    public boolean n;
    public int n0;
    public int o;
    public int o0;
    public boolean p;
    public int p0;
    public az0 q;
    public ColorStateList q0;
    public v6 r;
    public int r0;
    public int s;
    public int s0;
    public int t;
    public int t0;
    public CharSequence u;
    public int u0;
    public boolean v;
    public int v0;
    public v6 w;
    public int w0;
    public ColorStateList x;
    public boolean x0;
    public int y;
    public final hg y0;
    public gv z;
    public boolean z0;

    public TextInputLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(ym.S(context, attributeSet, go.kiberportal.gojni.R.attr.textInputStyle, go.kiberportal.gojni.R.style.Widget_Design_TextInputLayout), attributeSet, go.kiberportal.gojni.R.attr.textInputStyle);
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.m = new h30(this);
        this.q = new xy0(0);
        this.b0 = new Rect();
        this.c0 = new Rect();
        this.d0 = new RectF();
        this.h0 = new LinkedHashSet();
        hg hgVar = new hg(this);
        this.y0 = hgVar;
        this.E0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.d = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = r3.a;
        hgVar.Q = linearInterpolator;
        hgVar.h(false);
        hgVar.P = linearInterpolator;
        hgVar.h(false);
        if (hgVar.g != 8388659) {
            hgVar.g = 8388659;
            hgVar.h(false);
        }
        a40.f(context2, attributeSet, go.kiberportal.gojni.R.attr.textInputStyle, go.kiberportal.gojni.R.style.Widget_Design_TextInputLayout);
        int[] iArr = kn0.A;
        a40.g(context2, attributeSet, iArr, go.kiberportal.gojni.R.attr.textInputStyle, go.kiberportal.gojni.R.style.Widget_Design_TextInputLayout, 22, 20, 40, 45, 49);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, go.kiberportal.gojni.R.attr.textInputStyle, go.kiberportal.gojni.R.style.Widget_Design_TextInputLayout);
        ga1 ga1Var = new ga1(context2, typedArrayObtainStyledAttributes);
        gw0 gw0Var = new gw0(this, ga1Var);
        this.e = gw0Var;
        this.F = typedArrayObtainStyledAttributes.getBoolean(48, true);
        setHint(typedArrayObtainStyledAttributes.getText(4));
        this.A0 = typedArrayObtainStyledAttributes.getBoolean(47, true);
        this.z0 = typedArrayObtainStyledAttributes.getBoolean(42, true);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            setMinEms(typedArrayObtainStyledAttributes.getInt(6, -1));
        } else if (typedArrayObtainStyledAttributes.hasValue(3)) {
            setMinWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(3, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            setMaxEms(typedArrayObtainStyledAttributes.getInt(5, -1));
        } else if (typedArrayObtainStyledAttributes.hasValue(2)) {
            setMaxWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1));
        }
        this.O = hu0.b(context2, attributeSet, go.kiberportal.gojni.R.attr.textInputStyle, go.kiberportal.gojni.R.style.Widget_Design_TextInputLayout).a();
        this.Q = context2.getResources().getDimensionPixelOffset(go.kiberportal.gojni.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.S = typedArrayObtainStyledAttributes.getDimensionPixelOffset(9, 0);
        this.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(go.kiberportal.gojni.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(go.kiberportal.gojni.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.T = this.U;
        float dimension = typedArrayObtainStyledAttributes.getDimension(13, -1.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(12, -1.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(10, -1.0f);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(11, -1.0f);
        gu0 gu0VarE = this.O.e();
        if (dimension >= 0.0f) {
            gu0VarE.e = new k(dimension);
        }
        if (dimension2 >= 0.0f) {
            gu0VarE.f = new k(dimension2);
        }
        if (dimension3 >= 0.0f) {
            gu0VarE.g = new k(dimension3);
        }
        if (dimension4 >= 0.0f) {
            gu0VarE.h = new k(dimension4);
        }
        this.O = gu0VarE.a();
        ColorStateList colorStateListS = c.s(context2, ga1Var, 7);
        if (colorStateListS != null) {
            int defaultColor = colorStateListS.getDefaultColor();
            this.r0 = defaultColor;
            this.a0 = defaultColor;
            if (colorStateListS.isStateful()) {
                this.s0 = colorStateListS.getColorForState(new int[]{-16842910}, -1);
                this.t0 = colorStateListS.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.u0 = colorStateListS.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.t0 = this.r0;
                ColorStateList colorStateListR = ym.r(context2, go.kiberportal.gojni.R.color.mtrl_filled_background_color);
                this.s0 = colorStateListR.getColorForState(new int[]{-16842910}, -1);
                this.u0 = colorStateListR.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.a0 = 0;
            this.r0 = 0;
            this.s0 = 0;
            this.t0 = 0;
            this.u0 = 0;
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            ColorStateList colorStateListN = ga1Var.n(1);
            this.m0 = colorStateListN;
            this.l0 = colorStateListN;
        }
        ColorStateList colorStateListS2 = c.s(context2, ga1Var, 14);
        this.p0 = typedArrayObtainStyledAttributes.getColor(14, 0);
        this.n0 = kk.a(context2, go.kiberportal.gojni.R.color.mtrl_textinput_default_box_stroke_color);
        this.v0 = kk.a(context2, go.kiberportal.gojni.R.color.mtrl_textinput_disabled_color);
        this.o0 = kk.a(context2, go.kiberportal.gojni.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListS2 != null) {
            setBoxStrokeColorStateList(colorStateListS2);
        }
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            setBoxStrokeErrorColor(c.s(context2, ga1Var, 15));
        }
        if (typedArrayObtainStyledAttributes.getResourceId(49, -1) != -1) {
            setHintTextAppearance(typedArrayObtainStyledAttributes.getResourceId(49, 0));
        }
        this.D = ga1Var.n(24);
        this.E = ga1Var.n(25);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(40, 0);
        CharSequence text = typedArrayObtainStyledAttributes.getText(35);
        int i = typedArrayObtainStyledAttributes.getInt(34, 1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(36, false);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(45, 0);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(44, false);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(43);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(57, 0);
        CharSequence text3 = typedArrayObtainStyledAttributes.getText(56);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(18, false);
        setCounterMaxLength(typedArrayObtainStyledAttributes.getInt(19, -1));
        this.t = typedArrayObtainStyledAttributes.getResourceId(22, 0);
        this.s = typedArrayObtainStyledAttributes.getResourceId(20, 0);
        setBoxBackgroundMode(typedArrayObtainStyledAttributes.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i);
        setCounterOverflowTextAppearance(this.s);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.t);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (typedArrayObtainStyledAttributes.hasValue(41)) {
            setErrorTextColor(ga1Var.n(41));
        }
        if (typedArrayObtainStyledAttributes.hasValue(46)) {
            setHelperTextColor(ga1Var.n(46));
        }
        if (typedArrayObtainStyledAttributes.hasValue(50)) {
            setHintTextColor(ga1Var.n(50));
        }
        if (typedArrayObtainStyledAttributes.hasValue(23)) {
            setCounterTextColor(ga1Var.n(23));
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            setCounterOverflowTextColor(ga1Var.n(21));
        }
        if (typedArrayObtainStyledAttributes.hasValue(58)) {
            setPlaceholderTextColor(ga1Var.n(58));
        }
        hu huVar = new hu(this, ga1Var);
        this.f = huVar;
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(0, true);
        ga1Var.z();
        setImportantForAccessibility(2);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26 && i2 >= 26) {
            n41.m(this, 1);
        }
        frameLayout.addView(gw0Var);
        frameLayout.addView(huVar);
        addView(frameLayout);
        setEnabled(z4);
        setHelperTextEnabled(z2);
        setErrorEnabled(z);
        setCounterEnabled(z3);
        setHelperText(text2);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.g;
        if (!(editText instanceof AutoCompleteTextView) || editText.getInputType() != 0) {
            return this.I;
        }
        int iD = jc1.D(this.g, go.kiberportal.gojni.R.attr.colorControlHighlight);
        int i = this.R;
        int[][] iArr = F0;
        if (i != 2) {
            if (i != 1) {
                return null;
            }
            mb0 mb0Var = this.I;
            int i2 = this.a0;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{jc1.N(iD, i2, 0.1f), i2}), mb0Var, mb0Var);
        }
        Context context = getContext();
        mb0 mb0Var2 = this.I;
        TypedValue typedValueL = z11.L(go.kiberportal.gojni.R.attr.colorSurface, context, "TextInputLayout");
        int i3 = typedValueL.resourceId;
        int iA = i3 != 0 ? kk.a(context, i3) : typedValueL.data;
        mb0 mb0Var3 = new mb0(mb0Var2.d.a);
        int iN = jc1.N(iD, iA, 0.1f);
        mb0Var3.j(new ColorStateList(iArr, new int[]{iN, 0}));
        mb0Var3.setTint(iA);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iN, iA});
        mb0 mb0Var4 = new mb0(mb0Var2.d.a);
        mb0Var4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, mb0Var3, mb0Var4), mb0Var2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.K == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.K = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.K.addState(new int[0], f(false));
        }
        return this.K;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.J == null) {
            this.J = f(true);
        }
        return this.J;
    }

    public static void k(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z);
            }
        }
    }

    private void setEditText(EditText editText) throws Resources.NotFoundException {
        if (this.g != null) {
            s7.h("We already have an EditText, can only have one");
            return;
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.g = editText;
        int i = this.i;
        if (i != -1) {
            setMinEms(i);
        } else {
            setMinWidth(this.k);
        }
        int i2 = this.j;
        if (i2 != -1) {
            setMaxEms(i2);
        } else {
            setMaxWidth(this.l);
        }
        this.L = false;
        i();
        setTextInputAccessibilityDelegate(new zy0(this));
        Typeface typeface = this.g.getTypeface();
        hg hgVar = this.y0;
        hgVar.m(typeface);
        float textSize = this.g.getTextSize();
        if (hgVar.h != textSize) {
            hgVar.h = textSize;
            hgVar.h(false);
        }
        float letterSpacing = this.g.getLetterSpacing();
        if (hgVar.W != letterSpacing) {
            hgVar.W = letterSpacing;
            hgVar.h(false);
        }
        int gravity = this.g.getGravity();
        int i3 = (gravity & (-113)) | 48;
        if (hgVar.g != i3) {
            hgVar.g = i3;
            hgVar.h(false);
        }
        if (hgVar.f != gravity) {
            hgVar.f = gravity;
            hgVar.h(false);
        }
        WeakHashMap weakHashMap = w41.a;
        this.w0 = editText.getMinimumHeight();
        this.g.addTextChangedListener(new yy0(this, editText));
        if (this.l0 == null) {
            this.l0 = this.g.getHintTextColors();
        }
        if (this.F) {
            if (TextUtils.isEmpty(this.G)) {
                CharSequence hint = this.g.getHint();
                this.h = hint;
                setHint(hint);
                this.g.setHint((CharSequence) null);
            }
            this.H = true;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            p();
        }
        if (this.r != null) {
            n(this.g.getText());
        }
        r();
        this.m.b();
        this.e.bringToFront();
        hu huVar = this.f;
        huVar.bringToFront();
        Iterator it = this.h0.iterator();
        while (it.hasNext()) {
            ((fu) it.next()).a(this);
        }
        huVar.m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        u(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.G)) {
            return;
        }
        this.G = charSequence;
        hg hgVar = this.y0;
        if (charSequence == null || !TextUtils.equals(hgVar.A, charSequence)) {
            hgVar.A = charSequence;
            hgVar.B = null;
            Bitmap bitmap = hgVar.E;
            if (bitmap != null) {
                bitmap.recycle();
                hgVar.E = null;
            }
            hgVar.h(false);
        }
        if (this.x0) {
            return;
        }
        j();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.v == z) {
            return;
        }
        v6 v6Var = this.w;
        if (!z) {
            if (v6Var != null) {
                v6Var.setVisibility(8);
            }
            this.w = null;
        } else if (v6Var != null) {
            this.d.addView(v6Var);
            this.w.setVisibility(0);
        }
        this.v = z;
    }

    public final void a(float f) {
        hg hgVar = this.y0;
        if (hgVar.b == f) {
            return;
        }
        if (this.B0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.B0 = valueAnimator;
            valueAnimator.setInterpolator(sn0.M(getContext(), go.kiberportal.gojni.R.attr.motionEasingEmphasizedInterpolator, r3.b));
            this.B0.setDuration(sn0.L(getContext(), go.kiberportal.gojni.R.attr.motionDurationMedium4, 167));
            this.B0.addUpdateListener(new ra(3, this));
        }
        this.B0.setFloatValues(hgVar.b, f);
        this.B0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) throws Resources.NotFoundException {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.d;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        t();
        setEditText((EditText) view);
    }

    public final void b() {
        int i;
        int i2;
        mb0 mb0Var = this.I;
        if (mb0Var == null) {
            return;
        }
        hu0 hu0Var = mb0Var.d.a;
        hu0 hu0Var2 = this.O;
        if (hu0Var != hu0Var2) {
            mb0Var.setShapeAppearanceModel(hu0Var2);
        }
        if (this.R == 2 && (i = this.T) > -1 && (i2 = this.W) != 0) {
            mb0 mb0Var2 = this.I;
            mb0Var2.d.j = i;
            mb0Var2.invalidateSelf();
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i2);
            lb0 lb0Var = mb0Var2.d;
            if (lb0Var.d != colorStateListValueOf) {
                lb0Var.d = colorStateListValueOf;
                mb0Var2.onStateChange(mb0Var2.getState());
            }
        }
        int iB = this.a0;
        if (this.R == 1) {
            iB = rg.b(this.a0, jc1.C(getContext(), go.kiberportal.gojni.R.attr.colorSurface, 0));
        }
        this.a0 = iB;
        this.I.j(ColorStateList.valueOf(iB));
        mb0 mb0Var3 = this.M;
        if (mb0Var3 != null && this.N != null) {
            if (this.T > -1 && this.W != 0) {
                mb0Var3.j(this.g.isFocused() ? ColorStateList.valueOf(this.n0) : ColorStateList.valueOf(this.W));
                this.N.j(ColorStateList.valueOf(this.W));
            }
            invalidate();
        }
        s();
    }

    public final int c() {
        float fD;
        if (!this.F) {
            return 0;
        }
        int i = this.R;
        hg hgVar = this.y0;
        if (i == 0) {
            fD = hgVar.d();
        } else {
            if (i != 2) {
                return 0;
            }
            fD = hgVar.d() / 2.0f;
        }
        return (int) fD;
    }

    public final gv d() {
        gv gvVar = new gv();
        gvVar.f = sn0.L(getContext(), go.kiberportal.gojni.R.attr.motionDurationShort2, 87);
        gvVar.g = sn0.M(getContext(), go.kiberportal.gojni.R.attr.motionEasingLinearInterpolator, r3.a);
        return gvVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.g;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.h != null) {
            boolean z = this.H;
            this.H = false;
            CharSequence hint = editText.getHint();
            this.g.setHint(this.h);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.g.setHint(hint);
                this.H = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        FrameLayout frameLayout = this.d;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i2 = 0; i2 < frameLayout.getChildCount(); i2++) {
            View childAt = frameLayout.getChildAt(i2);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i);
            if (childAt == this.g) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.D0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.D0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        mb0 mb0Var;
        Canvas canvas2 = canvas;
        super.draw(canvas);
        boolean z = this.F;
        hg hgVar = this.y0;
        if (z) {
            TextPaint textPaint = hgVar.N;
            RectF rectF = hgVar.e;
            int iSave = canvas2.save();
            if (hgVar.B != null && rectF.width() > 0.0f && rectF.height() > 0.0f) {
                textPaint.setTextSize(hgVar.G);
                float f = hgVar.p;
                float f2 = hgVar.q;
                float f3 = hgVar.F;
                if (f3 != 1.0f) {
                    canvas2.scale(f3, f3, f, f2);
                }
                if (hgVar.d0 <= 1 || hgVar.C) {
                    canvas2.translate(f, f2);
                    hgVar.Y.draw(canvas2);
                } else {
                    float lineStart = hgVar.p - hgVar.Y.getLineStart(0);
                    int alpha = textPaint.getAlpha();
                    canvas2.translate(lineStart, f2);
                    float f4 = alpha;
                    textPaint.setAlpha((int) (hgVar.b0 * f4));
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 31) {
                        float f5 = hgVar.H;
                        float f6 = hgVar.I;
                        float f7 = hgVar.J;
                        int i2 = hgVar.K;
                        textPaint.setShadowLayer(f5, f6, f7, rg.d(i2, (textPaint.getAlpha() * Color.alpha(i2)) / 255));
                    }
                    hgVar.Y.draw(canvas2);
                    textPaint.setAlpha((int) (hgVar.a0 * f4));
                    if (i >= 31) {
                        float f8 = hgVar.H;
                        float f9 = hgVar.I;
                        float f10 = hgVar.J;
                        int i3 = hgVar.K;
                        textPaint.setShadowLayer(f8, f9, f10, rg.d(i3, (Color.alpha(i3) * textPaint.getAlpha()) / 255));
                    }
                    int lineBaseline = hgVar.Y.getLineBaseline(0);
                    CharSequence charSequence = hgVar.c0;
                    float f11 = lineBaseline;
                    canvas2.drawText(charSequence, 0, charSequence.length(), 0.0f, f11, textPaint);
                    if (i >= 31) {
                        textPaint.setShadowLayer(hgVar.H, hgVar.I, hgVar.J, hgVar.K);
                    }
                    String strTrim = hgVar.c0.toString().trim();
                    if (strTrim.endsWith("…")) {
                        strTrim = strTrim.substring(0, strTrim.length() - 1);
                    }
                    String str = strTrim;
                    textPaint.setAlpha(alpha);
                    canvas2 = canvas;
                    canvas2.drawText(str, 0, Math.min(hgVar.Y.getLineEnd(0), str.length()), 0.0f, f11, (Paint) textPaint);
                }
                canvas2.restoreToCount(iSave);
            }
        }
        if (this.N == null || (mb0Var = this.M) == null) {
            return;
        }
        mb0Var.draw(canvas2);
        if (this.g.isFocused()) {
            Rect bounds = this.N.getBounds();
            Rect bounds2 = this.M.getBounds();
            float f12 = hgVar.b;
            int iCenterX = bounds2.centerX();
            bounds.left = r3.c(iCenterX, bounds2.left, f12);
            bounds.right = r3.c(iCenterX, bounds2.right, f12);
            this.N.draw(canvas2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void drawableStateChanged() throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            boolean r0 = r4.C0
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r4.C0 = r0
            super.drawableStateChanged()
            int[] r1 = r4.getDrawableState()
            r2 = 0
            hg r3 = r4.y0
            if (r3 == 0) goto L2f
            r3.L = r1
            android.content.res.ColorStateList r1 = r3.k
            if (r1 == 0) goto L20
            boolean r1 = r1.isStateful()
            if (r1 != 0) goto L2a
        L20:
            android.content.res.ColorStateList r1 = r3.j
            if (r1 == 0) goto L2f
            boolean r1 = r1.isStateful()
            if (r1 == 0) goto L2f
        L2a:
            r3.h(r2)
            r1 = r0
            goto L30
        L2f:
            r1 = r2
        L30:
            android.widget.EditText r3 = r4.g
            if (r3 == 0) goto L47
            java.util.WeakHashMap r3 = defpackage.w41.a
            boolean r3 = r4.isLaidOut()
            if (r3 == 0) goto L43
            boolean r3 = r4.isEnabled()
            if (r3 == 0) goto L43
            goto L44
        L43:
            r0 = r2
        L44:
            r4.u(r0, r2)
        L47:
            r4.r()
            r4.x()
            if (r1 == 0) goto L52
            r4.invalidate()
        L52:
            r4.C0 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.drawableStateChanged():void");
    }

    public final boolean e() {
        return this.F && !TextUtils.isEmpty(this.G) && (this.I instanceof fm);
    }

    public final mb0 f(boolean z) throws Resources.NotFoundException {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(go.kiberportal.gojni.R.dimen.mtrl_shape_corner_size_small_component);
        float f = z ? dimensionPixelOffset : 0.0f;
        EditText editText = this.g;
        float popupElevation = editText instanceof ta0 ? ((ta0) editText).getPopupElevation() : getResources().getDimensionPixelOffset(go.kiberportal.gojni.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(go.kiberportal.gojni.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        wq0 wq0Var = new wq0();
        wq0 wq0Var2 = new wq0();
        wq0 wq0Var3 = new wq0();
        wq0 wq0Var4 = new wq0();
        vs vsVar = new vs();
        vs vsVar2 = new vs();
        vs vsVar3 = new vs();
        vs vsVar4 = new vs();
        k kVar = new k(f);
        k kVar2 = new k(f);
        k kVar3 = new k(dimensionPixelOffset);
        k kVar4 = new k(dimensionPixelOffset);
        hu0 hu0Var = new hu0();
        hu0Var.a = wq0Var;
        hu0Var.b = wq0Var2;
        hu0Var.c = wq0Var3;
        hu0Var.d = wq0Var4;
        hu0Var.e = kVar;
        hu0Var.f = kVar2;
        hu0Var.g = kVar4;
        hu0Var.h = kVar3;
        hu0Var.i = vsVar;
        hu0Var.j = vsVar2;
        hu0Var.k = vsVar3;
        hu0Var.l = vsVar4;
        EditText editText2 = this.g;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof ta0 ? ((ta0) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = mb0.z;
            TypedValue typedValueL = z11.L(go.kiberportal.gojni.R.attr.colorSurface, context, mb0.class.getSimpleName());
            int i = typedValueL.resourceId;
            dropDownBackgroundTintList = ColorStateList.valueOf(i != 0 ? kk.a(context, i) : typedValueL.data);
        }
        mb0 mb0Var = new mb0();
        mb0Var.h(context);
        mb0Var.j(dropDownBackgroundTintList);
        mb0Var.i(popupElevation);
        mb0Var.setShapeAppearanceModel(hu0Var);
        lb0 lb0Var = mb0Var.d;
        if (lb0Var.g == null) {
            lb0Var.g = new Rect();
        }
        mb0Var.d.g.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        mb0Var.invalidateSelf();
        return mb0Var;
    }

    public final int g(int i, boolean z) {
        return ((z || getPrefixText() == null) ? (!z || getSuffixText() == null) ? this.g.getCompoundPaddingLeft() : this.f.c() : this.e.a()) + i;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.g;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public mb0 getBoxBackground() {
        int i = this.R;
        if (i == 1 || i == 2) {
            return this.I;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.a0;
    }

    public int getBoxBackgroundMode() {
        return this.R;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.S;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zX = sn0.x(this);
        hu0 hu0Var = this.O;
        RectF rectF = this.d0;
        return zX ? hu0Var.h.a(rectF) : hu0Var.g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zX = sn0.x(this);
        hu0 hu0Var = this.O;
        RectF rectF = this.d0;
        return zX ? hu0Var.g.a(rectF) : hu0Var.h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zX = sn0.x(this);
        hu0 hu0Var = this.O;
        RectF rectF = this.d0;
        return zX ? hu0Var.e.a(rectF) : hu0Var.f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zX = sn0.x(this);
        hu0 hu0Var = this.O;
        RectF rectF = this.d0;
        return zX ? hu0Var.f.a(rectF) : hu0Var.e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.p0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.q0;
    }

    public int getBoxStrokeWidth() {
        return this.U;
    }

    public int getBoxStrokeWidthFocused() {
        return this.V;
    }

    public int getCounterMaxLength() {
        return this.o;
    }

    public CharSequence getCounterOverflowDescription() {
        v6 v6Var;
        if (this.n && this.p && (v6Var = this.r) != null) {
            return v6Var.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.C;
    }

    public ColorStateList getCounterTextColor() {
        return this.B;
    }

    public ColorStateList getCursorColor() {
        return this.D;
    }

    public ColorStateList getCursorErrorColor() {
        return this.E;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.l0;
    }

    public EditText getEditText() {
        return this.g;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f.j.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f.j.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.f.p;
    }

    public int getEndIconMode() {
        return this.f.l;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f.q;
    }

    public CheckableImageButton getEndIconView() {
        return this.f.j;
    }

    public CharSequence getError() {
        h30 h30Var = this.m;
        if (h30Var.q) {
            return h30Var.p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.m.t;
    }

    public CharSequence getErrorContentDescription() {
        return this.m.s;
    }

    public int getErrorCurrentTextColors() {
        v6 v6Var = this.m.r;
        if (v6Var != null) {
            return v6Var.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f.f.getDrawable();
    }

    public CharSequence getHelperText() {
        h30 h30Var = this.m;
        if (h30Var.x) {
            return h30Var.w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        v6 v6Var = this.m.y;
        if (v6Var != null) {
            return v6Var.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.F) {
            return this.G;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.y0.d();
    }

    public final int getHintCurrentCollapsedTextColor() {
        hg hgVar = this.y0;
        return hgVar.e(hgVar.k);
    }

    public ColorStateList getHintTextColor() {
        return this.m0;
    }

    public az0 getLengthCounter() {
        return this.q;
    }

    public int getMaxEms() {
        return this.j;
    }

    public int getMaxWidth() {
        return this.l;
    }

    public int getMinEms() {
        return this.i;
    }

    public int getMinWidth() {
        return this.k;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f.j.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f.j.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.v) {
            return this.u;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.y;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.x;
    }

    public CharSequence getPrefixText() {
        return this.e.f;
    }

    public ColorStateList getPrefixTextColor() {
        return this.e.e.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.e.e;
    }

    public hu0 getShapeAppearanceModel() {
        return this.O;
    }

    public CharSequence getStartIconContentDescription() {
        return this.e.g.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.e.g.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.e.j;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.e.k;
    }

    public CharSequence getSuffixText() {
        return this.f.s;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f.t.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f.t;
    }

    public Typeface getTypeface() {
        return this.e0;
    }

    public final int h(int i, boolean z) {
        return i - ((z || getSuffixText() == null) ? (!z || getPrefixText() == null) ? this.g.getCompoundPaddingRight() : this.e.a() : this.f.c());
    }

    public final void i() throws Resources.NotFoundException {
        int i = this.R;
        if (i == 0) {
            this.I = null;
            this.M = null;
            this.N = null;
        } else if (i == 1) {
            this.I = new mb0(this.O);
            this.M = new mb0();
            this.N = new mb0();
        } else {
            if (i != 2) {
                s7.h(gg0.g(new StringBuilder(), this.R, " is illegal; only @BoxBackgroundMode constants are supported."));
                return;
            }
            if (!this.F || (this.I instanceof fm)) {
                this.I = new mb0(this.O);
            } else {
                hu0 hu0Var = this.O;
                int i2 = fm.B;
                if (hu0Var == null) {
                    hu0Var = new hu0();
                }
                em emVar = new em(hu0Var, new RectF());
                fm fmVar = new fm(emVar);
                fmVar.A = emVar;
                this.I = fmVar;
            }
            this.M = null;
            this.N = null;
        }
        s();
        x();
        if (this.R == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.S = getResources().getDimensionPixelSize(go.kiberportal.gojni.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (c.B(getContext())) {
                this.S = getResources().getDimensionPixelSize(go.kiberportal.gojni.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.g != null && this.R == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.g;
                WeakHashMap weakHashMap = w41.a;
                editText.setPaddingRelative(editText.getPaddingStart(), getResources().getDimensionPixelSize(go.kiberportal.gojni.R.dimen.material_filled_edittext_font_2_0_padding_top), this.g.getPaddingEnd(), getResources().getDimensionPixelSize(go.kiberportal.gojni.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (c.B(getContext())) {
                EditText editText2 = this.g;
                WeakHashMap weakHashMap2 = w41.a;
                editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(go.kiberportal.gojni.R.dimen.material_filled_edittext_font_1_3_padding_top), this.g.getPaddingEnd(), getResources().getDimensionPixelSize(go.kiberportal.gojni.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.R != 0) {
            t();
        }
        EditText editText3 = this.g;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i3 = this.R;
                if (i3 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i3 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j() {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.j():void");
    }

    public final void l(v6 v6Var, int i) {
        try {
            v6Var.setTextAppearance(i);
            if (v6Var.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        v6Var.setTextAppearance(go.kiberportal.gojni.R.style.TextAppearance_AppCompat_Caption);
        v6Var.setTextColor(kk.a(getContext(), go.kiberportal.gojni.R.color.design_error));
    }

    public final boolean m() {
        h30 h30Var = this.m;
        return (h30Var.o != 1 || h30Var.r == null || TextUtils.isEmpty(h30Var.p)) ? false : true;
    }

    public final void n(Editable editable) throws Resources.NotFoundException {
        ((xy0) this.q).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z = this.p;
        int i = this.o;
        if (i == -1) {
            this.r.setText(String.valueOf(length));
            this.r.setContentDescription(null);
            this.p = false;
        } else {
            this.p = length > i;
            Context context = getContext();
            this.r.setContentDescription(context.getString(this.p ? go.kiberportal.gojni.R.string.character_counter_overflowed_content_description : go.kiberportal.gojni.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.o)));
            if (z != this.p) {
                o();
            }
            String str = ja.b;
            ja jaVar = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? ja.e : ja.d;
            v6 v6Var = this.r;
            String string = getContext().getString(go.kiberportal.gojni.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.o));
            jaVar.getClass();
            sa saVar = vy0.a;
            v6Var.setText(string != null ? jaVar.c(string).toString() : null);
        }
        if (this.g == null || z == this.p) {
            return;
        }
        u(false, false);
        x();
        r();
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        v6 v6Var = this.r;
        if (v6Var != null) {
            l(v6Var, this.p ? this.s : this.t);
            if (!this.p && (colorStateList2 = this.B) != null) {
                this.r.setTextColor(colorStateList2);
            }
            if (!this.p || (colorStateList = this.C) == null) {
                return;
            }
            this.r.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.y0.g(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iMax;
        hu huVar = this.f;
        huVar.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z = false;
        this.E0 = false;
        if (this.g != null && this.g.getMeasuredHeight() < (iMax = Math.max(huVar.getMeasuredHeight(), this.e.getMeasuredHeight()))) {
            this.g.setMinimumHeight(iMax);
            z = true;
        }
        boolean zQ = q();
        if (z || zQ) {
            this.g.post(new e2(16, this));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.g;
        if (editText != null) {
            ThreadLocal threadLocal = po.a;
            int width = editText.getWidth();
            int height = editText.getHeight();
            Rect rect = this.b0;
            rect.set(0, 0, width, height);
            ThreadLocal threadLocal2 = po.a;
            Matrix matrix = (Matrix) threadLocal2.get();
            if (matrix == null) {
                matrix = new Matrix();
                threadLocal2.set(matrix);
            } else {
                matrix.reset();
            }
            po.a(this, editText, matrix);
            ThreadLocal threadLocal3 = po.b;
            RectF rectF = (RectF) threadLocal3.get();
            if (rectF == null) {
                rectF = new RectF();
                threadLocal3.set(rectF);
            }
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
            mb0 mb0Var = this.M;
            if (mb0Var != null) {
                int i5 = rect.bottom;
                mb0Var.setBounds(rect.left, i5 - this.U, rect.right, i5);
            }
            mb0 mb0Var2 = this.N;
            if (mb0Var2 != null) {
                int i6 = rect.bottom;
                mb0Var2.setBounds(rect.left, i6 - this.V, rect.right, i6);
            }
            if (this.F) {
                float textSize = this.g.getTextSize();
                hg hgVar = this.y0;
                if (hgVar.h != textSize) {
                    hgVar.h = textSize;
                    hgVar.h(false);
                }
                int gravity = this.g.getGravity();
                int i7 = (gravity & (-113)) | 48;
                if (hgVar.g != i7) {
                    hgVar.g = i7;
                    hgVar.h(false);
                }
                if (hgVar.f != gravity) {
                    hgVar.f = gravity;
                    hgVar.h(false);
                }
                if (this.g == null) {
                    throw new IllegalStateException();
                }
                boolean zX = sn0.x(this);
                int i8 = rect.bottom;
                Rect rect2 = this.c0;
                rect2.bottom = i8;
                int i9 = this.R;
                int i10 = rect.left;
                if (i9 == 1) {
                    rect2.left = g(i10, zX);
                    rect2.top = rect.top + this.S;
                    rect2.right = h(rect.right, zX);
                } else if (i9 != 2) {
                    rect2.left = g(i10, zX);
                    rect2.top = getPaddingTop();
                    rect2.right = h(rect.right, zX);
                } else {
                    rect2.left = this.g.getPaddingLeft() + i10;
                    rect2.top = rect.top - c();
                    rect2.right = rect.right - this.g.getPaddingRight();
                }
                int i11 = rect2.left;
                int i12 = rect2.top;
                int i13 = rect2.right;
                int i14 = rect2.bottom;
                Rect rect3 = hgVar.d;
                if (rect3.left != i11 || rect3.top != i12 || rect3.right != i13 || rect3.bottom != i14) {
                    rect3.set(i11, i12, i13, i14);
                    hgVar.M = true;
                }
                if (this.g == null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = hgVar.O;
                textPaint.setTextSize(hgVar.h);
                textPaint.setTypeface(hgVar.u);
                textPaint.setLetterSpacing(hgVar.W);
                float f = -textPaint.ascent();
                rect2.left = this.g.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.R != 1 || this.g.getMinLines() > 1) ? rect.top + this.g.getCompoundPaddingTop() : (int) (rect.centerY() - (f / 2.0f));
                rect2.right = rect.right - this.g.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.R != 1 || this.g.getMinLines() > 1) ? rect.bottom - this.g.getCompoundPaddingBottom() : (int) (rect2.top + f);
                rect2.bottom = compoundPaddingBottom;
                int i15 = rect2.left;
                int i16 = rect2.top;
                int i17 = rect2.right;
                Rect rect4 = hgVar.c;
                if (rect4.left != i15 || rect4.top != i16 || rect4.right != i17 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i15, i16, i17, compoundPaddingBottom);
                    hgVar.M = true;
                }
                hgVar.h(false);
                if (!e() || this.x0) {
                    return;
                }
                j();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        EditText editText;
        super.onMeasure(i, i2);
        boolean z = this.E0;
        hu huVar = this.f;
        if (!z) {
            huVar.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.E0 = true;
        }
        if (this.w != null && (editText = this.g) != null) {
            this.w.setGravity(editText.getGravity());
            this.w.setPadding(this.g.getCompoundPaddingLeft(), this.g.getCompoundPaddingTop(), this.g.getCompoundPaddingRight(), this.g.getCompoundPaddingBottom());
        }
        huVar.m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        if (!(parcelable instanceof bz0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        bz0 bz0Var = (bz0) parcelable;
        super.onRestoreInstanceState(bz0Var.d);
        setError(bz0Var.f);
        if (bz0Var.g) {
            post(new z8(18, this));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z = i == 1;
        if (z != this.P) {
            yk ykVar = this.O.e;
            RectF rectF = this.d0;
            float fA = ykVar.a(rectF);
            float fA2 = this.O.f.a(rectF);
            float fA3 = this.O.h.a(rectF);
            float fA4 = this.O.g.a(rectF);
            hu0 hu0Var = this.O;
            a40 a40Var = hu0Var.a;
            a40 a40Var2 = hu0Var.b;
            a40 a40Var3 = hu0Var.d;
            a40 a40Var4 = hu0Var.c;
            vs vsVar = new vs();
            vs vsVar2 = new vs();
            vs vsVar3 = new vs();
            vs vsVar4 = new vs();
            k kVar = new k(fA2);
            k kVar2 = new k(fA);
            k kVar3 = new k(fA4);
            k kVar4 = new k(fA3);
            hu0 hu0Var2 = new hu0();
            hu0Var2.a = a40Var2;
            hu0Var2.b = a40Var;
            hu0Var2.c = a40Var3;
            hu0Var2.d = a40Var4;
            hu0Var2.e = kVar;
            hu0Var2.f = kVar2;
            hu0Var2.g = kVar4;
            hu0Var2.h = kVar3;
            hu0Var2.i = vsVar;
            hu0Var2.j = vsVar2;
            hu0Var2.k = vsVar3;
            hu0Var2.l = vsVar4;
            this.P = z;
            setShapeAppearanceModel(hu0Var2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        bz0 bz0Var = new bz0(super.onSaveInstanceState());
        if (m()) {
            bz0Var.f = getError();
        }
        hu huVar = this.f;
        bz0Var.g = huVar.l != 0 && huVar.j.g;
        return bz0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p() throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            android.content.res.ColorStateList r0 = r4.D
            if (r0 == 0) goto L5
            goto L26
        L5:
            android.content.Context r0 = r4.getContext()
            r1 = 2130903287(0x7f0300f7, float:1.7413388E38)
            android.util.TypedValue r1 = defpackage.z11.J(r0, r1)
            r2 = 0
            if (r1 != 0) goto L15
        L13:
            r0 = r2
            goto L26
        L15:
            int r3 = r1.resourceId
            if (r3 == 0) goto L1e
            android.content.res.ColorStateList r0 = defpackage.ym.r(r0, r3)
            goto L26
        L1e:
            int r0 = r1.data
            if (r0 == 0) goto L13
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
        L26:
            android.widget.EditText r1 = r4.g
            if (r1 == 0) goto L51
            android.graphics.drawable.Drawable r1 = defpackage.q0.f(r1)
            if (r1 != 0) goto L31
            goto L51
        L31:
            android.widget.EditText r1 = r4.g
            android.graphics.drawable.Drawable r1 = defpackage.q0.f(r1)
            android.graphics.drawable.Drawable r1 = r1.mutate()
            boolean r2 = r4.m()
            if (r2 != 0) goto L49
            v6 r2 = r4.r
            if (r2 == 0) goto L4e
            boolean r2 = r4.p
            if (r2 == 0) goto L4e
        L49:
            android.content.res.ColorStateList r4 = r4.E
            if (r4 == 0) goto L4e
            r0 = r4
        L4e:
            defpackage.sr.h(r1, r0)
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.p():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean q() {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.q():boolean");
    }

    public final void r() {
        Drawable background;
        v6 v6Var;
        EditText editText = this.g;
        if (editText == null || this.R != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = yr.a;
        Drawable drawableMutate = background.mutate();
        if (m()) {
            drawableMutate.setColorFilter(m5.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.p && (v6Var = this.r) != null) {
            drawableMutate.setColorFilter(m5.c(v6Var.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.g.refreshDrawableState();
        }
    }

    public final void s() {
        EditText editText = this.g;
        if (editText == null || this.I == null) {
            return;
        }
        if ((this.L || editText.getBackground() == null) && this.R != 0) {
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            EditText editText2 = this.g;
            WeakHashMap weakHashMap = w41.a;
            editText2.setBackground(editTextBoxBackground);
            this.L = true;
        }
    }

    public void setBoxBackgroundColor(int i) {
        if (this.a0 != i) {
            this.a0 = i;
            this.r0 = i;
            this.t0 = i;
            this.u0 = i;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(kk.a(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.r0 = defaultColor;
        this.a0 = defaultColor;
        this.s0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.t0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.u0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i) throws Resources.NotFoundException {
        if (i == this.R) {
            return;
        }
        this.R = i;
        if (this.g != null) {
            i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.S = i;
    }

    public void setBoxCornerFamily(int i) {
        gu0 gu0VarE = this.O.e();
        yk ykVar = this.O.e;
        gu0VarE.a = wa.e(i);
        gu0VarE.e = ykVar;
        yk ykVar2 = this.O.f;
        gu0VarE.b = wa.e(i);
        gu0VarE.f = ykVar2;
        yk ykVar3 = this.O.h;
        gu0VarE.d = wa.e(i);
        gu0VarE.h = ykVar3;
        yk ykVar4 = this.O.g;
        gu0VarE.c = wa.e(i);
        gu0VarE.g = ykVar4;
        this.O = gu0VarE.a();
        b();
    }

    public void setBoxStrokeColor(int i) throws Resources.NotFoundException {
        if (this.p0 != i) {
            this.p0 = i;
            x();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) throws Resources.NotFoundException {
        if (colorStateList.isStateful()) {
            this.n0 = colorStateList.getDefaultColor();
            this.v0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.o0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.p0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.p0 != colorStateList.getDefaultColor()) {
            this.p0 = colorStateList.getDefaultColor();
        }
        x();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) throws Resources.NotFoundException {
        if (this.q0 != colorStateList) {
            this.q0 = colorStateList;
            x();
        }
    }

    public void setBoxStrokeWidth(int i) throws Resources.NotFoundException {
        this.U = i;
        x();
    }

    public void setBoxStrokeWidthFocused(int i) throws Resources.NotFoundException {
        this.V = i;
        x();
    }

    public void setBoxStrokeWidthFocusedResource(int i) throws Resources.NotFoundException {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) throws Resources.NotFoundException {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) throws Resources.NotFoundException {
        if (this.n != z) {
            h30 h30Var = this.m;
            if (z) {
                v6 v6Var = new v6(getContext(), null);
                this.r = v6Var;
                v6Var.setId(go.kiberportal.gojni.R.id.textinput_counter);
                Typeface typeface = this.e0;
                if (typeface != null) {
                    this.r.setTypeface(typeface);
                }
                this.r.setMaxLines(1);
                h30Var.a(this.r, 2);
                ((ViewGroup.MarginLayoutParams) this.r.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(go.kiberportal.gojni.R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.r != null) {
                    EditText editText = this.g;
                    n(editText != null ? editText.getText() : null);
                }
            } else {
                h30Var.g(this.r, 2);
                this.r = null;
            }
            this.n = z;
        }
    }

    public void setCounterMaxLength(int i) throws Resources.NotFoundException {
        if (this.o != i) {
            if (i > 0) {
                this.o = i;
            } else {
                this.o = -1;
            }
            if (!this.n || this.r == null) {
                return;
            }
            EditText editText = this.g;
            n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.s != i) {
            this.s = i;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.C != colorStateList) {
            this.C = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.t != i) {
            this.t = i;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.B != colorStateList) {
            this.B = colorStateList;
            o();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) throws Resources.NotFoundException {
        if (this.D != colorStateList) {
            this.D = colorStateList;
            p();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) throws Resources.NotFoundException {
        if (this.E != colorStateList) {
            this.E = colorStateList;
            if (m() || (this.r != null && this.p)) {
                p();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.l0 = colorStateList;
        this.m0 = colorStateList;
        if (this.g != null) {
            u(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        k(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.f.j.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.f.j.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        hu huVar = this.f;
        CharSequence text = i != 0 ? huVar.getResources().getText(i) : null;
        CheckableImageButton checkableImageButton = huVar.j;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i) {
        hu huVar = this.f;
        Drawable drawableI = i != 0 ? wa.i(huVar.getContext(), i) : null;
        TextInputLayout textInputLayout = huVar.d;
        CheckableImageButton checkableImageButton = huVar.j;
        checkableImageButton.setImageDrawable(drawableI);
        if (drawableI != null) {
            jc1.c(textInputLayout, checkableImageButton, huVar.n, huVar.o);
            jc1.g0(textInputLayout, checkableImageButton, huVar.n);
        }
    }

    public void setEndIconMinSize(int i) {
        hu huVar = this.f;
        if (i < 0) {
            huVar.getClass();
            s7.h("endIconSize cannot be less than 0");
        } else if (i != huVar.p) {
            huVar.p = i;
            CheckableImageButton checkableImageButton = huVar.j;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
            CheckableImageButton checkableImageButton2 = huVar.f;
            checkableImageButton2.setMinimumWidth(i);
            checkableImageButton2.setMinimumHeight(i);
        }
    }

    public void setEndIconMode(int i) {
        this.f.g(i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        hu huVar = this.f;
        CheckableImageButton checkableImageButton = huVar.j;
        View.OnLongClickListener onLongClickListener = huVar.r;
        checkableImageButton.setOnClickListener(onClickListener);
        jc1.i0(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        hu huVar = this.f;
        huVar.r = onLongClickListener;
        CheckableImageButton checkableImageButton = huVar.j;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        jc1.i0(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        hu huVar = this.f;
        huVar.q = scaleType;
        huVar.j.setScaleType(scaleType);
        huVar.f.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        hu huVar = this.f;
        if (huVar.n != colorStateList) {
            huVar.n = colorStateList;
            jc1.c(huVar.d, huVar.j, colorStateList, huVar.o);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        hu huVar = this.f;
        if (huVar.o != mode) {
            huVar.o = mode;
            jc1.c(huVar.d, huVar.j, huVar.n, mode);
        }
    }

    public void setEndIconVisible(boolean z) {
        this.f.h(z);
    }

    public void setError(CharSequence charSequence) throws Resources.NotFoundException {
        h30 h30Var = this.m;
        if (!h30Var.q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            h30Var.f();
            return;
        }
        h30Var.c();
        h30Var.p = charSequence;
        h30Var.r.setText(charSequence);
        int i = h30Var.n;
        if (i != 1) {
            h30Var.o = 1;
        }
        h30Var.i(i, h30Var.o, h30Var.h(h30Var.r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i) {
        h30 h30Var = this.m;
        h30Var.t = i;
        v6 v6Var = h30Var.r;
        if (v6Var != null) {
            WeakHashMap weakHashMap = w41.a;
            v6Var.setAccessibilityLiveRegion(i);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        h30 h30Var = this.m;
        h30Var.s = charSequence;
        v6 v6Var = h30Var.r;
        if (v6Var != null) {
            v6Var.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z) throws Resources.NotFoundException {
        h30 h30Var = this.m;
        TextInputLayout textInputLayout = h30Var.h;
        if (h30Var.q == z) {
            return;
        }
        h30Var.c();
        if (z) {
            v6 v6Var = new v6(h30Var.g, null);
            h30Var.r = v6Var;
            v6Var.setId(go.kiberportal.gojni.R.id.textinput_error);
            h30Var.r.setTextAlignment(5);
            Typeface typeface = h30Var.B;
            if (typeface != null) {
                h30Var.r.setTypeface(typeface);
            }
            int i = h30Var.u;
            h30Var.u = i;
            v6 v6Var2 = h30Var.r;
            if (v6Var2 != null) {
                h30Var.h.l(v6Var2, i);
            }
            ColorStateList colorStateList = h30Var.v;
            h30Var.v = colorStateList;
            v6 v6Var3 = h30Var.r;
            if (v6Var3 != null && colorStateList != null) {
                v6Var3.setTextColor(colorStateList);
            }
            CharSequence charSequence = h30Var.s;
            h30Var.s = charSequence;
            v6 v6Var4 = h30Var.r;
            if (v6Var4 != null) {
                v6Var4.setContentDescription(charSequence);
            }
            int i2 = h30Var.t;
            h30Var.t = i2;
            v6 v6Var5 = h30Var.r;
            if (v6Var5 != null) {
                WeakHashMap weakHashMap = w41.a;
                v6Var5.setAccessibilityLiveRegion(i2);
            }
            h30Var.r.setVisibility(4);
            h30Var.a(h30Var.r, 0);
        } else {
            h30Var.f();
            h30Var.g(h30Var.r, 0);
            h30Var.r = null;
            textInputLayout.r();
            textInputLayout.x();
        }
        h30Var.q = z;
    }

    public void setErrorIconDrawable(int i) {
        hu huVar = this.f;
        huVar.i(i != 0 ? wa.i(huVar.getContext(), i) : null);
        jc1.g0(huVar.d, huVar.f, huVar.g);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        hu huVar = this.f;
        CheckableImageButton checkableImageButton = huVar.f;
        View.OnLongClickListener onLongClickListener = huVar.i;
        checkableImageButton.setOnClickListener(onClickListener);
        jc1.i0(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        hu huVar = this.f;
        huVar.i = onLongClickListener;
        CheckableImageButton checkableImageButton = huVar.f;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        jc1.i0(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        hu huVar = this.f;
        if (huVar.g != colorStateList) {
            huVar.g = colorStateList;
            jc1.c(huVar.d, huVar.f, colorStateList, huVar.h);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        hu huVar = this.f;
        if (huVar.h != mode) {
            huVar.h = mode;
            jc1.c(huVar.d, huVar.f, huVar.g, mode);
        }
    }

    public void setErrorTextAppearance(int i) {
        h30 h30Var = this.m;
        h30Var.u = i;
        v6 v6Var = h30Var.r;
        if (v6Var != null) {
            h30Var.h.l(v6Var, i);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        h30 h30Var = this.m;
        h30Var.v = colorStateList;
        v6 v6Var = h30Var.r;
        if (v6Var == null || colorStateList == null) {
            return;
        }
        v6Var.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.z0 != z) {
            this.z0 = z;
            u(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) throws Resources.NotFoundException {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        h30 h30Var = this.m;
        if (zIsEmpty) {
            if (h30Var.x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!h30Var.x) {
            setHelperTextEnabled(true);
        }
        h30Var.c();
        h30Var.w = charSequence;
        h30Var.y.setText(charSequence);
        int i = h30Var.n;
        if (i != 2) {
            h30Var.o = 2;
        }
        h30Var.i(i, h30Var.o, h30Var.h(h30Var.y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        h30 h30Var = this.m;
        h30Var.A = colorStateList;
        v6 v6Var = h30Var.y;
        if (v6Var == null || colorStateList == null) {
            return;
        }
        v6Var.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) throws Resources.NotFoundException {
        h30 h30Var = this.m;
        TextInputLayout textInputLayout = h30Var.h;
        if (h30Var.x == z) {
            return;
        }
        h30Var.c();
        if (z) {
            v6 v6Var = new v6(h30Var.g, null);
            h30Var.y = v6Var;
            v6Var.setId(go.kiberportal.gojni.R.id.textinput_helper_text);
            h30Var.y.setTextAlignment(5);
            Typeface typeface = h30Var.B;
            if (typeface != null) {
                h30Var.y.setTypeface(typeface);
            }
            h30Var.y.setVisibility(4);
            h30Var.y.setAccessibilityLiveRegion(1);
            int i = h30Var.z;
            h30Var.z = i;
            v6 v6Var2 = h30Var.y;
            if (v6Var2 != null) {
                v6Var2.setTextAppearance(i);
            }
            ColorStateList colorStateList = h30Var.A;
            h30Var.A = colorStateList;
            v6 v6Var3 = h30Var.y;
            if (v6Var3 != null && colorStateList != null) {
                v6Var3.setTextColor(colorStateList);
            }
            h30Var.a(h30Var.y, 1);
            h30Var.y.setAccessibilityDelegate(new g30(h30Var));
        } else {
            h30Var.c();
            int i2 = h30Var.n;
            if (i2 == 2) {
                h30Var.o = 0;
            }
            h30Var.i(i2, h30Var.o, h30Var.h(h30Var.y, ""));
            h30Var.g(h30Var.y, 1);
            h30Var.y = null;
            textInputLayout.r();
            textInputLayout.x();
        }
        h30Var.x = z;
    }

    public void setHelperTextTextAppearance(int i) {
        h30 h30Var = this.m;
        h30Var.z = i;
        v6 v6Var = h30Var.y;
        if (v6Var != null) {
            v6Var.setTextAppearance(i);
        }
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    public void setHintAnimationEnabled(boolean z) {
        this.A0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.F) {
            this.F = z;
            if (z) {
                CharSequence hint = this.g.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.G)) {
                        setHint(hint);
                    }
                    this.g.setHint((CharSequence) null);
                }
                this.H = true;
            } else {
                this.H = false;
                if (!TextUtils.isEmpty(this.G) && TextUtils.isEmpty(this.g.getHint())) {
                    this.g.setHint(this.G);
                }
                setHintInternal(null);
            }
            if (this.g != null) {
                t();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        hg hgVar = this.y0;
        TextInputLayout textInputLayout = hgVar.a;
        uy0 uy0Var = new uy0(textInputLayout.getContext(), i);
        ColorStateList colorStateList = uy0Var.j;
        if (colorStateList != null) {
            hgVar.k = colorStateList;
        }
        float f = uy0Var.k;
        if (f != 0.0f) {
            hgVar.i = f;
        }
        ColorStateList colorStateList2 = uy0Var.a;
        if (colorStateList2 != null) {
            hgVar.U = colorStateList2;
        }
        hgVar.S = uy0Var.e;
        hgVar.T = uy0Var.f;
        hgVar.R = uy0Var.g;
        hgVar.V = uy0Var.i;
        kc kcVar = hgVar.y;
        if (kcVar != null) {
            kcVar.i = true;
        }
        g81 g81Var = new g81(9, hgVar);
        uy0Var.a();
        hgVar.y = new kc(g81Var, uy0Var.n);
        uy0Var.c(textInputLayout.getContext(), hgVar.y);
        hgVar.h(false);
        this.m0 = hgVar.k;
        if (this.g != null) {
            u(false, false);
            t();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.m0 != colorStateList) {
            if (this.l0 == null) {
                hg hgVar = this.y0;
                if (hgVar.k != colorStateList) {
                    hgVar.k = colorStateList;
                    hgVar.h(false);
                }
            }
            this.m0 = colorStateList;
            if (this.g != null) {
                u(false, false);
            }
        }
    }

    public void setLengthCounter(az0 az0Var) {
        this.q = az0Var;
    }

    public void setMaxEms(int i) {
        this.j = i;
        EditText editText = this.g;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxEms(i);
    }

    public void setMaxWidth(int i) {
        this.l = i;
        EditText editText = this.g;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinEms(int i) {
        this.i = i;
        EditText editText = this.g;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinEms(i);
    }

    public void setMinWidth(int i) {
        this.k = i;
        EditText editText = this.g;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        hu huVar = this.f;
        huVar.j.setContentDescription(i != 0 ? huVar.getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        hu huVar = this.f;
        huVar.j.setImageDrawable(i != 0 ? wa.i(huVar.getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        hu huVar = this.f;
        if (z && huVar.l != 1) {
            huVar.g(1);
        } else if (z) {
            huVar.getClass();
        } else {
            huVar.g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        hu huVar = this.f;
        huVar.n = colorStateList;
        jc1.c(huVar.d, huVar.j, colorStateList, huVar.o);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        hu huVar = this.f;
        huVar.o = mode;
        jc1.c(huVar.d, huVar.j, huVar.n, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.w == null) {
            v6 v6Var = new v6(getContext(), null);
            this.w = v6Var;
            v6Var.setId(go.kiberportal.gojni.R.id.textinput_placeholder);
            this.w.setImportantForAccessibility(2);
            gv gvVarD = d();
            this.z = gvVarD;
            gvVarD.e = 67L;
            this.A = d();
            setPlaceholderTextAppearance(this.y);
            setPlaceholderTextColor(this.x);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.v) {
                setPlaceholderTextEnabled(true);
            }
            this.u = charSequence;
        }
        EditText editText = this.g;
        v(editText != null ? editText.getText() : null);
    }

    public void setPlaceholderTextAppearance(int i) {
        this.y = i;
        v6 v6Var = this.w;
        if (v6Var != null) {
            v6Var.setTextAppearance(i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.x != colorStateList) {
            this.x = colorStateList;
            v6 v6Var = this.w;
            if (v6Var == null || colorStateList == null) {
                return;
            }
            v6Var.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        gw0 gw0Var = this.e;
        gw0Var.getClass();
        gw0Var.f = TextUtils.isEmpty(charSequence) ? null : charSequence;
        gw0Var.e.setText(charSequence);
        gw0Var.e();
    }

    public void setPrefixTextAppearance(int i) {
        this.e.e.setTextAppearance(i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.e.e.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(hu0 hu0Var) {
        mb0 mb0Var = this.I;
        if (mb0Var == null || mb0Var.d.a == hu0Var) {
            return;
        }
        this.O = hu0Var;
        b();
    }

    public void setStartIconCheckable(boolean z) {
        this.e.g.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? wa.i(getContext(), i) : null);
    }

    public void setStartIconMinSize(int i) {
        gw0 gw0Var = this.e;
        if (i < 0) {
            gw0Var.getClass();
            s7.h("startIconSize cannot be less than 0");
        } else if (i != gw0Var.j) {
            gw0Var.j = i;
            CheckableImageButton checkableImageButton = gw0Var.g;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        gw0 gw0Var = this.e;
        CheckableImageButton checkableImageButton = gw0Var.g;
        View.OnLongClickListener onLongClickListener = gw0Var.l;
        checkableImageButton.setOnClickListener(onClickListener);
        jc1.i0(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        gw0 gw0Var = this.e;
        gw0Var.l = onLongClickListener;
        CheckableImageButton checkableImageButton = gw0Var.g;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        jc1.i0(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        gw0 gw0Var = this.e;
        gw0Var.k = scaleType;
        gw0Var.g.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        gw0 gw0Var = this.e;
        if (gw0Var.h != colorStateList) {
            gw0Var.h = colorStateList;
            jc1.c(gw0Var.d, gw0Var.g, colorStateList, gw0Var.i);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        gw0 gw0Var = this.e;
        if (gw0Var.i != mode) {
            gw0Var.i = mode;
            jc1.c(gw0Var.d, gw0Var.g, gw0Var.h, mode);
        }
    }

    public void setStartIconVisible(boolean z) {
        this.e.c(z);
    }

    public void setSuffixText(CharSequence charSequence) {
        hu huVar = this.f;
        huVar.getClass();
        huVar.s = TextUtils.isEmpty(charSequence) ? null : charSequence;
        huVar.t.setText(charSequence);
        huVar.n();
    }

    public void setSuffixTextAppearance(int i) {
        this.f.t.setTextAppearance(i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f.t.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(zy0 zy0Var) {
        EditText editText = this.g;
        if (editText != null) {
            w41.l(editText, zy0Var);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.e0) {
            this.e0 = typeface;
            this.y0.m(typeface);
            h30 h30Var = this.m;
            if (typeface != h30Var.B) {
                h30Var.B = typeface;
                v6 v6Var = h30Var.r;
                if (v6Var != null) {
                    v6Var.setTypeface(typeface);
                }
                v6 v6Var2 = h30Var.y;
                if (v6Var2 != null) {
                    v6Var2.setTypeface(typeface);
                }
            }
            v6 v6Var3 = this.r;
            if (v6Var3 != null) {
                v6Var3.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        if (this.R != 1) {
            FrameLayout frameLayout = this.d;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iC = c();
            if (iC != layoutParams.topMargin) {
                layoutParams.topMargin = iC;
                frameLayout.requestLayout();
            }
        }
    }

    public final void u(boolean z, boolean z2) {
        ColorStateList colorStateList;
        v6 v6Var;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.g;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.g;
        boolean z4 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.l0;
        hg hgVar = this.y0;
        if (colorStateList2 != null) {
            hgVar.i(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.l0;
            int colorForState = this.v0;
            if (colorStateList3 != null) {
                colorForState = colorStateList3.getColorForState(new int[]{-16842910}, colorForState);
            }
            hgVar.i(ColorStateList.valueOf(colorForState));
        } else if (m()) {
            v6 v6Var2 = this.m.r;
            hgVar.i(v6Var2 != null ? v6Var2.getTextColors() : null);
        } else if (this.p && (v6Var = this.r) != null) {
            hgVar.i(v6Var.getTextColors());
        } else if (z4 && (colorStateList = this.m0) != null && hgVar.k != colorStateList) {
            hgVar.k = colorStateList;
            hgVar.h(false);
        }
        hu huVar = this.f;
        gw0 gw0Var = this.e;
        if (z3 || !this.z0 || (isEnabled() && z4)) {
            if (z2 || this.x0) {
                ValueAnimator valueAnimator = this.B0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.B0.cancel();
                }
                if (z && this.A0) {
                    a(1.0f);
                } else {
                    hgVar.k(1.0f);
                }
                this.x0 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.g;
                v(editText3 != null ? editText3.getText() : null);
                gw0Var.m = false;
                gw0Var.e();
                huVar.u = false;
                huVar.n();
                return;
            }
            return;
        }
        if (z2 || !this.x0) {
            ValueAnimator valueAnimator2 = this.B0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.B0.cancel();
            }
            if (z && this.A0) {
                a(0.0f);
            } else {
                hgVar.k(0.0f);
            }
            if (e() && !((fm) this.I).A.q.isEmpty() && e()) {
                ((fm) this.I).n(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.x0 = true;
            v6 v6Var3 = this.w;
            if (v6Var3 != null && this.v) {
                v6Var3.setText((CharSequence) null);
                e11.a(this.d, this.A);
                this.w.setVisibility(4);
            }
            gw0Var.m = true;
            gw0Var.e();
            huVar.u = true;
            huVar.n();
        }
    }

    public final void v(Editable editable) {
        ((xy0) this.q).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.d;
        if (length != 0 || this.x0) {
            v6 v6Var = this.w;
            if (v6Var == null || !this.v) {
                return;
            }
            v6Var.setText((CharSequence) null);
            e11.a(frameLayout, this.A);
            this.w.setVisibility(4);
            return;
        }
        if (this.w == null || !this.v || TextUtils.isEmpty(this.u)) {
            return;
        }
        this.w.setText(this.u);
        e11.a(frameLayout, this.z);
        this.w.setVisibility(0);
        this.w.bringToFront();
        announceForAccessibility(this.u);
    }

    public final void w(boolean z, boolean z2) {
        int defaultColor = this.q0.getDefaultColor();
        int colorForState = this.q0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.q0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.W = colorForState2;
        } else if (z2) {
            this.W = colorForState;
        } else {
            this.W = defaultColor;
        }
    }

    public final void x() throws Resources.NotFoundException {
        v6 v6Var;
        EditText editText;
        EditText editText2;
        if (this.I == null || this.R == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.g) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.g) != null && editText.isHovered())) {
            z = true;
        }
        if (!isEnabled()) {
            this.W = this.v0;
        } else if (m()) {
            if (this.q0 != null) {
                w(z2, z);
            } else {
                this.W = getErrorCurrentTextColors();
            }
        } else if (!this.p || (v6Var = this.r) == null) {
            if (z2) {
                this.W = this.p0;
            } else if (z) {
                this.W = this.o0;
            } else {
                this.W = this.n0;
            }
        } else if (this.q0 != null) {
            w(z2, z);
        } else {
            this.W = v6Var.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            p();
        }
        hu huVar = this.f;
        TextInputLayout textInputLayout = huVar.d;
        CheckableImageButton checkableImageButton = huVar.j;
        TextInputLayout textInputLayout2 = huVar.d;
        huVar.l();
        jc1.g0(textInputLayout2, huVar.f, huVar.g);
        jc1.g0(textInputLayout2, checkableImageButton, huVar.n);
        if (huVar.b() instanceof ms) {
            if (!textInputLayout.m() || checkableImageButton.getDrawable() == null) {
                jc1.c(textInputLayout, checkableImageButton, huVar.n, huVar.o);
            } else {
                Drawable drawableMutate = checkableImageButton.getDrawable().mutate();
                sr.g(drawableMutate, textInputLayout.getErrorCurrentTextColors());
                checkableImageButton.setImageDrawable(drawableMutate);
            }
        }
        gw0 gw0Var = this.e;
        jc1.g0(gw0Var.d, gw0Var.g, gw0Var.h);
        if (this.R == 2) {
            int i = this.T;
            if (z2 && isEnabled()) {
                this.T = this.V;
            } else {
                this.T = this.U;
            }
            if (this.T != i && e() && !this.x0) {
                if (e()) {
                    ((fm) this.I).n(0.0f, 0.0f, 0.0f, 0.0f);
                }
                j();
            }
        }
        if (this.R == 1) {
            if (!isEnabled()) {
                this.a0 = this.s0;
            } else if (z && !z2) {
                this.a0 = this.u0;
            } else if (z2) {
                this.a0 = this.t0;
            } else {
                this.a0 = this.r0;
            }
        }
        b();
    }

    public void setHint(CharSequence charSequence) {
        if (this.F) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.e.g;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.e.b(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f.j.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f.j.setImageDrawable(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f.j;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f.i(drawable);
    }

    public void setEndIconDrawable(Drawable drawable) {
        hu huVar = this.f;
        TextInputLayout textInputLayout = huVar.d;
        CheckableImageButton checkableImageButton = huVar.j;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            jc1.c(textInputLayout, checkableImageButton, huVar.n, huVar.o);
            jc1.g0(textInputLayout, checkableImageButton, huVar.n);
        }
    }
}
