package defpackage;

import android.widget.PopupWindow;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class dc0 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ ec0 d;

    public dc0(ec0 ec0Var) {
        this.d = ec0Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.d.c();
    }
}
