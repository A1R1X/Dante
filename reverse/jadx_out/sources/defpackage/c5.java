package defpackage;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class c5 {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, j5 j5Var) {
        Objects.requireNonNull(j5Var);
        b5 b5Var = new b5(0, j5Var);
        t0.g(obj).registerOnBackInvokedCallback(1000000, b5Var);
        return b5Var;
    }

    public static void c(Object obj, Object obj2) {
        t0.g(obj).unregisterOnBackInvokedCallback(t0.d(obj2));
    }
}
