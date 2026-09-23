package defpackage;

import androidx.work.impl.WorkDatabase;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ux0 extends ma0 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ux0(WorkDatabase workDatabase, int i) {
        super(workDatabase);
        this.d = i;
    }

    @Override // defpackage.ma0
    public final String k() {
        switch (this.d) {
            case 0:
                return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
            case 1:
                return "DELETE FROM SystemIdInfo where work_spec_id=?";
            case 2:
                return "DELETE from WorkProgress where work_spec_id=?";
            case 3:
                return "DELETE FROM WorkProgress";
            case 4:
                return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
            case 5:
                return "UPDATE workspec SET next_schedule_time_override=? WHERE id=?";
            case 6:
                return "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
            case 7:
                return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
            case 8:
                return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
            case 9:
                return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
            case 10:
                return "UPDATE workspec SET generation=generation+1 WHERE id=?";
            case 11:
                return "UPDATE workspec SET stop_reason=? WHERE id=?";
            case 12:
                return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
            case 13:
                return "DELETE FROM workspec WHERE id=?";
            case 14:
                return "UPDATE workspec SET state=? WHERE id=?";
            case 15:
                return "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
            case 16:
                return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
            case 17:
                return "UPDATE workspec SET output=? WHERE id=?";
            case 18:
                return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
            case 19:
                return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
            default:
                return "DELETE FROM worktag WHERE work_spec_id=?";
        }
    }

    public void o(py pyVar, Object obj) {
        int i;
        la1 la1Var = (la1) obj;
        String str = la1Var.a;
        int i2 = 1;
        pyVar.r(str, 1);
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
        String str2 = la1Var.x;
        if (str2 == null) {
            pyVar.f(23);
        } else {
            pyVar.r(str2, 23);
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
        pyVar.r(str, 33);
    }
}
