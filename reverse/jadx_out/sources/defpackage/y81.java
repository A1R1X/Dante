package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import go.kiberportal.gojni.R;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class y81 extends b91 {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final iv f = new iv();
    public static final DecelerateInterpolator g = new DecelerateInterpolator();

    public static void e(View view) {
        fk fkVarJ = j(view);
        if (fkVarJ != null) {
            ((View) fkVarJ.h).setTranslationY(0.0f);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                e(viewGroup.getChildAt(i));
            }
        }
    }

    public static void f(View view, WindowInsets windowInsets, boolean z) {
        fk fkVarJ = j(view);
        if (fkVarJ != null) {
            fkVarJ.e = windowInsets;
            if (!z) {
                View view2 = (View) fkVarJ.h;
                int[] iArr = (int[]) fkVarJ.i;
                view2.getLocationOnScreen(iArr);
                z = true;
                fkVarJ.f = iArr[1];
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(viewGroup.getChildAt(i), windowInsets, z);
            }
        }
    }

    public static void g(View view, q91 q91Var, List list) {
        fk fkVarJ = j(view);
        if (fkVarJ != null) {
            fkVarJ.a(q91Var, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i), q91Var, list);
            }
        }
    }

    public static void h(View view, fa1 fa1Var) {
        fk fkVarJ = j(view);
        if (fkVarJ != null) {
            View view2 = (View) fkVarJ.h;
            int[] iArr = (int[]) fkVarJ.i;
            view2.getLocationOnScreen(iArr);
            int i = fkVarJ.f - iArr[1];
            fkVarJ.g = i;
            view2.setTranslationY(i);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), fa1Var);
            }
        }
    }

    public static WindowInsets i(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static fk j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof x81) {
            return ((x81) tag).a;
        }
        return null;
    }
}
