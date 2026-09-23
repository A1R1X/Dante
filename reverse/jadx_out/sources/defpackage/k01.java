package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.TextView;
import go.kiberportal.gojni.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class k01 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static k01 n;
    public static k01 o;
    public final View d;
    public final CharSequence e;
    public final int f;
    public final j01 g;
    public final j01 h;
    public int i;
    public int j;
    public l01 k;
    public boolean l;
    public boolean m;

    /* JADX WARN: Type inference failed for: r0v0, types: [j01] */
    /* JADX WARN: Type inference failed for: r0v1, types: [j01] */
    public k01(View view, CharSequence charSequence) {
        final int i = 0;
        this.g = new Runnable(this) { // from class: j01
            public final /* synthetic */ k01 e;

            {
                this.e = this;
            }

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                int i2 = i;
                k01 k01Var = this.e;
                switch (i2) {
                    case 0:
                        k01Var.c(false);
                        break;
                    default:
                        k01Var.a();
                        break;
                }
            }
        };
        final int i2 = 1;
        this.h = new Runnable(this) { // from class: j01
            public final /* synthetic */ k01 e;

            {
                this.e = this;
            }

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                int i22 = i2;
                k01 k01Var = this.e;
                switch (i22) {
                    case 0:
                        k01Var.c(false);
                        break;
                    default:
                        k01Var.a();
                        break;
                }
            }
        };
        this.d = view;
        this.e = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = a51.a;
        this.f = Build.VERSION.SDK_INT >= 28 ? y41.a(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.m = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(k01 k01Var) {
        k01 k01Var2 = n;
        if (k01Var2 != null) {
            k01Var2.d.removeCallbacks(k01Var2.g);
        }
        n = k01Var;
        if (k01Var != null) {
            k01Var.d.postDelayed(k01Var.g, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        k01 k01Var = o;
        View view = this.d;
        if (k01Var == this) {
            o = null;
            l01 l01Var = this.k;
            if (l01Var != null) {
                View view2 = (View) l01Var.b;
                if (view2.getParent() != null) {
                    ((WindowManager) l01Var.a.getSystemService("window")).removeView(view2);
                }
                this.k = null;
                this.m = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (n == this) {
            b(null);
        }
        view.removeCallbacks(this.h);
    }

    public final void c(boolean z) throws Resources.NotFoundException {
        int height;
        int i;
        int i2;
        boolean z2;
        int i3;
        int i4;
        long longPressTimeout;
        long j;
        long j2;
        View view = this.d;
        if (view.isAttachedToWindow()) {
            b(null);
            k01 k01Var = o;
            if (k01Var != null) {
                k01Var.a();
            }
            o = this;
            this.l = z;
            l01 l01Var = new l01(view.getContext());
            View view2 = (View) l01Var.b;
            this.k = l01Var;
            int width = this.i;
            int i5 = this.j;
            boolean z3 = this.l;
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) l01Var.d;
            ViewParent parent = view2.getParent();
            Context context = l01Var.a;
            if (parent != null && view2.getParent() != null) {
                ((WindowManager) context.getSystemService("window")).removeView(view2);
            }
            ((TextView) l01Var.c).setText(this.e);
            int[] iArr = (int[]) l01Var.g;
            int[] iArr2 = (int[]) l01Var.f;
            Rect rect = (Rect) l01Var.e;
            layoutParams.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i5 + dimensionPixelOffset2;
                i = i5 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(z3 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            int i6 = width;
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                Context context2 = view.getContext();
                while (true) {
                    if (!(context2 instanceof ContextWrapper)) {
                        break;
                    }
                    if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    }
                    context2 = ((ContextWrapper) context2).getBaseContext();
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                i4 = 1;
            } else {
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i2 = i;
                    z2 = z3;
                    i3 = 0;
                    i4 = 1;
                } else {
                    Resources resources = context.getResources();
                    i4 = 1;
                    i2 = i;
                    z2 = z3;
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i3 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                rootView.getLocationOnScreen(iArr);
                view.getLocationOnScreen(iArr2);
                int i7 = iArr2[i3] - iArr[i3];
                iArr2[i3] = i7;
                iArr2[i4] = iArr2[i4] - iArr[i4];
                layoutParams.x = (i7 + i6) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, i3);
                view2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i8 = iArr2[i4];
                int i9 = ((i8 + i2) - dimensionPixelOffset3) - measuredHeight;
                int i10 = i8 + height + dimensionPixelOffset3;
                if (z2) {
                    if (i9 >= 0) {
                        layoutParams.y = i9;
                    } else {
                        layoutParams.y = i10;
                    }
                } else if (measuredHeight + i10 <= rect.height()) {
                    layoutParams.y = i10;
                } else {
                    layoutParams.y = i9;
                }
            }
            ((WindowManager) context.getSystemService("window")).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.l) {
                j2 = 2500;
            } else {
                WeakHashMap weakHashMap = w41.a;
                if ((view.getWindowSystemUiVisibility() & 1) == i4) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 15000;
                }
                j2 = j - longPressTimeout;
            }
            j01 j01Var = this.h;
            view.removeCallbacks(j01Var);
            view.postDelayed(j01Var, j2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
    @Override // android.view.View.OnHoverListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onHover(android.view.View r4, android.view.MotionEvent r5) {
        /*
            r3 = this;
            l01 r4 = r3.k
            r0 = 0
            if (r4 == 0) goto La
            boolean r4 = r3.l
            if (r4 == 0) goto La
            goto L6f
        La:
            android.view.View r4 = r3.d
            android.content.Context r1 = r4.getContext()
            java.lang.String r2 = "accessibility"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.view.accessibility.AccessibilityManager r1 = (android.view.accessibility.AccessibilityManager) r1
            boolean r2 = r1.isEnabled()
            if (r2 == 0) goto L25
            boolean r1 = r1.isTouchExplorationEnabled()
            if (r1 == 0) goto L25
            goto L6f
        L25:
            int r1 = r5.getAction()
            r2 = 7
            if (r1 == r2) goto L38
            r4 = 10
            if (r1 == r4) goto L31
            goto L6f
        L31:
            r4 = 1
            r3.m = r4
            r3.a()
            return r0
        L38:
            boolean r4 = r4.isEnabled()
            if (r4 == 0) goto L6f
            l01 r4 = r3.k
            if (r4 != 0) goto L6f
            float r4 = r5.getX()
            int r4 = (int) r4
            float r5 = r5.getY()
            int r5 = (int) r5
            boolean r1 = r3.m
            if (r1 != 0) goto L66
            int r1 = r3.i
            int r1 = r4 - r1
            int r1 = java.lang.Math.abs(r1)
            int r2 = r3.f
            if (r1 > r2) goto L66
            int r1 = r3.j
            int r1 = r5 - r1
            int r1 = java.lang.Math.abs(r1)
            if (r1 <= r2) goto L6f
        L66:
            r3.i = r4
            r3.j = r5
            r3.m = r0
            b(r3)
        L6f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k01.onHover(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        this.i = view.getWidth() / 2;
        this.j = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
