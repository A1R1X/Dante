package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import defpackage.a51;
import defpackage.bp0;
import defpackage.c90;
import defpackage.cp0;
import defpackage.dp0;
import defpackage.e51;
import defpackage.eo0;
import defpackage.ep0;
import defpackage.fo0;
import defpackage.go0;
import defpackage.gp0;
import defpackage.io0;
import defpackage.jd0;
import defpackage.jn0;
import defpackage.jo0;
import defpackage.k40;
import defpackage.ko0;
import defpackage.l41;
import defpackage.lo0;
import defpackage.m40;
import defpackage.mb1;
import defpackage.mn;
import defpackage.mo;
import defpackage.mv;
import defpackage.n41;
import defpackage.oo0;
import defpackage.pa1;
import defpackage.po0;
import defpackage.q2;
import defpackage.q60;
import defpackage.qo0;
import defpackage.qz;
import defpackage.r2;
import defpackage.ro0;
import defpackage.s01;
import defpackage.s7;
import defpackage.so0;
import defpackage.sz;
import defpackage.to0;
import defpackage.uo0;
import defpackage.vo0;
import defpackage.w41;
import defpackage.wo0;
import defpackage.x41;
import defpackage.xo0;
import defpackage.yo0;
import defpackage.zd;
import defpackage.zu0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup {
    public static final k40 A0;
    public static final int[] y0 = {R.attr.nestedScrollingEnabled};
    public static final Class[] z0;
    public int A;
    public boolean B;
    public final AccessibilityManager C;
    public ArrayList D;
    public boolean E;
    public boolean F;
    public int G;
    public int H;
    public jo0 I;
    public EdgeEffect J;
    public EdgeEffect K;
    public EdgeEffect L;
    public EdgeEffect M;
    public ko0 N;
    public int O;
    public int P;
    public VelocityTracker Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public qo0 W;
    public final int a0;
    public final int b0;
    public final float c0;
    public final xo0 d;
    public final float d0;
    public final vo0 e;
    public boolean e0;
    public yo0 f;
    public final dp0 f0;
    public final r2 g;
    public sz g0;
    public final pa1 h;
    public final qz h0;
    public final mo i;
    public final bp0 i0;
    public boolean j;
    public so0 j0;
    public final eo0 k;
    public ArrayList k0;
    public final Rect l;
    public boolean l0;
    public final Rect m;
    public boolean m0;
    public final RectF n;
    public final fo0 n0;
    public go0 o;
    public boolean o0;
    public oo0 p;
    public gp0 p0;
    public final ArrayList q;
    public final int[] q0;
    public final ArrayList r;
    public jd0 r0;
    public ro0 s;
    public final int[] s0;
    public boolean t;
    public final int[] t0;
    public boolean u;
    public final int[] u0;
    public boolean v;
    public final ArrayList v0;
    public int w;
    public final eo0 w0;
    public boolean x;
    public final fo0 x0;
    public boolean y;
    public boolean z;

    static {
        Class cls = Integer.TYPE;
        z0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        A0 = new k40(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    public RecyclerView(Context context, AttributeSet attributeSet, int i) throws NoSuchMethodException, SecurityException {
        float fA;
        int i2;
        char c;
        TypedArray typedArray;
        boolean z;
        char c2;
        AttributeSet attributeSet2;
        int i3;
        Constructor constructor;
        Object[] objArr;
        super(context, attributeSet, i);
        this.d = new xo0(this);
        this.e = new vo0(this);
        this.i = new mo(9);
        this.k = new eo0(this, 0);
        this.l = new Rect();
        this.m = new Rect();
        this.n = new RectF();
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.w = 0;
        this.E = false;
        this.F = false;
        this.G = 0;
        this.H = 0;
        this.I = new jo0();
        mn mnVar = new mn();
        mnVar.a = null;
        mnVar.b = new ArrayList();
        mnVar.c = 120L;
        mnVar.d = 120L;
        mnVar.e = 250L;
        mnVar.f = 250L;
        mnVar.g = true;
        mnVar.h = new ArrayList();
        mnVar.i = new ArrayList();
        mnVar.j = new ArrayList();
        mnVar.k = new ArrayList();
        mnVar.l = new ArrayList();
        mnVar.m = new ArrayList();
        mnVar.n = new ArrayList();
        mnVar.o = new ArrayList();
        mnVar.p = new ArrayList();
        mnVar.q = new ArrayList();
        mnVar.r = new ArrayList();
        this.N = mnVar;
        this.O = 0;
        this.P = -1;
        this.c0 = Float.MIN_VALUE;
        this.d0 = Float.MIN_VALUE;
        this.e0 = true;
        this.f0 = new dp0(this);
        this.h0 = new qz();
        bp0 bp0Var = new bp0();
        bp0Var.a = -1;
        bp0Var.b = 0;
        bp0Var.c = 0;
        bp0Var.d = 1;
        bp0Var.e = 0;
        bp0Var.f = false;
        bp0Var.g = false;
        bp0Var.h = false;
        bp0Var.i = false;
        bp0Var.j = false;
        bp0Var.k = false;
        this.i0 = bp0Var;
        this.l0 = false;
        this.m0 = false;
        fo0 fo0Var = new fo0(this);
        this.n0 = fo0Var;
        this.o0 = false;
        this.q0 = new int[2];
        this.s0 = new int[2];
        this.t0 = new int[2];
        this.u0 = new int[2];
        this.v0 = new ArrayList();
        this.w0 = new eo0(this, 1);
        this.x0 = new fo0(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.V = viewConfiguration.getScaledTouchSlop();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 26) {
            Method method = a51.a;
            fA = x41.a(viewConfiguration);
        } else {
            fA = a51.a(viewConfiguration, context);
        }
        this.c0 = fA;
        this.d0 = i4 >= 26 ? x41.b(viewConfiguration) : a51.a(viewConfiguration, context);
        this.a0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.b0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.N.a = fo0Var;
        this.g = new r2(new fo0(this));
        this.h = new pa1(new fo0(this));
        WeakHashMap weakHashMap = w41.a;
        if ((i4 >= 26 ? n41.c(this) : 0) == 0 && i4 >= 26) {
            n41.m(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.C = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new gp0(this));
        int[] iArr = jn0.a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        if (i4 >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        }
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.j = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                s7.h("Trying to set fast scroller without both required drawables.".concat(z()));
                throw null;
            }
            Resources resources = getContext().getResources();
            c2 = 2;
            i2 = i;
            z = 1;
            c = 3;
            i3 = 4;
            typedArray = typedArrayObtainStyledAttributes;
            attributeSet2 = attributeSet;
            new mv(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(go.kiberportal.gojni.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(go.kiberportal.gojni.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(go.kiberportal.gojni.R.dimen.fastscroll_margin));
        } else {
            i2 = i;
            c = 3;
            typedArray = typedArrayObtainStyledAttributes;
            z = 1;
            c2 = 2;
            attributeSet2 = attributeSet;
            i3 = 4;
        }
        typedArray.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                }
                String str = strTrim;
                try {
                    Class clsAsSubclass = Class.forName(str, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(oo0.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(z0);
                        objArr = new Object[i3];
                        objArr[0] = context;
                        objArr[z] = attributeSet2;
                        objArr[c2] = Integer.valueOf(i2);
                        objArr[c] = 0;
                    } catch (NoSuchMethodException e) {
                        try {
                            constructor = clsAsSubclass.getConstructor(null);
                            objArr = null;
                        } catch (NoSuchMethodException e2) {
                            e2.initCause(e);
                            throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Error creating LayoutManager " + str, e2);
                        }
                    }
                    constructor.setAccessible(z);
                    setLayoutManager((oo0) constructor.newInstance(objArr));
                } catch (ClassCastException e3) {
                    s7.e(attributeSet2.getPositionDescription(), ": Class is not a LayoutManager ", str, e3);
                    throw null;
                } catch (ClassNotFoundException e4) {
                    s7.e(attributeSet2.getPositionDescription(), ": Unable to find LayoutManager ", str, e4);
                    throw null;
                } catch (IllegalAccessException e5) {
                    s7.e(attributeSet2.getPositionDescription(), ": Cannot access non-public constructor ", str, e5);
                    throw null;
                } catch (InstantiationException e6) {
                    s7.e(attributeSet2.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e6);
                    throw null;
                } catch (InvocationTargetException e7) {
                    s7.e(attributeSet2.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e7);
                    throw null;
                }
            }
        }
        int[] iArr2 = y0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet2, iArr2, i2, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr2, attributeSet2, typedArrayObtainStyledAttributes2, i2, 0);
        }
        boolean z2 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z2);
    }

    public static RecyclerView E(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerViewE = E(viewGroup.getChildAt(i));
            if (recyclerViewE != null) {
                return recyclerViewE;
            }
        }
        return null;
    }

    public static ep0 J(View view) {
        if (view == null) {
            return null;
        }
        return ((po0) view.getLayoutParams()).a;
    }

    private jd0 getScrollingChildHelper() {
        if (this.r0 == null) {
            this.r0 = new jd0(this);
        }
        return this.r0;
    }

    public static void j(ep0 ep0Var) {
        WeakReference weakReference = ep0Var.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == ep0Var.a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            ep0Var.b = null;
        }
    }

    public final void A(bp0 bp0Var) {
        if (getScrollState() != 2) {
            bp0Var.getClass();
            return;
        }
        OverScroller overScroller = this.f0.f;
        overScroller.getFinalX();
        overScroller.getCurrX();
        bp0Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public final View B(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final boolean C(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ro0 ro0Var = (ro0) arrayList.get(i);
            if (ro0Var.b(motionEvent) && action != 3) {
                this.s = ro0Var;
                return true;
            }
        }
        return false;
    }

    public final void D(int[] iArr) {
        pa1 pa1Var = this.h;
        int iJ = pa1Var.j();
        if (iJ == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < iJ; i3++) {
            ep0 ep0VarJ = J(pa1Var.i(i3));
            if (!ep0VarJ.p()) {
                int iC = ep0VarJ.c();
                if (iC < i) {
                    i = iC;
                }
                if (iC > i2) {
                    i2 = iC;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    public final ep0 F(int i) {
        ep0 ep0Var = null;
        if (this.E) {
            return null;
        }
        pa1 pa1Var = this.h;
        int iN = pa1Var.n();
        for (int i2 = 0; i2 < iN; i2++) {
            ep0 ep0VarJ = J(pa1Var.m(i2));
            if (ep0VarJ != null && !ep0VarJ.i() && G(ep0VarJ) == i) {
                if (!((ArrayList) pa1Var.d).contains(ep0VarJ.a)) {
                    return ep0VarJ;
                }
                ep0Var = ep0VarJ;
            }
        }
        return ep0Var;
    }

    public final int G(ep0 ep0Var) {
        if ((ep0Var.j & 524) == 0 && ep0Var.f()) {
            int i = ep0Var.c;
            ArrayList arrayList = (ArrayList) this.g.c;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                q2 q2Var = (q2) arrayList.get(i2);
                int i3 = q2Var.a;
                if (i3 != 1) {
                    if (i3 == 2) {
                        int i4 = q2Var.b;
                        if (i4 <= i) {
                            int i5 = q2Var.d;
                            if (i4 + i5 <= i) {
                                i -= i5;
                            }
                        } else {
                            continue;
                        }
                    } else if (i3 == 8) {
                        int i6 = q2Var.b;
                        if (i6 == i) {
                            i = q2Var.d;
                        } else {
                            if (i6 < i) {
                                i--;
                            }
                            if (q2Var.d <= i) {
                                i++;
                            }
                        }
                    }
                } else if (q2Var.b <= i) {
                    i += q2Var.d;
                }
            }
            return i;
        }
        return -1;
    }

    public final long H(ep0 ep0Var) {
        return this.o.b ? ep0Var.e : ep0Var.c;
    }

    public final ep0 I(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return J(view);
        }
        s7.l("View ", view, " is not a direct child of ", this);
        return null;
    }

    public final Rect K(View view) {
        po0 po0Var = (po0) view.getLayoutParams();
        boolean z = po0Var.c;
        Rect rect = po0Var.b;
        if (!z || (this.i0.g && (po0Var.a.l() || po0Var.a.g()))) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Rect rect2 = this.l;
            rect2.set(0, 0, 0, 0);
            ((lo0) arrayList.get(i)).d(rect2, view);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        po0Var.c = false;
        return rect;
    }

    public final boolean L() {
        return !this.v || this.E || this.g.k();
    }

    public final boolean M() {
        return this.G > 0;
    }

    public final void N(int i) {
        if (this.p == null) {
            return;
        }
        setScrollState(2);
        this.p.r0(i);
        awakenScrollBars();
    }

    public final void O() {
        pa1 pa1Var = this.h;
        int iN = pa1Var.n();
        for (int i = 0; i < iN; i++) {
            ((po0) pa1Var.m(i).getLayoutParams()).c = true;
        }
        ArrayList arrayList = this.e.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            po0 po0Var = (po0) ((ep0) arrayList.get(i2)).a.getLayoutParams();
            if (po0Var != null) {
                po0Var.c = true;
            }
        }
    }

    public final void P(int i, int i2, boolean z) {
        int i3 = i + i2;
        pa1 pa1Var = this.h;
        int iN = pa1Var.n();
        for (int i4 = 0; i4 < iN; i4++) {
            ep0 ep0VarJ = J(pa1Var.m(i4));
            if (ep0VarJ != null && !ep0VarJ.p()) {
                int i5 = ep0VarJ.c;
                bp0 bp0Var = this.i0;
                if (i5 >= i3) {
                    ep0VarJ.m(-i2, z);
                    bp0Var.f = true;
                } else if (i5 >= i) {
                    ep0VarJ.a(8);
                    ep0VarJ.m(-i2, z);
                    ep0VarJ.c = i - 1;
                    bp0Var.f = true;
                }
            }
        }
        vo0 vo0Var = this.e;
        ArrayList arrayList = vo0Var.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ep0 ep0Var = (ep0) arrayList.get(size);
            if (ep0Var != null) {
                int i6 = ep0Var.c;
                if (i6 >= i3) {
                    ep0Var.m(-i2, z);
                } else if (i6 >= i) {
                    ep0Var.a(8);
                    vo0Var.e(size);
                }
            }
        }
        requestLayout();
    }

    public final void Q() {
        this.G++;
    }

    public final void R(boolean z) {
        int i;
        AccessibilityManager accessibilityManager;
        int i2 = this.G - 1;
        this.G = i2;
        if (i2 < 1) {
            this.G = 0;
            if (z) {
                int i3 = this.A;
                this.A = 0;
                if (i3 != 0 && (accessibilityManager = this.C) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(2048);
                    accessibilityEventObtain.setContentChangeTypes(i3);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.v0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ep0 ep0Var = (ep0) arrayList.get(size);
                    if (ep0Var.a.getParent() == this && !ep0Var.p() && (i = ep0Var.q) != -1) {
                        View view = ep0Var.a;
                        WeakHashMap weakHashMap = w41.a;
                        view.setImportantForAccessibility(i);
                        ep0Var.q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void S(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.P) {
            int i = actionIndex == 0 ? 1 : 0;
            this.P = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.T = x;
            this.R = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.U = y;
            this.S = y;
        }
    }

    public final void T() {
        if (this.o0 || !this.t) {
            return;
        }
        WeakHashMap weakHashMap = w41.a;
        postOnAnimation(this.w0);
        this.o0 = true;
    }

    public final void U() {
        boolean z;
        boolean z2 = this.E;
        r2 r2Var = this.g;
        boolean z3 = false;
        if (z2) {
            r2Var.r((ArrayList) r2Var.c);
            r2Var.r((ArrayList) r2Var.d);
            r2Var.a = 0;
            if (this.F) {
                this.p.b0();
            }
        }
        if (this.N != null && this.p.D0()) {
            r2Var.q();
        } else {
            r2Var.d();
        }
        boolean z4 = this.l0 || this.m0;
        boolean z5 = this.v && this.N != null && ((z = this.E) || z4 || this.p.f) && (!z || this.o.b);
        bp0 bp0Var = this.i0;
        bp0Var.j = z5;
        if (z5 && z4 && !this.E && this.N != null && this.p.D0()) {
            z3 = true;
        }
        bp0Var.k = z3;
    }

    public final void V(boolean z) {
        this.F = z | this.F;
        this.E = true;
        pa1 pa1Var = this.h;
        int iN = pa1Var.n();
        for (int i = 0; i < iN; i++) {
            ep0 ep0VarJ = J(pa1Var.m(i));
            if (ep0VarJ != null && !ep0VarJ.p()) {
                ep0VarJ.a(6);
            }
        }
        O();
        vo0 vo0Var = this.e;
        ArrayList arrayList = vo0Var.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ep0 ep0Var = (ep0) arrayList.get(i2);
            if (ep0Var != null) {
                ep0Var.a(6);
                ep0Var.a(1024);
            }
        }
        go0 go0Var = vo0Var.h.o;
        if (go0Var == null || !go0Var.b) {
            vo0Var.d();
        }
    }

    public final void W(ep0 ep0Var, mb1 mb1Var) {
        ep0Var.j &= -8193;
        boolean z = this.i0.h;
        mo moVar = this.i;
        if (z && ep0Var.l() && !ep0Var.i() && !ep0Var.p()) {
            ((c90) moVar.e).d(H(ep0Var), ep0Var);
        }
        zu0 zu0Var = (zu0) moVar.d;
        e51 e51VarA = (e51) zu0Var.getOrDefault(ep0Var, null);
        if (e51VarA == null) {
            e51VarA = e51.a();
            zu0Var.put(ep0Var, e51VarA);
        }
        e51VarA.b = mb1Var;
        e51VarA.a |= 4;
    }

    public final void X(lo0 lo0Var) {
        oo0 oo0Var = this.p;
        if (oo0Var != null) {
            oo0Var.c("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.q;
        arrayList.remove(lo0Var);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        O();
        requestLayout();
    }

    public final void Y(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.l;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof po0) {
            po0 po0Var = (po0) layoutParams;
            if (!po0Var.c) {
                Rect rect2 = po0Var.b;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.p.o0(this, view, this.l, !this.v, view2 == null);
    }

    public final void Z() {
        VelocityTracker velocityTracker = this.Q;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        g0(0);
        EdgeEffect edgeEffect = this.J;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.J.isFinished();
        }
        EdgeEffect edgeEffect2 = this.K;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect3 = this.L;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        EdgeEffect edgeEffect4 = this.M;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.M.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = w41.a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a0(int r18, int r19, android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.a0(int, int, android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        oo0 oo0Var = this.p;
        if (oo0Var != null) {
            oo0Var.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final void b0(int i, int i2, int[] iArr) {
        ep0 ep0Var;
        e0();
        Q();
        int i3 = s01.a;
        Trace.beginSection("RV Scroll");
        bp0 bp0Var = this.i0;
        A(bp0Var);
        vo0 vo0Var = this.e;
        int iQ0 = i != 0 ? this.p.q0(i, vo0Var, bp0Var) : 0;
        int iS0 = i2 != 0 ? this.p.s0(i2, vo0Var, bp0Var) : 0;
        Trace.endSection();
        pa1 pa1Var = this.h;
        int iJ = pa1Var.j();
        for (int i4 = 0; i4 < iJ; i4++) {
            View viewI = pa1Var.i(i4);
            ep0 ep0VarI = I(viewI);
            if (ep0VarI != null && (ep0Var = ep0VarI.i) != null) {
                View view = ep0Var.a;
                int left = viewI.getLeft();
                int top = viewI.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        R(true);
        f0(false);
        if (iArr != null) {
            iArr[0] = iQ0;
            iArr[1] = iS0;
        }
    }

    public final void c0(int i) {
        q60 q60Var;
        if (this.y) {
            return;
        }
        setScrollState(0);
        dp0 dp0Var = this.f0;
        dp0Var.j.removeCallbacks(dp0Var);
        dp0Var.f.abortAnimation();
        oo0 oo0Var = this.p;
        if (oo0Var != null && (q60Var = oo0Var.e) != null) {
            q60Var.i();
        }
        oo0 oo0Var2 = this.p;
        if (oo0Var2 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            oo0Var2.r0(i);
            awakenScrollBars();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof po0) && this.p.f((po0) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        oo0 oo0Var = this.p;
        if (oo0Var != null && oo0Var.d()) {
            return this.p.j(this.i0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        oo0 oo0Var = this.p;
        if (oo0Var != null && oo0Var.d()) {
            return this.p.k(this.i0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        oo0 oo0Var = this.p;
        if (oo0Var != null && oo0Var.d()) {
            return this.p.l(this.i0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        oo0 oo0Var = this.p;
        if (oo0Var != null && oo0Var.e()) {
            return this.p.m(this.i0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        oo0 oo0Var = this.p;
        if (oo0Var != null && oo0Var.e()) {
            return this.p.n(this.i0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        oo0 oo0Var = this.p;
        if (oo0Var != null && oo0Var.e()) {
            return this.p.o(this.i0);
        }
        return 0;
    }

    public final void d0(int i, int i2, boolean z) {
        oo0 oo0Var = this.p;
        if (oo0Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.y) {
            return;
        }
        if (!oo0Var.d()) {
            i = 0;
        }
        if (!this.p.e()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (z) {
            int i3 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i3 |= 2;
            }
            getScrollingChildHelper().g(i3, 1);
        }
        this.f0.b(i, i2, Integer.MIN_VALUE, null);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().a(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().b(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().d(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            ((lo0) arrayList.get(i)).f(canvas, this);
        }
        EdgeEffect edgeEffect = this.J;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.j ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.J;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.K;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.j) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.K;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.L;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.j ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.L;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.M;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.j) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.M;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.N == null || arrayList.size() <= 0 || !this.N.f()) ? z : true) {
            WeakHashMap weakHashMap = w41.a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        int i = this.w + 1;
        this.w = i;
        if (i != 1 || this.y) {
            return;
        }
        this.x = false;
    }

    public final void f(ep0 ep0Var) {
        View view = ep0Var.a;
        boolean z = view.getParent() == this;
        this.e.j(I(view));
        boolean zK = ep0Var.k();
        pa1 pa1Var = this.h;
        if (zK) {
            pa1Var.g(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            pa1Var.f(view, -1, true);
            return;
        }
        int iIndexOfChild = ((fo0) pa1Var.b).a.indexOfChild(view);
        if (iIndexOfChild < 0) {
            s7.g(view, "view is not a child, cannot hide ");
        } else {
            ((zd) pa1Var.c).i(iIndexOfChild);
            pa1Var.o(view);
        }
    }

    public final void f0(boolean z) {
        if (this.w < 1) {
            this.w = 1;
        }
        if (!z && !this.y) {
            this.x = false;
        }
        if (this.w == 1) {
            if (z && this.x && !this.y && this.p != null && this.o != null) {
                p();
            }
            if (!this.y) {
                this.x = false;
            }
        }
        this.w--;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0198 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cc A[ADDED_TO_REGION] */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View focusSearch(android.view.View r17, int r18) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    public final void g(lo0 lo0Var) {
        oo0 oo0Var = this.p;
        if (oo0Var != null) {
            oo0Var.c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.q;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(lo0Var);
        O();
        requestLayout();
    }

    public final void g0(int i) {
        getScrollingChildHelper().h(i);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        oo0 oo0Var = this.p;
        if (oo0Var != null) {
            return oo0Var.r();
        }
        s7.q("RecyclerView has no LayoutManager".concat(z()));
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        oo0 oo0Var = this.p;
        if (oo0Var != null) {
            return oo0Var.s(getContext(), attributeSet);
        }
        s7.q("RecyclerView has no LayoutManager".concat(z()));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public go0 getAdapter() {
        return this.o;
    }

    @Override // android.view.View
    public int getBaseline() {
        oo0 oo0Var = this.p;
        if (oo0Var == null) {
            return super.getBaseline();
        }
        oo0Var.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        return super.getChildDrawingOrder(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.j;
    }

    public gp0 getCompatAccessibilityDelegate() {
        return this.p0;
    }

    public jo0 getEdgeEffectFactory() {
        return this.I;
    }

    public ko0 getItemAnimator() {
        return this.N;
    }

    public int getItemDecorationCount() {
        return this.q.size();
    }

    public oo0 getLayoutManager() {
        return this.p;
    }

    public int getMaxFlingVelocity() {
        return this.b0;
    }

    public int getMinFlingVelocity() {
        return this.a0;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public qo0 getOnFlingListener() {
        return this.W;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.e0;
    }

    public uo0 getRecycledViewPool() {
        return this.e.c();
    }

    public int getScrollState() {
        return this.O;
    }

    public final void h(so0 so0Var) {
        if (this.k0 == null) {
            this.k0 = new ArrayList();
        }
        this.k0.add(so0Var);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(String str) {
        if (!M()) {
            if (this.H > 0) {
                Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(z()));
            }
        } else if (str == null) {
            s7.q("Cannot call this method while RecyclerView is computing a layout or scrolling".concat(z()));
        } else {
            s7.q(str);
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.t;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.y;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().d;
    }

    public final void k() {
        pa1 pa1Var = this.h;
        int iN = pa1Var.n();
        for (int i = 0; i < iN; i++) {
            ep0 ep0VarJ = J(pa1Var.m(i));
            if (!ep0VarJ.p()) {
                ep0VarJ.d = -1;
                ep0VarJ.g = -1;
            }
        }
        vo0 vo0Var = this.e;
        ArrayList arrayList = vo0Var.a;
        ArrayList arrayList2 = vo0Var.c;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            ep0 ep0Var = (ep0) arrayList2.get(i2);
            ep0Var.d = -1;
            ep0Var.g = -1;
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ep0 ep0Var2 = (ep0) arrayList.get(i3);
            ep0Var2.d = -1;
            ep0Var2.g = -1;
        }
        ArrayList arrayList3 = vo0Var.b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                ep0 ep0Var3 = (ep0) vo0Var.b.get(i4);
                ep0Var3.d = -1;
                ep0Var3.g = -1;
            }
        }
    }

    public final void l(int i, int i2) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.J;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            zIsFinished = false;
        } else {
            this.J.onRelease();
            zIsFinished = this.J.isFinished();
        }
        EdgeEffect edgeEffect2 = this.L;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.L.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        EdgeEffect edgeEffect3 = this.K;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.K.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect4 = this.M;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.M.onRelease();
            zIsFinished |= this.M.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = w41.a;
            postInvalidateOnAnimation();
        }
    }

    public final void m() {
        if (!this.v || this.E) {
            int i = s01.a;
            Trace.beginSection("RV FullInvalidate");
            p();
            Trace.endSection();
            return;
        }
        r2 r2Var = this.g;
        if (r2Var.k()) {
            int i2 = r2Var.a;
            if ((i2 & 4) == 0 || (i2 & 11) != 0) {
                if (r2Var.k()) {
                    int i3 = s01.a;
                    Trace.beginSection("RV FullInvalidate");
                    p();
                    Trace.endSection();
                    return;
                }
                return;
            }
            int i4 = s01.a;
            Trace.beginSection("RV PartialInvalidate");
            e0();
            Q();
            r2Var.q();
            if (!this.x) {
                pa1 pa1Var = this.h;
                int iJ = pa1Var.j();
                int i5 = 0;
                while (true) {
                    if (i5 < iJ) {
                        ep0 ep0VarJ = J(pa1Var.i(i5));
                        if (ep0VarJ != null && !ep0VarJ.p() && ep0VarJ.l()) {
                            p();
                            break;
                        }
                        i5++;
                    } else {
                        r2Var.c();
                        break;
                    }
                }
            }
            f0(true);
            R(true);
            Trace.endSection();
        }
    }

    public final void n(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = w41.a;
        setMeasuredDimension(oo0.g(i, paddingRight, getMinimumWidth()), oo0.g(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final void o(View view) {
        J(view);
        ArrayList arrayList = this.D;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                m40 m40Var = (m40) this.D.get(size);
                if (view == m40Var.w) {
                    m40Var.w = null;
                }
                ep0 ep0VarI = m40Var.r.I(view);
                if (ep0VarI != null) {
                    ep0 ep0Var = m40Var.c;
                    if (ep0Var == null || ep0VarI != ep0Var) {
                        m40Var.j(ep0VarI, false);
                        if (m40Var.a.remove(ep0VarI.a)) {
                            m40Var.m.b(m40Var.r, ep0VarI);
                        }
                    } else {
                        m40Var.o(null, 0);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.G = r0
            r1 = 1
            r5.t = r1
            boolean r2 = r5.v
            if (r2 == 0) goto L15
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L15
            r2 = r1
            goto L16
        L15:
            r2 = r0
        L16:
            r5.v = r2
            oo0 r2 = r5.p
            if (r2 == 0) goto L21
            r2.g = r1
            r2.U(r5)
        L21:
            r5.o0 = r0
            java.lang.ThreadLocal r0 = defpackage.sz.h
            java.lang.Object r1 = r0.get()
            sz r1 = (defpackage.sz) r1
            r5.g0 = r1
            if (r1 != 0) goto L6b
            sz r1 = new sz
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.d = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.g = r2
            r5.g0 = r1
            java.util.WeakHashMap r1 = defpackage.w41.a
            android.view.Display r1 = r5.getDisplay()
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L5d
            if (r1 == 0) goto L5d
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L5d
            goto L5f
        L5d:
            r1 = 1114636288(0x42700000, float:60.0)
        L5f:
            sz r2 = r5.g0
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f = r3
            r0.set(r2)
        L6b:
            sz r0 = r5.g0
            java.util.ArrayList r0 = r0.d
            r0.add(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        q60 q60Var;
        super.onDetachedFromWindow();
        ko0 ko0Var = this.N;
        if (ko0Var != null) {
            ko0Var.e();
        }
        setScrollState(0);
        dp0 dp0Var = this.f0;
        dp0Var.j.removeCallbacks(dp0Var);
        dp0Var.f.abortAnimation();
        oo0 oo0Var = this.p;
        if (oo0Var != null && (q60Var = oo0Var.e) != null) {
            q60Var.i();
        }
        this.t = false;
        oo0 oo0Var2 = this.p;
        if (oo0Var2 != null) {
            oo0Var2.g = false;
            oo0Var2.V(this);
        }
        this.v0.clear();
        removeCallbacks(this.w0);
        this.i.getClass();
        while (e51.d.a() != null) {
        }
        sz szVar = this.g0;
        if (szVar != null) {
            szVar.d.remove(this);
            this.g0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((lo0) arrayList.get(i)).e(canvas, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            oo0 r0 = r5.p
            r1 = 0
            if (r0 != 0) goto L7
            goto L79
        L7:
            boolean r0 = r5.y
            if (r0 == 0) goto Ld
            goto L79
        Ld:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L79
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L40
            oo0 r0 = r5.p
            boolean r0 = r0.e()
            if (r0 == 0) goto L2e
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2f
        L2e:
            r0 = r2
        L2f:
            oo0 r3 = r5.p
            boolean r3 = r3.d()
            if (r3 == 0) goto L3e
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L66
        L3e:
            r3 = r2
            goto L66
        L40:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L64
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            oo0 r3 = r5.p
            boolean r3 = r3.e()
            if (r3 == 0) goto L59
            float r0 = -r0
            goto L3e
        L59:
            oo0 r3 = r5.p
            boolean r3 = r3.d()
            if (r3 == 0) goto L64
            r3 = r0
            r0 = r2
            goto L66
        L64:
            r0 = r2
            r3 = r0
        L66:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6e
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L79
        L6e:
            float r2 = r5.c0
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.d0
            float r0 = r0 * r3
            int r0 = (int) r0
            r5.a0(r2, r0, r6)
        L79:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!this.y) {
            this.s = null;
            if (C(motionEvent)) {
                Z();
                setScrollState(0);
                return true;
            }
            oo0 oo0Var = this.p;
            if (oo0Var != null) {
                boolean zD = oo0Var.d();
                boolean zE = this.p.e();
                if (this.Q == null) {
                    this.Q = VelocityTracker.obtain();
                }
                this.Q.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.z) {
                        this.z = false;
                    }
                    this.P = motionEvent.getPointerId(0);
                    int x = (int) (motionEvent.getX() + 0.5f);
                    this.T = x;
                    this.R = x;
                    int y = (int) (motionEvent.getY() + 0.5f);
                    this.U = y;
                    this.S = y;
                    if (this.O == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        g0(1);
                    }
                    int[] iArr = this.t0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i = zD;
                    if (zE) {
                        i = (zD ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i, 0);
                } else if (actionMasked == 1) {
                    this.Q.clear();
                    g0(0);
                } else if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.P);
                    if (iFindPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.P + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    if (this.O != 1) {
                        int i2 = x2 - this.R;
                        int i3 = y2 - this.S;
                        if (zD == 0 || Math.abs(i2) <= this.V) {
                            z = false;
                        } else {
                            this.T = x2;
                            z = true;
                        }
                        if (zE && Math.abs(i3) > this.V) {
                            this.U = y2;
                            z = true;
                        }
                        if (z) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    Z();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.P = motionEvent.getPointerId(actionIndex);
                    int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.T = x3;
                    this.R = x3;
                    int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.U = y3;
                    this.S = y3;
                } else if (actionMasked == 6) {
                    S(motionEvent);
                }
                if (this.O == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = s01.a;
        Trace.beginSection("RV OnLayout");
        p();
        Trace.endSection();
        this.v = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        oo0 oo0Var = this.p;
        if (oo0Var == null) {
            n(i, i2);
            return;
        }
        boolean zP = oo0Var.P();
        bp0 bp0Var = this.i0;
        if (zP) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.p.b.n(i, i2);
            if ((mode == 1073741824 && mode2 == 1073741824) || this.o == null) {
                return;
            }
            if (bp0Var.d == 1) {
                q();
            }
            this.p.u0(i, i2);
            bp0Var.i = true;
            r();
            this.p.w0(i, i2);
            if (this.p.z0()) {
                this.p.u0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                bp0Var.i = true;
                r();
                this.p.w0(i, i2);
                return;
            }
            return;
        }
        if (this.u) {
            this.p.b.n(i, i2);
            return;
        }
        if (this.B) {
            e0();
            Q();
            U();
            R(true);
            if (bp0Var.k) {
                bp0Var.g = true;
            } else {
                this.g.d();
                bp0Var.g = false;
            }
            this.B = false;
            f0(false);
        } else if (bp0Var.k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        go0 go0Var = this.o;
        if (go0Var != null) {
            bp0Var.e = go0Var.a();
        } else {
            bp0Var.e = 0;
        }
        e0();
        this.p.b.n(i, i2);
        f0(false);
        bp0Var.g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (M()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof yo0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        yo0 yo0Var = (yo0) parcelable;
        this.f = yo0Var;
        super.onRestoreInstanceState(yo0Var.d);
        oo0 oo0Var = this.p;
        if (oo0Var == null || (parcelable2 = this.f.f) == null) {
            return;
        }
        oo0Var.h0(parcelable2);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        yo0 yo0Var = new yo0(super.onSaveInstanceState());
        yo0 yo0Var2 = this.f;
        if (yo0Var2 != null) {
            yo0Var.f = yo0Var2.f;
            return yo0Var;
        }
        oo0 oo0Var = this.p;
        if (oo0Var != null) {
            yo0Var.f = oo0Var.i0();
            return yo0Var;
        }
        yo0Var.f = null;
        return yo0Var;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.M = null;
        this.K = null;
        this.L = null;
        this.J = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fb A[PHI: r1
      0x00fb: PHI (r1v64 int) = (r1v49 int), (r1v68 int) binds: [B:50:0x00e6, B:55:0x00f7] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        /*
            Method dump skipped, instructions count: 944
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0398  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [ep0] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p() {
        /*
            Method dump skipped, instructions count: 1021
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.p():void");
    }

    public final void q() {
        View viewB;
        e51 e51Var;
        bp0 bp0Var = this.i0;
        bp0Var.a(1);
        A(bp0Var);
        bp0Var.i = false;
        e0();
        mo moVar = this.i;
        zu0 zu0Var = (zu0) moVar.d;
        zu0 zu0Var2 = (zu0) moVar.d;
        zu0Var.clear();
        c90 c90Var = (c90) moVar.e;
        c90Var.a();
        Q();
        U();
        View focusedChild = (this.e0 && hasFocus() && this.o != null) ? getFocusedChild() : null;
        ep0 ep0VarI = (focusedChild == null || (viewB = B(focusedChild)) == null) ? null : I(viewB);
        if (ep0VarI == null) {
            bp0Var.m = -1L;
            bp0Var.l = -1;
            bp0Var.n = -1;
        } else {
            bp0Var.m = this.o.b ? ep0VarI.e : -1L;
            bp0Var.l = this.E ? -1 : ep0VarI.i() ? ep0VarI.d : ep0VarI.b();
            View focusedChild2 = ep0VarI.a;
            int id = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id = focusedChild2.getId();
                }
            }
            bp0Var.n = id;
        }
        bp0Var.h = bp0Var.j && this.m0;
        this.m0 = false;
        this.l0 = false;
        bp0Var.g = bp0Var.k;
        bp0Var.e = this.o.a();
        D(this.q0);
        boolean z = bp0Var.j;
        pa1 pa1Var = this.h;
        if (z) {
            int iJ = pa1Var.j();
            for (int i = 0; i < iJ; i++) {
                ep0 ep0VarJ = J(pa1Var.i(i));
                if (!ep0VarJ.p() && (!ep0VarJ.g() || this.o.b)) {
                    ko0 ko0Var = this.N;
                    ko0.b(ep0VarJ);
                    ep0VarJ.d();
                    ko0Var.getClass();
                    mb1 mb1Var = new mb1();
                    mb1Var.a(ep0VarJ);
                    e51 e51VarA = (e51) zu0Var2.getOrDefault(ep0VarJ, null);
                    if (e51VarA == null) {
                        e51VarA = e51.a();
                        zu0Var2.put(ep0VarJ, e51VarA);
                    }
                    e51VarA.b = mb1Var;
                    e51VarA.a |= 4;
                    if (bp0Var.h && ep0VarJ.l() && !ep0VarJ.i() && !ep0VarJ.p() && !ep0VarJ.g()) {
                        c90Var.d(H(ep0VarJ), ep0VarJ);
                    }
                }
            }
        }
        if (bp0Var.k) {
            int iN = pa1Var.n();
            for (int i2 = 0; i2 < iN; i2++) {
                ep0 ep0VarJ2 = J(pa1Var.m(i2));
                if (!ep0VarJ2.p() && ep0VarJ2.d == -1) {
                    ep0VarJ2.d = ep0VarJ2.c;
                }
            }
            boolean z2 = bp0Var.f;
            bp0Var.f = false;
            this.p.f0(this.e, bp0Var);
            bp0Var.f = z2;
            for (int i3 = 0; i3 < pa1Var.j(); i3++) {
                ep0 ep0VarJ3 = J(pa1Var.i(i3));
                if (!ep0VarJ3.p() && ((e51Var = (e51) zu0Var2.getOrDefault(ep0VarJ3, null)) == null || (e51Var.a & 4) == 0)) {
                    ko0.b(ep0VarJ3);
                    boolean z3 = (ep0VarJ3.j & 8192) != 0;
                    ko0 ko0Var2 = this.N;
                    ep0VarJ3.d();
                    ko0Var2.getClass();
                    mb1 mb1Var2 = new mb1();
                    mb1Var2.a(ep0VarJ3);
                    if (z3) {
                        W(ep0VarJ3, mb1Var2);
                    } else {
                        e51 e51VarA2 = (e51) zu0Var2.getOrDefault(ep0VarJ3, null);
                        if (e51VarA2 == null) {
                            e51VarA2 = e51.a();
                            zu0Var2.put(ep0VarJ3, e51VarA2);
                        }
                        e51VarA2.a |= 2;
                        e51VarA2.b = mb1Var2;
                    }
                }
            }
            k();
        } else {
            k();
        }
        R(true);
        f0(false);
        bp0Var.d = 2;
    }

    public final void r() {
        e0();
        Q();
        bp0 bp0Var = this.i0;
        bp0Var.a(6);
        this.g.d();
        bp0Var.e = this.o.a();
        bp0Var.c = 0;
        bp0Var.g = false;
        this.p.f0(this.e, bp0Var);
        bp0Var.f = false;
        this.f = null;
        bp0Var.j = bp0Var.j && this.N != null;
        bp0Var.d = 4;
        R(true);
        f0(false);
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        ep0 ep0VarJ = J(view);
        if (ep0VarJ != null) {
            if (ep0VarJ.k()) {
                ep0VarJ.j &= -257;
            } else if (!ep0VarJ.p()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + ep0VarJ + z());
            }
        }
        view.clearAnimation();
        o(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        q60 q60Var = this.p.e;
        if ((q60Var == null || !q60Var.e) && !M() && view2 != null) {
            Y(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.p.o0(this, view, rect, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ro0) arrayList.get(i)).c(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.w != 0 || this.y) {
            this.x = true;
        } else {
            super.requestLayout();
        }
    }

    public final boolean s(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().c(i, i2, iArr, iArr2, i3);
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        oo0 oo0Var = this.p;
        if (oo0Var == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.y) {
            return;
        }
        boolean zD = oo0Var.d();
        boolean zE = this.p.e();
        if (zD || zE) {
            if (!zD) {
                i = 0;
            }
            if (!zE) {
                i2 = 0;
            }
            a0(i, i2, null);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!M()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.A |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(gp0 gp0Var) {
        this.p0 = gp0Var;
        w41.l(this, gp0Var);
    }

    public void setAdapter(go0 go0Var) {
        setLayoutFrozen(false);
        go0 go0Var2 = this.o;
        xo0 xo0Var = this.d;
        if (go0Var2 != null) {
            go0Var2.a.unregisterObserver(xo0Var);
            this.o.getClass();
        }
        ko0 ko0Var = this.N;
        if (ko0Var != null) {
            ko0Var.e();
        }
        oo0 oo0Var = this.p;
        vo0 vo0Var = this.e;
        if (oo0Var != null) {
            oo0Var.k0(vo0Var);
            this.p.l0(vo0Var);
        }
        vo0Var.a.clear();
        vo0Var.d();
        r2 r2Var = this.g;
        r2Var.r((ArrayList) r2Var.c);
        r2Var.r((ArrayList) r2Var.d);
        r2Var.a = 0;
        go0 go0Var3 = this.o;
        this.o = go0Var;
        if (go0Var != null) {
            go0Var.a.registerObserver(xo0Var);
        }
        go0 go0Var4 = this.o;
        vo0Var.a.clear();
        vo0Var.d();
        uo0 uo0VarC = vo0Var.c();
        if (go0Var3 != null) {
            uo0VarC.b--;
        }
        if (uo0VarC.b == 0) {
            SparseArray sparseArray = uo0VarC.a;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((to0) sparseArray.valueAt(i)).a.clear();
            }
        }
        if (go0Var4 != null) {
            uo0VarC.b++;
        }
        this.i0.f = true;
        V(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(io0 io0Var) {
        if (io0Var == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.j) {
            this.M = null;
            this.K = null;
            this.L = null;
            this.J = null;
        }
        this.j = z;
        super.setClipToPadding(z);
        if (this.v) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(jo0 jo0Var) {
        jo0Var.getClass();
        this.I = jo0Var;
        this.M = null;
        this.K = null;
        this.L = null;
        this.J = null;
    }

    public void setHasFixedSize(boolean z) {
        this.u = z;
    }

    public void setItemAnimator(ko0 ko0Var) {
        ko0 ko0Var2 = this.N;
        if (ko0Var2 != null) {
            ko0Var2.e();
            this.N.a = null;
        }
        this.N = ko0Var;
        if (ko0Var != null) {
            ko0Var.a = this.n0;
        }
    }

    public void setItemViewCacheSize(int i) {
        vo0 vo0Var = this.e;
        vo0Var.e = i;
        vo0Var.k();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(oo0 oo0Var) {
        RecyclerView recyclerView;
        q60 q60Var;
        if (oo0Var == this.p) {
            return;
        }
        setScrollState(0);
        dp0 dp0Var = this.f0;
        dp0Var.j.removeCallbacks(dp0Var);
        dp0Var.f.abortAnimation();
        oo0 oo0Var2 = this.p;
        if (oo0Var2 != null && (q60Var = oo0Var2.e) != null) {
            q60Var.i();
        }
        oo0 oo0Var3 = this.p;
        vo0 vo0Var = this.e;
        if (oo0Var3 != null) {
            ko0 ko0Var = this.N;
            if (ko0Var != null) {
                ko0Var.e();
            }
            this.p.k0(vo0Var);
            this.p.l0(vo0Var);
            vo0Var.a.clear();
            vo0Var.d();
            if (this.t) {
                oo0 oo0Var4 = this.p;
                oo0Var4.g = false;
                oo0Var4.V(this);
            }
            this.p.x0(null);
            this.p = null;
        } else {
            vo0Var.a.clear();
            vo0Var.d();
        }
        pa1 pa1Var = this.h;
        ((zd) pa1Var.c).h();
        ArrayList arrayList = (ArrayList) pa1Var.d;
        int size = arrayList.size() - 1;
        while (true) {
            recyclerView = ((fo0) pa1Var.b).a;
            if (size < 0) {
                break;
            }
            ep0 ep0VarJ = J((View) arrayList.get(size));
            if (ep0VarJ != null) {
                int i = ep0VarJ.p;
                if (recyclerView.M()) {
                    ep0VarJ.q = i;
                    recyclerView.v0.add(ep0VarJ);
                } else {
                    View view = ep0VarJ.a;
                    WeakHashMap weakHashMap = w41.a;
                    view.setImportantForAccessibility(i);
                }
                ep0VarJ.p = 0;
            }
            arrayList.remove(size);
            size--;
        }
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            recyclerView.o(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.p = oo0Var;
        if (oo0Var != null) {
            if (oo0Var.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(oo0Var);
                String strZ = oo0Var.b.z();
                sb.append(" is already attached to a RecyclerView:");
                sb.append(strZ);
                throw new IllegalArgumentException(sb.toString());
            }
            oo0Var.x0(this);
            if (this.t) {
                oo0 oo0Var5 = this.p;
                oo0Var5.g = true;
                oo0Var5.U(this);
            }
        }
        vo0Var.k();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            s7.h("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        jd0 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            ViewGroup viewGroup = scrollingChildHelper.c;
            WeakHashMap weakHashMap = w41.a;
            l41.z(viewGroup);
        }
        scrollingChildHelper.d = z;
    }

    public void setOnFlingListener(qo0 qo0Var) {
        this.W = qo0Var;
    }

    @Deprecated
    public void setOnScrollListener(so0 so0Var) {
        this.j0 = so0Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.e0 = z;
    }

    public void setRecycledViewPool(uo0 uo0Var) {
        vo0 vo0Var = this.e;
        if (vo0Var.g != null) {
            r0.b--;
        }
        vo0Var.g = uo0Var;
        if (uo0Var == null || vo0Var.h.getAdapter() == null) {
            return;
        }
        vo0Var.g.b++;
    }

    public void setScrollState(int i) {
        q60 q60Var;
        if (i == this.O) {
            return;
        }
        this.O = i;
        if (i != 2) {
            dp0 dp0Var = this.f0;
            dp0Var.j.removeCallbacks(dp0Var);
            dp0Var.f.abortAnimation();
            oo0 oo0Var = this.p;
            if (oo0Var != null && (q60Var = oo0Var.e) != null) {
                q60Var.i();
            }
        }
        oo0 oo0Var2 = this.p;
        if (oo0Var2 != null) {
            oo0Var2.j0(i);
        }
        so0 so0Var = this.j0;
        if (so0Var != null) {
            so0Var.a(this, i);
        }
        ArrayList arrayList = this.k0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((so0) this.k0.get(size)).a(this, i);
            }
        }
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.V = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.V = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(cp0 cp0Var) {
        this.e.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return getScrollingChildHelper().g(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        q60 q60Var;
        if (z != this.y) {
            i("Do not suppressLayout in layout or scroll");
            if (!z) {
                this.y = false;
                if (this.x && this.p != null && this.o != null) {
                    requestLayout();
                }
                this.x = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.y = true;
            this.z = true;
            setScrollState(0);
            dp0 dp0Var = this.f0;
            dp0Var.j.removeCallbacks(dp0Var);
            dp0Var.f.abortAnimation();
            oo0 oo0Var = this.p;
            if (oo0Var == null || (q60Var = oo0Var.e) == null) {
                return;
            }
            q60Var.i();
        }
    }

    public final void t(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().d(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public final void u(int i, int i2) {
        this.H++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        so0 so0Var = this.j0;
        if (so0Var != null) {
            so0Var.b(this, i, i2);
        }
        ArrayList arrayList = this.k0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((so0) this.k0.get(size)).b(this, i, i2);
            }
        }
        this.H--;
    }

    public final void v() {
        if (this.M != null) {
            return;
        }
        this.I.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.M = edgeEffect;
        if (this.j) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void w() {
        if (this.J != null) {
            return;
        }
        this.I.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.J = edgeEffect;
        if (this.j) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void x() {
        if (this.L != null) {
            return;
        }
        this.I.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.L = edgeEffect;
        if (this.j) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void y() {
        if (this.K != null) {
            return;
        }
        this.I.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.K = edgeEffect;
        if (this.j) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final String z() {
        return " " + super.toString() + ", adapter:" + this.o + ", layout:" + this.p + ", context:" + getContext();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        oo0 oo0Var = this.p;
        if (oo0Var != null) {
            return oo0Var.t(layoutParams);
        }
        s7.q("RecyclerView has no LayoutManager".concat(z()));
        return null;
    }

    public void setRecyclerListener(wo0 wo0Var) {
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, go.kiberportal.gojni.R.attr.recyclerViewStyle);
    }
}
