package defpackage;

import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class s91 extends r91 {
    @Override // defpackage.nf0
    public final void M(boolean z) {
        if (!z) {
            T(16);
            return;
        }
        Window window = this.s;
        window.clearFlags(134217728);
        window.addFlags(Integer.MIN_VALUE);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
    }
}
