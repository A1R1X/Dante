package defpackage;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class n1 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActionBarOverlayLayout e;

    public /* synthetic */ n1(ActionBarOverlayLayout actionBarOverlayLayout, int i) {
        this.d = i;
        this.e = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.d;
        ActionBarOverlayLayout actionBarOverlayLayout = this.e;
        switch (i) {
            case 0:
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.z = actionBarOverlayLayout.g.animate().translationY(0.0f).setListener(actionBarOverlayLayout.A);
                break;
            default:
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.z = actionBarOverlayLayout.g.animate().translationY(-actionBarOverlayLayout.g.getHeight()).setListener(actionBarOverlayLayout.A);
                break;
        }
    }
}
