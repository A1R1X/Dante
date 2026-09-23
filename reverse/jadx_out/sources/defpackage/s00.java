package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class s00 {
    public final ArrayList a;

    public s00(yh yhVar) {
        pd0 pd0Var;
        yhVar.getClass();
        ea eaVar = new ea((gj) yhVar.c, 0);
        ea eaVar2 = new ea((fa) yhVar.d);
        ea eaVar3 = new ea((gj) yhVar.f, 4);
        gj gjVar = (gj) yhVar.e;
        ea eaVar4 = new ea(gjVar, 2);
        ea eaVar5 = new ea(gjVar, 3);
        nd0 nd0Var = new nd0(gjVar);
        md0 md0Var = new md0(gjVar);
        if (Build.VERSION.SDK_INT >= 28) {
            Context context = (Context) yhVar.b;
            String str = v91.a;
            context.getClass();
            Object systemService = context.getSystemService("connectivity");
            systemService.getClass();
            pd0Var = new pd0((ConnectivityManager) systemService);
        } else {
            pd0Var = null;
        }
        this.a = o8.S(new ri[]{eaVar, eaVar2, eaVar3, eaVar4, eaVar5, nd0Var, md0Var, pd0Var});
    }

    public boolean a(la1 la1Var) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            if (((ri) obj).c(la1Var)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            sb.g().c(v91.a, "Work " + la1Var.a + " constrained by " + ig.x0(arrayList, null, dl.h, 31));
        }
        return arrayList.isEmpty();
    }

    public t00 b() {
        return new t00((String[]) this.a.toArray(new String[0]));
    }

    public void c(String str) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }

    public dq d(la1 la1Var) {
        la1Var.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            if (((ri) obj).b(la1Var)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(kg.h0(arrayList, 10));
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList3.add(((ri) obj2).a(la1Var.j));
        }
        return a40.o(new pj(2, (yv[]) ig.M0(arrayList3).toArray(new yv[0])));
    }

    public s00() {
        this.a = new ArrayList(20);
    }
}
