package defpackage;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import go.kiberportal.gojni.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class hu extends LinearLayout {
    public final TextInputLayout d;
    public final FrameLayout e;
    public final CheckableImageButton f;
    public ColorStateList g;
    public PorterDuff.Mode h;
    public View.OnLongClickListener i;
    public final CheckableImageButton j;
    public final gu k;
    public int l;
    public final LinkedHashSet m;
    public ColorStateList n;
    public PorterDuff.Mode o;
    public int p;
    public ImageView.ScaleType q;
    public View.OnLongClickListener r;
    public CharSequence s;
    public final v6 t;
    public boolean u;
    public EditText v;
    public final AccessibilityManager w;
    public ls x;
    public final eu y;

    public hu(TextInputLayout textInputLayout, ga1 ga1Var) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.l = 0;
        this.m = new LinkedHashSet();
        this.y = new eu(this);
        fu fuVar = new fu(this);
        this.w = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.d = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.e = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonA = a(this, layoutInflaterFrom, R.id.text_input_error_icon);
        this.f = checkableImageButtonA;
        CheckableImageButton checkableImageButtonA2 = a(frameLayout, layoutInflaterFrom, R.id.text_input_end_icon);
        this.j = checkableImageButtonA2;
        this.k = new gu(this, ga1Var);
        v6 v6Var = new v6(getContext(), null);
        this.t = v6Var;
        TypedArray typedArray = (TypedArray) ga1Var.b;
        if (typedArray.hasValue(38)) {
            this.g = c.s(getContext(), ga1Var, 38);
        }
        if (typedArray.hasValue(39)) {
            this.h = sn0.J(typedArray.getInt(39, -1), null);
        }
        if (typedArray.hasValue(37)) {
            i(ga1Var.o(37));
        }
        checkableImageButtonA.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap weakHashMap = w41.a;
        checkableImageButtonA.setImportantForAccessibility(2);
        checkableImageButtonA.setClickable(false);
        checkableImageButtonA.setPressable(false);
        checkableImageButtonA.setFocusable(false);
        if (!typedArray.hasValue(53)) {
            if (typedArray.hasValue(32)) {
                this.n = c.s(getContext(), ga1Var, 32);
            }
            if (typedArray.hasValue(33)) {
                this.o = sn0.J(typedArray.getInt(33, -1), null);
            }
        }
        int i = 1;
        if (typedArray.hasValue(30)) {
            g(typedArray.getInt(30, 0));
            if (typedArray.hasValue(27) && checkableImageButtonA2.getContentDescription() != (text = typedArray.getText(27))) {
                checkableImageButtonA2.setContentDescription(text);
            }
            checkableImageButtonA2.setCheckable(typedArray.getBoolean(26, true));
        } else if (typedArray.hasValue(53)) {
            if (typedArray.hasValue(54)) {
                this.n = c.s(getContext(), ga1Var, 54);
            }
            if (typedArray.hasValue(55)) {
                this.o = sn0.J(typedArray.getInt(55, -1), null);
            }
            g(typedArray.getBoolean(53, false) ? 1 : 0);
            CharSequence text2 = typedArray.getText(51);
            if (checkableImageButtonA2.getContentDescription() != text2) {
                checkableImageButtonA2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            s7.h("endIconSize cannot be less than 0");
            throw null;
        }
        if (dimensionPixelSize != this.p) {
            this.p = dimensionPixelSize;
            checkableImageButtonA2.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA2.setMinimumHeight(dimensionPixelSize);
            checkableImageButtonA.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(31)) {
            ImageView.ScaleType scaleTypeK = jc1.k(typedArray.getInt(31, -1));
            this.q = scaleTypeK;
            checkableImageButtonA2.setScaleType(scaleTypeK);
            checkableImageButtonA.setScaleType(scaleTypeK);
        }
        v6Var.setVisibility(8);
        v6Var.setId(R.id.textinput_suffix_text);
        v6Var.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        v6Var.setAccessibilityLiveRegion(1);
        v6Var.setTextAppearance(typedArray.getResourceId(72, 0));
        if (typedArray.hasValue(73)) {
            v6Var.setTextColor(ga1Var.n(73));
        }
        CharSequence text3 = typedArray.getText(71);
        this.s = TextUtils.isEmpty(text3) ? null : text3;
        v6Var.setText(text3);
        n();
        frameLayout.addView(checkableImageButtonA2);
        addView(v6Var);
        addView(frameLayout);
        addView(checkableImageButtonA);
        textInputLayout.h0.add(fuVar);
        if (textInputLayout.g != null) {
            fuVar.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new uc(i, this));
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i);
        if (c.B(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    public final iu b() {
        iu cmVar;
        int i = this.l;
        gu guVar = this.k;
        SparseArray sparseArray = (SparseArray) guVar.c;
        iu iuVar = (iu) sparseArray.get(i);
        if (iuVar != null) {
            return iuVar;
        }
        hu huVar = (hu) guVar.d;
        if (i != -1) {
            int i2 = 1;
            if (i == 0) {
                cmVar = new cm(huVar, i2);
            } else if (i == 1) {
                cmVar = new vg0(huVar, guVar.b);
            } else if (i == 2) {
                cmVar = new re(huVar);
            } else {
                if (i != 3) {
                    s7.h(c40.k("Invalid end icon mode: ", i));
                    return null;
                }
                cmVar = new ms(huVar);
            }
        } else {
            cmVar = new cm(huVar, 0);
        }
        sparseArray.append(i, cmVar);
        return cmVar;
    }

    public final int c() {
        int marginStart;
        if (d() || e()) {
            CheckableImageButton checkableImageButton = this.j;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        WeakHashMap weakHashMap = w41.a;
        return this.t.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    public final boolean d() {
        return this.e.getVisibility() == 0 && this.j.getVisibility() == 0;
    }

    public final boolean e() {
        return this.f.getVisibility() == 0;
    }

    public final void f(boolean z) {
        boolean z2;
        boolean zIsActivated;
        boolean z3;
        iu iuVarB = b();
        boolean zJ = iuVarB.j();
        CheckableImageButton checkableImageButton = this.j;
        boolean z4 = true;
        if (!zJ || (z3 = checkableImageButton.g) == iuVarB.k()) {
            z2 = false;
        } else {
            checkableImageButton.setChecked(!z3);
            z2 = true;
        }
        if (!(iuVarB instanceof ms) || (zIsActivated = checkableImageButton.isActivated()) == ((ms) iuVarB).l) {
            z4 = z2;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z || z4) {
            jc1.g0(this.d, checkableImageButton, this.n);
        }
    }

    public final void g(int i) {
        if (this.l == i) {
            return;
        }
        iu iuVarB = b();
        ls lsVar = this.x;
        AccessibilityManager accessibilityManager = this.w;
        if (lsVar != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(new n0(lsVar));
        }
        this.x = null;
        iuVarB.r();
        this.l = i;
        Iterator it = this.m.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            s7.m();
            return;
        }
        h(i != 0);
        iu iuVarB2 = b();
        int iD = this.k.a;
        if (iD == 0) {
            iD = iuVarB2.d();
        }
        Drawable drawableI = iD != 0 ? wa.i(getContext(), iD) : null;
        CheckableImageButton checkableImageButton = this.j;
        checkableImageButton.setImageDrawable(drawableI);
        TextInputLayout textInputLayout = this.d;
        if (drawableI != null) {
            jc1.c(textInputLayout, checkableImageButton, this.n, this.o);
            jc1.g0(textInputLayout, checkableImageButton, this.n);
        }
        int iC = iuVarB2.c();
        CharSequence text = iC != 0 ? getResources().getText(iC) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(iuVarB2.j());
        if (!iuVarB2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        iuVarB2.q();
        ls lsVarH = iuVarB2.h();
        this.x = lsVarH;
        if (lsVarH != null && accessibilityManager != null) {
            WeakHashMap weakHashMap = w41.a;
            if (isAttachedToWindow()) {
                accessibilityManager.addTouchExplorationStateChangeListener(new n0(this.x));
            }
        }
        View.OnClickListener onClickListenerF = iuVarB2.f();
        View.OnLongClickListener onLongClickListener = this.r;
        checkableImageButton.setOnClickListener(onClickListenerF);
        jc1.i0(checkableImageButton, onLongClickListener);
        EditText editText = this.v;
        if (editText != null) {
            iuVarB2.l(editText);
            j(iuVarB2);
        }
        jc1.c(textInputLayout, checkableImageButton, this.n, this.o);
        f(true);
    }

    public final void h(boolean z) {
        if (d() != z) {
            this.j.setVisibility(z ? 0 : 8);
            k();
            m();
            this.d.q();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f;
        checkableImageButton.setImageDrawable(drawable);
        l();
        jc1.c(this.d, checkableImageButton, this.g, this.h);
    }

    public final void j(iu iuVar) {
        if (this.v == null) {
            return;
        }
        if (iuVar.e() != null) {
            this.v.setOnFocusChangeListener(iuVar.e());
        }
        if (iuVar.g() != null) {
            this.j.setOnFocusChangeListener(iuVar.g());
        }
    }

    public final void k() {
        this.e.setVisibility((this.j.getVisibility() != 0 || e()) ? 8 : 0);
        setVisibility((d() || e() || !((this.s == null || this.u) ? 8 : false)) ? 0 : 8);
    }

    public final void l() {
        CheckableImageButton checkableImageButton = this.f;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.d;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.m.q && textInputLayout.m()) ? 0 : 8);
        k();
        m();
        if (this.l != 0) {
            return;
        }
        textInputLayout.q();
    }

    public final void m() {
        int paddingEnd;
        TextInputLayout textInputLayout = this.d;
        if (textInputLayout.g == null) {
            return;
        }
        if (d() || e()) {
            paddingEnd = 0;
        } else {
            EditText editText = textInputLayout.g;
            WeakHashMap weakHashMap = w41.a;
            paddingEnd = editText.getPaddingEnd();
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.g.getPaddingTop();
        int paddingBottom = textInputLayout.g.getPaddingBottom();
        WeakHashMap weakHashMap2 = w41.a;
        this.t.setPaddingRelative(dimensionPixelSize, paddingTop, paddingEnd, paddingBottom);
    }

    public final void n() {
        v6 v6Var = this.t;
        int visibility = v6Var.getVisibility();
        int i = (this.s == null || this.u) ? 8 : 0;
        if (visibility != i) {
            b().o(i == 0);
        }
        k();
        v6Var.setVisibility(i);
        this.d.q();
    }
}
