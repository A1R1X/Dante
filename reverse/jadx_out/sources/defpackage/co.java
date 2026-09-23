package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class co implements df0 {
    public static final String r = sb.i("DelayMetCommandHandler");
    public final Context d;
    public final int e;
    public final aa1 f;
    public final qx0 g;
    public final s00 h;
    public final Object i;
    public int j;
    public final js0 k;
    public final da1 l;
    public PowerManager.WakeLock m;
    public boolean n;
    public final iw0 o;
    public final fl p;
    public volatile cw0 q;

    public co(Context context, int i, qx0 qx0Var, iw0 iw0Var) {
        this.d = context;
        this.e = i;
        this.g = qx0Var;
        this.f = iw0Var.a;
        this.o = iw0Var;
        yh yhVar = qx0Var.h.j;
        vx0 vx0Var = qx0Var.e;
        this.k = (js0) vx0Var.e;
        this.l = (da1) vx0Var.h;
        this.p = (fl) vx0Var.f;
        this.h = new s00(yhVar);
        this.n = false;
        this.j = 0;
        this.i = new Object();
    }

    public static void a(co coVar) {
        int i = coVar.e;
        da1 da1Var = coVar.l;
        Context context = coVar.d;
        qx0 qx0Var = coVar.g;
        aa1 aa1Var = coVar.f;
        String str = aa1Var.a;
        int i2 = coVar.j;
        String str2 = r;
        if (i2 >= 2) {
            sb.g().c(str2, "Already stopped work for " + str);
            return;
        }
        coVar.j = 2;
        sb.g().c(str2, "Stopping work for WorkSpec " + str);
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        yg.c(intent, aa1Var);
        int i3 = 4;
        da1Var.execute(new n6(qx0Var, intent, i, i3));
        if (!qx0Var.g.e(aa1Var.a)) {
            sb.g().c(str2, "Processor does not have WorkSpec " + str + ". No need to reschedule");
            return;
        }
        sb.g().c(str2, "WorkSpec " + str + " needs to be rescheduled");
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_SCHEDULE_WORK");
        yg.c(intent2, aa1Var);
        da1Var.execute(new n6(qx0Var, intent2, i, i3));
    }

    public static void c(co coVar) {
        if (coVar.j != 0) {
            sb.g().c(r, "Already started work for " + coVar.f);
            return;
        }
        coVar.j = 1;
        sb.g().c(r, "onAllConstraintsMet for " + coVar.f);
        if (!coVar.g.g.g(coVar.o, null)) {
            coVar.d();
            return;
        }
        ra1 ra1Var = coVar.g.f;
        aa1 aa1Var = coVar.f;
        synchronized (ra1Var.d) {
            sb.g().c(ra1.e, "Starting timer for " + aa1Var);
            ra1Var.a(aa1Var);
            qa1 qa1Var = new qa1(ra1Var, aa1Var);
            ra1Var.b.put(aa1Var, qa1Var);
            ra1Var.c.put(aa1Var, coVar);
            ((Handler) ra1Var.a.e).postDelayed(qa1Var, 600000L);
        }
    }

    @Override // defpackage.df0
    public final void b(la1 la1Var, ak akVar) {
        boolean z = akVar instanceof yj;
        js0 js0Var = this.k;
        if (z) {
            js0Var.execute(new bo(this, 1));
        } else {
            js0Var.execute(new bo(this, 0));
        }
    }

    public final void d() {
        synchronized (this.i) {
            try {
                if (this.q != null) {
                    this.q.i(null);
                }
                this.g.f.a(this.f);
                PowerManager.WakeLock wakeLock = this.m;
                if (wakeLock != null && wakeLock.isHeld()) {
                    sb.g().c(r, "Releasing wakelock " + this.m + "for WorkSpec " + this.f);
                    this.m.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        String str = this.f.a;
        Context context = this.d;
        StringBuilder sbO = c40.o(str, " (");
        sbO.append(this.e);
        sbO.append(")");
        this.m = x61.a(context, sbO.toString());
        sb sbVarG = sb.g();
        String str2 = r;
        sbVarG.c(str2, "Acquiring wakelock " + this.m + "for WorkSpec " + str);
        this.m.acquire();
        la1 la1VarH = this.g.h.c.u().h(str);
        if (la1VarH == null) {
            this.k.execute(new bo(this, 0));
            return;
        }
        boolean zC = la1VarH.c();
        this.n = zC;
        if (zC) {
            this.q = v91.a(this.h, la1VarH, this.p, this);
        } else {
            sb.g().c(str2, "No constraints for ".concat(str));
            this.k.execute(new bo(this, 1));
        }
    }

    public final void f(boolean z) {
        sb sbVarG = sb.g();
        StringBuilder sb = new StringBuilder("onExecuted ");
        aa1 aa1Var = this.f;
        sb.append(aa1Var);
        sb.append(", ");
        sb.append(z);
        sbVarG.c(r, sb.toString());
        d();
        int i = 4;
        int i2 = this.e;
        qx0 qx0Var = this.g;
        da1 da1Var = this.l;
        Context context = this.d;
        if (z) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            yg.c(intent, aa1Var);
            da1Var.execute(new n6(qx0Var, intent, i2, i));
        }
        if (this.n) {
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            da1Var.execute(new n6(qx0Var, intent2, i2, i));
        }
    }
}
