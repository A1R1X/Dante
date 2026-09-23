package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class oo0 {
    public pa1 a;
    public RecyclerView b;
    public final fa1 c;
    public final fa1 d;
    public q60 e;
    public boolean f;
    public boolean g;
    public final boolean h;
    public final boolean i;
    public int j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;

    public oo0() {
        mo0 mo0Var = new mo0(this, 0);
        mo0 mo0Var2 = new mo0(this, 1);
        this.c = new fa1(mo0Var);
        this.d = new fa1(mo0Var2);
        this.f = false;
        this.g = false;
        this.h = true;
        this.i = true;
    }

    public static int A(View view) {
        return view.getLeft() - ((po0) view.getLayoutParams()).b.left;
    }

    public static int B(View view) {
        Rect rect = ((po0) view.getLayoutParams()).b;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public static int C(View view) {
        Rect rect = ((po0) view.getLayoutParams()).b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public static int D(View view) {
        return view.getRight() + ((po0) view.getLayoutParams()).b.right;
    }

    public static int E(View view) {
        return view.getTop() - ((po0) view.getLayoutParams()).b.top;
    }

    public static int L(View view) {
        return ((po0) view.getLayoutParams()).a.c();
    }

    public static no0 M(Context context, AttributeSet attributeSet, int i, int i2) {
        no0 no0Var = new no0();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, jn0.a, i, i2);
        no0Var.a = typedArrayObtainStyledAttributes.getInt(0, 1);
        no0Var.b = typedArrayObtainStyledAttributes.getInt(10, 1);
        no0Var.c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        no0Var.d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return no0Var;
    }

    public static boolean Q(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    public static void R(View view, int i, int i2, int i3, int i4) {
        po0 po0Var = (po0) view.getLayoutParams();
        Rect rect = po0Var.b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) po0Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) po0Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) po0Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) po0Var).bottomMargin);
    }

    public static int g(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i2, i3) : size : Math.min(size, Math.max(i2, i3));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int w(boolean r4, int r5, int r6, int r7, int r8) {
        /*
            int r5 = r5 - r7
            r7 = 0
            int r5 = java.lang.Math.max(r7, r5)
            r0 = -2
            r1 = -1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            if (r4 == 0) goto L1d
            if (r8 < 0) goto L12
        L10:
            r6 = r3
            goto L30
        L12:
            if (r8 != r1) goto L1a
            if (r6 == r2) goto L22
            if (r6 == 0) goto L1a
            if (r6 == r3) goto L22
        L1a:
            r6 = r7
            r8 = r6
            goto L30
        L1d:
            if (r8 < 0) goto L20
            goto L10
        L20:
            if (r8 != r1) goto L24
        L22:
            r8 = r5
            goto L30
        L24:
            if (r8 != r0) goto L1a
            if (r6 == r2) goto L2e
            if (r6 != r3) goto L2b
            goto L2e
        L2b:
            r8 = r5
            r6 = r7
            goto L30
        L2e:
            r8 = r5
            r6 = r2
        L30:
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oo0.w(boolean, int, int, int, int):int");
    }

    public static int y(View view) {
        return view.getBottom() + ((po0) view.getLayoutParams()).b.bottom;
    }

    public final boolean A0(View view, int i, int i2, po0 po0Var) {
        return (this.h && Q(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) po0Var).width) && Q(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) po0Var).height)) ? false : true;
    }

    public abstract void B0(RecyclerView recyclerView, int i);

    public final void C0(q60 q60Var) {
        q60 q60Var2 = this.e;
        if (q60Var2 != null && q60Var != q60Var2 && q60Var2.e) {
            q60Var2.i();
        }
        this.e = q60Var;
        RecyclerView recyclerView = this.b;
        dp0 dp0Var = recyclerView.f0;
        dp0Var.j.removeCallbacks(dp0Var);
        dp0Var.f.abortAnimation();
        if (q60Var.h) {
            Log.w("RecyclerView", "An instance of " + q60Var.getClass().getSimpleName() + " was started more than once. Each instance of" + q60Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        q60Var.b = recyclerView;
        q60Var.c = this;
        int i = q60Var.a;
        if (i == -1) {
            s7.h("Invalid target position");
            return;
        }
        recyclerView.i0.a = i;
        q60Var.e = true;
        q60Var.d = true;
        q60Var.f = recyclerView.p.q(i);
        q60Var.b.f0.a();
        q60Var.h = true;
    }

    public boolean D0() {
        return false;
    }

    public final int F() {
        RecyclerView recyclerView = this.b;
        go0 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.a();
        }
        return 0;
    }

    public final int G() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = w41.a;
        return recyclerView.getLayoutDirection();
    }

    public final int H() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int I() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int J() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int K() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int N(vo0 vo0Var, bp0 bp0Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || recyclerView.o == null || !e()) {
            return 1;
        }
        return this.b.o.a();
    }

    public final void O(Rect rect, View view) {
        Matrix matrix;
        Rect rect2 = ((po0) view.getLayoutParams()).b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.b.n;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public abstract boolean P();

    public void S(int i) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            int iJ = recyclerView.h.j();
            for (int i2 = 0; i2 < iJ; i2++) {
                recyclerView.h.i(i2).offsetLeftAndRight(i);
            }
        }
    }

    public void T(int i) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            int iJ = recyclerView.h.j();
            for (int i2 = 0; i2 < iJ; i2++) {
                recyclerView.h.i(i2).offsetTopAndBottom(i);
            }
        }
    }

    public abstract void V(RecyclerView recyclerView);

    public abstract View W(View view, int i, vo0 vo0Var, bp0 bp0Var);

    public void X(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.b;
        vo0 vo0Var = recyclerView.e;
        if (accessibilityEvent == null) {
            return;
        }
        boolean z = true;
        if (!recyclerView.canScrollVertically(1) && !this.b.canScrollVertically(-1) && !this.b.canScrollHorizontally(-1) && !this.b.canScrollHorizontally(1)) {
            z = false;
        }
        accessibilityEvent.setScrollable(z);
        go0 go0Var = this.b.o;
        if (go0Var != null) {
            accessibilityEvent.setItemCount(go0Var.a());
        }
    }

    public void Y(vo0 vo0Var, bp0 bp0Var, View view, z0 z0Var) {
        z0Var.i(y0.a(false, e() ? L(view) : 0, 1, d() ? L(view) : 0, 1));
    }

    public final void Z(View view, z0 z0Var) {
        ep0 ep0VarJ = RecyclerView.J(view);
        if (ep0VarJ == null || ep0VarJ.i()) {
            return;
        }
        pa1 pa1Var = this.a;
        if (((ArrayList) pa1Var.d).contains(ep0VarJ.a)) {
            return;
        }
        RecyclerView recyclerView = this.b;
        Y(recyclerView.e, recyclerView.i0, view, z0Var);
    }

    public final void b(View view, int i, boolean z) {
        ep0 ep0VarJ = RecyclerView.J(view);
        if (z || ep0VarJ.i()) {
            zu0 zu0Var = (zu0) this.b.i.d;
            e51 e51VarA = (e51) zu0Var.getOrDefault(ep0VarJ, null);
            if (e51VarA == null) {
                e51VarA = e51.a();
                zu0Var.put(ep0VarJ, e51VarA);
            }
            e51VarA.a |= 1;
        } else {
            this.b.i.l(ep0VarJ);
        }
        po0 po0Var = (po0) view.getLayoutParams();
        if (ep0VarJ.q() || ep0VarJ.j()) {
            if (ep0VarJ.j()) {
                ep0VarJ.n.j(ep0VarJ);
            } else {
                ep0VarJ.j &= -33;
            }
            this.a.g(view, i, view.getLayoutParams(), false);
        } else {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.b;
            pa1 pa1Var = this.a;
            if (parent == recyclerView) {
                zd zdVar = (zd) pa1Var.c;
                int iIndexOfChild = ((fo0) pa1Var.b).a.indexOfChild(view);
                int iB = (iIndexOfChild == -1 || zdVar.d(iIndexOfChild)) ? -1 : iIndexOfChild - zdVar.b(iIndexOfChild);
                if (i == -1) {
                    i = this.a.j();
                }
                if (iB == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.z());
                }
                if (iB != i) {
                    oo0 oo0Var = this.b.p;
                    View viewU = oo0Var.u(iB);
                    if (viewU == null) {
                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iB + oo0Var.b.toString());
                    }
                    oo0Var.u(iB);
                    oo0Var.a.h(iB);
                    po0 po0Var2 = (po0) viewU.getLayoutParams();
                    ep0 ep0VarJ2 = RecyclerView.J(viewU);
                    boolean zI = ep0VarJ2.i();
                    RecyclerView recyclerView2 = oo0Var.b;
                    if (zI) {
                        zu0 zu0Var2 = (zu0) recyclerView2.i.d;
                        e51 e51VarA2 = (e51) zu0Var2.getOrDefault(ep0VarJ2, null);
                        if (e51VarA2 == null) {
                            e51VarA2 = e51.a();
                            zu0Var2.put(ep0VarJ2, e51VarA2);
                        }
                        e51VarA2.a = 1 | e51VarA2.a;
                    } else {
                        recyclerView2.i.l(ep0VarJ2);
                    }
                    oo0Var.a.g(viewU, i, po0Var2, ep0VarJ2.i());
                }
            } else {
                pa1Var.f(view, i, false);
                po0Var.c = true;
                q60 q60Var = this.e;
                if (q60Var != null && q60Var.e) {
                    q60Var.b.getClass();
                    ep0 ep0VarJ3 = RecyclerView.J(view);
                    if ((ep0VarJ3 != null ? ep0VarJ3.c() : -1) == q60Var.a) {
                        q60Var.f = view;
                    }
                }
            }
        }
        if (po0Var.d) {
            ep0VarJ.a.invalidate();
            po0Var.d = false;
        }
    }

    public void c(String str) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.i(str);
        }
    }

    public abstract boolean d();

    public abstract boolean e();

    public boolean f(po0 po0Var) {
        return po0Var != null;
    }

    public abstract void f0(vo0 vo0Var, bp0 bp0Var);

    public abstract void g0(bp0 bp0Var);

    public Parcelable i0() {
        return null;
    }

    public abstract int j(bp0 bp0Var);

    public abstract int k(bp0 bp0Var);

    public final void k0(vo0 vo0Var) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            if (!RecyclerView.J(u(iV)).p()) {
                View viewU = u(iV);
                n0(iV);
                vo0Var.f(viewU);
            }
        }
    }

    public abstract int l(bp0 bp0Var);

    public final void l0(vo0 vo0Var) {
        ArrayList arrayList;
        int size = vo0Var.a.size();
        int i = size - 1;
        while (true) {
            arrayList = vo0Var.a;
            if (i < 0) {
                break;
            }
            View view = ((ep0) arrayList.get(i)).a;
            ep0 ep0VarJ = RecyclerView.J(view);
            if (!ep0VarJ.p()) {
                ep0VarJ.o(false);
                if (ep0VarJ.k()) {
                    this.b.removeDetachedView(view, false);
                }
                ko0 ko0Var = this.b.N;
                if (ko0Var != null) {
                    ko0Var.d(ep0VarJ);
                }
                ep0VarJ.o(true);
                ep0 ep0VarJ2 = RecyclerView.J(view);
                ep0VarJ2.n = null;
                ep0VarJ2.o = false;
                ep0VarJ2.j &= -33;
                vo0Var.g(ep0VarJ2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = vo0Var.b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.b.invalidate();
        }
    }

    public abstract int m(bp0 bp0Var);

    public final void m0(View view, vo0 vo0Var) {
        pa1 pa1Var = this.a;
        fo0 fo0Var = (fo0) pa1Var.b;
        int iIndexOfChild = fo0Var.a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            if (((zd) pa1Var.c).g(iIndexOfChild)) {
                pa1Var.s(view);
            }
            fo0Var.h(iIndexOfChild);
        }
        vo0Var.f(view);
    }

    public abstract int n(bp0 bp0Var);

    public final void n0(int i) {
        if (u(i) != null) {
            pa1 pa1Var = this.a;
            int iK = pa1Var.k(i);
            fo0 fo0Var = (fo0) pa1Var.b;
            View childAt = fo0Var.a.getChildAt(iK);
            if (childAt == null) {
                return;
            }
            if (((zd) pa1Var.c).g(iK)) {
                pa1Var.s(childAt);
            }
            fo0Var.h(iK);
        }
    }

    public abstract int o(bp0 bp0Var);

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean o0(androidx.recyclerview.widget.RecyclerView r9, android.view.View r10, android.graphics.Rect r11, boolean r12, boolean r13) {
        /*
            r8 = this;
            int r0 = r8.I()
            int r1 = r8.K()
            int r2 = r8.n
            int r3 = r8.J()
            int r2 = r2 - r3
            int r3 = r8.o
            int r4 = r8.H()
            int r3 = r3 - r4
            int r4 = r10.getLeft()
            int r5 = r11.left
            int r4 = r4 + r5
            int r5 = r10.getScrollX()
            int r4 = r4 - r5
            int r5 = r10.getTop()
            int r6 = r11.top
            int r5 = r5 + r6
            int r10 = r10.getScrollY()
            int r5 = r5 - r10
            int r10 = r11.width()
            int r10 = r10 + r4
            int r11 = r11.height()
            int r11 = r11 + r5
            int r4 = r4 - r0
            r0 = 0
            int r6 = java.lang.Math.min(r0, r4)
            int r5 = r5 - r1
            int r1 = java.lang.Math.min(r0, r5)
            int r10 = r10 - r2
            int r2 = java.lang.Math.max(r0, r10)
            int r11 = r11 - r3
            int r11 = java.lang.Math.max(r0, r11)
            int r3 = r8.G()
            r7 = 1
            if (r3 != r7) goto L5c
            if (r2 == 0) goto L57
            goto L64
        L57:
            int r2 = java.lang.Math.max(r6, r10)
            goto L64
        L5c:
            if (r6 == 0) goto L5f
            goto L63
        L5f:
            int r6 = java.lang.Math.min(r4, r2)
        L63:
            r2 = r6
        L64:
            if (r1 == 0) goto L67
            goto L6b
        L67:
            int r1 = java.lang.Math.min(r5, r11)
        L6b:
            int[] r10 = new int[]{r2, r1}
            r11 = r10[r0]
            r10 = r10[r7]
            if (r13 == 0) goto Lae
            android.view.View r13 = r9.getFocusedChild()
            if (r13 != 0) goto L7c
            goto Lb3
        L7c:
            int r1 = r8.I()
            int r2 = r8.K()
            int r3 = r8.n
            int r4 = r8.J()
            int r3 = r3 - r4
            int r4 = r8.o
            int r5 = r8.H()
            int r4 = r4 - r5
            androidx.recyclerview.widget.RecyclerView r5 = r8.b
            android.graphics.Rect r5 = r5.l
            r8.z(r5, r13)
            int r8 = r5.left
            int r8 = r8 - r11
            if (r8 >= r3) goto Lb3
            int r8 = r5.right
            int r8 = r8 - r11
            if (r8 <= r1) goto Lb3
            int r8 = r5.top
            int r8 = r8 - r10
            if (r8 >= r4) goto Lb3
            int r8 = r5.bottom
            int r8 = r8 - r10
            if (r8 > r2) goto Lae
            goto Lb3
        Lae:
            if (r11 != 0) goto Lb4
            if (r10 == 0) goto Lb3
            goto Lb4
        Lb3:
            return r0
        Lb4:
            if (r12 == 0) goto Lba
            r9.scrollBy(r11, r10)
            return r7
        Lba:
            r9.d0(r11, r10, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oo0.o0(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
    }

    public final void p(vo0 vo0Var) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            ep0 ep0VarJ = RecyclerView.J(viewU);
            if (!ep0VarJ.p()) {
                if (!ep0VarJ.g() || ep0VarJ.i() || this.b.o.b) {
                    u(iV);
                    this.a.h(iV);
                    vo0Var.h(viewU);
                    this.b.i.l(ep0VarJ);
                } else {
                    n0(iV);
                    vo0Var.g(ep0VarJ);
                }
            }
        }
    }

    public final void p0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public View q(int i) {
        int iV = v();
        for (int i2 = 0; i2 < iV; i2++) {
            View viewU = u(i2);
            ep0 ep0VarJ = RecyclerView.J(viewU);
            if (ep0VarJ != null && ep0VarJ.c() == i && !ep0VarJ.p() && (this.b.i0.g || !ep0VarJ.i())) {
                return viewU;
            }
        }
        return null;
    }

    public abstract int q0(int i, vo0 vo0Var, bp0 bp0Var);

    public abstract po0 r();

    public abstract void r0(int i);

    public po0 s(Context context, AttributeSet attributeSet) {
        return new po0(context, attributeSet);
    }

    public abstract int s0(int i, vo0 vo0Var, bp0 bp0Var);

    public po0 t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof po0 ? new po0((po0) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new po0((ViewGroup.MarginLayoutParams) layoutParams) : new po0(layoutParams);
    }

    public final void t0(RecyclerView recyclerView) {
        u0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public final View u(int i) {
        pa1 pa1Var = this.a;
        if (pa1Var != null) {
            return pa1Var.i(i);
        }
        return null;
    }

    public final void u0(int i, int i2) {
        this.n = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.l = mode;
        if (mode == 0) {
            int[] iArr = RecyclerView.y0;
        }
        this.o = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.m = mode2;
        if (mode2 == 0) {
            int[] iArr2 = RecyclerView.y0;
        }
    }

    public final int v() {
        pa1 pa1Var = this.a;
        if (pa1Var != null) {
            return pa1Var.j();
        }
        return 0;
    }

    public void v0(Rect rect, int i, int i2) {
        int iJ = J() + I() + rect.width();
        int iH = H() + K() + rect.height();
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = w41.a;
        this.b.setMeasuredDimension(g(i, iJ, recyclerView.getMinimumWidth()), g(i2, iH, this.b.getMinimumHeight()));
    }

    public final void w0(int i, int i2) {
        int iV = v();
        if (iV == 0) {
            this.b.n(i, i2);
            return;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < iV; i7++) {
            View viewU = u(i7);
            Rect rect = this.b.l;
            z(rect, viewU);
            int i8 = rect.left;
            if (i8 < i6) {
                i6 = i8;
            }
            int i9 = rect.right;
            if (i9 > i3) {
                i3 = i9;
            }
            int i10 = rect.top;
            if (i10 < i4) {
                i4 = i10;
            }
            int i11 = rect.bottom;
            if (i11 > i5) {
                i5 = i11;
            }
        }
        this.b.l.set(i6, i4, i3, i5);
        v0(this.b.l, i, i2);
    }

    public int x(vo0 vo0Var, bp0 bp0Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || recyclerView.o == null || !d()) {
            return 1;
        }
        return this.b.o.a();
    }

    public final void x0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.b = null;
            this.a = null;
            this.n = 0;
            this.o = 0;
        } else {
            this.b = recyclerView;
            this.a = recyclerView.h;
            this.n = recyclerView.getWidth();
            this.o = recyclerView.getHeight();
        }
        this.l = 1073741824;
        this.m = 1073741824;
    }

    public final boolean y0(View view, int i, int i2, po0 po0Var) {
        return (!view.isLayoutRequested() && this.h && Q(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) po0Var).width) && Q(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) po0Var).height)) ? false : true;
    }

    public void z(Rect rect, View view) {
        int[] iArr = RecyclerView.y0;
        po0 po0Var = (po0) view.getLayoutParams();
        Rect rect2 = po0Var.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) po0Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) po0Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) po0Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) po0Var).bottomMargin);
    }

    public boolean z0() {
        return false;
    }

    public void b0() {
    }

    public void U(RecyclerView recyclerView) {
    }

    public void h0(Parcelable parcelable) {
    }

    public void j0(int i) {
    }

    public void a0(int i, int i2) {
    }

    public void c0(int i, int i2) {
    }

    public void d0(int i, int i2) {
    }

    public void e0(int i, int i2) {
    }

    public void i(int i, qz qzVar) {
    }

    public void h(int i, int i2, bp0 bp0Var, qz qzVar) {
    }
}
