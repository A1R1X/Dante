package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class bx implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ cx e;

    public /* synthetic */ bx(cx cxVar, int i) {
        this.d = i;
        this.e = cxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.d;
        cx cxVar = this.e;
        switch (i) {
            case 0:
                ViewParent parent = cxVar.g.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                cxVar.a();
                View view = cxVar.g;
                if (view.isEnabled() && !view.isLongClickable() && cxVar.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    cxVar.j = true;
                    break;
                }
                break;
        }
    }
}
