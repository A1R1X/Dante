package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.ap0;
import defpackage.bp0;
import defpackage.bt;
import defpackage.c40;
import defpackage.jc1;
import defpackage.m60;
import defpackage.n60;
import defpackage.no0;
import defpackage.o60;
import defpackage.oo0;
import defpackage.p60;
import defpackage.po0;
import defpackage.q60;
import defpackage.qz;
import defpackage.s7;
import defpackage.vo0;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class LinearLayoutManager extends oo0 implements ap0 {
    public final m60 A;
    public final n60 B;
    public final int C;
    public final int[] D;
    public int p;
    public o60 q;
    public bt r;
    public boolean s;
    public final boolean t;
    public boolean u;
    public boolean v;
    public final boolean w;
    public int x;
    public int y;
    public p60 z;

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new m60();
        this.B = new n60();
        this.C = 2;
        this.D = new int[2];
        no0 no0VarM = oo0.M(context, attributeSet, i, i2);
        e1(no0VarM.a);
        boolean z = no0VarM.c;
        c(null);
        if (z != this.t) {
            this.t = z;
            p0();
        }
        f1(no0VarM.d);
    }

    @Override // defpackage.oo0
    public void B0(RecyclerView recyclerView, int i) {
        q60 q60Var = new q60(recyclerView.getContext());
        q60Var.a = i;
        C0(q60Var);
    }

    @Override // defpackage.oo0
    public boolean D0() {
        return this.z == null && this.s == this.v;
    }

    public void E0(bp0 bp0Var, int[] iArr) {
        int i;
        int iL = bp0Var.a != -1 ? this.r.l() : 0;
        if (this.q.f == -1) {
            i = 0;
        } else {
            i = iL;
            iL = 0;
        }
        iArr[0] = iL;
        iArr[1] = i;
    }

    public void F0(bp0 bp0Var, o60 o60Var, qz qzVar) {
        int i = o60Var.d;
        if (i < 0 || i >= bp0Var.b()) {
            return;
        }
        qzVar.a(i, Math.max(0, o60Var.g));
    }

    public final int G0(bp0 bp0Var) {
        if (v() == 0) {
            return 0;
        }
        K0();
        bt btVar = this.r;
        boolean z = !this.w;
        return jc1.h(bp0Var, btVar, N0(z), M0(z), this, this.w);
    }

    public final int H0(bp0 bp0Var) {
        if (v() == 0) {
            return 0;
        }
        K0();
        bt btVar = this.r;
        boolean z = !this.w;
        return jc1.i(bp0Var, btVar, N0(z), M0(z), this, this.w, this.u);
    }

    public final int I0(bp0 bp0Var) {
        if (v() == 0) {
            return 0;
        }
        K0();
        bt btVar = this.r;
        boolean z = !this.w;
        return jc1.j(bp0Var, btVar, N0(z), M0(z), this, this.w);
    }

    public final int J0(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.p == 1) ? 1 : Integer.MIN_VALUE : this.p == 0 ? 1 : Integer.MIN_VALUE : this.p == 1 ? -1 : Integer.MIN_VALUE : this.p == 0 ? -1 : Integer.MIN_VALUE : (this.p != 1 && W0()) ? -1 : 1 : (this.p != 1 && W0()) ? 1 : -1;
    }

    public final void K0() {
        if (this.q == null) {
            o60 o60Var = new o60();
            o60Var.a = true;
            o60Var.h = 0;
            o60Var.i = 0;
            o60Var.k = null;
            this.q = o60Var;
        }
    }

    public final int L0(vo0 vo0Var, o60 o60Var, bp0 bp0Var, boolean z) {
        int i;
        int i2 = o60Var.c;
        int i3 = o60Var.g;
        if (i3 != Integer.MIN_VALUE) {
            if (i2 < 0) {
                o60Var.g = i3 + i2;
            }
            Z0(vo0Var, o60Var);
        }
        int i4 = o60Var.c + o60Var.h;
        while (true) {
            if ((!o60Var.l && i4 <= 0) || (i = o60Var.d) < 0 || i >= bp0Var.b()) {
                break;
            }
            n60 n60Var = this.B;
            n60Var.a = 0;
            n60Var.b = false;
            n60Var.c = false;
            n60Var.d = false;
            X0(vo0Var, bp0Var, o60Var, n60Var);
            if (!n60Var.b) {
                int i5 = o60Var.b;
                int i6 = n60Var.a;
                o60Var.b = (o60Var.f * i6) + i5;
                if (!n60Var.c || o60Var.k != null || !bp0Var.g) {
                    o60Var.c -= i6;
                    i4 -= i6;
                }
                int i7 = o60Var.g;
                if (i7 != Integer.MIN_VALUE) {
                    int i8 = i7 + i6;
                    o60Var.g = i8;
                    int i9 = o60Var.c;
                    if (i9 < 0) {
                        o60Var.g = i8 + i9;
                    }
                    Z0(vo0Var, o60Var);
                }
                if (z && n60Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - o60Var.c;
    }

    public final View M0(boolean z) {
        return this.u ? Q0(0, v(), z) : Q0(v() - 1, -1, z);
    }

    public final View N0(boolean z) {
        return this.u ? Q0(v() - 1, -1, z) : Q0(0, v(), z);
    }

    public final int O0() {
        View viewQ0 = Q0(v() - 1, -1, false);
        if (viewQ0 == null) {
            return -1;
        }
        return oo0.L(viewQ0);
    }

    @Override // defpackage.oo0
    public final boolean P() {
        return true;
    }

    public final View P0(int i, int i2) {
        int i3;
        int i4;
        K0();
        if (i2 <= i && i2 >= i) {
            return u(i);
        }
        if (this.r.e(u(i)) < this.r.k()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return this.p == 0 ? this.c.o(i, i2, i3, i4) : this.d.o(i, i2, i3, i4);
    }

    public final View Q0(int i, int i2, boolean z) {
        K0();
        int i3 = z ? 24579 : 320;
        return this.p == 0 ? this.c.o(i, i2, i3, 320) : this.d.o(i, i2, i3, 320);
    }

    public View R0(vo0 vo0Var, bp0 bp0Var, int i, int i2, int i3) {
        K0();
        int iK = this.r.k();
        int iG = this.r.g();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewU = u(i);
            int iL = oo0.L(viewU);
            if (iL >= 0 && iL < i3) {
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

    public final int S0(int i, vo0 vo0Var, bp0 bp0Var, boolean z) {
        int iG;
        int iG2 = this.r.g() - i;
        if (iG2 <= 0) {
            return 0;
        }
        int i2 = -c1(-iG2, vo0Var, bp0Var);
        int i3 = i + i2;
        if (!z || (iG = this.r.g() - i3) <= 0) {
            return i2;
        }
        this.r.o(iG);
        return iG + i2;
    }

    public final int T0(int i, vo0 vo0Var, bp0 bp0Var, boolean z) {
        int iK;
        int iK2 = i - this.r.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i2 = -c1(iK2, vo0Var, bp0Var);
        int i3 = i + i2;
        if (!z || (iK = i3 - this.r.k()) <= 0) {
            return i2;
        }
        this.r.o(-iK);
        return i2 - iK;
    }

    public final View U0() {
        return u(this.u ? 0 : v() - 1);
    }

    public final View V0() {
        return u(this.u ? v() - 1 : 0);
    }

    @Override // defpackage.oo0
    public View W(View view, int i, vo0 vo0Var, bp0 bp0Var) {
        int iJ0;
        b1();
        if (v() != 0 && (iJ0 = J0(i)) != Integer.MIN_VALUE) {
            K0();
            g1(iJ0, (int) (this.r.l() * 0.33333334f), false, bp0Var);
            o60 o60Var = this.q;
            o60Var.g = Integer.MIN_VALUE;
            o60Var.a = false;
            L0(vo0Var, o60Var, bp0Var, true);
            boolean z = this.u;
            View viewP0 = iJ0 == -1 ? z ? P0(v() - 1, -1) : P0(0, v()) : z ? P0(0, v()) : P0(v() - 1, -1);
            View viewV0 = iJ0 == -1 ? V0() : U0();
            if (!viewV0.hasFocusable()) {
                return viewP0;
            }
            if (viewP0 != null) {
                return viewV0;
            }
        }
        return null;
    }

    public final boolean W0() {
        return G() == 1;
    }

    @Override // defpackage.oo0
    public final void X(AccessibilityEvent accessibilityEvent) {
        super.X(accessibilityEvent);
        if (v() > 0) {
            View viewQ0 = Q0(0, v(), false);
            accessibilityEvent.setFromIndex(viewQ0 == null ? -1 : oo0.L(viewQ0));
            accessibilityEvent.setToIndex(O0());
        }
    }

    public void X0(vo0 vo0Var, bp0 bp0Var, o60 o60Var, n60 n60Var) {
        int i;
        int iD;
        int i2;
        int iD2;
        View viewB = o60Var.b(vo0Var);
        if (viewB == null) {
            n60Var.b = true;
            return;
        }
        po0 po0Var = (po0) viewB.getLayoutParams();
        List list = o60Var.k;
        boolean z = this.u;
        int i3 = o60Var.f;
        if (list == null) {
            if (z == (i3 == -1)) {
                b(viewB, -1, false);
            } else {
                b(viewB, 0, false);
            }
        } else {
            if (z == (i3 == -1)) {
                b(viewB, -1, true);
            } else {
                b(viewB, 0, true);
            }
        }
        po0 po0Var2 = (po0) viewB.getLayoutParams();
        Rect rectK = this.b.K(viewB);
        int i4 = rectK.left + rectK.right;
        int i5 = rectK.top + rectK.bottom;
        int iW = oo0.w(d(), this.n, this.l, J() + I() + ((ViewGroup.MarginLayoutParams) po0Var2).leftMargin + ((ViewGroup.MarginLayoutParams) po0Var2).rightMargin + i4, ((ViewGroup.MarginLayoutParams) po0Var2).width);
        int iW2 = oo0.w(e(), this.o, this.m, H() + K() + ((ViewGroup.MarginLayoutParams) po0Var2).topMargin + ((ViewGroup.MarginLayoutParams) po0Var2).bottomMargin + i5, ((ViewGroup.MarginLayoutParams) po0Var2).height);
        if (y0(viewB, iW, iW2, po0Var2)) {
            viewB.measure(iW, iW2);
        }
        n60Var.a = this.r.c(viewB);
        if (this.p == 1) {
            if (W0()) {
                iD2 = this.n - J();
                iD = iD2 - this.r.d(viewB);
            } else {
                int I = I();
                iD2 = this.r.d(viewB) + I;
                iD = I;
            }
            int i6 = o60Var.f;
            i2 = o60Var.b;
            int i7 = n60Var.a;
            if (i6 == -1) {
                int i8 = i2 - i7;
                i = i2;
                i2 = i8;
            } else {
                i = i7 + i2;
            }
        } else {
            int iK = K();
            int iD3 = this.r.d(viewB) + iK;
            int i9 = o60Var.f;
            int i10 = o60Var.b;
            int i11 = n60Var.a;
            if (i9 == -1) {
                int i12 = i10 - i11;
                iD2 = i10;
                i2 = iK;
                i = iD3;
                iD = i12;
            } else {
                int i13 = i10 + i11;
                i = iD3;
                iD = i10;
                i2 = iK;
                iD2 = i13;
            }
        }
        oo0.R(viewB, iD, i2, iD2, i);
        if (po0Var.a.i() || po0Var.a.l()) {
            n60Var.c = true;
        }
        n60Var.d = viewB.hasFocusable();
    }

    public final void Z0(vo0 vo0Var, o60 o60Var) {
        if (!o60Var.a || o60Var.l) {
            return;
        }
        int i = o60Var.g;
        int i2 = o60Var.i;
        if (o60Var.f == -1) {
            int iV = v();
            if (i < 0) {
                return;
            }
            int iF = (this.r.f() - i) + i2;
            if (this.u) {
                for (int i3 = 0; i3 < iV; i3++) {
                    View viewU = u(i3);
                    if (this.r.e(viewU) < iF || this.r.n(viewU) < iF) {
                        a1(vo0Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = iV - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View viewU2 = u(i5);
                if (this.r.e(viewU2) < iF || this.r.n(viewU2) < iF) {
                    a1(vo0Var, i4, i5);
                    return;
                }
            }
            return;
        }
        if (i < 0) {
            return;
        }
        int i6 = i - i2;
        int iV2 = v();
        if (!this.u) {
            for (int i7 = 0; i7 < iV2; i7++) {
                View viewU3 = u(i7);
                if (this.r.b(viewU3) > i6 || this.r.m(viewU3) > i6) {
                    a1(vo0Var, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = iV2 - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View viewU4 = u(i9);
            if (this.r.b(viewU4) > i6 || this.r.m(viewU4) > i6) {
                a1(vo0Var, i8, i9);
                return;
            }
        }
    }

    @Override // defpackage.ap0
    public final PointF a(int i) {
        if (v() == 0) {
            return null;
        }
        int i2 = (i < oo0.L(u(0))) != this.u ? -1 : 1;
        return this.p == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public final void a1(vo0 vo0Var, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                View viewU = u(i);
                n0(i);
                vo0Var.f(viewU);
                i--;
            }
            return;
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            View viewU2 = u(i3);
            n0(i3);
            vo0Var.f(viewU2);
        }
    }

    public final void b1() {
        if (this.p == 1 || !W0()) {
            this.u = this.t;
        } else {
            this.u = !this.t;
        }
    }

    @Override // defpackage.oo0
    public final void c(String str) {
        if (this.z == null) {
            super.c(str);
        }
    }

    public final int c1(int i, vo0 vo0Var, bp0 bp0Var) {
        if (v() != 0 && i != 0) {
            K0();
            this.q.a = true;
            int i2 = i > 0 ? 1 : -1;
            int iAbs = Math.abs(i);
            g1(i2, iAbs, true, bp0Var);
            o60 o60Var = this.q;
            int iL0 = L0(vo0Var, o60Var, bp0Var, false) + o60Var.g;
            if (iL0 >= 0) {
                if (iAbs > iL0) {
                    i = i2 * iL0;
                }
                this.r.o(-i);
                this.q.j = i;
                return i;
            }
        }
        return 0;
    }

    @Override // defpackage.oo0
    public final boolean d() {
        return this.p == 0;
    }

    public final void d1(int i, int i2) {
        this.x = i;
        this.y = i2;
        p60 p60Var = this.z;
        if (p60Var != null) {
            p60Var.d = -1;
        }
        p0();
    }

    @Override // defpackage.oo0
    public final boolean e() {
        return this.p == 1;
    }

    public final void e1(int i) {
        if (i != 0 && i != 1) {
            s7.h(c40.k("invalid orientation:", i));
            return;
        }
        c(null);
        if (i != this.p || this.r == null) {
            bt btVarA = bt.a(this, i);
            this.r = btVarA;
            this.A.a = btVarA;
            this.p = i;
            p0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x018d  */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v22 */
    @Override // defpackage.oo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void f0(defpackage.vo0 r18, defpackage.bp0 r19) {
        /*
            Method dump skipped, instructions count: 1192
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.f0(vo0, bp0):void");
    }

    public void f1(boolean z) {
        c(null);
        if (this.v == z) {
            return;
        }
        this.v = z;
        p0();
    }

    @Override // defpackage.oo0
    public void g0(bp0 bp0Var) {
        this.z = null;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.A.c();
    }

    public final void g1(int i, int i2, boolean z, bp0 bp0Var) {
        int iK;
        this.q.l = this.r.i() == 0 && this.r.f() == 0;
        this.q.f = i;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        E0(bp0Var, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        o60 o60Var = this.q;
        int i3 = z2 ? iMax2 : iMax;
        o60Var.h = i3;
        if (!z2) {
            iMax = iMax2;
        }
        o60Var.i = iMax;
        if (z2) {
            o60Var.h = this.r.h() + i3;
            View viewU0 = U0();
            o60 o60Var2 = this.q;
            o60Var2.e = this.u ? -1 : 1;
            int iL = oo0.L(viewU0);
            o60 o60Var3 = this.q;
            o60Var2.d = iL + o60Var3.e;
            o60Var3.b = this.r.b(viewU0);
            iK = this.r.b(viewU0) - this.r.g();
        } else {
            View viewV0 = V0();
            o60 o60Var4 = this.q;
            o60Var4.h = this.r.k() + o60Var4.h;
            o60 o60Var5 = this.q;
            o60Var5.e = this.u ? 1 : -1;
            int iL2 = oo0.L(viewV0);
            o60 o60Var6 = this.q;
            o60Var5.d = iL2 + o60Var6.e;
            o60Var6.b = this.r.e(viewV0);
            iK = (-this.r.e(viewV0)) + this.r.k();
        }
        o60 o60Var7 = this.q;
        o60Var7.c = i2;
        if (z) {
            o60Var7.c = i2 - iK;
        }
        o60Var7.g = iK;
    }

    @Override // defpackage.oo0
    public final void h(int i, int i2, bp0 bp0Var, qz qzVar) {
        if (this.p != 0) {
            i = i2;
        }
        if (v() == 0 || i == 0) {
            return;
        }
        K0();
        g1(i > 0 ? 1 : -1, Math.abs(i), true, bp0Var);
        F0(bp0Var, this.q, qzVar);
    }

    @Override // defpackage.oo0
    public final void h0(Parcelable parcelable) {
        if (parcelable instanceof p60) {
            this.z = (p60) parcelable;
            p0();
        }
    }

    public final void h1(int i, int i2) {
        this.q.c = this.r.g() - i2;
        o60 o60Var = this.q;
        o60Var.e = this.u ? -1 : 1;
        o60Var.d = i;
        o60Var.f = 1;
        o60Var.b = i2;
        o60Var.g = Integer.MIN_VALUE;
    }

    @Override // defpackage.oo0
    public final void i(int i, qz qzVar) {
        boolean z;
        int i2;
        p60 p60Var = this.z;
        if (p60Var == null || (i2 = p60Var.d) < 0) {
            b1();
            z = this.u;
            i2 = this.x;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = p60Var.f;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.C && i2 >= 0 && i2 < i; i4++) {
            qzVar.a(i2, 0);
            i2 += i3;
        }
    }

    @Override // defpackage.oo0
    public final Parcelable i0() {
        p60 p60Var = this.z;
        if (p60Var != null) {
            p60 p60Var2 = new p60();
            p60Var2.d = p60Var.d;
            p60Var2.e = p60Var.e;
            p60Var2.f = p60Var.f;
            return p60Var2;
        }
        p60 p60Var3 = new p60();
        if (v() <= 0) {
            p60Var3.d = -1;
            return p60Var3;
        }
        K0();
        boolean z = this.s ^ this.u;
        p60Var3.f = z;
        if (z) {
            View viewU0 = U0();
            p60Var3.e = this.r.g() - this.r.b(viewU0);
            p60Var3.d = oo0.L(viewU0);
            return p60Var3;
        }
        View viewV0 = V0();
        p60Var3.d = oo0.L(viewV0);
        p60Var3.e = this.r.e(viewV0) - this.r.k();
        return p60Var3;
    }

    public final void i1(int i, int i2) {
        this.q.c = i2 - this.r.k();
        o60 o60Var = this.q;
        o60Var.d = i;
        o60Var.e = this.u ? 1 : -1;
        o60Var.f = -1;
        o60Var.b = i2;
        o60Var.g = Integer.MIN_VALUE;
    }

    @Override // defpackage.oo0
    public final int j(bp0 bp0Var) {
        return G0(bp0Var);
    }

    @Override // defpackage.oo0
    public int k(bp0 bp0Var) {
        return H0(bp0Var);
    }

    @Override // defpackage.oo0
    public int l(bp0 bp0Var) {
        return I0(bp0Var);
    }

    @Override // defpackage.oo0
    public final int m(bp0 bp0Var) {
        return G0(bp0Var);
    }

    @Override // defpackage.oo0
    public int n(bp0 bp0Var) {
        return H0(bp0Var);
    }

    @Override // defpackage.oo0
    public int o(bp0 bp0Var) {
        return I0(bp0Var);
    }

    @Override // defpackage.oo0
    public final View q(int i) {
        int iV = v();
        if (iV == 0) {
            return null;
        }
        int iL = i - oo0.L(u(0));
        if (iL >= 0 && iL < iV) {
            View viewU = u(iL);
            if (oo0.L(viewU) == i) {
                return viewU;
            }
        }
        return super.q(i);
    }

    @Override // defpackage.oo0
    public int q0(int i, vo0 vo0Var, bp0 bp0Var) {
        if (this.p == 1) {
            return 0;
        }
        return c1(i, vo0Var, bp0Var);
    }

    @Override // defpackage.oo0
    public po0 r() {
        return new po0(-2, -2);
    }

    @Override // defpackage.oo0
    public final void r0(int i) {
        this.x = i;
        this.y = Integer.MIN_VALUE;
        p60 p60Var = this.z;
        if (p60Var != null) {
            p60Var.d = -1;
        }
        p0();
    }

    @Override // defpackage.oo0
    public int s0(int i, vo0 vo0Var, bp0 bp0Var) {
        if (this.p == 0) {
            return 0;
        }
        return c1(i, vo0Var, bp0Var);
    }

    @Override // defpackage.oo0
    public final boolean z0() {
        if (this.m != 1073741824 && this.l != 1073741824) {
            int iV = v();
            for (int i = 0; i < iV; i++) {
                ViewGroup.LayoutParams layoutParams = u(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.oo0
    public final void V(RecyclerView recyclerView) {
    }

    public LinearLayoutManager(int i) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new m60();
        this.B = new n60();
        this.C = 2;
        this.D = new int[2];
        e1(i);
        c(null);
        if (this.t) {
            this.t = false;
            p0();
        }
    }

    public void Y0(vo0 vo0Var, bp0 bp0Var, m60 m60Var, int i) {
    }
}
