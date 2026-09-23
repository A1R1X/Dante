package androidx.work.impl.workers;

import android.content.Context;
import android.database.Cursor;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import defpackage.ap;
import defpackage.ba1;
import defpackage.c;
import defpackage.fa1;
import defpackage.la1;
import defpackage.na1;
import defpackage.od0;
import defpackage.p70;
import defpackage.pa1;
import defpackage.pm;
import defpackage.q70;
import defpackage.sb;
import defpackage.vj;
import defpackage.vq0;
import defpackage.vx0;
import defpackage.wa;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    @Override // androidx.work.Worker
    public final q70 c() throws Throwable {
        vq0 vq0Var;
        int iH;
        int iH2;
        int iH3;
        int iH4;
        int iH5;
        int iH6;
        int iH7;
        int iH8;
        int iH9;
        int iH10;
        int iH11;
        vx0 vx0Var;
        fa1 fa1Var;
        pa1 pa1Var;
        ba1 ba1VarA = ba1.a(this.a);
        WorkDatabase workDatabase = ba1VarA.c;
        workDatabase.getClass();
        na1 na1VarU = workDatabase.u();
        fa1 fa1VarS = workDatabase.s();
        pa1 pa1VarV = workDatabase.v();
        vx0 vx0VarQ = workDatabase.q();
        ba1VarA.b.d.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
        na1VarU.getClass();
        vq0 vq0VarJ = vq0.j("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC", 1);
        vq0VarJ.n(1, jCurrentTimeMillis);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) na1VarU.a;
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(vq0VarJ);
        try {
            iH = wa.h(cursorM, "id");
            iH2 = wa.h(cursorM, "state");
            iH3 = wa.h(cursorM, "worker_class_name");
            iH4 = wa.h(cursorM, "input_merger_class_name");
            iH5 = wa.h(cursorM, "input");
            iH6 = wa.h(cursorM, "output");
            iH7 = wa.h(cursorM, "initial_delay");
            iH8 = wa.h(cursorM, "interval_duration");
            iH9 = wa.h(cursorM, "flex_duration");
            iH10 = wa.h(cursorM, "run_attempt_count");
            iH11 = wa.h(cursorM, "backoff_policy");
            vq0Var = vq0VarJ;
        } catch (Throwable th) {
            th = th;
            vq0Var = vq0VarJ;
        }
        try {
            int iH12 = wa.h(cursorM, "backoff_delay_duration");
            int iH13 = wa.h(cursorM, "last_enqueue_time");
            int iH14 = wa.h(cursorM, "minimum_retention_duration");
            int iH15 = wa.h(cursorM, "schedule_requested_at");
            int iH16 = wa.h(cursorM, "run_in_foreground");
            int iH17 = wa.h(cursorM, "out_of_quota_policy");
            int iH18 = wa.h(cursorM, "period_count");
            int iH19 = wa.h(cursorM, "generation");
            int iH20 = wa.h(cursorM, "next_schedule_time_override");
            int iH21 = wa.h(cursorM, "next_schedule_time_override_generation");
            int iH22 = wa.h(cursorM, "stop_reason");
            int iH23 = wa.h(cursorM, "trace_tag");
            int iH24 = wa.h(cursorM, "required_network_type");
            int iH25 = wa.h(cursorM, "required_network_request");
            int iH26 = wa.h(cursorM, "requires_charging");
            int iH27 = wa.h(cursorM, "requires_device_idle");
            int iH28 = wa.h(cursorM, "requires_battery_not_low");
            int iH29 = wa.h(cursorM, "requires_storage_not_low");
            int iH30 = wa.h(cursorM, "trigger_content_update_delay");
            int iH31 = wa.h(cursorM, "trigger_max_content_delay");
            int iH32 = wa.h(cursorM, "content_uri_triggers");
            int i = iH14;
            ArrayList arrayList = new ArrayList(cursorM.getCount());
            while (cursorM.moveToNext()) {
                String string = cursorM.getString(iH);
                int iZ = c.z(cursorM.getInt(iH2));
                String string2 = cursorM.getString(iH3);
                String string3 = cursorM.getString(iH4);
                pm pmVarA = pm.a(cursorM.getBlob(iH5));
                pm pmVarA2 = pm.a(cursorM.getBlob(iH6));
                long j = cursorM.getLong(iH7);
                long j2 = cursorM.getLong(iH8);
                long j3 = cursorM.getLong(iH9);
                int i2 = cursorM.getInt(iH10);
                int iW = c.w(cursorM.getInt(iH11));
                long j4 = cursorM.getLong(iH12);
                long j5 = cursorM.getLong(iH13);
                int i3 = i;
                long j6 = cursorM.getLong(i3);
                int i4 = iH;
                int i5 = iH15;
                long j7 = cursorM.getLong(i5);
                iH15 = i5;
                int i6 = iH16;
                boolean z = cursorM.getInt(i6) != 0;
                iH16 = i6;
                int i7 = iH17;
                int iY = c.y(cursorM.getInt(i7));
                iH17 = i7;
                int i8 = iH18;
                int i9 = cursorM.getInt(i8);
                iH18 = i8;
                int i10 = iH19;
                int i11 = cursorM.getInt(i10);
                iH19 = i10;
                int i12 = iH20;
                long j8 = cursorM.getLong(i12);
                iH20 = i12;
                int i13 = iH21;
                int i14 = cursorM.getInt(i13);
                iH21 = i13;
                int i15 = iH22;
                int i16 = cursorM.getInt(i15);
                iH22 = i15;
                int i17 = iH23;
                String string4 = cursorM.isNull(i17) ? null : cursorM.getString(i17);
                iH23 = i17;
                int i18 = iH24;
                int iX = c.x(cursorM.getInt(i18));
                iH24 = i18;
                int i19 = iH25;
                od0 od0VarS = c.S(cursorM.getBlob(i19));
                iH25 = i19;
                int i20 = iH26;
                boolean z2 = cursorM.getInt(i20) != 0;
                iH26 = i20;
                int i21 = iH27;
                boolean z3 = cursorM.getInt(i21) != 0;
                iH27 = i21;
                int i22 = iH28;
                boolean z4 = cursorM.getInt(i22) != 0;
                iH28 = i22;
                int i23 = iH29;
                boolean z5 = cursorM.getInt(i23) != 0;
                iH29 = i23;
                int i24 = iH30;
                long j9 = cursorM.getLong(i24);
                iH30 = i24;
                int i25 = iH31;
                long j10 = cursorM.getLong(i25);
                iH31 = i25;
                int i26 = iH32;
                iH32 = i26;
                arrayList.add(new la1(string, iZ, string2, string3, pmVarA, pmVarA2, j, j2, j3, new vj(od0VarS, iX, z2, z3, z4, z5, j9, j10, c.l(cursorM.getBlob(i26))), i2, iW, j4, j5, j6, j7, z, iY, i9, i11, j8, i14, i16, string4));
                iH = i4;
                i = i3;
            }
            cursorM.close();
            vq0Var.l();
            ArrayList arrayListE = na1VarU.e();
            ArrayList arrayListB = na1VarU.b();
            if (arrayList.isEmpty()) {
                vx0Var = vx0VarQ;
                fa1Var = fa1VarS;
                pa1Var = pa1VarV;
            } else {
                sb sbVarG = sb.g();
                String str = ap.a;
                sbVarG.h(str, "Recently completed work:\n\n");
                vx0Var = vx0VarQ;
                fa1Var = fa1VarS;
                pa1Var = pa1VarV;
                sb.g().h(str, ap.a(fa1Var, pa1Var, vx0Var, arrayList));
            }
            if (!arrayListE.isEmpty()) {
                sb sbVarG2 = sb.g();
                String str2 = ap.a;
                sbVarG2.h(str2, "Running work:\n\n");
                sb.g().h(str2, ap.a(fa1Var, pa1Var, vx0Var, arrayListE));
            }
            if (!arrayListB.isEmpty()) {
                sb sbVarG3 = sb.g();
                String str3 = ap.a;
                sbVarG3.h(str3, "Enqueued work:\n\n");
                sb.g().h(str3, ap.a(fa1Var, pa1Var, vx0Var, arrayListB));
            }
            return new p70();
        } catch (Throwable th2) {
            th = th2;
            cursorM.close();
            vq0Var.l();
            throw th;
        }
    }
}
