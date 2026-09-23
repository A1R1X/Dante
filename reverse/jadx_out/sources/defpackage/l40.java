package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class l40 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final /* synthetic */ m40 b;

    public l40(m40 m40Var) {
        this.b = m40Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        View viewK;
        m40 m40Var = this.b;
        ir irVar = m40Var.m;
        if (!this.a || (viewK = m40Var.k(motionEvent)) == null || m40Var.r.I(viewK) == null) {
            return;
        }
        RecyclerView recyclerView = m40Var.r;
        irVar.getClass();
        WeakHashMap weakHashMap = w41.a;
        if ((ir.c(196611, recyclerView.getLayoutDirection()) & 16711680) != 0) {
            int pointerId = motionEvent.getPointerId(0);
            int i = m40Var.l;
            if (pointerId == i) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i);
                float x = motionEvent.getX(iFindPointerIndex);
                float y = motionEvent.getY(iFindPointerIndex);
                m40Var.d = x;
                m40Var.e = y;
                m40Var.i = 0.0f;
                m40Var.h = 0.0f;
                irVar.getClass();
            }
        }
    }
}
