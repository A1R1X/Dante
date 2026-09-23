package com.kiberportal.lite;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.a40;
import defpackage.q7;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class UpdateActionReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        if (!a40.a(intent.getAction(), "android.intent.action.DOWNLOAD_COMPLETE")) {
            AtomicBoolean atomicBoolean = q7.a;
            context.getApplicationContext().getClass();
        } else {
            intent.getLongExtra("extra_download_id", -1L);
            AtomicBoolean atomicBoolean2 = q7.a;
            context.getApplicationContext().getClass();
        }
    }
}
