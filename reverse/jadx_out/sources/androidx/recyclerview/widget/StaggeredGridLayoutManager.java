package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.ap0;
import defpackage.aw0;
import defpackage.bp0;
import defpackage.bt;
import defpackage.jc1;
import defpackage.mo;
import defpackage.no0;
import defpackage.oo0;
import defpackage.po0;
import defpackage.q60;
import defpackage.qz;
import defpackage.r50;
import defpackage.s7;
import defpackage.vo0;
import defpackage.w41;
import defpackage.wv0;
import defpackage.xv0;
import defpackage.y0;
import defpackage.z0;
import defpackage.z8;
import defpackage.zv0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends oo0 implements ap0 {
    public final mo B;
    public final int C;
    public boolean D;
    public boolean E;
    public zv0 F;
    public final Rect G;
    public final wv0 H;
    public final boolean I;
    public int[] J;
    public final z8 K;
    public final int p;
    public final aw0[] q;
    public final bt r;
    public final bt s;
    public final int t;
    public int u;
    public final r50 v;
    public boolean w;
    public final BitSet y;
    public boolean x = false;
    public int z = -1;
    public int A = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = -1;
        this.w = false;
        mo moVar = new mo();
        this.B = moVar;
        this.C = 2;
        this.G = new Rect();
        this.H = new wv0(this);
        this.I = true;
        this.K = new z8(16, this);
        no0 no0VarM = oo0.M(context, attributeSet, i, i2);
        int i3 = no0VarM.a;
        if (i3 != 0 && i3 != 1) {
            s7.h("invalid orientation.");
            throw null;
        }
        c(null);
        if (i3 != this.t) {
            this.t = i3;
            bt btVar = this.r;
            this.r = this.s;
            this.s = btVar;
            p0();
        }
        int i4 = no0VarM.b;
        c(null);
        if (i4 != this.p) {
            int[] iArr = (int[]) moVar.d;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            moVar.e = null;
            p0();
            this.p = i4;
            this.y = new BitSet(this.p);
            this.q = new aw0[this.p];
            for (int i5 = 0; i5 < this.p; i5++) {
                this.q[i5] = new aw0(this, i5);
            }
            p0();
        }
        boolean z = no0VarM.c;
        c(null);
        zv0 zv0Var = this.F;
        if (zv0Var != null && zv0Var.k != z) {
            zv0Var.k = z;
        }
        this.w = z;
        p0();
        r50 r50Var = new r50();
        r50Var.a = true;
        r50Var.f = 0;
        r50Var.g = 0;
        this.v = r50Var;
        this.r = bt.a(this, this.t);
        this.s = bt.a(this, 1 - this.t);
    }

    public static int e1(int i, int i2, int i3) {
        int mode;
        return (!(i2 == 0 && i3 == 0) && ((mode = View.MeasureSpec.getMode(i)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // defpackage.oo0
    public final void B0(RecyclerView recyclerView, int i) {
        q60 q60Var = new q60(recyclerView.getContext());
        q60Var.a = i;
        C0(q60Var);
    }

    @Override // defpackage.oo0
    public final boolean D0() {
        return this.F == null;
    }

    public final boolean E0() {
        int iL0;
        if (v() != 0 && this.C != 0 && this.g) {
            if (this.x) {
                iL0 = M0();
                L0();
            } else {
                iL0 = L0();
                M0();
            }
            if (iL0 == 0 && Q0() != null) {
                mo moVar = this.B;
                int[] iArr = (int[]) moVar.d;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                moVar.e = null;
                this.f = true;
                p0();
                return true;
            }
        }
        return false;
    }

    public final int F0(bp0 bp0Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return jc1.i(bp0Var, this.r, I0(z), H0(z), this, this.I, this.x);
    }

    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    public final int G0(vo0 vo0Var, r50 r50Var, bp0 bp0Var) {
        aw0[] aw0VarArr;
        BitSet bitSet;
        int i;
        aw0[] aw0VarArr2;
        aw0 aw0Var;
        ?? r5;
        int iH;
        int iC;
        int iC2;
        int iG;
        BitSet bitSet2;
        int i2;
        int i3;
        vo0 vo0Var2 = vo0Var;
        BitSet bitSet3 = this.y;
        int i4 = this.p;
        bitSet3.set(0, i4, true);
        r50 r50Var2 = this.v;
        int i5 = r50Var2.i ? r50Var.e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : r50Var.e == 1 ? r50Var.g + r50Var.b : r50Var.f - r50Var.b;
        int i6 = r50Var.e;
        int i7 = 0;
        while (true) {
            aw0VarArr = this.q;
            if (i7 >= i4) {
                break;
            }
            if (!aw0VarArr[i7].a.isEmpty()) {
                d1(aw0VarArr[i7], i6, i5);
            }
            i7++;
        }
        boolean z = this.x;
        bt btVar = this.r;
        int iG2 = z ? btVar.g() : btVar.k();
        boolean z2 = false;
        while (true) {
            int i8 = r50Var.c;
            if (i8 < 0 || i8 >= bp0Var.b() || (!r50Var2.i && bitSet3.isEmpty())) {
                break;
            }
            View view = vo0Var2.i(r50Var.c, Long.MAX_VALUE).a;
            r50Var.c += r50Var.d;
            xv0 xv0Var = (xv0) view.getLayoutParams();
            int iC3 = xv0Var.a.c();
            mo moVar = this.B;
            int[] iArr = (int[]) moVar.d;
            int i9 = (iArr == null || iC3 >= iArr.length) ? -1 : iArr[iC3];
            if (i9 == -1) {
                if (U0(r50Var.e)) {
                    i = i4;
                    i3 = i4 - 1;
                    i4 = -1;
                    i2 = -1;
                } else {
                    i = i4;
                    i2 = 1;
                    i3 = 0;
                }
                aw0 aw0Var2 = null;
                int i10 = i2;
                if (r50Var.e == 1) {
                    int iK = btVar.k();
                    aw0VarArr2 = aw0VarArr;
                    int i11 = i3;
                    int i12 = Integer.MAX_VALUE;
                    while (i11 != i4) {
                        int i13 = i11;
                        aw0 aw0Var3 = aw0VarArr2[i13];
                        BitSet bitSet4 = bitSet3;
                        int iF = aw0Var3.f(iK);
                        if (iF < i12) {
                            i12 = iF;
                            aw0Var2 = aw0Var3;
                        }
                        i11 = i13 + i10;
                        bitSet3 = bitSet4;
                    }
                    bitSet = bitSet3;
                } else {
                    bitSet = bitSet3;
                    aw0VarArr2 = aw0VarArr;
                    int iG3 = btVar.g();
                    int i14 = i3;
                    int i15 = Integer.MIN_VALUE;
                    while (i14 != i4) {
                        aw0 aw0Var4 = aw0VarArr2[i14];
                        int i16 = i4;
                        int iH2 = aw0Var4.h(iG3);
                        if (iH2 > i15) {
                            i15 = iH2;
                            aw0Var2 = aw0Var4;
                        }
                        i14 += i10;
                        i4 = i16;
                    }
                }
                aw0Var = aw0Var2;
                moVar.e(iC3);
                ((int[]) moVar.d)[iC3] = aw0Var.e;
            } else {
                bitSet = bitSet3;
                i = i4;
                aw0VarArr2 = aw0VarArr;
                aw0Var = aw0VarArr2[i9];
            }
            xv0Var.e = aw0Var;
            if (r50Var.e == 1) {
                r5 = 0;
                b(view, -1, false);
            } else {
                r5 = 0;
                b(view, 0, false);
            }
            int i17 = this.t;
            if (i17 == 1) {
                S0(view, oo0.w(r5, this.u, this.l, r5, ((ViewGroup.MarginLayoutParams) xv0Var).width), oo0.w(true, this.o, this.m, H() + K(), ((ViewGroup.MarginLayoutParams) xv0Var).height));
            } else {
                S0(view, oo0.w(true, this.n, this.l, J() + I(), ((ViewGroup.MarginLayoutParams) xv0Var).width), oo0.w(false, this.u, this.m, 0, ((ViewGroup.MarginLayoutParams) xv0Var).height));
            }
            if (r50Var.e == 1) {
                iC = aw0Var.f(iG2);
                iH = btVar.c(view) + iC;
            } else {
                iH = aw0Var.h(iG2);
                iC = iH - btVar.c(view);
            }
            int i18 = r50Var.e;
            aw0 aw0Var5 = xv0Var.e;
            if (i18 == 1) {
                aw0Var5.getClass();
                xv0 xv0Var2 = (xv0) view.getLayoutParams();
                xv0Var2.e = aw0Var5;
                ArrayList arrayList = aw0Var5.a;
                arrayList.add(view);
                aw0Var5.c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    aw0Var5.b = Integer.MIN_VALUE;
                }
                if (xv0Var2.a.i() || xv0Var2.a.l()) {
                    aw0Var5.d = aw0Var5.f.r.c(view) + aw0Var5.d;
                }
            } else {
                aw0Var5.getClass();
                xv0 xv0Var3 = (xv0) view.getLayoutParams();
                xv0Var3.e = aw0Var5;
                ArrayList arrayList2 = aw0Var5.a;
                arrayList2.add(0, view);
                aw0Var5.b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    aw0Var5.c = Integer.MIN_VALUE;
                }
                if (xv0Var3.a.i() || xv0Var3.a.l()) {
                    aw0Var5.d = aw0Var5.f.r.c(view) + aw0Var5.d;
                }
            }
            boolean zR0 = R0();
            bt btVar2 = this.s;
            if (zR0 && i17 == 1) {
                iG = btVar2.g() - (((i - 1) - aw0Var.e) * this.u);
                iC2 = iG - btVar2.c(view);
            } else {
                int iK2 = (aw0Var.e * this.u) + btVar2.k();
                int iC4 = btVar2.c(view) + iK2;
                iC2 = iK2;
                iG = iC4;
            }
            z2 = true;
            if (i17 == 1) {
                oo0.R(view, iC2, iC, iG, iH);
            } else {
                oo0.R(view, iC, iC2, iH, iG);
            }
            d1(aw0Var, r50Var2.e, i5);
            vo0Var2 = vo0Var;
            W0(vo0Var2, r50Var2);
            if (r50Var2.h && view.hasFocusable()) {
                bitSet2 = bitSet;
                bitSet2.set(aw0Var.e, false);
            } else {
                bitSet2 = bitSet;
            }
            bitSet3 = bitSet2;
            i4 = i;
            aw0VarArr = aw0VarArr2;
        }
        if (!z2) {
            W0(vo0Var2, r50Var2);
        }
        int iK3 = r50Var2.e == -1 ? btVar.k() - O0(btVar.k()) : N0(btVar.g()) - btVar.g();
        if (iK3 > 0) {
            return Math.min(r50Var.b, iK3);
        }
        return 0;
    }

    public final View H0(boolean z) {
        bt btVar = this.r;
        int iK = btVar.k();
        int iG = btVar.g();
        View view = null;
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            int iE = btVar.e(viewU);
            int iB = btVar.b(viewU);
            if (iB > iK && iE < iG) {
                if (iB <= iG || !z) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final View I0(boolean z) {
        bt btVar = this.r;
        int iK = btVar.k();
        int iG = btVar.g();
        int iV = v();
        View view = null;
        for (int i = 0; i < iV; i++) {
            View viewU = u(i);
            int iE = btVar.e(viewU);
            if (btVar.b(viewU) > iK && iE < iG) {
                if (iE >= iK || !z) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final void J0(vo0 vo0Var, bp0 bp0Var, boolean z) {
        int iG;
        int iN0 = N0(Integer.MIN_VALUE);
        if (iN0 != Integer.MIN_VALUE && (iG = this.r.g() - iN0) > 0) {
            int i = iG - (-a1(-iG, vo0Var, bp0Var));
            if (!z || i <= 0) {
                return;
            }
            this.r.o(i);
        }
    }

    public final void K0(vo0 vo0Var, bp0 bp0Var, boolean z) {
        int iK;
        int iO0 = O0(Integer.MAX_VALUE);
        if (iO0 != Integer.MAX_VALUE && (iK = iO0 - this.r.k()) > 0) {
            int iA1 = iK - a1(iK, vo0Var, bp0Var);
            if (!z || iA1 <= 0) {
                return;
            }
            this.r.o(-iA1);
        }
    }

    public final int L0() {
        if (v() == 0) {
            return 0;
        }
        return oo0.L(u(0));
    }

    public final int M0() {
        int iV = v();
        if (iV == 0) {
            return 0;
        }
        return oo0.L(u(iV - 1));
    }

    @Override // defpackage.oo0
    public final int N(vo0 vo0Var, bp0 bp0Var) {
        return this.t == 0 ? this.p : super.N(vo0Var, bp0Var);
    }

    public final int N0(int i) {
        int iF = this.q[0].f(i);
        for (int i2 = 1; i2 < this.p; i2++) {
            int iF2 = this.q[i2].f(i);
            if (iF2 > iF) {
                iF = iF2;
            }
        }
        return iF;
    }

    public final int O0(int i) {
        int iH = this.q[0].h(i);
        for (int i2 = 1; i2 < this.p; i2++) {
            int iH2 = this.q[i2].h(i);
            if (iH2 < iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    @Override // defpackage.oo0
    public final boolean P() {
        return this.C != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x007a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void P0(int r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.P0(int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x002a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View Q0() {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.Q0():android.view.View");
    }

    public final boolean R0() {
        return G() == 1;
    }

    @Override // defpackage.oo0
    public final void S(int i) {
        super.S(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            aw0 aw0Var = this.q[i2];
            int i3 = aw0Var.b;
            if (i3 != Integer.MIN_VALUE) {
                aw0Var.b = i3 + i;
            }
            int i4 = aw0Var.c;
            if (i4 != Integer.MIN_VALUE) {
                aw0Var.c = i4 + i;
            }
        }
    }

    public final void S0(View view, int i, int i2) {
        RecyclerView recyclerView = this.b;
        Rect rect = this.G;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.K(view));
        }
        xv0 xv0Var = (xv0) view.getLayoutParams();
        int iE1 = e1(i, ((ViewGroup.MarginLayoutParams) xv0Var).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) xv0Var).rightMargin + rect.right);
        int iE12 = e1(i2, ((ViewGroup.MarginLayoutParams) xv0Var).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) xv0Var).bottomMargin + rect.bottom);
        if (y0(view, iE1, iE12, xv0Var)) {
            view.measure(iE1, iE12);
        }
    }

    @Override // defpackage.oo0
    public final void T(int i) {
        super.T(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            aw0 aw0Var = this.q[i2];
            int i3 = aw0Var.b;
            if (i3 != Integer.MIN_VALUE) {
                aw0Var.b = i3 + i;
            }
            int i4 = aw0Var.c;
            if (i4 != Integer.MIN_VALUE) {
                aw0Var.c = i4 + i;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T0(defpackage.vo0 r18, defpackage.bp0 r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 1034
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.T0(vo0, bp0, boolean):void");
    }

    public final boolean U0(int i) {
        if (this.t == 0) {
            return (i == -1) != this.x;
        }
        return ((i == -1) == this.x) == R0();
    }

    @Override // defpackage.oo0
    public final void V(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.K);
        }
        for (int i = 0; i < this.p; i++) {
            this.q[i].b();
        }
        recyclerView.requestLayout();
    }

    public final void V0(int i, bp0 bp0Var) {
        int iL0;
        int i2;
        if (i > 0) {
            iL0 = M0();
            i2 = 1;
        } else {
            iL0 = L0();
            i2 = -1;
        }
        r50 r50Var = this.v;
        r50Var.a = true;
        c1(iL0, bp0Var);
        b1(i2);
        r50Var.c = iL0 + r50Var.d;
        r50Var.b = Math.abs(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x004f  */
    @Override // defpackage.oo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View W(android.view.View r9, int r10, defpackage.vo0 r11, defpackage.bp0 r12) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.W(android.view.View, int, vo0, bp0):android.view.View");
    }

    public final void W0(vo0 vo0Var, r50 r50Var) {
        if (!r50Var.a || r50Var.i) {
            return;
        }
        int i = r50Var.b;
        int i2 = r50Var.e;
        if (i == 0) {
            if (i2 == -1) {
                X0(vo0Var, r50Var.g);
                return;
            } else {
                Y0(vo0Var, r50Var.f);
                return;
            }
        }
        int i3 = this.p;
        aw0[] aw0VarArr = this.q;
        int i4 = 1;
        if (i2 == -1) {
            int i5 = r50Var.f;
            int iH = aw0VarArr[0].h(i5);
            while (i4 < i3) {
                int iH2 = aw0VarArr[i4].h(i5);
                if (iH2 > iH) {
                    iH = iH2;
                }
                i4++;
            }
            int i6 = i5 - iH;
            int iMin = r50Var.g;
            if (i6 >= 0) {
                iMin -= Math.min(i6, r50Var.b);
            }
            X0(vo0Var, iMin);
            return;
        }
        int i7 = r50Var.g;
        int iF = aw0VarArr[0].f(i7);
        while (i4 < i3) {
            int iF2 = aw0VarArr[i4].f(i7);
            if (iF2 < iF) {
                iF = iF2;
            }
            i4++;
        }
        int i8 = iF - r50Var.g;
        int iMin2 = r50Var.f;
        if (i8 >= 0) {
            iMin2 += Math.min(i8, r50Var.b);
        }
        Y0(vo0Var, iMin2);
    }

    @Override // defpackage.oo0
    public final void X(AccessibilityEvent accessibilityEvent) {
        super.X(accessibilityEvent);
        if (v() > 0) {
            View viewI0 = I0(false);
            View viewH0 = H0(false);
            if (viewI0 == null || viewH0 == null) {
                return;
            }
            int iL = oo0.L(viewI0);
            int iL2 = oo0.L(viewH0);
            if (iL < iL2) {
                accessibilityEvent.setFromIndex(iL);
                accessibilityEvent.setToIndex(iL2);
            } else {
                accessibilityEvent.setFromIndex(iL2);
                accessibilityEvent.setToIndex(iL);
            }
        }
    }

    public final void X0(vo0 vo0Var, int i) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            bt btVar = this.r;
            if (btVar.e(viewU) < i || btVar.n(viewU) < i) {
                return;
            }
            xv0 xv0Var = (xv0) viewU.getLayoutParams();
            xv0Var.getClass();
            if (xv0Var.e.a.size() == 1) {
                return;
            }
            aw0 aw0Var = xv0Var.e;
            ArrayList arrayList = aw0Var.a;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            xv0 xv0Var2 = (xv0) view.getLayoutParams();
            xv0Var2.e = null;
            if (xv0Var2.a.i() || xv0Var2.a.l()) {
                aw0Var.d -= aw0Var.f.r.c(view);
            }
            if (size == 1) {
                aw0Var.b = Integer.MIN_VALUE;
            }
            aw0Var.c = Integer.MIN_VALUE;
            m0(viewU, vo0Var);
        }
    }

    @Override // defpackage.oo0
    public final void Y(vo0 vo0Var, bp0 bp0Var, View view, z0 z0Var) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof xv0)) {
            Z(view, z0Var);
            return;
        }
        aw0 aw0Var = ((xv0) layoutParams).e;
        if (this.t == 0) {
            z0Var.i(y0.a(false, aw0Var == null ? -1 : aw0Var.e, 1, -1, -1));
        } else {
            z0Var.i(y0.a(false, -1, -1, aw0Var == null ? -1 : aw0Var.e, 1));
        }
    }

    public final void Y0(vo0 vo0Var, int i) {
        while (v() > 0) {
            View viewU = u(0);
            bt btVar = this.r;
            if (btVar.b(viewU) > i || btVar.m(viewU) > i) {
                return;
            }
            xv0 xv0Var = (xv0) viewU.getLayoutParams();
            xv0Var.getClass();
            if (xv0Var.e.a.size() == 1) {
                return;
            }
            aw0 aw0Var = xv0Var.e;
            ArrayList arrayList = aw0Var.a;
            View view = (View) arrayList.remove(0);
            xv0 xv0Var2 = (xv0) view.getLayoutParams();
            xv0Var2.e = null;
            if (arrayList.size() == 0) {
                aw0Var.c = Integer.MIN_VALUE;
            }
            if (xv0Var2.a.i() || xv0Var2.a.l()) {
                aw0Var.d -= aw0Var.f.r.c(view);
            }
            aw0Var.b = Integer.MIN_VALUE;
            m0(viewU, vo0Var);
        }
    }

    public final void Z0() {
        if (this.t == 1 || !R0()) {
            this.x = this.w;
        } else {
            this.x = !this.w;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    @Override // defpackage.ap0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.PointF a(int r4) {
        /*
            r3 = this;
            int r0 = r3.v()
            r1 = -1
            r2 = 1
            if (r0 != 0) goto Le
            boolean r4 = r3.x
            if (r4 == 0) goto L1b
        Lc:
            r1 = r2
            goto L1b
        Le:
            int r0 = r3.L0()
            if (r4 >= r0) goto L16
            r4 = r2
            goto L17
        L16:
            r4 = 0
        L17:
            boolean r0 = r3.x
            if (r4 == r0) goto Lc
        L1b:
            android.graphics.PointF r4 = new android.graphics.PointF
            r4.<init>()
            if (r1 != 0) goto L24
            r3 = 0
            return r3
        L24:
            int r3 = r3.t
            r0 = 0
            if (r3 != 0) goto L2f
            float r3 = (float) r1
            r4.x = r3
            r4.y = r0
            return r4
        L2f:
            r4.x = r0
            float r3 = (float) r1
            r4.y = r3
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.a(int):android.graphics.PointF");
    }

    @Override // defpackage.oo0
    public final void a0(int i, int i2) {
        P0(i, i2, 1);
    }

    public final int a1(int i, vo0 vo0Var, bp0 bp0Var) {
        if (v() == 0 || i == 0) {
            return 0;
        }
        V0(i, bp0Var);
        r50 r50Var = this.v;
        int iG0 = G0(vo0Var, r50Var, bp0Var);
        if (r50Var.b >= iG0) {
            i = i < 0 ? -iG0 : iG0;
        }
        this.r.o(-i);
        this.D = this.x;
        r50Var.b = 0;
        W0(vo0Var, r50Var);
        return i;
    }

    @Override // defpackage.oo0
    public final void b0() {
        mo moVar = this.B;
        int[] iArr = (int[]) moVar.d;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        moVar.e = null;
        p0();
    }

    public final void b1(int i) {
        r50 r50Var = this.v;
        r50Var.e = i;
        r50Var.d = this.x != (i == -1) ? -1 : 1;
    }

    @Override // defpackage.oo0
    public final void c(String str) {
        if (this.F == null) {
            super.c(str);
        }
    }

    @Override // defpackage.oo0
    public final void c0(int i, int i2) {
        P0(i, i2, 8);
    }

    public final void c1(int i, bp0 bp0Var) {
        int iL;
        int iL2;
        int i2;
        r50 r50Var = this.v;
        boolean z = false;
        r50Var.b = 0;
        r50Var.c = i;
        q60 q60Var = this.e;
        bt btVar = this.r;
        if (q60Var == null || !q60Var.e || (i2 = bp0Var.a) == -1) {
            iL = 0;
            iL2 = 0;
        } else {
            if (this.x == (i2 < i)) {
                iL = btVar.l();
                iL2 = 0;
            } else {
                iL2 = btVar.l();
                iL = 0;
            }
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || !recyclerView.j) {
            r50Var.g = btVar.f() + iL;
            r50Var.f = -iL2;
        } else {
            r50Var.f = btVar.k() - iL2;
            r50Var.g = btVar.g() + iL;
        }
        r50Var.h = false;
        r50Var.a = true;
        if (btVar.i() == 0 && btVar.f() == 0) {
            z = true;
        }
        r50Var.i = z;
    }

    @Override // defpackage.oo0
    public final boolean d() {
        return this.t == 0;
    }

    @Override // defpackage.oo0
    public final void d0(int i, int i2) {
        P0(i, i2, 2);
    }

    public final void d1(aw0 aw0Var, int i, int i2) {
        int i3 = aw0Var.d;
        int i4 = aw0Var.e;
        BitSet bitSet = this.y;
        if (i != -1) {
            int i5 = aw0Var.c;
            if (i5 == Integer.MIN_VALUE) {
                aw0Var.a();
                i5 = aw0Var.c;
            }
            if (i5 - i3 >= i2) {
                bitSet.set(i4, false);
                return;
            }
            return;
        }
        int i6 = aw0Var.b;
        if (i6 == Integer.MIN_VALUE) {
            View view = (View) aw0Var.a.get(0);
            xv0 xv0Var = (xv0) view.getLayoutParams();
            aw0Var.b = aw0Var.f.r.e(view);
            xv0Var.getClass();
            i6 = aw0Var.b;
        }
        if (i6 + i3 <= i2) {
            bitSet.set(i4, false);
        }
    }

    @Override // defpackage.oo0
    public final boolean e() {
        return this.t == 1;
    }

    @Override // defpackage.oo0
    public final void e0(int i, int i2) {
        P0(i, i2, 4);
    }

    @Override // defpackage.oo0
    public final boolean f(po0 po0Var) {
        return po0Var instanceof xv0;
    }

    @Override // defpackage.oo0
    public final void f0(vo0 vo0Var, bp0 bp0Var) {
        T0(vo0Var, bp0Var, true);
    }

    @Override // defpackage.oo0
    public final void g0(bp0 bp0Var) {
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.a();
    }

    @Override // defpackage.oo0
    public final void h(int i, int i2, bp0 bp0Var, qz qzVar) {
        r50 r50Var;
        int iF;
        if (this.t != 0) {
            i = i2;
        }
        if (v() == 0 || i == 0) {
            return;
        }
        V0(i, bp0Var);
        int[] iArr = this.J;
        int i3 = this.p;
        if (iArr == null || iArr.length < i3) {
            this.J = new int[i3];
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            r50Var = this.v;
            if (i4 >= i3) {
                break;
            }
            int i6 = r50Var.d;
            aw0[] aw0VarArr = this.q;
            if (i6 == -1) {
                int i7 = r50Var.f;
                iF = i7 - aw0VarArr[i4].h(i7);
            } else {
                iF = aw0VarArr[i4].f(r50Var.g) - r50Var.g;
            }
            if (iF >= 0) {
                this.J[i5] = iF;
                i5++;
            }
            i4++;
        }
        Arrays.sort(this.J, 0, i5);
        for (int i8 = 0; i8 < i5; i8++) {
            int i9 = r50Var.c;
            if (i9 < 0 || i9 >= bp0Var.b()) {
                return;
            }
            qzVar.a(r50Var.c, this.J[i8]);
            r50Var.c += r50Var.d;
        }
    }

    @Override // defpackage.oo0
    public final void h0(Parcelable parcelable) {
        if (parcelable instanceof zv0) {
            this.F = (zv0) parcelable;
            p0();
        }
    }

    @Override // defpackage.oo0
    public final Parcelable i0() {
        int iH;
        int iK;
        int[] iArr;
        zv0 zv0Var = this.F;
        if (zv0Var != null) {
            zv0 zv0Var2 = new zv0();
            zv0Var2.f = zv0Var.f;
            zv0Var2.d = zv0Var.d;
            zv0Var2.e = zv0Var.e;
            zv0Var2.g = zv0Var.g;
            zv0Var2.h = zv0Var.h;
            zv0Var2.i = zv0Var.i;
            zv0Var2.k = zv0Var.k;
            zv0Var2.l = zv0Var.l;
            zv0Var2.m = zv0Var.m;
            zv0Var2.j = zv0Var.j;
            return zv0Var2;
        }
        zv0 zv0Var3 = new zv0();
        zv0Var3.k = this.w;
        zv0Var3.l = this.D;
        zv0Var3.m = this.E;
        mo moVar = this.B;
        if (moVar == null || (iArr = (int[]) moVar.d) == null) {
            zv0Var3.h = 0;
        } else {
            zv0Var3.i = iArr;
            zv0Var3.h = iArr.length;
            zv0Var3.j = (ArrayList) moVar.e;
        }
        if (v() <= 0) {
            zv0Var3.d = -1;
            zv0Var3.e = -1;
            zv0Var3.f = 0;
            return zv0Var3;
        }
        zv0Var3.d = this.D ? M0() : L0();
        View viewH0 = this.x ? H0(true) : I0(true);
        zv0Var3.e = viewH0 != null ? oo0.L(viewH0) : -1;
        int i = this.p;
        zv0Var3.f = i;
        zv0Var3.g = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            boolean z = this.D;
            bt btVar = this.r;
            aw0[] aw0VarArr = this.q;
            if (z) {
                iH = aw0VarArr[i2].f(Integer.MIN_VALUE);
                if (iH != Integer.MIN_VALUE) {
                    iK = btVar.g();
                    iH -= iK;
                }
            } else {
                iH = aw0VarArr[i2].h(Integer.MIN_VALUE);
                if (iH != Integer.MIN_VALUE) {
                    iK = btVar.k();
                    iH -= iK;
                }
            }
            zv0Var3.g[i2] = iH;
        }
        return zv0Var3;
    }

    @Override // defpackage.oo0
    public final int j(bp0 bp0Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return jc1.h(bp0Var, this.r, I0(z), H0(z), this, this.I);
    }

    @Override // defpackage.oo0
    public final void j0(int i) {
        if (i == 0) {
            E0();
        }
    }

    @Override // defpackage.oo0
    public final int k(bp0 bp0Var) {
        return F0(bp0Var);
    }

    @Override // defpackage.oo0
    public final int l(bp0 bp0Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return jc1.j(bp0Var, this.r, I0(z), H0(z), this, this.I);
    }

    @Override // defpackage.oo0
    public final int m(bp0 bp0Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return jc1.h(bp0Var, this.r, I0(z), H0(z), this, this.I);
    }

    @Override // defpackage.oo0
    public final int n(bp0 bp0Var) {
        return F0(bp0Var);
    }

    @Override // defpackage.oo0
    public final int o(bp0 bp0Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return jc1.j(bp0Var, this.r, I0(z), H0(z), this, this.I);
    }

    @Override // defpackage.oo0
    public final int q0(int i, vo0 vo0Var, bp0 bp0Var) {
        return a1(i, vo0Var, bp0Var);
    }

    @Override // defpackage.oo0
    public final po0 r() {
        return this.t == 0 ? new xv0(-2, -1) : new xv0(-1, -2);
    }

    @Override // defpackage.oo0
    public final void r0(int i) {
        zv0 zv0Var = this.F;
        if (zv0Var != null && zv0Var.d != i) {
            zv0Var.g = null;
            zv0Var.f = 0;
            zv0Var.d = -1;
            zv0Var.e = -1;
        }
        this.z = i;
        this.A = Integer.MIN_VALUE;
        p0();
    }

    @Override // defpackage.oo0
    public final po0 s(Context context, AttributeSet attributeSet) {
        return new xv0(context, attributeSet);
    }

    @Override // defpackage.oo0
    public final int s0(int i, vo0 vo0Var, bp0 bp0Var) {
        return a1(i, vo0Var, bp0Var);
    }

    @Override // defpackage.oo0
    public final po0 t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new xv0((ViewGroup.MarginLayoutParams) layoutParams) : new xv0(layoutParams);
    }

    @Override // defpackage.oo0
    public final void v0(Rect rect, int i, int i2) {
        int iG;
        int iG2;
        int iJ = J() + I();
        int iH = H() + K();
        int i3 = this.t;
        int i4 = this.p;
        if (i3 == 1) {
            int iHeight = rect.height() + iH;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = w41.a;
            iG2 = oo0.g(i2, iHeight, recyclerView.getMinimumHeight());
            iG = oo0.g(i, (this.u * i4) + iJ, this.b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iJ;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = w41.a;
            iG = oo0.g(i, iWidth, recyclerView2.getMinimumWidth());
            iG2 = oo0.g(i2, (this.u * i4) + iH, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(iG, iG2);
    }

    @Override // defpackage.oo0
    public final int x(vo0 vo0Var, bp0 bp0Var) {
        return this.t == 1 ? this.p : super.x(vo0Var, bp0Var);
    }
}
