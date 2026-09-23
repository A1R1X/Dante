package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ta extends z30 {
    public final /* synthetic */ int l;
    public final /* synthetic */ rk m;

    public /* synthetic */ ta(rk rkVar, int i) {
        this.l = i;
        this.m = rkVar;
    }

    @Override // defpackage.z30
    public int F(View view) {
        switch (this.l) {
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.m;
                return sideSheetBehavior.l + sideSheetBehavior.o;
            default:
                return super.F(view);
        }
    }

    @Override // defpackage.z30
    public int G() {
        switch (this.l) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.m;
                return bottomSheetBehavior.I ? bottomSheetBehavior.T : bottomSheetBehavior.G;
            default:
                return super.G();
        }
    }

    @Override // defpackage.z30
    public final void R(int i) {
        int i2 = this.l;
        rk rkVar = this.m;
        switch (i2) {
            case 0:
                if (i == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) rkVar;
                    if (bottomSheetBehavior.K) {
                        bottomSheetBehavior.C(1);
                        break;
                    }
                }
                break;
            default:
                if (i == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) rkVar;
                    if (sideSheetBehavior.g) {
                        sideSheetBehavior.r(1);
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.z30
    public final void S(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i3 = this.l;
        rk rkVar = this.m;
        switch (i3) {
            case 0:
                ((BottomSheetBehavior) rkVar).u(i2);
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) rkVar;
                WeakReference weakReference = sideSheetBehavior.q;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                    sideSheetBehavior.a.e0(marginLayoutParams, view.getLeft(), view.getRight());
                    view2.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.u;
                if (!linkedHashSet.isEmpty()) {
                    sideSheetBehavior.a.e(i);
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        it.next().getClass();
                        s7.m();
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e6  */
    @Override // defpackage.z30
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T(android.view.View r7, float r8, float r9) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta.T(android.view.View, float, float):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0046  */
    @Override // defpackage.z30
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d0(android.view.View r5, int r6) {
        /*
            r4 = this;
            int r0 = r4.l
            r1 = 1
            rk r4 = r4.m
            r2 = 0
            switch(r0) {
                case 0: goto L1d;
                default: goto L9;
            }
        L9:
            com.google.android.material.sidesheet.SideSheetBehavior r4 = (com.google.android.material.sidesheet.SideSheetBehavior) r4
            int r6 = r4.h
            if (r6 != r1) goto L10
            goto L1b
        L10:
            java.lang.ref.WeakReference r4 = r4.p
            if (r4 == 0) goto L1b
            java.lang.Object r4 = r4.get()
            if (r4 != r5) goto L1b
            goto L1c
        L1b:
            r1 = r2
        L1c:
            return r1
        L1d:
            com.google.android.material.bottomsheet.BottomSheetBehavior r4 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r4
            int r0 = r4.L
            if (r0 != r1) goto L24
            goto L54
        L24:
            boolean r3 = r4.a0
            if (r3 == 0) goto L29
            goto L54
        L29:
            r3 = 3
            if (r0 != r3) goto L46
            int r0 = r4.Y
            if (r0 != r6) goto L46
            java.lang.ref.WeakReference r6 = r4.V
            if (r6 == 0) goto L3b
            java.lang.Object r6 = r6.get()
            android.view.View r6 = (android.view.View) r6
            goto L3c
        L3b:
            r6 = 0
        L3c:
            if (r6 == 0) goto L46
            r0 = -1
            boolean r6 = r6.canScrollVertically(r0)
            if (r6 == 0) goto L46
            goto L54
        L46:
            java.lang.System.currentTimeMillis()
            java.lang.ref.WeakReference r4 = r4.U
            if (r4 == 0) goto L54
            java.lang.Object r4 = r4.get()
            if (r4 != r5) goto L54
            goto L55
        L54:
            r1 = r2
        L55:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta.d0(android.view.View, int):boolean");
    }

    @Override // defpackage.z30
    public final int l(View view, int i) {
        switch (this.l) {
            case 0:
                return view.getLeft();
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.m;
                return ym.j(i, sideSheetBehavior.a.A(), sideSheetBehavior.a.z());
        }
    }

    @Override // defpackage.z30
    public final int m(View view, int i) {
        switch (this.l) {
            case 0:
                return ym.j(i, ((BottomSheetBehavior) this.m).x(), G());
            default:
                return view.getTop();
        }
    }
}
