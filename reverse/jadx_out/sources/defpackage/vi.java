package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class vi {
    public final ConstraintLayout a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final /* synthetic */ ConstraintLayout h;

    public vi(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.h = constraintLayout;
        this.a = constraintLayout2;
    }

    public static boolean a(int i, int i2, int i3) {
        if (i == i2) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i3 == size;
        }
        return false;
    }

    public final void b(sj sjVar, ba baVar) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int iMax;
        int iMax2;
        boolean z;
        int baseline;
        int i;
        if (sjVar == null) {
            return;
        }
        pi piVar = sjVar.K;
        pi piVar2 = sjVar.I;
        if (sjVar.g0 == 8) {
            baVar.e = 0;
            baVar.f = 0;
            baVar.g = 0;
            return;
        }
        if (sjVar.T == null) {
            return;
        }
        uu0 uu0Var = ConstraintLayout.s;
        int i2 = baVar.a;
        int i3 = baVar.b;
        int i4 = baVar.c;
        int i5 = baVar.d;
        int i6 = this.b + this.c;
        int i7 = this.d;
        View view = sjVar.f0;
        int iU = gg0.u(i2);
        if (iU == 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        } else if (iU == 1) {
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i7, -2);
        } else if (iU == 2) {
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i7, -2);
            boolean z2 = sjVar.r == 1;
            int i8 = baVar.j;
            if (i8 == 1 || i8 == 2) {
                boolean z3 = view.getMeasuredHeight() == sjVar.k();
                if (baVar.j == 2 || !z2 || ((z2 && z3) || sjVar.A())) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(sjVar.q(), 1073741824);
                }
            }
        } else if (iU != 3) {
            iMakeMeasureSpec = 0;
        } else {
            int i9 = this.f;
            int i10 = piVar2 != null ? piVar2.g : 0;
            if (piVar != null) {
                i10 += piVar.g;
            }
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i9, i7 + i10, -1);
        }
        int iU2 = gg0.u(i3);
        if (iU2 == 0) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        } else if (iU2 == 1) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i6, -2);
        } else if (iU2 == 2) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i6, -2);
            boolean z4 = sjVar.s == 1;
            int i11 = baVar.j;
            if (i11 == 1 || i11 == 2) {
                boolean z5 = view.getMeasuredWidth() == sjVar.q();
                if (baVar.j == 2 || !z4 || ((z4 && z5) || sjVar.B())) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(sjVar.k(), 1073741824);
                }
            }
        } else if (iU2 != 3) {
            iMakeMeasureSpec2 = 0;
        } else {
            int i12 = this.g;
            int i13 = piVar2 != null ? sjVar.J.g : 0;
            if (piVar != null) {
                i13 += sjVar.L.g;
            }
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, i6 + i13, -1);
        }
        tj tjVar = (tj) sjVar.T;
        ConstraintLayout constraintLayout = this.h;
        if (tjVar != null && z11.p(constraintLayout.l, 256) && view.getMeasuredWidth() == sjVar.q() && view.getMeasuredWidth() < tjVar.q() && view.getMeasuredHeight() == sjVar.k() && view.getMeasuredHeight() < tjVar.k() && view.getBaseline() == sjVar.a0 && !sjVar.z() && a(sjVar.G, iMakeMeasureSpec, sjVar.q()) && a(sjVar.H, iMakeMeasureSpec2, sjVar.k())) {
            baVar.e = sjVar.q();
            baVar.f = sjVar.k();
            baVar.g = sjVar.a0;
            return;
        }
        boolean z6 = i2 == 3;
        boolean z7 = i3 == 3;
        boolean z8 = i3 == 4 || i3 == 1;
        boolean z9 = i2 == 4 || i2 == 1;
        boolean z10 = z6 && sjVar.W > 0.0f;
        boolean z11 = z7 && sjVar.W > 0.0f;
        if (view == null) {
            return;
        }
        ui uiVar = (ui) view.getLayoutParams();
        int i14 = baVar.j;
        if (i14 != 1 && i14 != 2 && z6 && sjVar.r == 0 && z7 && sjVar.s == 0) {
            i = -1;
            z = false;
            baseline = 0;
            iMax2 = 0;
            iMax = 0;
        } else {
            if ((view instanceof c61) && (sjVar instanceof zv)) {
                ((c61) view).j((zv) sjVar, iMakeMeasureSpec, iMakeMeasureSpec2);
            } else {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            sjVar.G = iMakeMeasureSpec;
            sjVar.H = iMakeMeasureSpec2;
            sjVar.g = false;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int baseline2 = view.getBaseline();
            int i15 = sjVar.u;
            iMax = i15 > 0 ? Math.max(i15, measuredWidth) : measuredWidth;
            int i16 = sjVar.v;
            if (i16 > 0) {
                iMax = Math.min(i16, iMax);
            }
            int i17 = sjVar.x;
            iMax2 = i17 > 0 ? Math.max(i17, measuredHeight) : measuredHeight;
            int i18 = iMakeMeasureSpec2;
            int i19 = sjVar.y;
            if (i19 > 0) {
                iMax2 = Math.min(i19, iMax2);
            }
            if (!z11.p(constraintLayout.l, 1)) {
                if (z10 && z8) {
                    iMax = (int) ((iMax2 * sjVar.W) + 0.5f);
                } else if (z11 && z9) {
                    iMax2 = (int) ((iMax / sjVar.W) + 0.5f);
                }
            }
            if (measuredWidth == iMax && measuredHeight == iMax2) {
                baseline = baseline2;
                i = -1;
                z = false;
            } else {
                if (measuredWidth != iMax) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                }
                int iMakeMeasureSpec3 = measuredHeight != iMax2 ? View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824) : i18;
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec3);
                sjVar.G = iMakeMeasureSpec;
                sjVar.H = iMakeMeasureSpec3;
                z = false;
                sjVar.g = false;
                int measuredWidth2 = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                iMax = measuredWidth2;
                iMax2 = measuredHeight2;
                i = -1;
            }
        }
        boolean z12 = baseline != i ? true : z;
        baVar.i = (iMax == baVar.c && iMax2 == baVar.d) ? z : true;
        boolean z13 = uiVar.c0 ? true : z12;
        if (z13 && baseline != -1 && sjVar.a0 != baseline) {
            baVar.i = true;
        }
        baVar.e = iMax;
        baVar.f = iMax2;
        baVar.h = z13;
        baVar.g = baseline;
    }
}
