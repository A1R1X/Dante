package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.m1;
import defpackage.r3;
import defpackage.rk;
import defpackage.s7;
import defpackage.sn0;
import go.kiberportal.gojni.R;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends rk {
    public int b;
    public int c;
    public TimeInterpolator d;
    public TimeInterpolator e;
    public ViewPropertyAnimator h;
    public final LinkedHashSet a = new LinkedHashSet();
    public int f = 0;
    public int g = 2;

    public HideBottomViewOnScrollBehavior() {
    }

    @Override // defpackage.rk
    public boolean g(CoordinatorLayout coordinatorLayout, View view, int i) {
        this.f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.b = sn0.L(view.getContext(), R.attr.motionDurationLong2, 225);
        this.c = sn0.L(view.getContext(), R.attr.motionDurationMedium4, 175);
        this.d = sn0.M(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, r3.d);
        this.e = sn0.M(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, r3.c);
        return false;
    }

    @Override // defpackage.rk
    public final void k(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
        int i4 = 3;
        LinkedHashSet linkedHashSet = this.a;
        if (i > 0) {
            if (this.g == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.h;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.g = 1;
            Iterator it = linkedHashSet.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                s7.m();
                return;
            } else {
                this.h = view.animate().translationY(this.f).setInterpolator(this.e).setDuration(this.c).setListener(new m1(i4, this));
                return;
            }
        }
        if (i >= 0 || this.g == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.h;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            view.clearAnimation();
        }
        this.g = 2;
        Iterator it2 = linkedHashSet.iterator();
        if (it2.hasNext()) {
            it2.next().getClass();
            s7.m();
        } else {
            this.h = view.animate().translationY(0.0f).setInterpolator(this.d).setDuration(this.b).setListener(new m1(i4, this));
        }
    }

    @Override // defpackage.rk
    public boolean o(View view, int i, int i2) {
        return i == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
