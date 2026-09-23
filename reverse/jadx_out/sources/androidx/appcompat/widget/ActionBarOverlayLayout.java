package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import defpackage.an;
import defpackage.c01;
import defpackage.e91;
import defpackage.f91;
import defpackage.g91;
import defpackage.h01;
import defpackage.h91;
import defpackage.j41;
import defpackage.jc0;
import defpackage.kd0;
import defpackage.l41;
import defpackage.ld0;
import defpackage.m1;
import defpackage.m51;
import defpackage.mb1;
import defpackage.n1;
import defpackage.n91;
import defpackage.o1;
import defpackage.p1;
import defpackage.q1;
import defpackage.q91;
import defpackage.s7;
import defpackage.t30;
import defpackage.tb0;
import defpackage.v81;
import defpackage.w41;
import defpackage.wa;
import defpackage.y1;
import go.kiberportal.gojni.R;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements kd0, ld0 {
    public static final int[] F = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public static final q91 G;
    public static final Rect H;
    public final m1 A;
    public final n1 B;
    public final n1 C;
    public final mb1 D;
    public final q1 E;
    public int d;
    public int e;
    public ContentFrameLayout f;
    public ActionBarContainer g;
    public an h;
    public Drawable i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public int n;
    public int o;
    public final Rect p;
    public final Rect q;
    public final Rect r;
    public final Rect s;
    public q91 t;
    public q91 u;
    public q91 v;
    public q91 w;
    public o1 x;
    public OverScroller y;
    public ViewPropertyAnimator z;

    static {
        int i = Build.VERSION.SDK_INT;
        h91 g91Var = i >= 30 ? new g91() : i >= 29 ? new f91() : new e91();
        g91Var.g(t30.b(0, 1, 0, 1));
        G = g91Var.b();
        H = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = 0;
        this.p = new Rect();
        this.q = new Rect();
        this.r = new Rect();
        this.s = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        q91 q91Var = q91.b;
        this.t = q91Var;
        this.u = q91Var;
        this.v = q91Var;
        this.w = q91Var;
        this.A = new m1(0, this);
        this.B = new n1(this, 0);
        this.C = new n1(this, 1);
        i(context);
        this.D = new mb1();
        q1 q1Var = new q1(context);
        q1Var.setWillNotDraw(true);
        this.E = q1Var;
        addView(q1Var);
    }

    public static boolean g(View view, Rect rect, boolean z) {
        boolean z2;
        p1 p1Var = (p1) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) p1Var).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) p1Var).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) p1Var).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) p1Var).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) p1Var).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) p1Var).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) p1Var).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) p1Var).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    @Override // defpackage.kd0
    public final void a(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // defpackage.kd0
    public final void b(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof p1;
    }

    @Override // defpackage.ld0
    public final void d(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        e(view, i, i2, i3, i4, i5);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.i != null) {
            if (this.g.getVisibility() == 0) {
                translationY = (int) (this.g.getTranslationY() + this.g.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.i.setBounds(0, translationY, getWidth(), this.i.getIntrinsicHeight() + translationY);
            this.i.draw(canvas);
        }
    }

    @Override // defpackage.kd0
    public final void e(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // defpackage.kd0
    public final boolean f(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new p1(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new p1(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.g;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        mb1 mb1Var = this.D;
        return mb1Var.e | mb1Var.d;
    }

    public CharSequence getTitle() {
        k();
        return ((h01) this.h).a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.B);
        removeCallbacks(this.C);
        ViewPropertyAnimator viewPropertyAnimator = this.z;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(F);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.i = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.y = new OverScroller(context);
    }

    public final void j(int i) {
        k();
        if (i == 2) {
            ((h01) this.h).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((h01) this.h).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final void k() {
        an wrapper;
        if (this.f == null) {
            this.f = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.g = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof an) {
                wrapper = (an) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    s7.q("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                    return;
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.h = wrapper;
        }
    }

    public final void l(Menu menu, jc0 jc0Var) {
        k();
        h01 h01Var = (h01) this.h;
        Toolbar toolbar = h01Var.a;
        if (h01Var.m == null) {
            h01Var.m = new y1(toolbar.getContext());
        }
        y1 y1Var = h01Var.m;
        y1Var.h = jc0Var;
        tb0 tb0Var = (tb0) menu;
        if (tb0Var == null && toolbar.d == null) {
            return;
        }
        toolbar.f();
        tb0 tb0Var2 = toolbar.d.s;
        if (tb0Var2 == tb0Var) {
            return;
        }
        if (tb0Var2 != null) {
            tb0Var2.r(toolbar.N);
            tb0Var2.r(toolbar.O);
        }
        if (toolbar.O == null) {
            toolbar.O = new c01(toolbar);
        }
        y1Var.t = true;
        Context context = toolbar.m;
        if (tb0Var != null) {
            tb0Var.b(y1Var, context);
            tb0Var.b(toolbar.O, toolbar.m);
        } else {
            y1Var.i(context, null);
            toolbar.O.i(toolbar.m, null);
            y1Var.g();
            toolbar.O.g();
        }
        toolbar.d.setPopupTheme(toolbar.n);
        toolbar.d.setPresenter(y1Var);
        toolbar.N = y1Var;
        toolbar.u();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        q91 q91VarG = q91.g(this, windowInsets);
        boolean zG = g(this.g, new Rect(q91VarG.b(), q91VarG.d(), q91VarG.c(), q91VarG.a()), false);
        WeakHashMap weakHashMap = w41.a;
        Rect rect = this.p;
        l41.b(this, q91VarG, rect);
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        n91 n91Var = q91VarG.a;
        q91 q91VarL = n91Var.l(i, i2, i3, i4);
        this.t = q91VarL;
        boolean z = true;
        if (!this.u.equals(q91VarL)) {
            this.u = this.t;
            zG = true;
        }
        Rect rect2 = this.q;
        if (rect2.equals(rect)) {
            z = zG;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return n91Var.a().a.c().a.b().f();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        WeakHashMap weakHashMap = w41.a;
        j41.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                p1 p1Var = (p1) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) p1Var).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) p1Var).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00aa  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r13, int r14) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.l || !z) {
            return false;
        }
        this.y.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.y.getFinalY() > this.g.getHeight()) {
            h();
            this.C.run();
        } else {
            h();
            this.B.run();
        }
        this.m = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.n + i2;
        this.n = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        v81 v81Var;
        m51 m51Var;
        this.D.d = i;
        this.n = getActionBarHideOffset();
        h();
        o1 o1Var = this.x;
        if (o1Var == null || (m51Var = (v81Var = (v81) o1Var).s) == null) {
            return;
        }
        m51Var.a();
        v81Var.s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.g.getVisibility() != 0) {
            return false;
        }
        return this.l;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.l || this.m) {
            return;
        }
        if (this.n <= this.g.getHeight()) {
            h();
            postDelayed(this.B, 600L);
        } else {
            h();
            postDelayed(this.C, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        k();
        int i2 = this.o ^ i;
        this.o = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        o1 o1Var = this.x;
        if (o1Var != null) {
            v81 v81Var = (v81) o1Var;
            v81Var.o = !z2;
            if (z || !z2) {
                if (v81Var.p) {
                    v81Var.p = false;
                    v81Var.f(true);
                }
            } else if (!v81Var.p) {
                v81Var.p = true;
                v81Var.f(true);
            }
        }
        if ((i2 & 256) == 0 || this.x == null) {
            return;
        }
        WeakHashMap weakHashMap = w41.a;
        j41.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.e = i;
        o1 o1Var = this.x;
        if (o1Var != null) {
            ((v81) o1Var).n = i;
        }
    }

    public void setActionBarHideOffset(int i) {
        h();
        this.g.setTranslationY(-Math.max(0, Math.min(i, this.g.getHeight())));
    }

    public void setActionBarVisibilityCallback(o1 o1Var) {
        this.x = o1Var;
        if (getWindowToken() != null) {
            ((v81) this.x).n = this.e;
            int i = this.o;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = w41.a;
                j41.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.k = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.l) {
            this.l = z;
            if (z) {
                return;
            }
            h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        k();
        h01 h01Var = (h01) this.h;
        h01Var.d = i != 0 ? wa.i(h01Var.a.getContext(), i) : null;
        h01Var.c();
    }

    public void setLogo(int i) {
        k();
        h01 h01Var = (h01) this.h;
        h01Var.e = i != 0 ? wa.i(h01Var.a.getContext(), i) : null;
        h01Var.c();
    }

    public void setOverlayMode(boolean z) {
        this.j = z;
    }

    public void setWindowCallback(Window.Callback callback) {
        k();
        ((h01) this.h).k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        k();
        h01 h01Var = (h01) this.h;
        if (h01Var.g) {
            return;
        }
        Toolbar toolbar = h01Var.a;
        h01Var.h = charSequence;
        if ((h01Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (h01Var.g) {
                w41.m(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new p1(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        k();
        h01 h01Var = (h01) this.h;
        h01Var.d = drawable;
        h01Var.c();
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // defpackage.kd0
    public final void c(View view, int i, int i2, int[] iArr, int i3) {
    }
}
