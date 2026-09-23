package androidx.work.impl;

import defpackage.bl0;
import defpackage.f40;
import defpackage.fa1;
import defpackage.ga1;
import defpackage.hx0;
import defpackage.jx0;
import defpackage.lo;
import defpackage.mf0;
import defpackage.mo;
import defpackage.na1;
import defpackage.pa1;
import defpackage.r5;
import defpackage.sm;
import defpackage.sn0;
import defpackage.uc0;
import defpackage.ux0;
import defpackage.vx0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    public volatile na1 l;
    public volatile mo m;
    public volatile pa1 n;
    public volatile vx0 o;
    public volatile fa1 p;
    public volatile ga1 q;
    public volatile bl0 r;

    @Override // androidx.work.impl.WorkDatabase
    public final f40 d() {
        return new f40(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.work.impl.WorkDatabase
    public final jx0 e(sm smVar) {
        return smVar.c.a(new hx0(smVar.a, smVar.b, new r5(smVar, new mf0(this)), false, false));
    }

    @Override // androidx.work.impl.WorkDatabase
    public final mo f() {
        mo moVar;
        if (this.m != null) {
            return this.m;
        }
        synchronized (this) {
            try {
                if (this.m == null) {
                    mo moVar2 = new mo();
                    moVar2.d = this;
                    moVar2.e = new lo(this, 0);
                    this.m = moVar2;
                }
                moVar = this.m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return moVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final List g(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new uc0(13, 14, 10));
        arrayList.add(new uc0(11));
        int i = 17;
        arrayList.add(new uc0(16, i, 12));
        int i2 = 18;
        arrayList.add(new uc0(i, i2, 13));
        arrayList.add(new uc0(i2, 19, 14));
        arrayList.add(new uc0(15));
        arrayList.add(new uc0(20, 21, 16));
        arrayList.add(new uc0(22, 23, 17));
        return arrayList;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final Set i() {
        return new HashSet();
    }

    @Override // androidx.work.impl.WorkDatabase
    public final Map j() {
        HashMap map = new HashMap();
        List list = Collections.EMPTY_LIST;
        map.put(na1.class, list);
        map.put(mo.class, list);
        map.put(pa1.class, list);
        map.put(vx0.class, list);
        map.put(fa1.class, list);
        map.put(ga1.class, list);
        map.put(bl0.class, list);
        map.put(sn0.class, list);
        return map;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final bl0 l() {
        bl0 bl0Var;
        if (this.r != null) {
            return this.r;
        }
        synchronized (this) {
            try {
                if (this.r == null) {
                    bl0 bl0Var2 = new bl0();
                    bl0Var2.d = this;
                    bl0Var2.e = new lo(this);
                    this.r = bl0Var2;
                }
                bl0Var = this.r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bl0Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final vx0 q() {
        vx0 vx0Var;
        if (this.o != null) {
            return this.o;
        }
        synchronized (this) {
            try {
                if (this.o == null) {
                    this.o = new vx0(this);
                }
                vx0Var = this.o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return vx0Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final fa1 s() {
        fa1 fa1Var;
        if (this.p != null) {
            return this.p;
        }
        synchronized (this) {
            try {
                if (this.p == null) {
                    this.p = new fa1(this);
                }
                fa1Var = this.p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fa1Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final ga1 t() {
        ga1 ga1Var;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            try {
                if (this.q == null) {
                    ga1 ga1Var2 = new ga1();
                    ga1Var2.a = this;
                    new lo(this, 4);
                    ga1Var2.b = new ux0(this, 2);
                    ga1Var2.c = new ux0(this, 3);
                    this.q = ga1Var2;
                }
                ga1Var = this.q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ga1Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final na1 u() {
        na1 na1Var;
        if (this.l != null) {
            return this.l;
        }
        synchronized (this) {
            try {
                if (this.l == null) {
                    this.l = new na1(this);
                }
                na1Var = this.l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return na1Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final pa1 v() {
        pa1 pa1Var;
        if (this.n != null) {
            return this.n;
        }
        synchronized (this) {
            try {
                if (this.n == null) {
                    this.n = new pa1(this);
                }
                pa1Var = this.n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pa1Var;
    }
}
