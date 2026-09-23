package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import defpackage.a40;
import defpackage.ae;
import defpackage.be;
import defpackage.c;
import defpackage.ce;
import defpackage.de;
import defpackage.ee;
import defpackage.hb0;
import defpackage.hu0;
import defpackage.ja;
import defpackage.kn0;
import defpackage.l41;
import defpackage.n4;
import defpackage.s7;
import defpackage.sa;
import defpackage.su0;
import defpackage.tq0;
import defpackage.tr;
import defpackage.uy0;
import defpackage.vy0;
import defpackage.w41;
import defpackage.wa;
import defpackage.wy0;
import defpackage.yc0;
import defpackage.ym;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class Chip extends n4 implements su0, Checkable {
    public ee h;
    public InsetDrawable i;
    public RippleDrawable j;
    public View.OnClickListener k;
    public CompoundButton.OnCheckedChangeListener l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;
    public CharSequence t;
    public final de u;
    public boolean v;
    public final Rect w;
    public final RectF x;
    public final be y;
    public static final Rect z = new Rect();
    public static final int[] A = {R.attr.state_selected};
    public static final int[] B = {R.attr.state_checkable};

    public Chip(Context context, AttributeSet attributeSet) {
        yc0 yc0Var;
        int resourceId;
        int resourceId2;
        int resourceId3;
        super(ym.S(context, attributeSet, go.kiberportal.gojni.R.attr.chipStyle, go.kiberportal.gojni.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, go.kiberportal.gojni.R.attr.chipStyle);
        this.w = new Rect();
        this.x = new RectF();
        int i = 0;
        this.y = new be(i, this);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                s7.u("Please set left drawable using R.attr#chipIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                s7.u("Please set start drawable using R.attr#chipIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                s7.u("Please set end drawable using R.attr#closeIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                s7.u("Please set end drawable using R.attr#closeIcon.");
                throw null;
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                s7.u("Chip does not support multi-line text");
                throw null;
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        ee eeVar = new ee(context2, attributeSet);
        Context context3 = eeVar.h0;
        int[] iArr = kn0.c;
        TypedArray typedArrayW = a40.w(context3, attributeSet, iArr, go.kiberportal.gojni.R.attr.chipStyle, go.kiberportal.gojni.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        eeVar.H0 = typedArrayW.hasValue(37);
        Context context4 = eeVar.h0;
        ColorStateList colorStateListT = c.t(context4, typedArrayW, 24);
        if (eeVar.A != colorStateListT) {
            eeVar.A = colorStateListT;
            eeVar.onStateChange(eeVar.getState());
        }
        ColorStateList colorStateListT2 = c.t(context4, typedArrayW, 11);
        if (eeVar.B != colorStateListT2) {
            eeVar.B = colorStateListT2;
            eeVar.onStateChange(eeVar.getState());
        }
        float dimension = typedArrayW.getDimension(19, 0.0f);
        if (eeVar.C != dimension) {
            eeVar.C = dimension;
            eeVar.invalidateSelf();
            eeVar.u();
        }
        if (typedArrayW.hasValue(12)) {
            eeVar.A(typedArrayW.getDimension(12, 0.0f));
        }
        eeVar.F(c.t(context4, typedArrayW, 22));
        eeVar.G(typedArrayW.getDimension(23, 0.0f));
        eeVar.P(c.t(context4, typedArrayW, 36));
        String text = typedArrayW.getText(5);
        text = text == null ? "" : text;
        if (!TextUtils.equals(eeVar.H, text)) {
            eeVar.H = text;
            eeVar.n0.d = true;
            eeVar.invalidateSelf();
            eeVar.u();
        }
        uy0 uy0Var = (!typedArrayW.hasValue(0) || (resourceId3 = typedArrayW.getResourceId(0, 0)) == 0) ? null : new uy0(context4, resourceId3);
        uy0Var.k = typedArrayW.getDimension(1, uy0Var.k);
        eeVar.Q(uy0Var);
        int i2 = typedArrayW.getInt(3, 0);
        if (i2 != 1) {
            yc0Var = null;
            if (i2 == 2) {
                eeVar.E0 = TextUtils.TruncateAt.MIDDLE;
            } else if (i2 == 3) {
                eeVar.E0 = TextUtils.TruncateAt.END;
            }
        } else {
            yc0Var = null;
            eeVar.E0 = TextUtils.TruncateAt.START;
        }
        eeVar.E(typedArrayW.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            eeVar.E(typedArrayW.getBoolean(15, false));
        }
        eeVar.B(c.u(context4, typedArrayW, 14));
        if (typedArrayW.hasValue(17)) {
            eeVar.D(c.t(context4, typedArrayW, 17));
        }
        eeVar.C(typedArrayW.getDimension(16, -1.0f));
        eeVar.M(typedArrayW.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            eeVar.M(typedArrayW.getBoolean(26, false));
        }
        eeVar.H(c.u(context4, typedArrayW, 25));
        eeVar.L(c.t(context4, typedArrayW, 30));
        eeVar.J(typedArrayW.getDimension(28, 0.0f));
        eeVar.w(typedArrayW.getBoolean(6, false));
        eeVar.z(typedArrayW.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            eeVar.z(typedArrayW.getBoolean(8, false));
        }
        eeVar.x(c.u(context4, typedArrayW, 7));
        if (typedArrayW.hasValue(9)) {
            eeVar.y(c.t(context4, typedArrayW, 9));
        }
        eeVar.X = (!typedArrayW.hasValue(39) || (resourceId2 = typedArrayW.getResourceId(39, 0)) == 0) ? yc0Var : yc0.a(context4, resourceId2);
        eeVar.Y = (!typedArrayW.hasValue(33) || (resourceId = typedArrayW.getResourceId(33, 0)) == 0) ? yc0Var : yc0.a(context4, resourceId);
        float dimension2 = typedArrayW.getDimension(21, 0.0f);
        if (eeVar.Z != dimension2) {
            eeVar.Z = dimension2;
            eeVar.invalidateSelf();
            eeVar.u();
        }
        eeVar.O(typedArrayW.getDimension(35, 0.0f));
        eeVar.N(typedArrayW.getDimension(34, 0.0f));
        float dimension3 = typedArrayW.getDimension(41, 0.0f);
        if (eeVar.c0 != dimension3) {
            eeVar.c0 = dimension3;
            eeVar.invalidateSelf();
            eeVar.u();
        }
        float dimension4 = typedArrayW.getDimension(40, 0.0f);
        if (eeVar.d0 != dimension4) {
            eeVar.d0 = dimension4;
            eeVar.invalidateSelf();
            eeVar.u();
        }
        eeVar.K(typedArrayW.getDimension(29, 0.0f));
        eeVar.I(typedArrayW.getDimension(27, 0.0f));
        float dimension5 = typedArrayW.getDimension(13, 0.0f);
        if (eeVar.g0 != dimension5) {
            eeVar.g0 = dimension5;
            eeVar.invalidateSelf();
            eeVar.u();
        }
        eeVar.G0 = typedArrayW.getDimensionPixelSize(4, Integer.MAX_VALUE);
        typedArrayW.recycle();
        a40.f(context2, attributeSet, go.kiberportal.gojni.R.attr.chipStyle, go.kiberportal.gojni.R.style.Widget_MaterialComponents_Chip_Action);
        a40.g(context2, attributeSet, iArr, go.kiberportal.gojni.R.attr.chipStyle, go.kiberportal.gojni.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, go.kiberportal.gojni.R.attr.chipStyle, go.kiberportal.gojni.R.style.Widget_MaterialComponents_Chip_Action);
        this.q = typedArrayObtainStyledAttributes.getBoolean(32, false);
        this.s = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(20, (float) Math.ceil(TypedValue.applyDimension(1, 48.0f, getContext().getResources().getDisplayMetrics()))));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(eeVar);
        eeVar.i(l41.i(this));
        a40.f(context2, attributeSet, go.kiberportal.gojni.R.attr.chipStyle, go.kiberportal.gojni.R.style.Widget_MaterialComponents_Chip_Action);
        a40.g(context2, attributeSet, iArr, go.kiberportal.gojni.R.attr.chipStyle, go.kiberportal.gojni.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, go.kiberportal.gojni.R.attr.chipStyle, go.kiberportal.gojni.R.style.Widget_MaterialComponents_Chip_Action);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(37);
        typedArrayObtainStyledAttributes2.recycle();
        this.u = new de(this, this);
        d();
        if (!zHasValue) {
            setOutlineProvider(new ce(this));
        }
        setChecked(this.m);
        setText(eeVar.H);
        setEllipsize(eeVar.E0);
        g();
        if (!this.h.F0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        f();
        if (this.q) {
            setMinHeight(this.s);
        }
        this.r = getLayoutDirection();
        super.setOnCheckedChangeListener(new ae(this, i));
    }

    private RectF getCloseIconTouchBounds() {
        RectF rectF = this.x;
        rectF.setEmpty();
        if (c() && this.k != null) {
            ee eeVar = this.h;
            Rect bounds = eeVar.getBounds();
            rectF.setEmpty();
            if (eeVar.T()) {
                float f = eeVar.g0 + eeVar.f0 + eeVar.R + eeVar.e0 + eeVar.d0;
                if (tr.a(eeVar) == 0) {
                    float f2 = bounds.right;
                    rectF.right = f2;
                    rectF.left = f2 - f;
                } else {
                    float f3 = bounds.left;
                    rectF.left = f3;
                    rectF.right = f3 + f;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i = (int) closeIconTouchBounds.left;
        int i2 = (int) closeIconTouchBounds.top;
        int i3 = (int) closeIconTouchBounds.right;
        int i4 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.w;
        rect.set(i, i2, i3, i4);
        return rect;
    }

    private uy0 getTextAppearance() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.n0.f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z2) {
        if (this.o != z2) {
            this.o = z2;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z2) {
        if (this.n != z2) {
            this.n = z2;
            refreshDrawableState();
        }
    }

    public final void b(int i) {
        this.s = i;
        if (!this.q) {
            InsetDrawable insetDrawable = this.i;
            if (insetDrawable == null) {
                int[] iArr = tq0.a;
                e();
                return;
            } else {
                if (insetDrawable != null) {
                    this.i = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr2 = tq0.a;
                    e();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i - ((int) this.h.C));
        int iMax2 = Math.max(0, i - this.h.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.i;
            if (insetDrawable2 == null) {
                int[] iArr3 = tq0.a;
                e();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.i = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr4 = tq0.a;
                    e();
                    return;
                }
                return;
            }
        }
        int i2 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i3 = iMax > 0 ? iMax / 2 : 0;
        if (this.i != null) {
            Rect rect = new Rect();
            this.i.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                int[] iArr5 = tq0.a;
                e();
                return;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        this.i = new InsetDrawable((Drawable) this.h, i2, i3, i2, i3);
        int[] iArr6 = tq0.a;
        e();
    }

    public final boolean c() {
        ee eeVar = this.h;
        if (eeVar == null) {
            return false;
        }
        Drawable drawable = eeVar.O;
        if (drawable == null) {
            drawable = null;
        }
        return drawable != null;
    }

    public final void d() {
        ee eeVar;
        if (!c() || (eeVar = this.h) == null || !eeVar.N || this.k == null) {
            w41.l(this, null);
            this.v = false;
        } else {
            w41.l(this, this.u);
            this.v = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchHoverEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            boolean r0 = r7.v
            if (r0 != 0) goto L9
            boolean r7 = super.dispatchHoverEvent(r8)
            return r7
        L9:
            de r0 = r7.u
            android.view.accessibility.AccessibilityManager r1 = r0.h
            boolean r2 = r1.isEnabled()
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L6b
            boolean r1 = r1.isTouchExplorationEnabled()
            if (r1 != 0) goto L1c
            goto L6b
        L1c:
            int r1 = r8.getAction()
            r2 = 7
            r5 = 256(0x100, float:3.59E-43)
            r6 = 128(0x80, float:1.8E-43)
            if (r1 == r2) goto L42
            r2 = 9
            if (r1 == r2) goto L42
            r2 = 10
            if (r1 == r2) goto L30
            goto L6b
        L30:
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r2) goto L6b
            if (r1 != r2) goto L39
            goto L71
        L39:
            r0.m = r2
            r0.p(r2, r6)
            r0.p(r1, r5)
            return r4
        L42:
            float r7 = r8.getX()
            float r8 = r8.getY()
            com.google.android.material.chip.Chip r1 = r0.n
            boolean r2 = r1.c()
            if (r2 == 0) goto L5d
            android.graphics.RectF r1 = r1.getCloseIconTouchBounds()
            boolean r7 = r1.contains(r7, r8)
            if (r7 == 0) goto L5d
            r3 = r4
        L5d:
            int r7 = r0.m
            if (r7 != r3) goto L62
            goto L71
        L62:
            r0.m = r3
            r0.p(r3, r6)
            r0.p(r7, r5)
            return r4
        L6b:
            boolean r7 = super.dispatchHoverEvent(r8)
            if (r7 == 0) goto L72
        L71:
            return r4
        L72:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r10) {
        /*
            r9 = this;
            boolean r0 = r9.v
            if (r0 != 0) goto L9
            boolean r9 = super.dispatchKeyEvent(r10)
            return r9
        L9:
            de r0 = r9.u
            r0.getClass()
            int r1 = r10.getAction()
            r2 = 0
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = 1
            if (r1 == r4) goto L9d
            int r1 = r10.getKeyCode()
            r5 = 61
            r6 = 0
            if (r1 == r5) goto L87
            r5 = 66
            if (r1 == r5) goto L58
            switch(r1) {
                case 19: goto L2a;
                case 20: goto L2a;
                case 21: goto L2a;
                case 22: goto L2a;
                case 23: goto L58;
                default: goto L28;
            }
        L28:
            goto L9d
        L2a:
            boolean r7 = r10.hasNoModifiers()
            if (r7 == 0) goto L9d
            r7 = 19
            if (r1 == r7) goto L42
            r7 = 21
            if (r1 == r7) goto L3f
            r7 = 22
            if (r1 == r7) goto L44
            r5 = 130(0x82, float:1.82E-43)
            goto L44
        L3f:
            r5 = 17
            goto L44
        L42:
            r5 = 33
        L44:
            int r1 = r10.getRepeatCount()
            int r1 = r1 + r4
            r7 = r2
        L4a:
            if (r2 >= r1) goto L56
            boolean r8 = r0.m(r5, r6)
            if (r8 == 0) goto L56
            int r2 = r2 + 1
            r7 = r4
            goto L4a
        L56:
            r2 = r7
            goto L9d
        L58:
            boolean r1 = r10.hasNoModifiers()
            if (r1 == 0) goto L9d
            int r1 = r10.getRepeatCount()
            if (r1 != 0) goto L9d
            int r1 = r0.l
            if (r1 == r3) goto L85
            com.google.android.material.chip.Chip r5 = r0.n
            if (r1 != 0) goto L70
            r5.performClick()
            goto L85
        L70:
            if (r1 != r4) goto L85
            r5.playSoundEffect(r2)
            android.view.View$OnClickListener r1 = r5.k
            if (r1 == 0) goto L7c
            r1.onClick(r5)
        L7c:
            boolean r1 = r5.v
            if (r1 == 0) goto L85
            de r1 = r5.u
            r1.p(r4, r4)
        L85:
            r2 = r4
            goto L9d
        L87:
            boolean r1 = r10.hasNoModifiers()
            if (r1 == 0) goto L93
            r1 = 2
            boolean r2 = r0.m(r1, r6)
            goto L9d
        L93:
            boolean r1 = r10.hasModifiers(r4)
            if (r1 == 0) goto L9d
            boolean r2 = r0.m(r4, r6)
        L9d:
            if (r2 == 0) goto La4
            int r0 = r0.l
            if (r0 == r3) goto La4
            return r4
        La4:
            boolean r9 = super.dispatchKeyEvent(r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // defpackage.n4, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i;
        super.drawableStateChanged();
        ee eeVar = this.h;
        boolean zV = false;
        if (eeVar != null && ee.t(eeVar.O)) {
            ee eeVar2 = this.h;
            ?? IsEnabled = isEnabled();
            int i2 = IsEnabled;
            if (this.p) {
                i2 = IsEnabled + 1;
            }
            int i3 = i2;
            if (this.o) {
                i3 = i2 + 1;
            }
            int i4 = i3;
            if (this.n) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (isChecked()) {
                i5 = i4 + 1;
            }
            int[] iArr = new int[i5];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i = 1;
            } else {
                i = 0;
            }
            if (this.p) {
                iArr[i] = 16842908;
                i++;
            }
            if (this.o) {
                iArr[i] = 16843623;
                i++;
            }
            if (this.n) {
                iArr[i] = 16842919;
                i++;
            }
            if (isChecked()) {
                iArr[i] = 16842913;
            }
            if (!Arrays.equals(eeVar2.B0, iArr)) {
                eeVar2.B0 = iArr;
                if (eeVar2.T()) {
                    zV = eeVar2.v(eeVar2.getState(), iArr);
                }
            }
        }
        if (zV) {
            invalidate();
        }
    }

    public final void e() {
        this.j = new RippleDrawable(tq0.a(this.h.G), getBackgroundDrawable(), null);
        this.h.getClass();
        RippleDrawable rippleDrawable = this.j;
        WeakHashMap weakHashMap = w41.a;
        setBackground(rippleDrawable);
        f();
    }

    public final void f() {
        ee eeVar;
        if (TextUtils.isEmpty(getText()) || (eeVar = this.h) == null) {
            return;
        }
        int iQ = (int) (eeVar.q() + eeVar.g0 + eeVar.d0);
        ee eeVar2 = this.h;
        int iP = (int) (eeVar2.p() + eeVar2.Z + eeVar2.c0);
        if (this.i != null) {
            Rect rect = new Rect();
            this.i.getPadding(rect);
            iP += rect.left;
            iQ += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = w41.a;
        setPaddingRelative(iP, paddingTop, iQ, paddingBottom);
    }

    public final void g() {
        TextPaint paint = getPaint();
        ee eeVar = this.h;
        if (eeVar != null) {
            paint.drawableState = eeVar.getState();
        }
        uy0 textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.y);
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.t)) {
            return this.t;
        }
        ee eeVar = this.h;
        if (eeVar == null || !eeVar.T) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.i;
        return insetDrawable == null ? this.h : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.V;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.W;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.B;
        }
        return null;
    }

    public float getChipCornerRadius() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return Math.max(0.0f, eeVar.r());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.h;
    }

    public float getChipEndPadding() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.g0;
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        ee eeVar = this.h;
        if (eeVar == null || (drawable = eeVar.J) == null) {
            return null;
        }
        return drawable;
    }

    public float getChipIconSize() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.L;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.K;
        }
        return null;
    }

    public float getChipMinHeight() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.C;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.Z;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.E;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.F;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        Drawable drawable;
        ee eeVar = this.h;
        if (eeVar == null || (drawable = eeVar.O) == null) {
            return null;
        }
        return drawable;
    }

    public CharSequence getCloseIconContentDescription() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.S;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.f0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.R;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.e0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.Q;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.E0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.v) {
            de deVar = this.u;
            if (deVar.l == 1 || deVar.k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public yc0 getHideMotionSpec() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.Y;
        }
        return null;
    }

    public float getIconEndPadding() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.b0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.a0;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.G;
        }
        return null;
    }

    public hu0 getShapeAppearanceModel() {
        return this.h.d.a;
    }

    public yc0 getShowMotionSpec() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.X;
        }
        return null;
    }

    public float getTextEndPadding() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.d0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        ee eeVar = this.h;
        if (eeVar != null) {
            return eeVar.c0;
        }
        return 0.0f;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        wa.x(this, this.h);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, A);
        }
        ee eeVar = this.h;
        if (eeVar != null && eeVar.T) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, B);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z2, int i, Rect rect) {
        super.onFocusChanged(z2, i, rect);
        if (this.v) {
            de deVar = this.u;
            int i2 = deVar.l;
            if (i2 != Integer.MIN_VALUE) {
                deVar.j(i2);
            }
            if (z2) {
                deVar.m(i, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        ee eeVar = this.h;
        accessibilityNodeInfo.setCheckable(eeVar != null && eeVar.T);
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.r != i) {
            this.r = i;
            f();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0 != 3) goto L28;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L4a
            if (r0 == r2) goto L2c
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L45
            goto L50
        L21:
            boolean r0 = r5.n
            if (r0 == 0) goto L50
            if (r1 != 0) goto L2a
            r5.setCloseIconPressed(r3)
        L2a:
            r0 = r2
            goto L51
        L2c:
            boolean r0 = r5.n
            if (r0 == 0) goto L45
            r5.playSoundEffect(r3)
            android.view.View$OnClickListener r0 = r5.k
            if (r0 == 0) goto L3a
            r0.onClick(r5)
        L3a:
            boolean r0 = r5.v
            if (r0 == 0) goto L43
            de r0 = r5.u
            r0.p(r2, r2)
        L43:
            r0 = r2
            goto L46
        L45:
            r0 = r3
        L46:
            r5.setCloseIconPressed(r3)
            goto L51
        L4a:
            if (r1 == 0) goto L50
            r5.setCloseIconPressed(r2)
            goto L2a
        L50:
            r0 = r3
        L51:
            if (r0 != 0) goto L5b
            boolean r5 = super.onTouchEvent(r6)
            if (r5 == 0) goto L5a
            goto L5b
        L5a:
            return r3
        L5b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.t = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.j) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // defpackage.n4, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.j) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // defpackage.n4, android.view.View
    public void setBackgroundResource(int i) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z2) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.w(z2);
        }
    }

    public void setCheckableResource(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.w(eeVar.h0.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z2) {
        ee eeVar = this.h;
        if (eeVar == null) {
            this.m = z2;
        } else if (eeVar.T) {
            super.setChecked(z2);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.x(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z2) {
        setCheckedIconVisible(z2);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.x(wa.i(eeVar.h0, i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.y(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.y(ym.r(eeVar.h0, i));
        }
    }

    public void setCheckedIconVisible(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.z(eeVar.h0.getResources().getBoolean(i));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        ee eeVar = this.h;
        if (eeVar == null || eeVar.B == colorStateList) {
            return;
        }
        eeVar.B = colorStateList;
        eeVar.onStateChange(eeVar.getState());
    }

    public void setChipBackgroundColorResource(int i) {
        ColorStateList colorStateListR;
        ee eeVar = this.h;
        if (eeVar == null || eeVar.B == (colorStateListR = ym.r(eeVar.h0, i))) {
            return;
        }
        eeVar.B = colorStateListR;
        eeVar.onStateChange(eeVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.A(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.A(eeVar.h0.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(ee eeVar) {
        ee eeVar2 = this.h;
        if (eeVar2 != eeVar) {
            if (eeVar2 != null) {
                eeVar2.D0 = new WeakReference(null);
            }
            this.h = eeVar;
            eeVar.F0 = false;
            eeVar.D0 = new WeakReference(this);
            b(this.s);
        }
    }

    public void setChipEndPadding(float f) {
        ee eeVar = this.h;
        if (eeVar == null || eeVar.g0 == f) {
            return;
        }
        eeVar.g0 = f;
        eeVar.invalidateSelf();
        eeVar.u();
    }

    public void setChipEndPaddingResource(int i) throws Resources.NotFoundException {
        ee eeVar = this.h;
        if (eeVar != null) {
            float dimension = eeVar.h0.getResources().getDimension(i);
            if (eeVar.g0 != dimension) {
                eeVar.g0 = dimension;
                eeVar.invalidateSelf();
                eeVar.u();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.B(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z2) {
        setChipIconVisible(z2);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.B(wa.i(eeVar.h0, i));
        }
    }

    public void setChipIconSize(float f) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.C(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.C(eeVar.h0.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.D(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.D(ym.r(eeVar.h0, i));
        }
    }

    public void setChipIconVisible(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.E(eeVar.h0.getResources().getBoolean(i));
        }
    }

    public void setChipMinHeight(float f) {
        ee eeVar = this.h;
        if (eeVar == null || eeVar.C == f) {
            return;
        }
        eeVar.C = f;
        eeVar.invalidateSelf();
        eeVar.u();
    }

    public void setChipMinHeightResource(int i) throws Resources.NotFoundException {
        ee eeVar = this.h;
        if (eeVar != null) {
            float dimension = eeVar.h0.getResources().getDimension(i);
            if (eeVar.C != dimension) {
                eeVar.C = dimension;
                eeVar.invalidateSelf();
                eeVar.u();
            }
        }
    }

    public void setChipStartPadding(float f) {
        ee eeVar = this.h;
        if (eeVar == null || eeVar.Z == f) {
            return;
        }
        eeVar.Z = f;
        eeVar.invalidateSelf();
        eeVar.u();
    }

    public void setChipStartPaddingResource(int i) throws Resources.NotFoundException {
        ee eeVar = this.h;
        if (eeVar != null) {
            float dimension = eeVar.h0.getResources().getDimension(i);
            if (eeVar.Z != dimension) {
                eeVar.Z = dimension;
                eeVar.invalidateSelf();
                eeVar.u();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.F(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.F(ym.r(eeVar.h0, i));
        }
    }

    public void setChipStrokeWidth(float f) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.G(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.G(eeVar.h0.getResources().getDimension(i));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.H(drawable);
        }
        d();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        ee eeVar = this.h;
        if (eeVar == null || eeVar.S == charSequence) {
            return;
        }
        String str = ja.b;
        ja jaVar = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? ja.e : ja.d;
        jaVar.getClass();
        sa saVar = vy0.a;
        eeVar.S = jaVar.c(charSequence);
        eeVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z2) {
        setCloseIconVisible(z2);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.I(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.I(eeVar.h0.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.H(wa.i(eeVar.h0, i));
        }
        d();
    }

    public void setCloseIconSize(float f) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.J(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.J(eeVar.h0.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.K(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.K(eeVar.h0.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.L(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.L(ym.r(eeVar.h0, i));
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    @Override // defpackage.n4, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            s7.u("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            s7.u("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // defpackage.n4, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            s7.u("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else {
            s7.u("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            s7.u("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            s7.u("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            s7.u("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            s7.u("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.i(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.h == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            s7.u("Text within a chip are not allowed to scroll.");
            return;
        }
        super.setEllipsize(truncateAt);
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.E0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z2) {
        this.q = z2;
        b(this.s);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(yc0 yc0Var) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.Y = yc0Var;
        }
    }

    public void setHideMotionSpecResource(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.Y = yc0.a(eeVar.h0, i);
        }
    }

    public void setIconEndPadding(float f) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.N(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.N(eeVar.h0.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.O(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.O(eeVar.h0.getResources().getDimension(i));
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.h == null) {
            return;
        }
        super.setLayoutDirection(i);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i <= 1) {
            super.setLines(i);
        } else {
            s7.u("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i <= 1) {
            super.setMaxLines(i);
        } else {
            s7.u("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.G0 = i;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i <= 1) {
            super.setMinLines(i);
        } else {
            s7.u("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.l = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.k = onClickListener;
        d();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.P(colorStateList);
        }
        this.h.getClass();
        e();
    }

    public void setRippleColorResource(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.P(ym.r(eeVar.h0, i));
            this.h.getClass();
            e();
        }
    }

    @Override // defpackage.su0
    public void setShapeAppearanceModel(hu0 hu0Var) {
        this.h.setShapeAppearanceModel(hu0Var);
    }

    public void setShowMotionSpec(yc0 yc0Var) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.X = yc0Var;
        }
    }

    public void setShowMotionSpecResource(int i) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.X = yc0.a(eeVar.h0, i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z2) {
        if (z2) {
            super.setSingleLine(z2);
        } else {
            s7.u("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        ee eeVar = this.h;
        if (eeVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(eeVar.F0 ? null : charSequence, bufferType);
        ee eeVar2 = this.h;
        if (eeVar2 == null || TextUtils.equals(eeVar2.H, charSequence)) {
            return;
        }
        eeVar2.H = charSequence;
        eeVar2.n0.d = true;
        eeVar2.invalidateSelf();
        eeVar2.u();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.Q(new uy0(eeVar.h0, i));
        }
        g();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        ee eeVar = this.h;
        if (eeVar == null || eeVar.d0 == f) {
            return;
        }
        eeVar.d0 = f;
        eeVar.invalidateSelf();
        eeVar.u();
    }

    public void setTextEndPaddingResource(int i) throws Resources.NotFoundException {
        ee eeVar = this.h;
        if (eeVar != null) {
            float dimension = eeVar.h0.getResources().getDimension(i);
            if (eeVar.d0 != dimension) {
                eeVar.d0 = dimension;
                eeVar.invalidateSelf();
                eeVar.u();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        ee eeVar = this.h;
        if (eeVar != null) {
            float fApplyDimension = TypedValue.applyDimension(i, f, getResources().getDisplayMetrics());
            wy0 wy0Var = eeVar.n0;
            uy0 uy0Var = wy0Var.f;
            if (uy0Var != null) {
                uy0Var.k = fApplyDimension;
                wy0Var.a.setTextSize(fApplyDimension);
                eeVar.u();
                eeVar.invalidateSelf();
            }
        }
        g();
    }

    public void setTextStartPadding(float f) {
        ee eeVar = this.h;
        if (eeVar == null || eeVar.c0 == f) {
            return;
        }
        eeVar.c0 = f;
        eeVar.invalidateSelf();
        eeVar.u();
    }

    public void setTextStartPaddingResource(int i) throws Resources.NotFoundException {
        ee eeVar = this.h;
        if (eeVar != null) {
            float dimension = eeVar.h0.getResources().getDimension(i);
            if (eeVar.c0 != dimension) {
                eeVar.c0 = dimension;
                eeVar.invalidateSelf();
                eeVar.u();
            }
        }
    }

    public void setCloseIconVisible(boolean z2) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.M(z2);
        }
        d();
    }

    public void setCheckedIconVisible(boolean z2) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.z(z2);
        }
    }

    public void setChipIconVisible(boolean z2) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.E(z2);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            s7.u("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            s7.u("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            s7.u("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            s7.u("Please set right drawable using R.attr#closeIcon.");
        }
    }

    public void setTextAppearance(uy0 uy0Var) {
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.Q(uy0Var);
        }
        g();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        ee eeVar = this.h;
        if (eeVar != null) {
            eeVar.Q(new uy0(eeVar.h0, i));
        }
        g();
    }

    public void setInternalOnCheckedChangeListener(hb0 hb0Var) {
    }
}
