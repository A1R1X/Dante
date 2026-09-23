package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class yg implements tu {
    public static final String i = sb.i("CommandHandler");
    public final Context d;
    public final HashMap e = new HashMap();
    public final Object f = new Object();
    public final gq g;
    public final bl0 h;

    public yg(Context context, gq gqVar, bl0 bl0Var) {
        this.d = context;
        this.g = gqVar;
        this.h = bl0Var;
    }

    public static aa1 b(Intent intent) {
        return new aa1(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static void c(Intent intent, aa1 aa1Var) {
        intent.putExtra("KEY_WORKSPEC_ID", aa1Var.a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", aa1Var.b);
    }

    public final void a(Intent intent, int i2, qx0 qx0Var) {
        List<iw0> listI;
        String action = intent.getAction();
        int i3 = 4;
        int i4 = 0;
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            sb.g().c(i, "Handling constraints changed " + intent);
            Context context = this.d;
            xj xjVar = new xj(context, this.g, i2, qx0Var);
            ArrayList arrayListF = qx0Var.h.c.u().f();
            String str = xi.a;
            int size = arrayListF.size();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayListF.get(i5);
                i5++;
                vj vjVar = ((la1) obj).j;
                z |= vjVar.e;
                z2 |= vjVar.c;
                z3 |= vjVar.f;
                z4 |= vjVar.a != 1;
                if (z && z2 && z3 && z4) {
                    break;
                }
            }
            String str2 = ConstraintProxyUpdateReceiver.a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z2).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z3).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z4);
            context.sendBroadcast(intent2);
            ArrayList arrayList = new ArrayList(arrayListF.size());
            xjVar.a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int size2 = arrayListF.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayListF.get(i6);
                i6++;
                la1 la1Var = (la1) obj2;
                if (jCurrentTimeMillis >= la1Var.a() && (!la1Var.c() || xjVar.c.a(la1Var))) {
                    arrayList.add(la1Var);
                }
            }
            int size3 = arrayList.size();
            while (i4 < size3) {
                Object obj3 = arrayList.get(i4);
                i4++;
                la1 la1Var2 = (la1) obj3;
                String str3 = la1Var2.a;
                aa1 aa1VarB = jc1.B(la1Var2);
                Intent intent3 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent3.setAction("ACTION_DELAY_MET");
                c(intent3, aa1VarB);
                sb.g().c(xj.d, "Creating a delay_met command for workSpec with id (" + str3 + ")");
                ((da1) qx0Var.e.h).execute(new n6(qx0Var, intent3, xjVar.b, i3));
            }
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            sb.g().c(i, "Handling reschedule " + intent + ", " + i2);
            qx0Var.h.c();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
            sb.g().e(i, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            Context context2 = this.d;
            aa1 aa1VarB2 = b(intent);
            sb sbVarG = sb.g();
            String str4 = i;
            sbVarG.c(str4, "Handling schedule work for " + aa1VarB2);
            WorkDatabase workDatabase = qx0Var.h.c;
            workDatabase.c();
            try {
                la1 la1VarH = workDatabase.u().h(aa1VarB2.a);
                if (la1VarH == null) {
                    sb.g().k(str4, "Skipping scheduling " + aa1VarB2 + " because it's no longer in the DB");
                    return;
                }
                if (c40.d(la1VarH.b)) {
                    sb.g().k(str4, "Skipping scheduling " + aa1VarB2 + "because it is finished.");
                    return;
                }
                long jA = la1VarH.a();
                if (la1VarH.c()) {
                    sb.g().c(str4, "Opportunistically setting an alarm for " + aa1VarB2 + "at " + jA);
                    u2.b(context2, workDatabase, aa1VarB2, jA);
                    Intent intent4 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                    intent4.setAction("ACTION_CONSTRAINTS_CHANGED");
                    ((da1) qx0Var.e.h).execute(new n6(qx0Var, intent4, i2, i3));
                } else {
                    sb.g().c(str4, "Setting up Alarms for " + aa1VarB2 + "at " + jA);
                    u2.b(context2, workDatabase, aa1VarB2, jA);
                }
                workDatabase.p();
                return;
            } finally {
                workDatabase.k();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            synchronized (this.f) {
                try {
                    aa1 aa1VarB3 = b(intent);
                    sb sbVarG2 = sb.g();
                    String str5 = i;
                    sbVarG2.c(str5, "Handing delay met for " + aa1VarB3);
                    if (this.e.containsKey(aa1VarB3)) {
                        sb.g().c(str5, "WorkSpec " + aa1VarB3 + " is is already being handled for ACTION_DELAY_MET");
                    } else {
                        co coVar = new co(this.d, i2, qx0Var, this.h.j(aa1VarB3));
                        this.e.put(aa1VarB3, coVar);
                        coVar.e();
                    }
                } finally {
                }
            }
            return;
        }
        if (!"ACTION_STOP_WORK".equals(action)) {
            if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                sb.g().k(i, "Ignoring intent " + intent);
                return;
            }
            aa1 aa1VarB4 = b(intent);
            boolean z5 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
            sb.g().c(i, "Handling onExecutionCompleted " + intent + ", " + i2);
            d(aa1VarB4, z5);
            return;
        }
        bl0 bl0Var = this.h;
        Bundle extras2 = intent.getExtras();
        String string = extras2.getString("KEY_WORKSPEC_ID");
        if (extras2.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i7 = extras2.getInt("KEY_WORKSPEC_GENERATION");
            ArrayList arrayList2 = new ArrayList(1);
            iw0 iw0VarH = bl0Var.h(new aa1(string, i7));
            listI = arrayList2;
            if (iw0VarH != null) {
                arrayList2.add(iw0VarH);
                listI = arrayList2;
            }
        } else {
            listI = bl0Var.i(string);
        }
        for (iw0 iw0Var : listI) {
            sb.g().c(i, "Handing stopWork work for " + string);
            mo moVar = qx0Var.m;
            moVar.getClass();
            iw0Var.getClass();
            moVar.o(iw0Var, -512);
            aa1 aa1Var = iw0Var.a;
            Context context3 = this.d;
            WorkDatabase workDatabase2 = qx0Var.h.c;
            String str6 = u2.a;
            vx0 vx0VarQ = workDatabase2.q();
            tx0 tx0VarL = vx0VarQ.l(aa1Var);
            if (tx0VarL != null) {
                u2.a(context3, aa1Var, tx0VarL.c);
                sb.g().c(u2.a, "Removing SystemIdInfo for workSpecId (" + aa1Var + ")");
                String str7 = aa1Var.a;
                int i8 = aa1Var.b;
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) vx0VarQ.e;
                workDatabase_Impl.b();
                ux0 ux0Var = (ux0) vx0VarQ.g;
                py pyVarA = ux0Var.a();
                pyVarA.r(str7, 1);
                pyVarA.n(2, i8);
                try {
                    workDatabase_Impl.c();
                    try {
                        pyVarA.e();
                        workDatabase_Impl.p();
                        workDatabase_Impl.k();
                    } catch (Throwable th) {
                        workDatabase_Impl.k();
                        throw th;
                    }
                } finally {
                    ux0Var.m(pyVarA);
                }
            }
            qx0Var.d(aa1Var, false);
        }
    }

    @Override // defpackage.tu
    public final void d(aa1 aa1Var, boolean z) {
        synchronized (this.f) {
            try {
                co coVar = (co) this.e.remove(aa1Var);
                this.h.h(aa1Var);
                if (coVar != null) {
                    coVar.f(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
