package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class lx implements View.OnAttachStateChangeListener {
    public final /* synthetic */ a d;
    public final /* synthetic */ mx e;

    public lx(mx mxVar, a aVar) {
        this.e = mxVar;
        this.d = aVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        a aVar = this.d;
        hx hxVar = aVar.c;
        aVar.k();
        un.f((ViewGroup) hxVar.H.getParent(), this.e.d.D()).e();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
