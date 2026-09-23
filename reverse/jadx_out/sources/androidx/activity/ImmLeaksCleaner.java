package androidx.activity;

import android.view.inputmethod.InputMethodManager;
import defpackage.d60;
import defpackage.f60;
import defpackage.z50;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
final class ImmLeaksCleaner implements d60 {
    public static int d;

    @Override // defpackage.d60
    public final void c(f60 f60Var, z50 z50Var) throws SecurityException {
        if (z50Var != z50.ON_DESTROY) {
            return;
        }
        if (d == 0) {
            try {
                d = 2;
                InputMethodManager.class.getDeclaredField("mServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mNextServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mH").setAccessible(true);
                d = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (d == 1) {
            throw null;
        }
    }
}
