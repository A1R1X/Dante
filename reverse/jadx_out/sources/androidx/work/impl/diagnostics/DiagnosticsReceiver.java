package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import defpackage.ba1;
import defpackage.kf0;
import defpackage.lf0;
import defpackage.sb;
import defpackage.sn0;
import defpackage.w91;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    public static final String a = sb.i("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        sb sbVarG = sb.g();
        String str = a;
        sbVarG.c(str, "Requesting diagnostics");
        try {
            context.getClass();
            ba1 ba1VarA = ba1.a(context);
            List listZ = sn0.z((lf0) new kf0(0, DiagnosticsWorker.class).a());
            if (listZ.isEmpty()) {
                throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
            }
            new w91(ba1VarA, null, 2, listZ, 0).a();
        } catch (IllegalStateException e) {
            sb.g().f(str, "WorkManager is not initialized", e);
        }
    }
}
