package defpackage;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import androidx.lifecycle.a;
import defpackage.sp0;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class qp0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, z50 z50Var) {
        a aVarE;
        z50Var.getClass();
        if (!(activity instanceof f60) || (aVarE = ((f60) activity).e()) == null) {
            return;
        }
        aVarE.d(z50Var);
    }

    public static void b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            sp0.a.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new sp0.a());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new sp0(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
