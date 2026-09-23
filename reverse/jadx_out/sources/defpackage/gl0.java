package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class gl0 extends xt {
    final /* synthetic */ hl0 this$0;

    /* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
    public static final class a extends xt {
        final /* synthetic */ hl0 this$0;

        public a(hl0 hl0Var) {
            this.this$0 = hl0Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.b();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            hl0 hl0Var = this.this$0;
            int i = hl0Var.d + 1;
            hl0Var.d = i;
            if (i == 1 && hl0Var.g) {
                hl0Var.i.d(z50.ON_START);
                hl0Var.g = false;
            }
        }
    }

    public gl0(hl0 hl0Var) {
        this.this$0 = hl0Var;
    }

    @Override // defpackage.xt, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = sp0.e;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            fragmentFindFragmentByTag.getClass();
            ((sp0) fragmentFindFragmentByTag).d = this.this$0.k;
        }
    }

    @Override // defpackage.xt, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        hl0 hl0Var = this.this$0;
        int i = hl0Var.e - 1;
        hl0Var.e = i;
        if (i == 0) {
            Handler handler = hl0Var.h;
            handler.getClass();
            handler.postDelayed(hl0Var.j, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        fl0.a(activity, new a(this.this$0));
    }

    @Override // defpackage.xt, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        hl0 hl0Var = this.this$0;
        int i = hl0Var.d - 1;
        hl0Var.d = i;
        if (i == 0 && hl0Var.f) {
            hl0Var.i.d(z50.ON_STOP);
            hl0Var.g = true;
        }
    }
}
