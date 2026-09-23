package defpackage;

import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class f70 implements View.OnTouchListener {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ f70(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 0:
                g70 g70Var = (g70) obj;
                c70 c70Var = g70Var.u;
                Handler handler = g70Var.y;
                u5 u5Var = g70Var.C;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && u5Var != null && u5Var.isShowing() && x >= 0 && x < u5Var.getWidth() && y >= 0 && y < u5Var.getHeight()) {
                    handler.postDelayed(c70Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(c70Var);
                }
                return false;
            default:
                if (((Checkable) view).isChecked()) {
                    return ((GestureDetector) obj).onTouchEvent(motionEvent);
                }
                return false;
        }
    }
}
