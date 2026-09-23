package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kiberportal.lite.DnsSettingsActivity;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class m40 extends lo0 {
    public Rect A;
    public long B;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public final ir m;
    public int o;
    public int q;
    public RecyclerView r;
    public VelocityTracker t;
    public ArrayList u;
    public ArrayList v;
    public g81 x;
    public l40 y;
    public final ArrayList a = new ArrayList();
    public final float[] b = new float[2];
    public ep0 c = null;
    public int l = -1;
    public int n = 0;
    public final ArrayList p = new ArrayList();
    public final z8 s = new z8(10, this);
    public View w = null;
    public final i40 z = new i40(this);

    public m40(ir irVar) {
        this.m = irVar;
    }

    public static boolean m(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    @Override // defpackage.lo0
    public final void d(Rect rect, View view) {
        rect.setEmpty();
    }

    @Override // defpackage.lo0
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        float f;
        float f2;
        if (this.c != null) {
            float[] fArr = this.b;
            l(fArr);
            f = fArr[0];
            f2 = fArr[1];
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        ep0 ep0Var = this.c;
        this.m.getClass();
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            j40 j40Var = (j40) arrayList.get(i);
            ep0 ep0Var2 = j40Var.e;
            float f3 = j40Var.a;
            float f4 = j40Var.c;
            if (f3 == f4) {
                j40Var.i = ep0Var2.a.getTranslationX();
            } else {
                j40Var.i = ((f4 - f3) * j40Var.m) + f3;
            }
            float f5 = j40Var.b;
            float f6 = j40Var.d;
            if (f5 == f6) {
                j40Var.j = ep0Var2.a.getTranslationY();
            } else {
                j40Var.j = ((f6 - f5) * j40Var.m) + f5;
            }
            int iSave = canvas.save();
            ir.h(recyclerView, j40Var.e, j40Var.i, j40Var.j, false);
            canvas.restoreToCount(iSave);
        }
        if (ep0Var != null) {
            int iSave2 = canvas.save();
            ir.h(recyclerView, ep0Var, f, f2, true);
            canvas.restoreToCount(iSave2);
        }
    }

    @Override // defpackage.lo0
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        boolean z = false;
        if (this.c != null) {
            float[] fArr = this.b;
            l(fArr);
            float f = fArr[0];
            float f2 = fArr[1];
        }
        ep0 ep0Var = this.c;
        this.m.getClass();
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            j40 j40Var = (j40) arrayList.get(i);
            int iSave = canvas.save();
            View view = j40Var.e.a;
            canvas.restoreToCount(iSave);
        }
        if (ep0Var != null) {
            canvas.restoreToCount(canvas.save());
        }
        for (int i2 = size - 1; i2 >= 0; i2--) {
            j40 j40Var2 = (j40) arrayList.get(i2);
            boolean z2 = j40Var2.l;
            if (z2 && !j40Var2.h) {
                arrayList.remove(i2);
            } else if (!z2) {
                z = true;
            }
        }
        if (z) {
            recyclerView.invalidate();
        }
    }

    public final int g(int i) {
        if ((i & 12) == 0) {
            return 0;
        }
        int i2 = this.h > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.t;
        ir irVar = this.m;
        if (velocityTracker != null && this.l > -1) {
            float f = this.g;
            irVar.getClass();
            velocityTracker.computeCurrentVelocity(1000, f);
            float xVelocity = this.t.getXVelocity(this.l);
            float yVelocity = this.t.getYVelocity(this.l);
            int i3 = xVelocity > 0.0f ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i3 & i) != 0 && i2 == i3 && fAbs >= this.f && fAbs > Math.abs(yVelocity)) {
                return i3;
            }
        }
        float width = this.r.getWidth();
        irVar.getClass();
        float f2 = width * 0.5f;
        if ((i & i2) == 0 || Math.abs(this.h) <= f2) {
            return 0;
        }
        return i2;
    }

    public final void h(int i, int i2, MotionEvent motionEvent) {
        View viewK;
        if (this.c == null && i == 2 && this.n != 2) {
            this.m.getClass();
            if (this.r.getScrollState() == 1) {
                return;
            }
            oo0 layoutManager = this.r.getLayoutManager();
            int i3 = this.l;
            ep0 ep0VarI = null;
            if (i3 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i3);
                float x = motionEvent.getX(iFindPointerIndex) - this.d;
                float y = motionEvent.getY(iFindPointerIndex) - this.e;
                float fAbs = Math.abs(x);
                float fAbs2 = Math.abs(y);
                float f = this.q;
                if ((fAbs >= f || fAbs2 >= f) && ((fAbs <= fAbs2 || !layoutManager.d()) && ((fAbs2 <= fAbs || !layoutManager.e()) && (viewK = k(motionEvent)) != null))) {
                    ep0VarI = this.r.I(viewK);
                }
            }
            if (ep0VarI == null) {
                return;
            }
            RecyclerView recyclerView = this.r;
            WeakHashMap weakHashMap = w41.a;
            int iC = (ir.c(196611, recyclerView.getLayoutDirection()) & 65280) >> 8;
            if (iC == 0) {
                return;
            }
            float x2 = motionEvent.getX(i2);
            float y2 = motionEvent.getY(i2);
            float f2 = x2 - this.d;
            float f3 = y2 - this.e;
            float fAbs3 = Math.abs(f2);
            float fAbs4 = Math.abs(f3);
            float f4 = this.q;
            if (fAbs3 >= f4 || fAbs4 >= f4) {
                if (fAbs3 > fAbs4) {
                    if (f2 < 0.0f && (iC & 4) == 0) {
                        return;
                    }
                    if (f2 > 0.0f && (iC & 8) == 0) {
                        return;
                    }
                } else {
                    if (f3 < 0.0f && (iC & 1) == 0) {
                        return;
                    }
                    if (f3 > 0.0f && (iC & 2) == 0) {
                        return;
                    }
                }
                this.i = 0.0f;
                this.h = 0.0f;
                this.l = motionEvent.getPointerId(0);
                o(ep0VarI, 1);
            }
        }
    }

    public final int i(int i) {
        if ((i & 3) == 0) {
            return 0;
        }
        int i2 = this.i > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.t;
        ir irVar = this.m;
        if (velocityTracker != null && this.l > -1) {
            float f = this.g;
            irVar.getClass();
            velocityTracker.computeCurrentVelocity(1000, f);
            float xVelocity = this.t.getXVelocity(this.l);
            float yVelocity = this.t.getYVelocity(this.l);
            int i3 = yVelocity > 0.0f ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i3 & i) != 0 && i3 == i2 && fAbs >= this.f && fAbs > Math.abs(xVelocity)) {
                return i3;
            }
        }
        float height = this.r.getHeight();
        irVar.getClass();
        float f2 = height * 0.5f;
        if ((i & i2) == 0 || Math.abs(this.i) <= f2) {
            return 0;
        }
        return i2;
    }

    public final void j(ep0 ep0Var, boolean z) {
        ArrayList arrayList = this.p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            j40 j40Var = (j40) arrayList.get(size);
            if (j40Var.e == ep0Var) {
                j40Var.k |= z;
                if (!j40Var.l) {
                    j40Var.g.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    public final View k(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ep0 ep0Var = this.c;
        if (ep0Var != null) {
            View view = ep0Var.a;
            if (m(view, x, y, this.j + this.h, this.k + this.i)) {
                return view;
            }
        }
        ArrayList arrayList = this.p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            j40 j40Var = (j40) arrayList.get(size);
            View view2 = j40Var.e.a;
            if (m(view2, x, y, j40Var.i, j40Var.j)) {
                return view2;
            }
        }
        RecyclerView recyclerView = this.r;
        for (int iJ = recyclerView.h.j() - 1; iJ >= 0; iJ--) {
            View viewI = recyclerView.h.i(iJ);
            float translationX = viewI.getTranslationX();
            float translationY = viewI.getTranslationY();
            if (x >= viewI.getLeft() + translationX && x <= viewI.getRight() + translationX && y >= viewI.getTop() + translationY && y <= viewI.getBottom() + translationY) {
                return viewI;
            }
        }
        return null;
    }

    public final void l(float[] fArr) {
        if ((this.o & 12) != 0) {
            fArr[0] = (this.j + this.h) - this.c.a.getLeft();
        } else {
            fArr[0] = this.c.a.getTranslationX();
        }
        if ((this.o & 3) != 0) {
            fArr[1] = (this.k + this.i) - this.c.a.getTop();
        } else {
            fArr[1] = this.c.a.getTranslationY();
        }
    }

    public final void n(ep0 ep0Var) {
        int bottom;
        int iAbs;
        int top;
        int iAbs2;
        int left;
        int iAbs3;
        int right;
        int iAbs4;
        int i;
        int i2;
        int i3;
        if (!this.r.isLayoutRequested() && this.n == 2) {
            ir irVar = this.m;
            irVar.getClass();
            int i4 = (int) (this.j + this.h);
            int i5 = (int) (this.k + this.i);
            View view = ep0Var.a;
            if (Math.abs(i5 - view.getTop()) >= view.getHeight() * 0.5f || Math.abs(i4 - view.getLeft()) >= view.getWidth() * 0.5f) {
                ArrayList arrayList = this.u;
                if (arrayList == null) {
                    this.u = new ArrayList();
                    this.v = new ArrayList();
                } else {
                    arrayList.clear();
                    this.v.clear();
                }
                int iRound = Math.round(this.j + this.h);
                int iRound2 = Math.round(this.k + this.i);
                int width = view.getWidth() + iRound;
                int height = view.getHeight() + iRound2;
                int i6 = (iRound + width) / 2;
                int i7 = (iRound2 + height) / 2;
                oo0 layoutManager = this.r.getLayoutManager();
                int iV = layoutManager.v();
                int i8 = 0;
                while (i8 < iV) {
                    View viewU = layoutManager.u(i8);
                    if (viewU == view) {
                        i = i8;
                    } else {
                        i = i8;
                        if (viewU.getBottom() >= iRound2 && viewU.getTop() <= height && viewU.getRight() >= iRound && viewU.getLeft() <= width) {
                            ep0 ep0VarI = this.r.I(viewU);
                            int iAbs5 = Math.abs(i6 - ((viewU.getRight() + viewU.getLeft()) / 2));
                            int iAbs6 = Math.abs(i7 - ((viewU.getBottom() + viewU.getTop()) / 2));
                            int i9 = (iAbs6 * iAbs6) + (iAbs5 * iAbs5);
                            i2 = i4;
                            int size = this.u.size();
                            i3 = i5;
                            int i10 = 0;
                            int i11 = 0;
                            while (i10 < size) {
                                int i12 = size;
                                if (i9 <= ((Integer) this.v.get(i10)).intValue()) {
                                    break;
                                }
                                i11++;
                                i10++;
                                size = i12;
                            }
                            this.u.add(i11, ep0VarI);
                            this.v.add(i11, Integer.valueOf(i9));
                        }
                        i8 = i + 1;
                        i4 = i2;
                        i5 = i3;
                    }
                    i2 = i4;
                    i3 = i5;
                    i8 = i + 1;
                    i4 = i2;
                    i5 = i3;
                }
                int i13 = i4;
                int i14 = i5;
                ArrayList arrayList2 = this.u;
                if (arrayList2.size() == 0) {
                    return;
                }
                int width2 = view.getWidth() + i13;
                int height2 = view.getHeight() + i14;
                int left2 = i13 - view.getLeft();
                int top2 = i14 - view.getTop();
                int size2 = arrayList2.size();
                ep0 ep0Var2 = null;
                int i15 = -1;
                for (int i16 = 0; i16 < size2; i16++) {
                    ep0 ep0Var3 = (ep0) arrayList2.get(i16);
                    if (left2 > 0 && (right = ep0Var3.a.getRight() - width2) < 0) {
                        if (ep0Var3.a.getRight() > view.getRight() && (iAbs4 = Math.abs(right)) > i15) {
                            i15 = iAbs4;
                            ep0Var2 = ep0Var3;
                        }
                    }
                    if (left2 < 0 && (left = ep0Var3.a.getLeft() - i13) > 0 && ep0Var3.a.getLeft() < view.getLeft() && (iAbs3 = Math.abs(left)) > i15) {
                        i15 = iAbs3;
                        ep0Var2 = ep0Var3;
                    }
                    if (top2 < 0 && (top = ep0Var3.a.getTop() - i14) > 0 && ep0Var3.a.getTop() < view.getTop() && (iAbs2 = Math.abs(top)) > i15) {
                        i15 = iAbs2;
                        ep0Var2 = ep0Var3;
                    }
                    if (top2 > 0 && (bottom = ep0Var3.a.getBottom() - height2) < 0 && ep0Var3.a.getBottom() > view.getBottom() && (iAbs = Math.abs(bottom)) > i15) {
                        i15 = iAbs;
                        ep0Var2 = ep0Var3;
                    }
                }
                if (ep0Var2 == null) {
                    this.u.clear();
                    this.v.clear();
                    return;
                }
                View view2 = ep0Var2.a;
                int iB = ep0Var2.b();
                ep0Var.b();
                this.r.getClass();
                int iB2 = ep0Var.b();
                int iB3 = ep0Var2.b();
                if (iB2 == -1 || iB3 == -1) {
                    return;
                }
                uq uqVar = ((DnsSettingsActivity) irVar.e).G;
                if (uqVar == null) {
                    a40.H("dnsRuleAdapter");
                    throw null;
                }
                ArrayList arrayList3 = uqVar.g;
                if (iB2 < 0 || iB2 >= arrayList3.size() || iB3 < 0 || iB3 >= arrayList3.size() || iB2 == iB3) {
                    return;
                }
                arrayList3.add(iB3, arrayList3.remove(iB2));
                uqVar.a.c(iB2, iB3);
                RecyclerView recyclerView = this.r;
                oo0 layoutManager2 = recyclerView.getLayoutManager();
                if (!(layoutManager2 instanceof LinearLayoutManager)) {
                    if (layoutManager2.d()) {
                        if (oo0.A(view2) <= recyclerView.getPaddingLeft()) {
                            recyclerView.c0(iB);
                        }
                        if (oo0.D(view2) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                            recyclerView.c0(iB);
                        }
                    }
                    if (layoutManager2.e()) {
                        if (oo0.E(view2) <= recyclerView.getPaddingTop()) {
                            recyclerView.c0(iB);
                        }
                        if (oo0.y(view2) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                            recyclerView.c0(iB);
                            return;
                        }
                        return;
                    }
                    return;
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager2;
                linearLayoutManager.c("Cannot drop a view during a scroll or layout calculation");
                linearLayoutManager.K0();
                linearLayoutManager.b1();
                int iL = oo0.L(view);
                int iL2 = oo0.L(view2);
                char c = iL < iL2 ? (char) 1 : (char) 65535;
                boolean z = linearLayoutManager.u;
                bt btVar = linearLayoutManager.r;
                if (z) {
                    if (c == 1) {
                        linearLayoutManager.d1(iL2, btVar.g() - (linearLayoutManager.r.c(view) + linearLayoutManager.r.e(view2)));
                        return;
                    } else {
                        linearLayoutManager.d1(iL2, btVar.g() - linearLayoutManager.r.b(view2));
                        return;
                    }
                }
                if (c == 65535) {
                    linearLayoutManager.d1(iL2, btVar.e(view2));
                } else {
                    linearLayoutManager.d1(iL2, btVar.b(view2) - linearLayoutManager.r.c(view));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Type inference failed for: r0v13, types: [ep0] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r18v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o(defpackage.ep0 r22, int r23) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m40.o(ep0, int):void");
    }

    public final void p(int i, int i2, MotionEvent motionEvent) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float f = x - this.d;
        this.h = f;
        this.i = y - this.e;
        if ((i & 4) == 0) {
            this.h = Math.max(0.0f, f);
        }
        if ((i & 8) == 0) {
            this.h = Math.min(0.0f, this.h);
        }
        if ((i & 1) == 0) {
            this.i = Math.max(0.0f, this.i);
        }
        if ((i & 2) == 0) {
            this.i = Math.min(0.0f, this.i);
        }
    }
}
