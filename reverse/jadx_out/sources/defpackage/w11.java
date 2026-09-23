package defpackage;

import android.view.View;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class w11 implements View.OnFocusChangeListener {
    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        view.animate().cancel();
        view.animate().scaleX(z ? 1.04f : 1.0f).scaleY(z ? 1.04f : 1.0f).alpha(z ? 1.0f : 0.96f).translationZ(z ? 10.0f : 0.0f).setDuration(z ? 130L : 110L).start();
    }
}
