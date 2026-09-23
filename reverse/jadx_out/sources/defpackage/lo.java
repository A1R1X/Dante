package defpackage;

import androidx.work.impl.WorkDatabase;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class lo extends ma0 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo(WorkDatabase workDatabase) {
        super(workDatabase);
        this.d = 1;
        workDatabase.getClass();
    }

    @Override // defpackage.ma0
    public final String k() {
        switch (this.d) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public final void o(py pyVar, Object obj) {
        int i;
        int i2 = 1;
        switch (this.d) {
            case 0:
                jo joVar = (jo) obj;
                pyVar.r(joVar.a, 1);
                pyVar.r(joVar.b, 2);
                return;
            case 1:
                al0 al0Var = (al0) obj;
                pyVar.r(al0Var.a, 1);
                pyVar.n(2, al0Var.b.longValue());
                return;
            case 2:
                pyVar.r(((tx0) obj).a, 1);
                pyVar.n(2, r8.b);
                pyVar.n(3, r8.c);
                return;
            case 3:
                ea1 ea1Var = (ea1) obj;
                pyVar.r(ea1Var.a, 1);
                pyVar.r(ea1Var.b, 2);
                return;
            case 4:
                throw new ClassCastException();
            case 5:
                la1 la1Var = (la1) obj;
                pyVar.r(la1Var.a, 1);
                pyVar.n(2, c.R(la1Var.b));
                pyVar.r(la1Var.c, 3);
                pyVar.r(la1Var.d, 4);
                pm pmVar = la1Var.e;
                pm pmVar2 = pm.b;
                pyVar.q(5, z30.b0(pmVar));
                pyVar.q(6, z30.b0(la1Var.f));
                pyVar.n(7, la1Var.g);
                pyVar.n(8, la1Var.h);
                pyVar.n(9, la1Var.i);
                pyVar.n(10, la1Var.k);
                int i3 = la1Var.l;
                if (i3 == 0) {
                    throw null;
                }
                int iU = gg0.u(i3);
                if (iU == 0) {
                    i = 0;
                } else {
                    if (iU != 1) {
                        s7.s();
                        return;
                    }
                    i = 1;
                }
                pyVar.n(11, i);
                pyVar.n(12, la1Var.m);
                pyVar.n(13, la1Var.n);
                pyVar.n(14, la1Var.o);
                pyVar.n(15, la1Var.p);
                pyVar.n(16, la1Var.q ? 1L : 0L);
                int i4 = la1Var.r;
                if (i4 == 0) {
                    throw null;
                }
                int iU2 = gg0.u(i4);
                if (iU2 == 0) {
                    i2 = 0;
                } else if (iU2 != 1) {
                    s7.s();
                    return;
                }
                pyVar.n(17, i2);
                pyVar.n(18, la1Var.s);
                pyVar.n(19, la1Var.t);
                pyVar.n(20, la1Var.u);
                pyVar.n(21, la1Var.v);
                pyVar.n(22, la1Var.w);
                String str = la1Var.x;
                if (str == null) {
                    pyVar.f(23);
                } else {
                    pyVar.r(str, 23);
                }
                vj vjVar = la1Var.j;
                pyVar.n(24, c.E(vjVar.a));
                pyVar.q(25, c.r(vjVar.b));
                pyVar.n(26, vjVar.c ? 1L : 0L);
                pyVar.n(27, vjVar.d ? 1L : 0L);
                pyVar.n(28, vjVar.e ? 1L : 0L);
                pyVar.n(29, vjVar.f ? 1L : 0L);
                pyVar.n(30, vjVar.g);
                pyVar.n(31, vjVar.h);
                pyVar.q(32, c.P(vjVar.i));
                return;
            default:
                oa1 oa1Var = (oa1) obj;
                pyVar.r(oa1Var.a, 1);
                pyVar.r(oa1Var.b, 2);
                return;
        }
    }

    public final void p(Object obj) {
        py pyVarA = a();
        try {
            o(pyVarA, obj);
            pyVarA.e.executeInsert();
        } finally {
            m(pyVarA);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lo(WorkDatabase workDatabase, int i) {
        super(workDatabase);
        this.d = i;
    }
}
