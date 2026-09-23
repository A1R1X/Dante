package defpackage;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class e00 implements ur0, df0, tu {
    public static final String r = sb.i("GreedyScheduler");
    public final Context d;
    public final eo f;
    public boolean g;
    public final kl0 j;
    public final mo k;
    public final ai l;
    public Boolean n;
    public final s00 o;
    public final vx0 p;
    public final vx0 q;
    public final HashMap e = new HashMap();
    public final Object h = new Object();
    public final bl0 i = new bl0(new om(2));
    public final HashMap m = new HashMap();

    public e00(Context context, ai aiVar, yh yhVar, kl0 kl0Var, mo moVar, vx0 vx0Var) {
        this.d = context;
        g81 g81Var = aiVar.g;
        this.f = new eo(this, g81Var, aiVar.d);
        this.q = new vx0(g81Var, moVar);
        this.p = vx0Var;
        this.o = new s00(yhVar);
        this.l = aiVar;
        this.j = kl0Var;
        this.k = moVar;
    }

    @Override // defpackage.ur0
    public final void a(String str) {
        Runnable runnable;
        if (this.n == null) {
            this.n = Boolean.valueOf(jl0.a(this.d, this.l));
        }
        boolean zBooleanValue = this.n.booleanValue();
        String str2 = r;
        if (!zBooleanValue) {
            sb.g().h(str2, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.g) {
            this.j.a(this);
            this.g = true;
        }
        sb.g().c(str2, "Cancelling work ID " + str);
        eo eoVar = this.f;
        if (eoVar != null && (runnable = (Runnable) eoVar.d.remove(str)) != null) {
            ((Handler) eoVar.b.e).removeCallbacks(runnable);
        }
        for (iw0 iw0Var : this.i.i(str)) {
            this.q.b(iw0Var);
            mo moVar = this.k;
            moVar.getClass();
            moVar.o(iw0Var, -512);
        }
    }

    @Override // defpackage.df0
    public final void b(la1 la1Var, ak akVar) {
        aa1 aa1VarB = jc1.B(la1Var);
        boolean z = akVar instanceof yj;
        mo moVar = this.k;
        vx0 vx0Var = this.q;
        String str = r;
        bl0 bl0Var = this.i;
        if (z) {
            if (bl0Var.a(aa1VarB)) {
                return;
            }
            sb.g().c(str, "Constraints met: Scheduling work ID " + aa1VarB);
            iw0 iw0VarJ = bl0Var.j(aa1VarB);
            vx0Var.r(iw0VarJ);
            moVar.getClass();
            moVar.n(iw0VarJ, null);
            return;
        }
        sb.g().c(str, "Constraints not met: Cancelling work ID " + aa1VarB);
        iw0 iw0VarH = bl0Var.h(aa1VarB);
        if (iw0VarH != null) {
            vx0Var.b(iw0VarH);
            int i = ((zj) akVar).a;
            moVar.getClass();
            moVar.o(iw0VarH, i);
        }
    }

    @Override // defpackage.ur0
    public final void c(la1... la1VarArr) {
        long jMax;
        if (this.n == null) {
            this.n = Boolean.valueOf(jl0.a(this.d, this.l));
        }
        if (!this.n.booleanValue()) {
            sb.g().h(r, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.g) {
            this.j.a(this);
            this.g = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (la1 la1Var : la1VarArr) {
            if (!this.i.a(jc1.B(la1Var))) {
                synchronized (this.h) {
                    try {
                        aa1 aa1VarB = jc1.B(la1Var);
                        d00 d00Var = (d00) this.m.get(aa1VarB);
                        if (d00Var == null) {
                            int i = la1Var.k;
                            this.l.d.getClass();
                            d00Var = new d00(i, System.currentTimeMillis());
                            this.m.put(aa1VarB, d00Var);
                        }
                        jMax = (Math.max((la1Var.k - d00Var.a) - 5, 0) * 30000) + d00Var.b;
                    } finally {
                    }
                }
                long jMax2 = Math.max(la1Var.a(), jMax);
                this.l.d.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (la1Var.b == 1) {
                    if (jCurrentTimeMillis < jMax2) {
                        eo eoVar = this.f;
                        if (eoVar != null) {
                            g81 g81Var = eoVar.b;
                            HashMap map = eoVar.d;
                            Runnable runnable = (Runnable) map.remove(la1Var.a);
                            if (runnable != null) {
                                ((Handler) g81Var.e).removeCallbacks(runnable);
                            }
                            w1 w1Var = new w1(eoVar, 6, la1Var);
                            map.put(la1Var.a, w1Var);
                            eoVar.c.getClass();
                            ((Handler) g81Var.e).postDelayed(w1Var, jMax2 - System.currentTimeMillis());
                        }
                    } else if (la1Var.c()) {
                        vj vjVar = la1Var.j;
                        if (vjVar.d) {
                            sb.g().c(r, "Ignoring " + la1Var + ". Requires device idle.");
                        } else if (vjVar.i.isEmpty()) {
                            hashSet.add(la1Var);
                            hashSet2.add(la1Var.a);
                        } else {
                            sb.g().c(r, "Ignoring " + la1Var + ". Requires ContentUri triggers.");
                        }
                    } else if (!this.i.a(jc1.B(la1Var))) {
                        sb.g().c(r, "Starting work for " + la1Var.a);
                        bl0 bl0Var = this.i;
                        bl0Var.getClass();
                        iw0 iw0VarJ = bl0Var.j(jc1.B(la1Var));
                        this.q.r(iw0VarJ);
                        mo moVar = this.k;
                        moVar.getClass();
                        moVar.n(iw0VarJ, null);
                    }
                }
            }
        }
        synchronized (this.h) {
            try {
                if (!hashSet.isEmpty()) {
                    sb.g().c(r, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        la1 la1Var2 = (la1) it.next();
                        aa1 aa1VarB2 = jc1.B(la1Var2);
                        if (!this.e.containsKey(aa1VarB2)) {
                            this.e.put(aa1VarB2, v91.a(this.o, la1Var2, (fl) this.p.f, this));
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // defpackage.tu
    public final void d(aa1 aa1Var, boolean z) {
        d50 d50Var;
        iw0 iw0VarH = this.i.h(aa1Var);
        if (iw0VarH != null) {
            this.q.b(iw0VarH);
        }
        synchronized (this.h) {
            d50Var = (d50) this.e.remove(aa1Var);
        }
        if (d50Var != null) {
            sb.g().c(r, "Stopping tracking for " + aa1Var);
            d50Var.i(null);
        }
        if (z) {
            return;
        }
        synchronized (this.h) {
            this.m.remove(aa1Var);
        }
    }

    @Override // defpackage.ur0
    public final boolean e() {
        return false;
    }
}
