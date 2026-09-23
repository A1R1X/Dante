package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class m41 {
    public static q91 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        q91 q91VarG = q91.g(null, rootWindowInsets);
        n91 n91Var = q91VarG.a;
        n91Var.p(q91VarG);
        n91Var.d(view.getRootView());
        return q91VarG;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i) {
        view.setScrollIndicators(i);
    }

    public static void d(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
