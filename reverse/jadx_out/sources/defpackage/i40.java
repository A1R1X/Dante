package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class i40 implements ro0 {
    public final /* synthetic */ m40 a;

    public i40(m40 m40Var) {
        this.a = m40Var;
    }

    @Override // defpackage.ro0
    public final void a(MotionEvent motionEvent) {
        m40 m40Var = this.a;
        z8 z8Var = m40Var.s;
        ((GestureDetector) m40Var.x.e).onTouchEvent(motionEvent);
        VelocityTracker velocityTracker = m40Var.t;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (m40Var.l == -1) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        int iFindPointerIndex = motionEvent.findPointerIndex(m40Var.l);
        if (iFindPointerIndex >= 0) {
            m40Var.h(actionMasked, iFindPointerIndex, motionEvent);
        }
        ep0 ep0Var = m40Var.c;
        if (ep0Var == null) {
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (iFindPointerIndex >= 0) {
                    m40Var.p(m40Var.o, iFindPointerIndex, motionEvent);
                    m40Var.n(ep0Var);
                    m40Var.r.removeCallbacks(z8Var);
                    z8Var.run();
                    m40Var.r.invalidate();
                    return;
                }
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked != 6) {
                    return;
                }
                int actionIndex = motionEvent.getActionIndex();
                if (motionEvent.getPointerId(actionIndex) == m40Var.l) {
                    m40Var.l = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                    m40Var.p(m40Var.o, actionIndex, motionEvent);
                    return;
                }
                return;
            }
            VelocityTracker velocityTracker2 = m40Var.t;
            if (velocityTracker2 != null) {
                velocityTracker2.clear();
            }
        }
        m40Var.o(null, 0);
        m40Var.l = -1;
    }

    @Override // defpackage.ro0
    public final boolean b(MotionEvent motionEvent) {
        int iFindPointerIndex;
        m40 m40Var = this.a;
        ((GestureDetector) m40Var.x.e).onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        j40 j40Var = null;
        if (actionMasked == 0) {
            m40Var.l = motionEvent.getPointerId(0);
            m40Var.d = motionEvent.getX();
            m40Var.e = motionEvent.getY();
            VelocityTracker velocityTracker = m40Var.t;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            m40Var.t = VelocityTracker.obtain();
            if (m40Var.c == null) {
                ArrayList arrayList = m40Var.p;
                if (!arrayList.isEmpty()) {
                    View viewK = m40Var.k(motionEvent);
                    int size = arrayList.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        j40 j40Var2 = (j40) arrayList.get(size);
                        if (j40Var2.e.a == viewK) {
                            j40Var = j40Var2;
                            break;
                        }
                        size--;
                    }
                }
                if (j40Var != null) {
                    ep0 ep0Var = j40Var.e;
                    m40Var.d -= j40Var.i;
                    m40Var.e -= j40Var.j;
                    m40Var.j(ep0Var, true);
                    if (m40Var.a.remove(ep0Var.a)) {
                        m40Var.m.b(m40Var.r, ep0Var);
                    }
                    m40Var.o(ep0Var, j40Var.f);
                    m40Var.p(m40Var.o, 0, motionEvent);
                }
            }
        } else if (actionMasked == 3 || actionMasked == 1) {
            m40Var.l = -1;
            m40Var.o(null, 0);
        } else {
            int i = m40Var.l;
            if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                m40Var.h(actionMasked, iFindPointerIndex, motionEvent);
            }
        }
        VelocityTracker velocityTracker2 = m40Var.t;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return m40Var.c != null;
    }

    @Override // defpackage.ro0
    public final void c(boolean z) {
        if (z) {
            this.a.o(null, 0);
        }
    }
}
