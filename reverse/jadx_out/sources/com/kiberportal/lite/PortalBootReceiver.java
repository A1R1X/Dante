package com.kiberportal.lite;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.gg0;
import defpackage.q7;
import defpackage.qs0;
import defpackage.r21;
import defpackage.rq0;
import defpackage.sq0;
import defpackage.tf;
import defpackage.ym;
import defpackage.z80;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class PortalBootReceiver extends BroadcastReceiver {
    public static final Set a = qs0.V("android.intent.action.BOOT_COMPLETED", "android.intent.action.QUICKBOOT_POWERON", "android.intent.action.MY_PACKAGE_REPLACED");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Context applicationContext;
        Object rq0Var;
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        String action = intent != null ? intent.getAction() : null;
        if (action == null) {
            action = "";
        }
        if (a.contains(action)) {
            if (action.equals("android.intent.action.MY_PACKAGE_REPLACED")) {
                AtomicBoolean atomicBoolean = q7.a;
            }
            tf tfVar = new tf(applicationContext);
            String strD1 = tfVar.d1();
            boolean z = strD1.equals("CONNECTED") || strD1.equals("CONNECTING");
            boolean zG2 = tfVar.g2();
            if (z || zG2) {
                String str = z ? "RESTORE_LAST_SESSION" : "SYNC_LOCAL_PROXY";
                try {
                    Intent intent2 = new Intent(applicationContext, (Class<?>) PortalVpnService.class);
                    intent2.setAction(str);
                    ym.K(applicationContext, intent2);
                    z80 z80Var = z80.a;
                    StringBuilder sb = new StringBuilder("После \"");
                    sb.append(action);
                    sb.append("\" восстанавливаем: ");
                    sb.append(z ? "VPN" : "только раздачу");
                    sb.append('.');
                    z80.c(sb.toString());
                    rq0Var = r21.a;
                } catch (Throwable th) {
                    rq0Var = new rq0(th);
                }
                Throwable thA = sq0.a(rq0Var);
                if (thA != null) {
                    z80 z80Var2 = z80.a;
                    gg0.q(thA, gg0.k("Не удалось восстановить состояние после \"", action, "\": "));
                }
            }
        }
    }
}
