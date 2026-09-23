package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class u2 {
    public static final String a = sb.i("Alarms");

    public static void a(Context context, aa1 aa1Var, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        String str = yg.i;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        yg.c(intent, aa1Var);
        PendingIntent service = PendingIntent.getService(context, i, intent, 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        sb.g().c(a, "Cancelling existing alarm with (workSpecId, systemId) (" + aa1Var + ", " + i + ")");
        alarmManager.cancel(service);
    }

    public static void b(Context context, WorkDatabase workDatabase, aa1 aa1Var, long j) {
        vx0 vx0VarQ = workDatabase.q();
        tx0 tx0VarL = vx0VarQ.l(aa1Var);
        if (tx0VarL != null) {
            int i = tx0VarL.c;
            a(context, aa1Var, i);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            String str = yg.i;
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_DELAY_MET");
            yg.c(intent, aa1Var);
            PendingIntent service = PendingIntent.getService(context, i, intent, 201326592);
            if (alarmManager != null) {
                alarmManager.setExact(0, j, service);
                return;
            }
            return;
        }
        Object objN = workDatabase.n(new xm0(2, new y20(workDatabase, 0)));
        objN.getClass();
        int iIntValue = ((Number) objN).intValue();
        vx0VarQ.m(new tx0(aa1Var.b, iIntValue, aa1Var.a));
        AlarmManager alarmManager2 = (AlarmManager) context.getSystemService("alarm");
        String str2 = yg.i;
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_DELAY_MET");
        yg.c(intent2, aa1Var);
        PendingIntent service2 = PendingIntent.getService(context, iIntValue, intent2, 201326592);
        if (alarmManager2 != null) {
            alarmManager2.setExact(0, j, service2);
        }
    }
}
