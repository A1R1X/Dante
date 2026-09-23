package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class wr0 {
    public static final String a = sb.i("Schedulers");

    public static void a(na1 na1Var, gq gqVar, ArrayList arrayList) {
        if (arrayList.size() > 0) {
            gqVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                na1Var.j(jCurrentTimeMillis, ((la1) obj).a);
            }
        }
    }

    public static void b(ai aiVar, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        na1 na1VarU = workDatabase.u();
        workDatabase.c();
        try {
            ArrayList arrayListD = na1VarU.d();
            a(na1VarU, aiVar.d, arrayListD);
            ArrayList arrayListC = na1VarU.c(aiVar.k);
            a(na1VarU, aiVar.d, arrayListC);
            arrayListC.addAll(arrayListD);
            ArrayList arrayListB = na1VarU.b();
            workDatabase.p();
            workDatabase.k();
            if (arrayListC.size() > 0) {
                la1[] la1VarArr = (la1[]) arrayListC.toArray(new la1[arrayListC.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ur0 ur0Var = (ur0) it.next();
                    if (ur0Var.e()) {
                        ur0Var.c(la1VarArr);
                    }
                }
            }
            if (arrayListB.size() > 0) {
                la1[] la1VarArr2 = (la1[]) arrayListB.toArray(new la1[arrayListB.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    ur0 ur0Var2 = (ur0) it2.next();
                    if (!ur0Var2.e()) {
                        ur0Var2.c(la1VarArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.k();
            throw th;
        }
    }
}
