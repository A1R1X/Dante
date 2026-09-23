package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class eb1 {
    public final la1 a;
    public final Context b;
    public final String c;
    public final vx0 d;
    public final ai e;
    public final gq f;
    public final kl0 g;
    public final WorkDatabase h;
    public final na1 i;
    public final mo j;
    public final ArrayList k;
    public final String l;
    public final x40 m;

    public eb1(l01 l01Var) {
        la1 la1Var = (la1) l01Var.f;
        this.a = la1Var;
        this.b = l01Var.a;
        String str = la1Var.a;
        this.c = str;
        this.d = (vx0) l01Var.c;
        ai aiVar = (ai) l01Var.b;
        this.e = aiVar;
        this.f = aiVar.d;
        this.g = (kl0) l01Var.d;
        WorkDatabase workDatabase = (WorkDatabase) l01Var.e;
        this.h = workDatabase;
        this.i = workDatabase.u();
        this.j = workDatabase.f();
        ArrayList arrayList = (ArrayList) l01Var.g;
        this.k = arrayList;
        this.l = gg0.i(gg0.k("Work [ id=", str, ", tags={ "), ig.x0(arrayList, ",", null, 62), " } ]");
        this.m = new x40();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(defpackage.eb1 r22, defpackage.pk r23) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb1.a(eb1, pk):java.lang.Object");
    }

    public final void b(int i) {
        na1 na1Var = this.i;
        String str = this.c;
        na1Var.n(str, 1);
        this.f.getClass();
        na1Var.l(System.currentTimeMillis(), str);
        na1Var.k(str, this.a.v);
        na1Var.j(-1L, str);
        na1Var.o(str, i);
    }

    public final void c() {
        this.f.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        na1 na1Var = this.i;
        String str = this.c;
        na1Var.l(jCurrentTimeMillis, str);
        na1Var.n(str, 1);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) na1Var.a;
        workDatabase_Impl.b();
        ux0 ux0Var = (ux0) na1Var.k;
        py pyVarA = ux0Var.a();
        pyVarA.r(str, 1);
        try {
            workDatabase_Impl.c();
            try {
                pyVarA.e();
                workDatabase_Impl.p();
                ux0Var.m(pyVarA);
                na1Var.k(str, this.a.v);
                workDatabase_Impl.b();
                ux0Var = (ux0) na1Var.g;
                pyVarA = ux0Var.a();
                pyVarA.r(str, 1);
                try {
                    workDatabase_Impl.c();
                    try {
                        pyVarA.e();
                        workDatabase_Impl.p();
                        ux0Var.m(pyVarA);
                        na1Var.j(-1L, str);
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public final void d(q70 q70Var) {
        q70Var.getClass();
        String str = this.c;
        ArrayList arrayListD0 = jg.d0(str);
        while (true) {
            boolean zIsEmpty = arrayListD0.isEmpty();
            na1 na1Var = this.i;
            if (zIsEmpty) {
                pm pmVar = ((n70) q70Var).a;
                pmVar.getClass();
                na1Var.k(str, this.a.v);
                na1Var.m(str, pmVar);
                return;
            }
            String str2 = (String) og.l0(arrayListD0);
            if (na1Var.g(str2) != 6) {
                na1Var.n(str2, 4);
            }
            arrayListD0.addAll(this.j.f(str2));
        }
    }
}
