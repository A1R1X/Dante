package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import defpackage.bp0;
import defpackage.c40;
import defpackage.f00;
import defpackage.fa1;
import defpackage.gg0;
import defpackage.m60;
import defpackage.n60;
import defpackage.o60;
import defpackage.oo0;
import defpackage.po0;
import defpackage.qz;
import defpackage.s7;
import defpackage.vo0;
import defpackage.w41;
import defpackage.y0;
import defpackage.z0;
import java.util.Arrays;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean E;
    public int F;
    public int[] G;
    public View[] H;
    public final SparseIntArray I;
    public final SparseIntArray J;
    public final fa1 K;
    public final Rect L;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new fa1();
        this.L = new Rect();
        q1(oo0.M(context, attributeSet, i, i2).b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.oo0
    public final boolean D0() {
        return this.z == null && !this.E;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void F0(bp0 bp0Var, o60 o60Var, qz qzVar) {
        int i;
        int i2 = this.F;
        for (int i3 = 0; i3 < this.F && (i = o60Var.d) >= 0 && i < bp0Var.b() && i2 > 0; i3++) {
            qzVar.a(o60Var.d, Math.max(0, o60Var.g));
            this.K.getClass();
            i2--;
            o60Var.d += o60Var.e;
        }
    }

    @Override // defpackage.oo0
    public final int N(vo0 vo0Var, bp0 bp0Var) {
        if (this.p == 0) {
            return this.F;
        }
        if (bp0Var.b() < 1) {
            return 0;
        }
        return m1(bp0Var.b() - 1, vo0Var, bp0Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View R0(vo0 vo0Var, bp0 bp0Var, int i, int i2, int i3) {
        K0();
        int iK = this.r.k();
        int iG = this.r.g();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewU = u(i);
            int iL = oo0.L(viewU);
            if (iL >= 0 && iL < i3 && n1(iL, vo0Var, bp0Var) == 0) {
                if (((po0) viewU.getLayoutParams()).a.i()) {
                    if (view2 == null) {
                        view2 = viewU;
                    }
                } else {
                    if (this.r.e(viewU) < iG && this.r.b(viewU) >= iK) {
                        return viewU;
                    }
                    if (view == null) {
                        view = viewU;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e2, code lost:
    
        if (r13 == (r2 > r15)) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x013f, code lost:
    
        if (r16 == null) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0141, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0142, code lost:
    
        return r17;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.oo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View W(android.view.View r23, int r24, defpackage.vo0 r25, defpackage.bp0 r26) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.W(android.view.View, int, vo0, bp0):android.view.View");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v32 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void X0(vo0 vo0Var, bp0 bp0Var, o60 o60Var, n60 n60Var) {
        int i;
        int i2;
        int i3;
        int iD;
        int iD2;
        int I;
        int iW;
        int iW2;
        ?? r12;
        int i4;
        View viewB;
        int iJ = this.r.j();
        boolean z = iJ != 1073741824;
        int i5 = v() > 0 ? this.G[this.F] : 0;
        if (z) {
            r1();
        }
        boolean z2 = o60Var.e == 1;
        int iN1 = this.F;
        if (!z2) {
            iN1 = n1(o60Var.d, vo0Var, bp0Var) + o1(o60Var.d, vo0Var, bp0Var);
        }
        int i6 = 0;
        while (i6 < this.F && (i4 = o60Var.d) >= 0 && i4 < bp0Var.b() && iN1 > 0) {
            int i7 = o60Var.d;
            int iO1 = o1(i7, vo0Var, bp0Var);
            if (iO1 > this.F) {
                StringBuilder sb = new StringBuilder("Item at position ");
                sb.append(i7);
                sb.append(" requires ");
                sb.append(iO1);
                sb.append(" spans but GridLayoutManager has only ");
                s7.h(gg0.g(sb, this.F, " spans."));
                return;
            }
            iN1 -= iO1;
            if (iN1 < 0 || (viewB = o60Var.b(vo0Var)) == null) {
                break;
            }
            this.H[i6] = viewB;
            i6++;
        }
        if (i6 == 0) {
            n60Var.b = true;
            return;
        }
        if (z2) {
            i3 = 1;
            i2 = i6;
            i = 0;
        } else {
            i = i6 - 1;
            i2 = -1;
            i3 = -1;
        }
        int i8 = 0;
        while (i != i2) {
            View view = this.H[i];
            f00 f00Var = (f00) view.getLayoutParams();
            int iO12 = o1(oo0.L(view), vo0Var, bp0Var);
            f00Var.f = iO12;
            f00Var.e = i8;
            i8 += iO12;
            i += i3;
        }
        float f = 0.0f;
        int i9 = 0;
        for (int i10 = 0; i10 < i6; i10++) {
            View view2 = this.H[i10];
            if (o60Var.k != null) {
                r12 = 0;
                r12 = 0;
                if (z2) {
                    b(view2, -1, true);
                } else {
                    b(view2, 0, true);
                }
            } else if (z2) {
                r12 = 0;
                b(view2, -1, false);
            } else {
                r12 = 0;
                b(view2, 0, false);
            }
            RecyclerView recyclerView = this.b;
            Rect rect = this.L;
            if (recyclerView == null) {
                rect.set(r12, r12, r12, r12);
            } else {
                rect.set(recyclerView.K(view2));
            }
            p1(view2, iJ, r12);
            int iC = this.r.c(view2);
            if (iC > i9) {
                i9 = iC;
            }
            float fD = (this.r.d(view2) * 1.0f) / ((f00) view2.getLayoutParams()).f;
            if (fD > f) {
                f = fD;
            }
        }
        if (z) {
            j1(Math.max(Math.round(f * this.F), i5));
            i9 = 0;
            for (int i11 = 0; i11 < i6; i11++) {
                View view3 = this.H[i11];
                p1(view3, 1073741824, true);
                int iC2 = this.r.c(view3);
                if (iC2 > i9) {
                    i9 = iC2;
                }
            }
        }
        for (int i12 = 0; i12 < i6; i12++) {
            View view4 = this.H[i12];
            if (this.r.c(view4) != i9) {
                f00 f00Var2 = (f00) view4.getLayoutParams();
                Rect rect2 = f00Var2.b;
                int i13 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) f00Var2).topMargin + ((ViewGroup.MarginLayoutParams) f00Var2).bottomMargin;
                int i14 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) f00Var2).leftMargin + ((ViewGroup.MarginLayoutParams) f00Var2).rightMargin;
                int iL1 = l1(f00Var2.e, f00Var2.f);
                if (this.p == 1) {
                    iW2 = oo0.w(false, iL1, 1073741824, i14, ((ViewGroup.MarginLayoutParams) f00Var2).width);
                    iW = View.MeasureSpec.makeMeasureSpec(i9 - i13, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9 - i14, 1073741824);
                    iW = oo0.w(false, iL1, 1073741824, i13, ((ViewGroup.MarginLayoutParams) f00Var2).height);
                    iW2 = iMakeMeasureSpec;
                }
                if (A0(view4, iW2, iW, (po0) view4.getLayoutParams())) {
                    view4.measure(iW2, iW);
                }
            }
        }
        n60Var.a = i9;
        int i15 = this.p;
        int i16 = o60Var.f;
        int i17 = o60Var.b;
        if (i15 == 1) {
            if (i16 == -1) {
                i17 -= i9;
                iD2 = i17;
            } else {
                iD2 = i17 + i9;
            }
            I = 0;
            iD = 0;
        } else {
            if (i16 == -1) {
                I = i17 - i9;
                iD2 = 0;
                iD = i17;
            } else {
                iD = i17 + i9;
                iD2 = 0;
                I = i17;
            }
            i17 = iD2;
        }
        int i18 = 0;
        while (true) {
            View[] viewArr = this.H;
            if (i18 >= i6) {
                Arrays.fill(viewArr, (Object) null);
                return;
            }
            View view5 = viewArr[i18];
            f00 f00Var3 = (f00) view5.getLayoutParams();
            if (this.p != 1) {
                int iK = K() + this.G[f00Var3.e];
                i17 = iK;
                iD2 = this.r.d(view5) + iK;
            } else if (W0()) {
                int I2 = I() + this.G[this.F - f00Var3.e];
                iD = I2;
                I = I2 - this.r.d(view5);
            } else {
                I = I() + this.G[f00Var3.e];
                iD = this.r.d(view5) + I;
            }
            oo0.R(view5, I, i17, iD, iD2);
            if (f00Var3.a.i() || f00Var3.a.l()) {
                n60Var.c = true;
            }
            n60Var.d = view5.hasFocusable() | n60Var.d;
            i18++;
        }
    }

    @Override // defpackage.oo0
    public final void Y(vo0 vo0Var, bp0 bp0Var, View view, z0 z0Var) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof f00)) {
            Z(view, z0Var);
            return;
        }
        f00 f00Var = (f00) layoutParams;
        int iM1 = m1(f00Var.a.c(), vo0Var, bp0Var);
        int i = this.p;
        int i2 = f00Var.e;
        int i3 = f00Var.f;
        if (i == 0) {
            z0Var.i(y0.a(false, i2, i3, iM1, 1));
        } else {
            z0Var.i(y0.a(false, iM1, 1, i2, i3));
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Y0(vo0 vo0Var, bp0 bp0Var, m60 m60Var, int i) {
        r1();
        if (bp0Var.b() > 0 && !bp0Var.g) {
            boolean z = i == 1;
            int iN1 = n1(m60Var.b, vo0Var, bp0Var);
            if (z) {
                while (iN1 > 0) {
                    int i2 = m60Var.b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    m60Var.b = i3;
                    iN1 = n1(i3, vo0Var, bp0Var);
                }
            } else {
                int iB = bp0Var.b() - 1;
                int i4 = m60Var.b;
                while (i4 < iB) {
                    int i5 = i4 + 1;
                    int iN12 = n1(i5, vo0Var, bp0Var);
                    if (iN12 <= iN1) {
                        break;
                    }
                    i4 = i5;
                    iN1 = iN12;
                }
                m60Var.b = i4;
            }
        }
        k1();
    }

    @Override // defpackage.oo0
    public final void a0(int i, int i2) {
        fa1 fa1Var = this.K;
        fa1Var.r();
        ((SparseIntArray) fa1Var.c).clear();
    }

    @Override // defpackage.oo0
    public final void b0() {
        fa1 fa1Var = this.K;
        fa1Var.r();
        ((SparseIntArray) fa1Var.c).clear();
    }

    @Override // defpackage.oo0
    public final void c0(int i, int i2) {
        fa1 fa1Var = this.K;
        fa1Var.r();
        ((SparseIntArray) fa1Var.c).clear();
    }

    @Override // defpackage.oo0
    public final void d0(int i, int i2) {
        fa1 fa1Var = this.K;
        fa1Var.r();
        ((SparseIntArray) fa1Var.c).clear();
    }

    @Override // defpackage.oo0
    public final void e0(int i, int i2) {
        fa1 fa1Var = this.K;
        fa1Var.r();
        ((SparseIntArray) fa1Var.c).clear();
    }

    @Override // defpackage.oo0
    public final boolean f(po0 po0Var) {
        return po0Var instanceof f00;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.oo0
    public final void f0(vo0 vo0Var, bp0 bp0Var) {
        boolean z = bp0Var.g;
        SparseIntArray sparseIntArray = this.J;
        SparseIntArray sparseIntArray2 = this.I;
        if (z) {
            int iV = v();
            for (int i = 0; i < iV; i++) {
                f00 f00Var = (f00) u(i).getLayoutParams();
                int iC = f00Var.a.c();
                sparseIntArray2.put(iC, f00Var.f);
                sparseIntArray.put(iC, f00Var.e);
            }
        }
        super.f0(vo0Var, bp0Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void f1(boolean z) {
        if (z) {
            s7.u("GridLayoutManager does not support stack from end. Consider using reverse layout");
        } else {
            super.f1(false);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.oo0
    public final void g0(bp0 bp0Var) {
        super.g0(bp0Var);
        this.E = false;
    }

    public final void j1(int i) {
        int i2;
        int[] iArr = this.G;
        int i3 = this.F;
        if (iArr == null || iArr.length != i3 + 1 || iArr[iArr.length - 1] != i) {
            iArr = new int[i3 + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i / i3;
        int i6 = i % i3;
        int i7 = 0;
        for (int i8 = 1; i8 <= i3; i8++) {
            i4 += i6;
            if (i4 <= 0 || i3 - i4 >= i6) {
                i2 = i5;
            } else {
                i2 = i5 + 1;
                i4 -= i3;
            }
            i7 += i2;
            iArr[i8] = i7;
        }
        this.G = iArr;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.oo0
    public final int k(bp0 bp0Var) {
        return H0(bp0Var);
    }

    public final void k1() {
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.oo0
    public final int l(bp0 bp0Var) {
        return I0(bp0Var);
    }

    public final int l1(int i, int i2) {
        if (this.p != 1 || !W0()) {
            int[] iArr = this.G;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.G;
        int i3 = this.F;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    public final int m1(int i, vo0 vo0Var, bp0 bp0Var) {
        boolean z = bp0Var.g;
        fa1 fa1Var = this.K;
        if (!z) {
            int i2 = this.F;
            fa1Var.getClass();
            return fa1.q(i, i2);
        }
        int iB = vo0Var.b(i);
        if (iB != -1) {
            int i3 = this.F;
            fa1Var.getClass();
            return fa1.q(iB, i3);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.oo0
    public final int n(bp0 bp0Var) {
        return H0(bp0Var);
    }

    public final int n1(int i, vo0 vo0Var, bp0 bp0Var) {
        boolean z = bp0Var.g;
        fa1 fa1Var = this.K;
        if (!z) {
            int i2 = this.F;
            fa1Var.getClass();
            return i % i2;
        }
        int i3 = this.J.get(i, -1);
        if (i3 != -1) {
            return i3;
        }
        int iB = vo0Var.b(i);
        if (iB != -1) {
            int i4 = this.F;
            fa1Var.getClass();
            return iB % i4;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.oo0
    public final int o(bp0 bp0Var) {
        return I0(bp0Var);
    }

    public final int o1(int i, vo0 vo0Var, bp0 bp0Var) {
        boolean z = bp0Var.g;
        fa1 fa1Var = this.K;
        if (!z) {
            fa1Var.getClass();
            return 1;
        }
        int i2 = this.I.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        if (vo0Var.b(i) != -1) {
            fa1Var.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    public final void p1(View view, int i, boolean z) {
        int iW;
        int iW2;
        f00 f00Var = (f00) view.getLayoutParams();
        Rect rect = f00Var.b;
        int i2 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) f00Var).topMargin + ((ViewGroup.MarginLayoutParams) f00Var).bottomMargin;
        int i3 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) f00Var).leftMargin + ((ViewGroup.MarginLayoutParams) f00Var).rightMargin;
        int iL1 = l1(f00Var.e, f00Var.f);
        if (this.p == 1) {
            iW2 = oo0.w(false, iL1, i, i3, ((ViewGroup.MarginLayoutParams) f00Var).width);
            iW = oo0.w(true, this.r.l(), this.m, i2, ((ViewGroup.MarginLayoutParams) f00Var).height);
        } else {
            int iW3 = oo0.w(false, iL1, i, i2, ((ViewGroup.MarginLayoutParams) f00Var).height);
            int iW4 = oo0.w(true, this.r.l(), this.l, i3, ((ViewGroup.MarginLayoutParams) f00Var).width);
            iW = iW3;
            iW2 = iW4;
        }
        po0 po0Var = (po0) view.getLayoutParams();
        if (z ? A0(view, iW2, iW, po0Var) : y0(view, iW2, iW, po0Var)) {
            view.measure(iW2, iW);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.oo0
    public final int q0(int i, vo0 vo0Var, bp0 bp0Var) {
        r1();
        k1();
        return super.q0(i, vo0Var, bp0Var);
    }

    public final void q1(int i) {
        if (i == this.F) {
            return;
        }
        this.E = true;
        if (i < 1) {
            s7.h(c40.k("Span count should be at least 1. Provided ", i));
            return;
        }
        this.F = i;
        this.K.r();
        p0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.oo0
    public final po0 r() {
        return this.p == 0 ? new f00(-2, -1) : new f00(-1, -2);
    }

    public final void r1() {
        int iH;
        int iK;
        if (this.p == 1) {
            iH = this.n - J();
            iK = I();
        } else {
            iH = this.o - H();
            iK = K();
        }
        j1(iH - iK);
    }

    @Override // defpackage.oo0
    public final po0 s(Context context, AttributeSet attributeSet) {
        f00 f00Var = new f00(context, attributeSet);
        f00Var.e = -1;
        f00Var.f = 0;
        return f00Var;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.oo0
    public final int s0(int i, vo0 vo0Var, bp0 bp0Var) {
        r1();
        k1();
        return super.s0(i, vo0Var, bp0Var);
    }

    @Override // defpackage.oo0
    public final po0 t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            f00 f00Var = new f00((ViewGroup.MarginLayoutParams) layoutParams);
            f00Var.e = -1;
            f00Var.f = 0;
            return f00Var;
        }
        f00 f00Var2 = new f00(layoutParams);
        f00Var2.e = -1;
        f00Var2.f = 0;
        return f00Var2;
    }

    @Override // defpackage.oo0
    public final void v0(Rect rect, int i, int i2) {
        int iG;
        int iG2;
        if (this.G == null) {
            super.v0(rect, i, i2);
        }
        int iJ = J() + I();
        int iH = H() + K();
        if (this.p == 1) {
            int iHeight = rect.height() + iH;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = w41.a;
            iG2 = oo0.g(i2, iHeight, recyclerView.getMinimumHeight());
            int[] iArr = this.G;
            iG = oo0.g(i, iArr[iArr.length - 1] + iJ, this.b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iJ;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = w41.a;
            iG = oo0.g(i, iWidth, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.G;
            iG2 = oo0.g(i2, iArr2[iArr2.length - 1] + iH, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(iG, iG2);
    }

    @Override // defpackage.oo0
    public final int x(vo0 vo0Var, bp0 bp0Var) {
        if (this.p == 1) {
            return this.F;
        }
        if (bp0Var.b() < 1) {
            return 0;
        }
        return m1(bp0Var.b() - 1, vo0Var, bp0Var) + 1;
    }

    public GridLayoutManager(int i) {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new fa1();
        this.L = new Rect();
        q1(i);
    }
}
