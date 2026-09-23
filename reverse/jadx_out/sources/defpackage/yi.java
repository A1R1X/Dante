package defpackage;

import android.animation.ValueAnimator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.view.View;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class yi implements Runnable {
    public final /* synthetic */ int d = 1;
    public Object e;
    public Object f;
    public Object g;

    public yi(Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
        this.e = intent;
        this.f = context;
        this.g = pendingResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        switch (this.d) {
            case 0:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.g;
                Context context = (Context) this.f;
                Intent intent = (Intent) this.e;
                try {
                    boolean booleanExtra = intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra2 = intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                    boolean booleanExtra3 = intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra4 = intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                    sb.g().c(ConstraintProxyUpdateReceiver.a, "Updating proxies: (BatteryNotLowProxy (" + booleanExtra + "), BatteryChargingProxy (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy (" + booleanExtra4 + "), ");
                    og0.a(context, ConstraintProxy$BatteryNotLowProxy.class, booleanExtra);
                    og0.a(context, ConstraintProxy$BatteryChargingProxy.class, booleanExtra2);
                    og0.a(context, ConstraintProxy$StorageNotLowProxy.class, booleanExtra3);
                    og0.a(context, ConstraintProxy$NetworkStateProxy.class, booleanExtra4);
                    return;
                } finally {
                    pendingResult.finish();
                }
            case 1:
                try {
                    objCall = ((ow) this.e).call();
                } catch (Exception unused) {
                    objCall = null;
                }
                ((Handler) this.g).post(new w1((pw) this.f, objCall, 10, false));
                return;
            default:
                y81.h((View) this.e, (fa1) this.f);
                ((ValueAnimator) this.g).start();
                return;
        }
    }

    public /* synthetic */ yi() {
    }

    public yi(View view, c91 c91Var, fa1 fa1Var, ValueAnimator valueAnimator) {
        this.e = view;
        this.f = fa1Var;
        this.g = valueAnimator;
    }
}
