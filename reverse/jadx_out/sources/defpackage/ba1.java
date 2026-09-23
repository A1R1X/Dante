package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Trace;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ba1 {
    public static ba1 k;
    public static ba1 l;
    public static final Object m;
    public final Context a;
    public final ai b;
    public final WorkDatabase c;
    public final vx0 d;
    public final List e;
    public final kl0 f;
    public final y20 g;
    public boolean h = false;
    public BroadcastReceiver.PendingResult i;
    public final yh j;

    static {
        sb.i("WorkManagerImpl");
        k = null;
        l = null;
        m = new Object();
    }

    public ba1(Context context, final ai aiVar, vx0 vx0Var, final WorkDatabase workDatabase, final List list, kl0 kl0Var, yh yhVar) {
        int i = 0;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext.isDeviceProtectedStorage()) {
            s7.q("Cannot initialize WorkManager in direct boot mode");
            throw null;
        }
        sb sbVar = new sb(aiVar.h, 3);
        synchronized (sb.k) {
            try {
                if (sb.l == null) {
                    sb.l = sbVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a = applicationContext;
        this.d = vx0Var;
        this.c = workDatabase;
        this.f = kl0Var;
        this.j = yhVar;
        this.b = aiVar;
        this.e = list;
        fl flVar = (fl) vx0Var.f;
        flVar.getClass();
        mk mkVarC = c.c(flVar);
        int i2 = 1;
        this.g = new y20(workDatabase, 1);
        final js0 js0Var = (js0) vx0Var.e;
        String str = wr0.a;
        kl0Var.a(new tu() { // from class: vr0
            @Override // defpackage.tu
            public final void d(aa1 aa1Var, boolean z) {
                js0Var.execute(new k90(list, aa1Var, aiVar, workDatabase, 2));
            }
        });
        vx0Var.d(new yw(applicationContext, this));
        String str2 = o21.a;
        if (jl0.a(applicationContext, aiVar)) {
            na1 na1VarU = workDatabase.u();
            na1VarU.getClass();
            ok okVar = null;
            c.C(mkVarC, null, 0, new f4(new gw(a40.o(new ld(new gw(new pj(i2, new kj((WorkDatabase_Impl) na1VarU.a, new String[]{"workspec"}, new ma1(na1VarU, vq0.j("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0)), okVar, 2)), new n21(4, null), i), yt.d, 0, 2)), new tt0(applicationContext, null), i2), okVar, 2), 3);
        }
    }

    public static ba1 a(Context context) {
        ba1 ba1Var;
        Object obj = m;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    ba1Var = k;
                    if (ba1Var == null) {
                        ba1Var = l;
                    }
                }
                return ba1Var;
            } catch (Throwable th) {
                throw th;
            } finally {
            }
        }
        if (ba1Var != null) {
            return ba1Var;
        }
        context.getApplicationContext();
        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
    }

    public final void b() {
        synchronized (m) {
            try {
                this.h = true;
                BroadcastReceiver.PendingResult pendingResult = this.i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        vs vsVar = this.b.m;
        pg pgVar = new pg(9, this);
        vsVar.getClass();
        boolean zW = ym.w();
        if (zW) {
            try {
                Trace.beginSection(ym.O("ReschedulingWork"));
            } finally {
                if (zW) {
                    Trace.endSection();
                }
            }
        }
        pgVar.b();
    }
}
