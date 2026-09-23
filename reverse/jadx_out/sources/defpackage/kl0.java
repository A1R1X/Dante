package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class kl0 {
    public static final String l = sb.i("Processor");
    public final Context b;
    public final ai c;
    public final vx0 d;
    public final WorkDatabase e;
    public final HashMap g = new HashMap();
    public final HashMap f = new HashMap();
    public final HashSet i = new HashSet();
    public final ArrayList j = new ArrayList();
    public PowerManager.WakeLock a = null;
    public final Object k = new Object();
    public final HashMap h = new HashMap();

    public kl0(Context context, ai aiVar, vx0 vx0Var, WorkDatabase workDatabase) {
        this.b = context;
        this.c = aiVar;
        this.d = vx0Var;
        this.e = workDatabase;
    }

    public static boolean d(String str, eb1 eb1Var, int i) {
        String str2 = l;
        if (eb1Var == null) {
            sb.g().c(str2, "WorkerWrapper could not be found for " + str);
            return false;
        }
        eb1Var.m.q(new ua1(i));
        sb.g().c(str2, "WorkerWrapper interrupted for " + str);
        return true;
    }

    public final void a(tu tuVar) {
        synchronized (this.k) {
            this.j.add(tuVar);
        }
    }

    public final eb1 b(String str) {
        eb1 eb1Var = (eb1) this.f.remove(str);
        boolean z = eb1Var != null;
        if (!z) {
            eb1Var = (eb1) this.g.remove(str);
        }
        this.h.remove(str);
        if (z) {
            synchronized (this.k) {
                try {
                    if (this.f.isEmpty()) {
                        Context context = this.b;
                        String str2 = rx0.m;
                        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                        intent.setAction("ACTION_STOP_FOREGROUND");
                        try {
                            this.b.startService(intent);
                        } catch (Throwable th) {
                            sb.g().f(l, "Unable to stop foreground service", th);
                        }
                        PowerManager.WakeLock wakeLock = this.a;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.a = null;
                        }
                    }
                } finally {
                }
            }
        }
        return eb1Var;
    }

    public final eb1 c(String str) {
        eb1 eb1Var = (eb1) this.f.get(str);
        return eb1Var == null ? (eb1) this.g.get(str) : eb1Var;
    }

    public final boolean e(String str) {
        boolean z;
        synchronized (this.k) {
            z = c(str) != null;
        }
        return z;
    }

    public final void f(tu tuVar) {
        synchronized (this.k) {
            this.j.remove(tuVar);
        }
    }

    public final boolean g(iw0 iw0Var, v21 v21Var) {
        aa1 aa1Var = iw0Var.a;
        String str = aa1Var.a;
        ArrayList arrayList = new ArrayList();
        la1 la1Var = (la1) this.e.n(new ki0(this, arrayList, str));
        int i = 10;
        if (la1Var == null) {
            sb.g().k(l, "Didn't find WorkSpec for id " + aa1Var);
            ((da1) this.d.h).execute(new t4(this, i, aa1Var));
            return false;
        }
        synchronized (this.k) {
            try {
                if (e(str)) {
                    Set set = (Set) this.h.get(str);
                    if (((iw0) set.iterator().next()).a.b == aa1Var.b) {
                        set.add(iw0Var);
                        sb.g().c(l, "Work " + aa1Var + " is already enqueued for processing");
                    } else {
                        ((da1) this.d.h).execute(new t4(this, i, aa1Var));
                    }
                    return false;
                }
                if (la1Var.t != aa1Var.b) {
                    ((da1) this.d.h).execute(new t4(this, i, aa1Var));
                    return false;
                }
                eb1 eb1Var = new eb1(new l01(this.b, this.c, this.d, this, this.e, la1Var, arrayList));
                fl flVar = (fl) eb1Var.d.f;
                x40 x40Var = new x40();
                flVar.getClass();
                ec ecVarO = wa.o(nf0.C(flVar, x40Var), new bb1(eb1Var, null, 1));
                ecVarO.e.a(new ic(this, ecVarO, eb1Var, 7), (da1) this.d.h);
                this.g.put(str, eb1Var);
                HashSet hashSet = new HashSet();
                hashSet.add(iw0Var);
                this.h.put(str, hashSet);
                sb.g().c(l, kl0.class.getSimpleName() + ": processing " + aa1Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
