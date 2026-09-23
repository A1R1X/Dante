package com.google.android.material.sidesheet;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;
import defpackage.b51;
import defpackage.c;
import defpackage.gg0;
import defpackage.gu0;
import defpackage.hu0;
import defpackage.j1;
import defpackage.k;
import defpackage.kn0;
import defpackage.l41;
import defpackage.mb0;
import defpackage.rk;
import defpackage.s7;
import defpackage.sn0;
import defpackage.ta;
import defpackage.u0;
import defpackage.uk;
import defpackage.v50;
import defpackage.va;
import defpackage.w41;
import defpackage.wg0;
import defpackage.yu0;
import defpackage.z30;
import go.kiberportal.gojni.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends rk {
    public z30 a;
    public final mb0 b;
    public final ColorStateList c;
    public final hu0 d;
    public final va e;
    public final float f;
    public final boolean g;
    public int h;
    public b51 i;
    public boolean j;
    public final float k;
    public int l;
    public int m;
    public int n;
    public int o;
    public WeakReference p;
    public WeakReference q;
    public final int r;
    public VelocityTracker s;
    public int t;
    public final LinkedHashSet u;
    public final ta v;

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        this.e = new va(this);
        this.g = true;
        this.h = 5;
        this.k = 0.1f;
        this.r = -1;
        this.u = new LinkedHashSet();
        this.v = new ta(this, 1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kn0.w);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.c = c.t(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.d = hu0.b(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).a();
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, -1);
            this.r = resourceId;
            WeakReference weakReference = this.q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.q = null;
            WeakReference weakReference2 = this.p;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap weakHashMap = w41.a;
                    if (view.isLaidOut()) {
                        view.requestLayout();
                    }
                }
            }
        }
        hu0 hu0Var = this.d;
        if (hu0Var != null) {
            mb0 mb0Var = new mb0(hu0Var);
            this.b = mb0Var;
            mb0Var.h(context);
            ColorStateList colorStateList = this.c;
            if (colorStateList != null) {
                this.b.j(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.b.setTint(typedValue.data);
            }
        }
        this.f = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.g = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // defpackage.rk
    public final void c(uk ukVar) {
        this.p = null;
        this.i = null;
    }

    @Override // defpackage.rk
    public final void e() {
        this.p = null;
        this.i = null;
    }

    @Override // defpackage.rk
    public final boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        b51 b51Var;
        VelocityTracker velocityTracker;
        if ((!view.isShown() && w41.d(view) == null) || !this.g) {
            this.j = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.s) != null) {
            velocityTracker.recycle();
            this.s = null;
        }
        if (this.s == null) {
            this.s = VelocityTracker.obtain();
        }
        this.s.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.t = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.j) {
            this.j = false;
            return false;
        }
        return (this.j || (b51Var = this.i) == null || !b51Var.p(motionEvent)) ? false : true;
    }

    @Override // defpackage.rk
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i) throws Resources.NotFoundException {
        View view2;
        View view3;
        int iB;
        int i2;
        View viewFindViewById;
        WeakHashMap weakHashMap = w41.a;
        int i3 = 1;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        WeakReference weakReference = this.p;
        mb0 mb0Var = this.b;
        int i4 = 0;
        if (weakReference == null) {
            this.p = new WeakReference(view);
            Context context = view.getContext();
            sn0.M(context, R.attr.motionEasingStandardDecelerateInterpolator, wg0.b(0.0f, 0.0f, 0.0f, 1.0f));
            sn0.L(context, R.attr.motionDurationMedium2, 300);
            sn0.L(context, R.attr.motionDurationShort3, 150);
            sn0.L(context, R.attr.motionDurationShort2, 100);
            Resources resources = view.getResources();
            resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
            resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
            resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
            if (mb0Var != null) {
                view.setBackground(mb0Var);
                float fI = this.f;
                if (fI == -1.0f) {
                    fI = l41.i(view);
                }
                mb0Var.i(fI);
            } else {
                ColorStateList colorStateList = this.c;
                if (colorStateList != null) {
                    l41.q(view, colorStateList);
                }
            }
            int i5 = this.h == 5 ? 4 : 0;
            if (view.getVisibility() != i5) {
                view.setVisibility(i5);
            }
            u();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            if (w41.d(view) == null) {
                w41.m(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i6 = Gravity.getAbsoluteGravity(((uk) view.getLayoutParams()).c, i) == 3 ? 1 : 0;
        z30 z30Var = this.a;
        if (z30Var == null || z30Var.E() != i6) {
            uk ukVar = null;
            hu0 hu0Var = this.d;
            if (i6 == 0) {
                this.a = new v50(this, i3);
                if (hu0Var != null) {
                    WeakReference weakReference2 = this.p;
                    if (weakReference2 != null && (view3 = (View) weakReference2.get()) != null && (view3.getLayoutParams() instanceof uk)) {
                        ukVar = (uk) view3.getLayoutParams();
                    }
                    if (ukVar == null || ((ViewGroup.MarginLayoutParams) ukVar).rightMargin <= 0) {
                        gu0 gu0VarE = hu0Var.e();
                        gu0VarE.f = new k(0.0f);
                        gu0VarE.g = new k(0.0f);
                        hu0 hu0VarA = gu0VarE.a();
                        if (mb0Var != null) {
                            mb0Var.setShapeAppearanceModel(hu0VarA);
                        }
                    }
                }
            } else {
                if (i6 != 1) {
                    s7.h(gg0.b(i6, "Invalid sheet edge position value: ", ". Must be 0 or 1."));
                    return false;
                }
                this.a = new v50(this, i4);
                if (hu0Var != null) {
                    WeakReference weakReference3 = this.p;
                    if (weakReference3 != null && (view2 = (View) weakReference3.get()) != null && (view2.getLayoutParams() instanceof uk)) {
                        ukVar = (uk) view2.getLayoutParams();
                    }
                    if (ukVar == null || ((ViewGroup.MarginLayoutParams) ukVar).leftMargin <= 0) {
                        gu0 gu0VarE2 = hu0Var.e();
                        gu0VarE2.e = new k(0.0f);
                        gu0VarE2.h = new k(0.0f);
                        hu0 hu0VarA2 = gu0VarE2.a();
                        if (mb0Var != null) {
                            mb0Var.setShapeAppearanceModel(hu0VarA2);
                        }
                    }
                }
            }
        }
        if (this.i == null) {
            this.i = new b51(coordinatorLayout.getContext(), coordinatorLayout, this.v);
        }
        int iB2 = this.a.B(view);
        coordinatorLayout.q(view, i);
        this.m = coordinatorLayout.getWidth();
        this.n = this.a.C(coordinatorLayout);
        this.l = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.o = marginLayoutParams != null ? this.a.d(marginLayoutParams) : 0;
        int i7 = this.h;
        if (i7 == 1 || i7 == 2) {
            iB = iB2 - this.a.B(view);
        } else if (i7 == 3) {
            iB = 0;
        } else {
            if (i7 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.h);
            }
            iB = this.a.y();
        }
        view.offsetLeftAndRight(iB);
        if (this.q == null && (i2 = this.r) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i2)) != null) {
            this.q = new WeakReference(viewFindViewById);
        }
        Iterator it = this.u.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                s7.m();
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.rk
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // defpackage.rk
    public final void m(View view, Parcelable parcelable) {
        int i = ((yu0) parcelable).f;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.h = i;
    }

    @Override // defpackage.rk
    public final Parcelable n(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new yu0(this);
    }

    @Override // defpackage.rk
    public final boolean q(View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.h == 1 && actionMasked == 0) {
            return true;
        }
        if (s()) {
            this.i.j(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.s) != null) {
            velocityTracker.recycle();
            this.s = null;
        }
        if (this.s == null) {
            this.s = VelocityTracker.obtain();
        }
        this.s.addMovement(motionEvent);
        if (s() && actionMasked == 2 && !this.j && s()) {
            float fAbs = Math.abs(this.t - motionEvent.getX());
            b51 b51Var = this.i;
            if (fAbs > b51Var.b) {
                b51Var.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.j;
    }

    public final void r(int i) {
        View view;
        if (this.h == i) {
            return;
        }
        this.h = i;
        WeakReference weakReference = this.p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i2 = this.h == 5 ? 4 : 0;
        if (view.getVisibility() != i2) {
            view.setVisibility(i2);
        }
        Iterator it = this.u.iterator();
        if (!it.hasNext()) {
            u();
        } else {
            it.next().getClass();
            s7.m();
        }
    }

    public final boolean s() {
        if (this.i != null) {
            return this.g || this.h == 1;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r1.o(r0, r3.getTop()) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        r(2);
        r2.e.a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t(android.view.View r3, int r4, boolean r5) {
        /*
            r2 = this;
            r0 = 3
            if (r4 == r0) goto L17
            r0 = 5
            if (r4 != r0) goto Ld
            z30 r0 = r2.a
            int r0 = r0.y()
            goto L1d
        Ld:
            java.lang.String r2 = "Invalid state to get outer edge offset: "
            java.lang.String r2 = defpackage.c40.k(r2, r4)
            defpackage.s7.h(r2)
            return
        L17:
            z30 r0 = r2.a
            int r0 = r0.v()
        L1d:
            b51 r1 = r2.i
            if (r1 == 0) goto L55
            if (r5 == 0) goto L2e
            int r3 = r3.getTop()
            boolean r3 = r1.o(r0, r3)
            if (r3 == 0) goto L55
            goto L4b
        L2e:
            int r5 = r3.getTop()
            r1.r = r3
            r3 = -1
            r1.c = r3
            r3 = 0
            boolean r3 = r1.h(r0, r5, r3, r3)
            if (r3 != 0) goto L49
            int r5 = r1.a
            if (r5 != 0) goto L49
            android.view.View r5 = r1.r
            if (r5 == 0) goto L49
            r5 = 0
            r1.r = r5
        L49:
            if (r3 == 0) goto L55
        L4b:
            r3 = 2
            r2.r(r3)
            va r2 = r2.e
            r2.a(r4)
            return
        L55:
            r2.r(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.sidesheet.SideSheetBehavior.t(android.view.View, int, boolean):void");
    }

    public final void u() {
        View view;
        WeakReference weakReference = this.p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        w41.i(view, 262144);
        w41.g(view, 0);
        w41.i(view, 1048576);
        w41.g(view, 0);
        final int i = 5;
        if (this.h != 5) {
            w41.j(view, u0.j, new j1() { // from class: xu0
                @Override // defpackage.j1
                public final boolean a(View view2) {
                    int i2 = i;
                    int i3 = 1;
                    if (i2 == 1 || i2 == 2) {
                        throw new IllegalArgumentException(gg0.i(new StringBuilder("STATE_"), i2 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
                    }
                    SideSheetBehavior sideSheetBehavior = this.d;
                    WeakReference weakReference2 = sideSheetBehavior.p;
                    if (weakReference2 == null || weakReference2.get() == null) {
                        sideSheetBehavior.r(i2);
                        return true;
                    }
                    View view3 = (View) sideSheetBehavior.p.get();
                    gq0 gq0Var = new gq0(i2, i3, sideSheetBehavior);
                    ViewParent parent = view3.getParent();
                    if (parent != null && parent.isLayoutRequested()) {
                        WeakHashMap weakHashMap = w41.a;
                        if (view3.isAttachedToWindow()) {
                            view3.post(gq0Var);
                            return true;
                        }
                    }
                    gq0Var.run();
                    return true;
                }
            });
        }
        final int i2 = 3;
        if (this.h != 3) {
            w41.j(view, u0.h, new j1() { // from class: xu0
                @Override // defpackage.j1
                public final boolean a(View view2) {
                    int i22 = i2;
                    int i3 = 1;
                    if (i22 == 1 || i22 == 2) {
                        throw new IllegalArgumentException(gg0.i(new StringBuilder("STATE_"), i22 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
                    }
                    SideSheetBehavior sideSheetBehavior = this.d;
                    WeakReference weakReference2 = sideSheetBehavior.p;
                    if (weakReference2 == null || weakReference2.get() == null) {
                        sideSheetBehavior.r(i22);
                        return true;
                    }
                    View view3 = (View) sideSheetBehavior.p.get();
                    gq0 gq0Var = new gq0(i22, i3, sideSheetBehavior);
                    ViewParent parent = view3.getParent();
                    if (parent != null && parent.isLayoutRequested()) {
                        WeakHashMap weakHashMap = w41.a;
                        if (view3.isAttachedToWindow()) {
                            view3.post(gq0Var);
                            return true;
                        }
                    }
                    gq0Var.run();
                    return true;
                }
            });
        }
    }

    public SideSheetBehavior() {
        this.e = new va(this);
        this.g = true;
        this.h = 5;
        this.k = 0.1f;
        this.r = -1;
        this.u = new LinkedHashSet();
        this.v = new ta(this, 1);
    }
}
