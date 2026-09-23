package defpackage;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class dp0 implements Runnable {
    public int d;
    public int e;
    public OverScroller f;
    public Interpolator g;
    public boolean h;
    public boolean i;
    public final /* synthetic */ RecyclerView j;

    public dp0(RecyclerView recyclerView) {
        this.j = recyclerView;
        k40 k40Var = RecyclerView.A0;
        this.g = k40Var;
        this.h = false;
        this.i = false;
        this.f = new OverScroller(recyclerView.getContext(), k40Var);
    }

    public final void a() {
        if (this.h) {
            this.i = true;
            return;
        }
        RecyclerView recyclerView = this.j;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = w41.a;
        recyclerView.postOnAnimation(this);
    }

    public final void b(int i, int i2, int i3, Interpolator interpolator) {
        int iRound;
        RecyclerView recyclerView = this.j;
        if (i3 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            int iSqrt = (int) Math.sqrt(0.0d);
            int iSqrt2 = (int) Math.sqrt((i2 * i2) + (i * i));
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            int i4 = width / 2;
            float f = width;
            float f2 = i4;
            float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f) - 0.5f) * 0.47123894f)) * f2) + f2;
            if (iSqrt > 0) {
                iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
            } else {
                if (!z) {
                    iAbs = iAbs2;
                }
                iRound = (int) (((iAbs / f) + 1.0f) * 300.0f);
            }
            i3 = Math.min(iRound, 2000);
        }
        int i5 = i3;
        if (interpolator == null) {
            interpolator = RecyclerView.A0;
        }
        if (this.g != interpolator) {
            this.g = interpolator;
            this.f = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.e = 0;
        this.d = 0;
        recyclerView.setScrollState(2);
        this.f.startScroll(0, 0, i, i2, i5);
        a();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        RecyclerView recyclerView = this.j;
        int[] iArr = recyclerView.u0;
        if (recyclerView.p == null) {
            recyclerView.removeCallbacks(this);
            this.f.abortAnimation();
            return;
        }
        this.i = false;
        this.h = true;
        recyclerView.m();
        OverScroller overScroller = this.f;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i5 = currX - this.d;
            int i6 = currY - this.e;
            this.d = currX;
            this.e = currY;
            int[] iArr2 = recyclerView.u0;
            iArr2[0] = 0;
            iArr2[1] = 0;
            if (recyclerView.s(i5, i6, iArr2, null, 1)) {
                i = i5 - iArr[0];
                i2 = i6 - iArr[1];
            } else {
                i = i5;
                i2 = i6;
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.l(i, i2);
            }
            if (recyclerView.o != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                recyclerView.b0(i, i2, iArr);
                i3 = iArr[0];
                i4 = iArr[1];
                i -= i3;
                i2 -= i4;
                q60 q60Var = recyclerView.p.e;
                if (q60Var != null && !q60Var.d && q60Var.e) {
                    int iB = recyclerView.i0.b();
                    if (iB == 0) {
                        q60Var.i();
                    } else if (q60Var.a >= iB) {
                        q60Var.a = iB - 1;
                        q60Var.g(i3, i4);
                    } else {
                        q60Var.g(i3, i4);
                    }
                }
            } else {
                i3 = 0;
                i4 = 0;
            }
            if (!recyclerView.q.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.u0;
            iArr3[0] = 0;
            iArr3[1] = 0;
            recyclerView.t(i3, i4, i, i2, null, 1, iArr3);
            int i7 = i - iArr[0];
            int i8 = i2 - iArr[1];
            if (i3 != 0 || i4 != 0) {
                recyclerView.u(i3, i4);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i7 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i8 != 0));
            q60 q60Var2 = recyclerView.p.e;
            if ((q60Var2 == null || !q60Var2.d) && z) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    int i9 = i7 < 0 ? -currVelocity : i7 > 0 ? currVelocity : 0;
                    if (i8 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i8 <= 0) {
                        currVelocity = 0;
                    }
                    if (i9 < 0) {
                        recyclerView.w();
                        if (recyclerView.J.isFinished()) {
                            recyclerView.J.onAbsorb(-i9);
                        }
                    } else if (i9 > 0) {
                        recyclerView.x();
                        if (recyclerView.L.isFinished()) {
                            recyclerView.L.onAbsorb(i9);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.y();
                        if (recyclerView.K.isFinished()) {
                            recyclerView.K.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.v();
                        if (recyclerView.M.isFinished()) {
                            recyclerView.M.onAbsorb(currVelocity);
                        }
                    }
                    if (i9 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = w41.a;
                        recyclerView.postInvalidateOnAnimation();
                    }
                }
                qz qzVar = recyclerView.h0;
                int[] iArr4 = qzVar.c;
                if (iArr4 != null) {
                    Arrays.fill(iArr4, -1);
                }
                qzVar.d = 0;
            } else {
                a();
                sz szVar = recyclerView.g0;
                if (szVar != null) {
                    szVar.a(recyclerView, i3, i4);
                }
            }
        }
        q60 q60Var3 = recyclerView.p.e;
        if (q60Var3 != null && q60Var3.d) {
            q60Var3.g(0, 0);
        }
        this.h = false;
        if (!this.i) {
            recyclerView.setScrollState(0);
            recyclerView.g0(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = w41.a;
            recyclerView.postOnAnimation(this);
        }
    }
}
