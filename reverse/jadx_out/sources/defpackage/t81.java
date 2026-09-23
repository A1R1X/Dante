package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class t81 extends nf0 {
    public final /* synthetic */ int s;
    public final /* synthetic */ v81 t;

    public /* synthetic */ t81(v81 v81Var, int i) {
        this.s = i;
        this.t = v81Var;
    }

    @Override // defpackage.n51
    public final void a() {
        View view;
        int i = this.s;
        v81 v81Var = this.t;
        switch (i) {
            case 0:
                if (v81Var.o && (view = v81Var.g) != null) {
                    view.setTranslationY(0.0f);
                    v81Var.d.setTranslationY(0.0f);
                }
                v81Var.d.setVisibility(8);
                v81Var.d.setTransitioning(false);
                v81Var.s = null;
                bl0 bl0Var = v81Var.k;
                if (bl0Var != null) {
                    bl0Var.d(v81Var.j);
                    v81Var.j = null;
                    v81Var.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = v81Var.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = w41.a;
                    j41.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                v81Var.s = null;
                v81Var.d.requestLayout();
                break;
        }
    }
}
