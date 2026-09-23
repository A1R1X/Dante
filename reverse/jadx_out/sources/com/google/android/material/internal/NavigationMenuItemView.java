package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import defpackage.ax;
import defpackage.c;
import defpackage.cq0;
import defpackage.iq0;
import defpackage.k60;
import defpackage.lc0;
import defpackage.sd;
import defpackage.sr;
import defpackage.w41;
import defpackage.xb0;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class NavigationMenuItemView extends ax implements lc0 {
    public static final int[] J = {R.attr.state_checked};
    public boolean A;
    public final boolean B;
    public final CheckedTextView C;
    public FrameLayout D;
    public xb0 E;
    public ColorStateList F;
    public boolean G;
    public Drawable H;
    public final sd I;
    public int y;
    public boolean z;

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.B = true;
        sd sdVar = new sd(3, this);
        this.I = sdVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(go.kiberportal.gojni.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(go.kiberportal.gojni.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(go.kiberportal.gojni.R.id.design_menu_item_text);
        this.C = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        w41.l(checkedTextView, sdVar);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.D == null) {
                this.D = (FrameLayout) ((ViewStub) findViewById(go.kiberportal.gojni.R.id.design_menu_item_action_area_stub)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.D.removeAllViews();
            this.D.addView(view);
        }
    }

    @Override // defpackage.lc0
    public final void c(xb0 xb0Var) {
        StateListDrawable stateListDrawable;
        this.E = xb0Var;
        int i = xb0Var.a;
        if (i > 0) {
            setId(i);
        }
        setVisibility(xb0Var.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(go.kiberportal.gojni.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(J, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap weakHashMap = w41.a;
            setBackground(stateListDrawable);
        }
        setCheckable(xb0Var.isCheckable());
        setChecked(xb0Var.isChecked());
        setEnabled(xb0Var.isEnabled());
        setTitle(xb0Var.e);
        setIcon(xb0Var.getIcon());
        setActionView(xb0Var.getActionView());
        setContentDescription(xb0Var.q);
        c.Q(this, xb0Var.r);
        xb0 xb0Var2 = this.E;
        CharSequence charSequence = xb0Var2.e;
        CheckedTextView checkedTextView = this.C;
        if (charSequence == null && xb0Var2.getIcon() == null && this.E.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.D;
            if (frameLayout != null) {
                k60 k60Var = (k60) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) k60Var).width = -1;
                this.D.setLayoutParams(k60Var);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.D;
        if (frameLayout2 != null) {
            k60 k60Var2 = (k60) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) k60Var2).width = -2;
            this.D.setLayoutParams(k60Var2);
        }
    }

    @Override // defpackage.lc0
    public xb0 getItemData() {
        return this.E;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        xb0 xb0Var = this.E;
        if (xb0Var != null && xb0Var.isCheckable() && this.E.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, J);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.A != z) {
            this.A = z;
            this.I.h(this.C, 2048);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        CheckedTextView checkedTextView = this.C;
        checkedTextView.setChecked(z);
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z && this.B) ? 1 : 0);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, getPaddingTop(), i, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.G) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                sr.h(drawable, this.F);
            }
            int i = this.y;
            drawable.setBounds(0, 0, i, i);
        } else if (this.z) {
            if (this.H == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = iq0.a;
                Drawable drawableA = cq0.a(resources, go.kiberportal.gojni.R.drawable.navigation_empty_icon, theme);
                this.H = drawableA;
                if (drawableA != null) {
                    int i2 = this.y;
                    drawableA.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.H;
        }
        this.C.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i) {
        this.C.setCompoundDrawablePadding(i);
    }

    public void setIconSize(int i) {
        this.y = i;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.F = colorStateList;
        this.G = colorStateList != null;
        xb0 xb0Var = this.E;
        if (xb0Var != null) {
            setIcon(xb0Var.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.C.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.z = z;
    }

    public void setTextAppearance(int i) {
        this.C.setTextAppearance(i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.C.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.C.setText(charSequence);
    }
}
