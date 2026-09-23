package defpackage;

import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class r91 extends nf0 {
    public final Window s;

    public r91(Window window, gq gqVar) {
        this.s = window;
    }

    @Override // defpackage.nf0
    public final void N(boolean z) {
        if (!z) {
            T(8192);
            return;
        }
        Window window = this.s;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
    }

    public final void T(int i) {
        View decorView = this.s.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }
}
