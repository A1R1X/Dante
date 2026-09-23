package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class na1 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Object m;
    public Object n;
    public final Object o;

    public na1(WorkDatabase_Impl workDatabase_Impl) {
        this.a = workDatabase_Impl;
        int i = 5;
        this.b = new lo(workDatabase_Impl, i);
        this.c = new ux0(workDatabase_Impl, 12);
        this.d = new ux0(workDatabase_Impl, 13);
        this.e = new ux0(workDatabase_Impl, 14);
        this.f = new ux0(workDatabase_Impl, 15);
        this.g = new ux0(workDatabase_Impl, 16);
        this.h = new ux0(workDatabase_Impl, 17);
        this.i = new ux0(workDatabase_Impl, 18);
        this.j = new ux0(workDatabase_Impl, 19);
        this.k = new ux0(workDatabase_Impl, 4);
        new ux0(workDatabase_Impl, i);
        this.l = new ux0(workDatabase_Impl, 6);
        this.m = new ux0(workDatabase_Impl, 7);
        this.n = new ux0(workDatabase_Impl, 8);
        new ux0(workDatabase_Impl, 9);
        new ux0(workDatabase_Impl, 10);
        this.o = new ux0(workDatabase_Impl, 11);
    }

    public void a(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        ux0 ux0Var = (ux0) this.d;
        py pyVarA = ux0Var.a();
        pyVarA.r(str, 1);
        try {
            workDatabase_Impl.c();
            try {
                pyVarA.e();
                workDatabase_Impl.p();
            } finally {
                workDatabase_Impl.k();
            }
        } finally {
            ux0Var.m(pyVarA);
        }
    }

    public ArrayList b() throws Throwable {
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
        int iH12;
        int iH13;
        int iH14;
        vq0 vq0VarJ = vq0.j("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?", 1);
        vq0VarJ.n(1, 200L);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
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
            iH12 = wa.h(cursorM, "backoff_delay_duration");
            iH13 = wa.h(cursorM, "last_enqueue_time");
            iH14 = wa.h(cursorM, "minimum_retention_duration");
            vq0Var = vq0VarJ;
        } catch (Throwable th) {
            th = th;
            vq0Var = vq0VarJ;
        }
        try {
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
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorM.close();
            vq0Var.l();
            throw th;
        }
    }

    public ArrayList c(int i) throws Throwable {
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
        int iH12;
        int iH13;
        int iH14;
        vq0 vq0VarJ = vq0.j("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))", 1);
        vq0VarJ.n(1, i);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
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
            iH12 = wa.h(cursorM, "backoff_delay_duration");
            iH13 = wa.h(cursorM, "last_enqueue_time");
            iH14 = wa.h(cursorM, "minimum_retention_duration");
            vq0Var = vq0VarJ;
        } catch (Throwable th) {
            th = th;
            vq0Var = vq0VarJ;
        }
        try {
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
            int i2 = iH14;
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
                int i3 = cursorM.getInt(iH10);
                int iW = c.w(cursorM.getInt(iH11));
                long j4 = cursorM.getLong(iH12);
                long j5 = cursorM.getLong(iH13);
                int i4 = i2;
                long j6 = cursorM.getLong(i4);
                int i5 = iH;
                int i6 = iH15;
                long j7 = cursorM.getLong(i6);
                iH15 = i6;
                int i7 = iH16;
                boolean z = cursorM.getInt(i7) != 0;
                iH16 = i7;
                int i8 = iH17;
                int iY = c.y(cursorM.getInt(i8));
                iH17 = i8;
                int i9 = iH18;
                int i10 = cursorM.getInt(i9);
                iH18 = i9;
                int i11 = iH19;
                int i12 = cursorM.getInt(i11);
                iH19 = i11;
                int i13 = iH20;
                long j8 = cursorM.getLong(i13);
                iH20 = i13;
                int i14 = iH21;
                int i15 = cursorM.getInt(i14);
                iH21 = i14;
                int i16 = iH22;
                int i17 = cursorM.getInt(i16);
                iH22 = i16;
                int i18 = iH23;
                String string4 = cursorM.isNull(i18) ? null : cursorM.getString(i18);
                iH23 = i18;
                int i19 = iH24;
                int iX = c.x(cursorM.getInt(i19));
                iH24 = i19;
                int i20 = iH25;
                od0 od0VarS = c.S(cursorM.getBlob(i20));
                iH25 = i20;
                int i21 = iH26;
                boolean z2 = cursorM.getInt(i21) != 0;
                iH26 = i21;
                int i22 = iH27;
                boolean z3 = cursorM.getInt(i22) != 0;
                iH27 = i22;
                int i23 = iH28;
                boolean z4 = cursorM.getInt(i23) != 0;
                iH28 = i23;
                int i24 = iH29;
                boolean z5 = cursorM.getInt(i24) != 0;
                iH29 = i24;
                int i25 = iH30;
                long j9 = cursorM.getLong(i25);
                iH30 = i25;
                int i26 = iH31;
                long j10 = cursorM.getLong(i26);
                iH31 = i26;
                int i27 = iH32;
                iH32 = i27;
                arrayList.add(new la1(string, iZ, string2, string3, pmVarA, pmVarA2, j, j2, j3, new vj(od0VarS, iX, z2, z3, z4, z5, j9, j10, c.l(cursorM.getBlob(i27))), i3, iW, j4, j5, j6, j7, z, iY, i10, i12, j8, i15, i17, string4));
                iH = i5;
                i2 = i4;
            }
            cursorM.close();
            vq0Var.l();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorM.close();
            vq0Var.l();
            throw th;
        }
    }

    public ArrayList d() throws Throwable {
        vq0 vq0Var;
        vq0 vq0VarJ = vq0.j("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time", 0);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(vq0VarJ);
        try {
            int iH = wa.h(cursorM, "id");
            int iH2 = wa.h(cursorM, "state");
            int iH3 = wa.h(cursorM, "worker_class_name");
            int iH4 = wa.h(cursorM, "input_merger_class_name");
            int iH5 = wa.h(cursorM, "input");
            int iH6 = wa.h(cursorM, "output");
            int iH7 = wa.h(cursorM, "initial_delay");
            int iH8 = wa.h(cursorM, "interval_duration");
            int iH9 = wa.h(cursorM, "flex_duration");
            int iH10 = wa.h(cursorM, "run_attempt_count");
            int iH11 = wa.h(cursorM, "backoff_policy");
            int iH12 = wa.h(cursorM, "backoff_delay_duration");
            int iH13 = wa.h(cursorM, "last_enqueue_time");
            int iH14 = wa.h(cursorM, "minimum_retention_duration");
            vq0Var = vq0VarJ;
            try {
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
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorM.close();
                vq0Var.l();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            vq0Var = vq0VarJ;
        }
    }

    public ArrayList e() throws Throwable {
        vq0 vq0Var;
        vq0 vq0VarJ = vq0.j("SELECT * FROM workspec WHERE state=1", 0);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(vq0VarJ);
        try {
            int iH = wa.h(cursorM, "id");
            int iH2 = wa.h(cursorM, "state");
            int iH3 = wa.h(cursorM, "worker_class_name");
            int iH4 = wa.h(cursorM, "input_merger_class_name");
            int iH5 = wa.h(cursorM, "input");
            int iH6 = wa.h(cursorM, "output");
            int iH7 = wa.h(cursorM, "initial_delay");
            int iH8 = wa.h(cursorM, "interval_duration");
            int iH9 = wa.h(cursorM, "flex_duration");
            int iH10 = wa.h(cursorM, "run_attempt_count");
            int iH11 = wa.h(cursorM, "backoff_policy");
            int iH12 = wa.h(cursorM, "backoff_delay_duration");
            int iH13 = wa.h(cursorM, "last_enqueue_time");
            int iH14 = wa.h(cursorM, "minimum_retention_duration");
            vq0Var = vq0VarJ;
            try {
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
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorM.close();
                vq0Var.l();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            vq0Var = vq0VarJ;
        }
    }

    public ArrayList f() {
        vq0 vq0Var;
        vq0 vq0VarJ = vq0.j("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(vq0VarJ);
        try {
            int iH = wa.h(cursorM, "id");
            int iH2 = wa.h(cursorM, "state");
            int iH3 = wa.h(cursorM, "worker_class_name");
            int iH4 = wa.h(cursorM, "input_merger_class_name");
            int iH5 = wa.h(cursorM, "input");
            int iH6 = wa.h(cursorM, "output");
            int iH7 = wa.h(cursorM, "initial_delay");
            int iH8 = wa.h(cursorM, "interval_duration");
            int iH9 = wa.h(cursorM, "flex_duration");
            int iH10 = wa.h(cursorM, "run_attempt_count");
            int iH11 = wa.h(cursorM, "backoff_policy");
            int iH12 = wa.h(cursorM, "backoff_delay_duration");
            int iH13 = wa.h(cursorM, "last_enqueue_time");
            int iH14 = wa.h(cursorM, "minimum_retention_duration");
            vq0Var = vq0VarJ;
            try {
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
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorM.close();
                vq0Var.l();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            vq0Var = vq0VarJ;
        }
    }

    public int g(String str) {
        vq0 vq0VarJ = vq0.j("SELECT state FROM workspec WHERE id=?", 1);
        vq0VarJ.r(str, 1);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(vq0VarJ);
        try {
            int iZ = 0;
            if (cursorM.moveToFirst()) {
                Integer numValueOf = cursorM.isNull(0) ? null : Integer.valueOf(cursorM.getInt(0));
                if (numValueOf != null) {
                    iZ = c.z(numValueOf.intValue());
                }
            }
            return iZ;
        } finally {
            cursorM.close();
            vq0VarJ.l();
        }
    }

    public la1 h(String str) {
        vq0 vq0Var;
        vq0 vq0VarJ = vq0.j("SELECT * FROM workspec WHERE id=?", 1);
        vq0VarJ.r(str, 1);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(vq0VarJ);
        try {
            int iH = wa.h(cursorM, "id");
            int iH2 = wa.h(cursorM, "state");
            int iH3 = wa.h(cursorM, "worker_class_name");
            int iH4 = wa.h(cursorM, "input_merger_class_name");
            int iH5 = wa.h(cursorM, "input");
            int iH6 = wa.h(cursorM, "output");
            int iH7 = wa.h(cursorM, "initial_delay");
            int iH8 = wa.h(cursorM, "interval_duration");
            int iH9 = wa.h(cursorM, "flex_duration");
            int iH10 = wa.h(cursorM, "run_attempt_count");
            int iH11 = wa.h(cursorM, "backoff_policy");
            int iH12 = wa.h(cursorM, "backoff_delay_duration");
            int iH13 = wa.h(cursorM, "last_enqueue_time");
            int iH14 = wa.h(cursorM, "minimum_retention_duration");
            vq0Var = vq0VarJ;
            try {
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
                la1 la1Var = null;
                if (cursorM.moveToFirst()) {
                    la1Var = new la1(cursorM.getString(iH), c.z(cursorM.getInt(iH2)), cursorM.getString(iH3), cursorM.getString(iH4), pm.a(cursorM.getBlob(iH5)), pm.a(cursorM.getBlob(iH6)), cursorM.getLong(iH7), cursorM.getLong(iH8), cursorM.getLong(iH9), new vj(c.S(cursorM.getBlob(iH25)), c.x(cursorM.getInt(iH24)), cursorM.getInt(iH26) != 0, cursorM.getInt(iH27) != 0, cursorM.getInt(iH28) != 0, cursorM.getInt(iH29) != 0, cursorM.getLong(iH30), cursorM.getLong(iH31), c.l(cursorM.getBlob(iH32))), cursorM.getInt(iH10), c.w(cursorM.getInt(iH11)), cursorM.getLong(iH12), cursorM.getLong(iH13), cursorM.getLong(iH14), cursorM.getLong(iH15), cursorM.getInt(iH16) != 0, c.y(cursorM.getInt(iH17)), cursorM.getInt(iH18), cursorM.getInt(iH19), cursorM.getLong(iH20), cursorM.getInt(iH21), cursorM.getInt(iH22), cursorM.isNull(iH23) ? null : cursorM.getString(iH23));
                }
                cursorM.close();
                vq0Var.l();
                return la1Var;
            } catch (Throwable th) {
                th = th;
                cursorM.close();
                vq0Var.l();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            vq0Var = vq0VarJ;
        }
    }

    public ArrayList i(String str) {
        vq0 vq0VarJ = vq0.j("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        vq0VarJ.r(str, 1);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(vq0VarJ);
        try {
            ArrayList arrayList = new ArrayList(cursorM.getCount());
            while (cursorM.moveToNext()) {
                String string = cursorM.getString(0);
                int iZ = c.z(cursorM.getInt(1));
                string.getClass();
                ka1 ka1Var = new ka1();
                ka1Var.a = string;
                ka1Var.b = iZ;
                arrayList.add(ka1Var);
            }
            return arrayList;
        } finally {
            cursorM.close();
            vq0VarJ.l();
        }
    }

    public void j(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        ux0 ux0Var = (ux0) this.m;
        py pyVarA = ux0Var.a();
        pyVarA.n(1, j);
        pyVarA.r(str, 2);
        try {
            workDatabase_Impl.c();
            try {
                pyVarA.e();
                workDatabase_Impl.p();
            } finally {
                workDatabase_Impl.k();
            }
        } finally {
            ux0Var.m(pyVarA);
        }
    }

    public void k(String str, int i) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        ux0 ux0Var = (ux0) this.l;
        py pyVarA = ux0Var.a();
        pyVarA.r(str, 1);
        pyVarA.n(2, i);
        try {
            workDatabase_Impl.c();
            try {
                pyVarA.e();
                workDatabase_Impl.p();
            } finally {
                workDatabase_Impl.k();
            }
        } finally {
            ux0Var.m(pyVarA);
        }
    }

    public void l(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        ux0 ux0Var = (ux0) this.i;
        py pyVarA = ux0Var.a();
        pyVarA.n(1, j);
        pyVarA.r(str, 2);
        try {
            workDatabase_Impl.c();
            try {
                pyVarA.e();
                workDatabase_Impl.p();
            } finally {
                workDatabase_Impl.k();
            }
        } finally {
            ux0Var.m(pyVarA);
        }
    }

    public void m(String str, pm pmVar) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        ux0 ux0Var = (ux0) this.h;
        py pyVarA = ux0Var.a();
        pm pmVar2 = pm.b;
        pyVarA.q(1, z30.b0(pmVar));
        pyVarA.r(str, 2);
        try {
            workDatabase_Impl.c();
            try {
                pyVarA.e();
                workDatabase_Impl.p();
            } finally {
                workDatabase_Impl.k();
            }
        } finally {
            ux0Var.m(pyVarA);
        }
    }

    public void n(String str, int i) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        ux0 ux0Var = (ux0) this.e;
        py pyVarA = ux0Var.a();
        pyVarA.n(1, c.R(i));
        pyVarA.r(str, 2);
        try {
            workDatabase_Impl.c();
            try {
                pyVarA.e();
                workDatabase_Impl.p();
            } finally {
                workDatabase_Impl.k();
            }
        } finally {
            ux0Var.m(pyVarA);
        }
    }

    public void o(String str, int i) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        ux0 ux0Var = (ux0) this.o;
        py pyVarA = ux0Var.a();
        pyVarA.n(1, i);
        pyVarA.r(str, 2);
        try {
            workDatabase_Impl.c();
            try {
                pyVarA.e();
                workDatabase_Impl.p();
            } finally {
                workDatabase_Impl.k();
            }
        } finally {
            ux0Var.m(pyVarA);
        }
    }

    public na1(int i) {
        this.a = new boolean[256];
        this.b = new byte[256];
        this.c = new byte[18002];
        this.d = new byte[18002];
        this.e = new int[256];
        Class cls = Integer.TYPE;
        this.f = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
        this.g = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
        this.h = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
        this.i = new int[6];
        this.j = new int[257];
        this.k = new char[256];
        this.l = (char[][]) Array.newInstance((Class<?>) Character.TYPE, 6, 258);
        this.m = new byte[6];
        this.o = new byte[i * 100000];
    }
}
