package defpackage;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class n9 extends p50 implements ry {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n9(Object obj, int i, Object obj2) {
        super(0);
        this.e = i;
        this.f = obj;
        this.g = obj2;
    }

    @Override // defpackage.ry
    public final Object b() {
        int i = 1;
        switch (this.e) {
            case 0:
                gj gjVar = ((q9) this.f).a;
                o9 o9Var = (o9) this.g;
                gjVar.getClass();
                synchronized (gjVar.c) {
                    if (gjVar.d.remove(o9Var) && gjVar.d.isEmpty()) {
                        gjVar.d();
                    }
                }
                return r21.a;
            case 1:
                ba1 ba1Var = (ba1) this.f;
                WorkDatabase workDatabase = ba1Var.c;
                workDatabase.getClass();
                workDatabase.o(new t4(ba1Var, i, (UUID) this.g));
                wr0.b(ba1Var.b, ba1Var.c, ba1Var.e);
                return r21.a;
            default:
                r21 r21Var = r21.a;
                ja1 ja1Var = (ja1) this.g;
                ba1 ba1Var2 = (ba1) this.f;
                final WorkDatabase workDatabase2 = ba1Var2.c;
                na1 na1VarU = workDatabase2.u();
                ArrayList arrayListI = na1VarU.i("nova_vless_subscription_refresh");
                if (arrayListI.size() <= 1) {
                    ka1 ka1Var = (ka1) ig.t0(arrayListI);
                    if (ka1Var == null) {
                        ju.a(new w91(ba1Var2, "nova_vless_subscription_refresh", 2, sn0.z(ja1Var), 0));
                        return r21Var;
                    }
                    String str = ka1Var.a;
                    la1 la1VarH = na1VarU.h(str);
                    if (la1VarH == null) {
                        s7.q(gg0.s("WorkSpec with ", str, ", that matches a name \"nova_vless_subscription_refresh\", wasn't found"));
                    } else if (!la1VarH.d()) {
                        s7.u("Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
                    } else {
                        if (ka1Var.b == 6) {
                            na1VarU.a(str);
                            ju.a(new w91(ba1Var2, "nova_vless_subscription_refresh", 2, sn0.z(ja1Var), 0));
                            return r21Var;
                        }
                        final la1 la1VarB = la1.b(ja1Var.b, ka1Var.a, 0, null, null, 0, 0L, 0, 0, 0L, 0, 16777214);
                        kl0 kl0Var = ba1Var2.f;
                        kl0Var.getClass();
                        workDatabase2.getClass();
                        ai aiVar = ba1Var2.b;
                        aiVar.getClass();
                        final List list = ba1Var2.e;
                        list.getClass();
                        final Set set = ja1Var.c;
                        final String str2 = la1VarB.a;
                        final la1 la1VarH2 = workDatabase2.u().h(str2);
                        if (la1VarH2 != null) {
                            if (c40.d(la1VarH2.b)) {
                                return r21Var;
                            }
                            if (la1VarH2.d() ^ la1VarB.d()) {
                                StringBuilder sb = new StringBuilder("Can't update ");
                                sb.append(la1VarH2.d() ? "Periodic" : "OneTime");
                                sb.append(" Worker to ");
                                throw new UnsupportedOperationException(gg0.i(sb, la1VarB.d() ? "Periodic" : "OneTime", " Worker. Update operation must preserve worker's type."));
                            }
                            final boolean zE = kl0Var.e(str2);
                            if (!zE) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    ((ur0) it.next()).a(str2);
                                }
                            }
                            workDatabase2.o(new Runnable() { // from class: va1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    WorkDatabase workDatabase3 = workDatabase2;
                                    na1 na1VarU2 = workDatabase3.u();
                                    pa1 pa1VarV = workDatabase3.v();
                                    la1 la1Var = la1VarH2;
                                    int i2 = la1Var.b;
                                    int i3 = la1Var.k;
                                    long j = la1Var.n;
                                    int i4 = la1Var.t + 1;
                                    int i5 = la1Var.s;
                                    long j2 = la1Var.u;
                                    int i6 = la1Var.v;
                                    la1 la1Var2 = la1VarB;
                                    la1 la1VarB2 = la1.b(la1Var2, null, i2, null, null, i3, j, i5, i4, j2, i6, 12835837);
                                    if (la1Var2.v == 1) {
                                        la1VarB2.u = la1Var2.u;
                                        la1VarB2.v++;
                                    }
                                    la1 la1VarQ0 = jc1.q0(list, la1VarB2);
                                    WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) na1VarU2.a;
                                    workDatabase_Impl.b();
                                    workDatabase_Impl.c();
                                    try {
                                        ux0 ux0Var = (ux0) na1VarU2.c;
                                        py pyVarA = ux0Var.a();
                                        try {
                                            ux0Var.o(pyVarA, la1VarQ0);
                                            pyVarA.e();
                                            ux0Var.m(pyVarA);
                                            workDatabase_Impl.p();
                                            workDatabase_Impl.k();
                                            workDatabase_Impl = (WorkDatabase_Impl) pa1VarV.b;
                                            workDatabase_Impl.b();
                                            ux0Var = (ux0) pa1VarV.d;
                                            pyVarA = ux0Var.a();
                                            String str3 = str2;
                                            pyVarA.r(str3, 1);
                                            try {
                                                workDatabase_Impl.c();
                                                try {
                                                    pyVarA.e();
                                                    workDatabase_Impl.p();
                                                    ux0Var.m(pyVarA);
                                                    pa1VarV.p(str3, set);
                                                    if (zE) {
                                                        return;
                                                    }
                                                    na1VarU2.j(-1L, str3);
                                                    workDatabase3.t().f(str3);
                                                } finally {
                                                }
                                            } finally {
                                            }
                                        } finally {
                                        }
                                    } finally {
                                    }
                                }
                            });
                            if (zE) {
                                return r21Var;
                            }
                            wr0.b(aiVar, workDatabase2, list);
                            return r21Var;
                        }
                        s7.h(gg0.s("Worker with ", str2, " doesn't exist"));
                    }
                } else {
                    s7.u("Can't apply UPDATE policy to the chains of work.");
                }
                return null;
        }
    }
}
