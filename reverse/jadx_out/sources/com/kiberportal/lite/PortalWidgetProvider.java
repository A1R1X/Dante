package com.kiberportal.lite;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import defpackage.gg0;
import defpackage.r21;
import defpackage.rq0;
import defpackage.sq0;
import defpackage.tf;
import defpackage.ym;
import defpackage.z80;
import go.kiberportal.gojni.R;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class PortalWidgetProvider extends AppWidgetProvider {
    public static final /* synthetic */ int a = 0;

    public static RemoteViews a(Context context) {
        String strD1 = new tf(context).d1();
        boolean z = strD1.equals("CONNECTED") || strD1.equals("CONNECTING");
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.widget_portal);
        remoteViews.setInt(R.id.widget_btn_power, "setBackgroundResource", z ? R.drawable.bg_widget_power_on : R.drawable.bg_widget_power_off);
        Intent intent = new Intent(context, (Class<?>) PortalWidgetProvider.class);
        intent.setAction("com.kiberportal.lite.widget.TOGGLE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 7101, intent, 201326592);
        broadcast.getClass();
        remoteViews.setOnClickPendingIntent(R.id.widget_btn_power, broadcast);
        Intent intent2 = new Intent(context, (Class<?>) PortalWidgetProvider.class);
        intent2.setAction("com.kiberportal.lite.widget.NEXT_PROFILE");
        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 7102, intent2, 201326592);
        broadcast2.getClass();
        remoteViews.setOnClickPendingIntent(R.id.widget_btn_next, broadcast2);
        return remoteViews;
    }

    public static void b(Context context) {
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        if (appWidgetManager == null) {
            return;
        }
        int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) PortalWidgetProvider.class));
        appWidgetIds.getClass();
        if (appWidgetIds.length == 0) {
            return;
        }
        RemoteViews remoteViewsA = a(context);
        for (int i : appWidgetIds) {
            appWidgetManager.updateAppWidget(i, remoteViewsA);
        }
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Object rq0Var;
        context.getClass();
        intent.getClass();
        super.onReceive(context, intent);
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == -1416191643) {
                if (action.equals("com.kiberportal.lite.widget.NEXT_PROFILE")) {
                    Intent intent2 = new Intent(context, (Class<?>) MainActivity.class);
                    intent2.addFlags(872415232);
                    intent2.putExtra("extra_widget_action", "next_profile");
                    try {
                        context.startActivity(intent2);
                        rq0Var = r21.a;
                    } catch (Throwable th) {
                        rq0Var = new rq0(th);
                    }
                    Throwable thA = sq0.a(rq0Var);
                    if (thA != null) {
                        z80 z80Var = z80.a;
                        gg0.q(thA, new StringBuilder("Виджет: не удалось открыть экран: "));
                        return;
                    }
                    return;
                }
                return;
            }
            if (iHashCode != -1176784260) {
                if (iHashCode == 1716414596 && action.equals("com.kiberportal.lite.VPN_STATE")) {
                    b(context);
                    return;
                }
                return;
            }
            if (action.equals("com.kiberportal.lite.widget.TOGGLE")) {
                tf tfVar = new tf(context);
                String strD1 = tfVar.d1();
                if (strD1.equals("CONNECTED") || strD1.equals("CONNECTING")) {
                    tfVar.w();
                    tfVar.v();
                    tfVar.w4(null);
                    tf.y4(tfVar, "STOPPED", null, 0, 0, null, null, 126);
                    Intent intent3 = new Intent(context, (Class<?>) PortalVpnService.class);
                    intent3.setAction("STOP_VPN");
                    context.startService(intent3);
                    z80 z80Var2 = z80.a;
                    z80.c("Виджет: остановка туннеля.");
                } else {
                    Intent intent4 = new Intent(context, (Class<?>) PortalVpnService.class);
                    intent4.setAction("CONNECT_SMART");
                    intent4.putExtra("exit_region", tfVar.s0());
                    intent4.putExtra("imported_config_source_enabled", tfVar.f2());
                    intent4.putExtra("imported_protocol_preference", tfVar.t0());
                    intent4.putExtra("reapply_split_mode", tfVar.l1());
                    intent4.putStringArrayListExtra("reapply_split_apps", new ArrayList<>(tfVar.k1()));
                    intent4.putStringArrayListExtra("reapply_direct_apps", new ArrayList<>(tfVar.j0()));
                    intent4.putStringArrayListExtra("reapply_direct_excluded", new ArrayList<>(tfVar.k0()));
                    intent4.putExtra("reapply_russian_direct_enabled", tfVar.q2());
                    intent4.putExtra("reapply_traffic_mask_enabled", tfVar.p1());
                    intent4.putExtra("reapply_traffic_mask_mode", tfVar.s1());
                    intent4.putExtra("reapply_traffic_mask_host", tfVar.q1());
                    intent4.putExtra("reapply_sni_mask_mode", tfVar.i1());
                    intent4.putExtra("reapply_sni_mask_list", tfVar.h1());
                    intent4.putExtra("reapply_domain_bypass_enabled", tfVar.a2());
                    intent4.putExtra("reapply_domain_bypass_zones", tfVar.q0());
                    intent4.putExtra("reapply_domain_bypass_custom", tfVar.p0());
                    ym.K(context, intent4);
                    z80 z80Var3 = z80.a;
                    z80.c("Виджет: запуск туннеля.");
                }
                b(context);
            }
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        context.getClass();
        appWidgetManager.getClass();
        iArr.getClass();
        for (int i : iArr) {
            appWidgetManager.updateAppWidget(i, a(context));
        }
    }
}
