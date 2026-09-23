package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.ba1;
import defpackage.sb;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    public static final String a = sb.i("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        sb.g().c(a, "Received intent " + intent);
        try {
            ba1 ba1VarA = ba1.a(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            synchronized (ba1.m) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = ba1VarA.i;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    ba1VarA.i = pendingResultGoAsync;
                    if (ba1VarA.h) {
                        pendingResultGoAsync.finish();
                        ba1VarA.i = null;
                    }
                } finally {
                }
            }
        } catch (IllegalStateException e) {
            sb.g().f(a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
        }
    }
}
