package defpackage;

import android.view.View;
import go.kiberportal.gojni.R;
import java.util.Objects;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class p41 {
    public static void a(View view, u41 u41Var) {
        zu0 zu0Var = (zu0) view.getTag(R.id.tag_unhandled_key_listeners);
        if (zu0Var == null) {
            zu0Var = new zu0();
            view.setTag(R.id.tag_unhandled_key_listeners, zu0Var);
        }
        Objects.requireNonNull(u41Var);
        View.OnUnhandledKeyEventListener o41Var = new o41();
        zu0Var.put(u41Var, o41Var);
        view.addOnUnhandledKeyEventListener(o41Var);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, u41 u41Var) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        zu0 zu0Var = (zu0) view.getTag(R.id.tag_unhandled_key_listeners);
        if (zu0Var == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) zu0Var.getOrDefault(u41Var, null)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i) {
        return (T) view.requireViewById(i);
    }

    public static void g(View view, boolean z) {
        view.setAccessibilityHeading(z);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, b9 b9Var) {
        view.setAutofillId(null);
    }

    public static void j(View view, boolean z) {
        view.setScreenReaderFocusable(z);
    }
}
