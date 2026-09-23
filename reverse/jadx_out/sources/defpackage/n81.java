package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class n81 {
    public static int f;
    public ArrayList a;
    public int b;
    public int c;
    public ArrayList d;
    public int e;

    public final void a(ArrayList arrayList) {
        int size = this.a.size();
        if (this.e != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                n81 n81Var = (n81) arrayList.get(i);
                if (this.e == n81Var.b) {
                    c(this.c, n81Var);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(r60 r60Var, int i) {
        int iN;
        int iN2;
        ArrayList arrayList = this.a;
        if (arrayList.size() == 0) {
            return 0;
        }
        tj tjVar = (tj) ((sj) arrayList.get(0)).T;
        r60Var.t();
        tjVar.b(r60Var, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((sj) arrayList.get(i2)).b(r60Var, false);
        }
        if (i == 0 && tjVar.z0 > 0) {
            c.i(tjVar, r60Var, arrayList, 0);
        }
        if (i == 1 && tjVar.A0 > 0) {
            c.i(tjVar, r60Var, arrayList, 1);
        }
        try {
            r60Var.p();
        } catch (Exception e) {
            System.err.println(e.toString() + "\n" + Arrays.toString(e.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.d = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            sj sjVar = (sj) arrayList.get(i3);
            v21 v21Var = new v21();
            new WeakReference(sjVar);
            r60.n(sjVar.I);
            r60.n(sjVar.J);
            r60.n(sjVar.K);
            r60.n(sjVar.L);
            r60.n(sjVar.M);
            this.d.add(v21Var);
        }
        if (i == 0) {
            iN = r60.n(tjVar.I);
            iN2 = r60.n(tjVar.K);
            r60Var.t();
        } else {
            iN = r60.n(tjVar.J);
            iN2 = r60.n(tjVar.L);
            r60Var.t();
        }
        return iN2 - iN;
    }

    public final void c(int i, n81 n81Var) {
        int i2 = n81Var.b;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            sj sjVar = (sj) obj;
            ArrayList arrayList2 = n81Var.a;
            if (!arrayList2.contains(sjVar)) {
                arrayList2.add(sjVar);
            }
            if (i == 0) {
                sjVar.n0 = i2;
            } else {
                sjVar.o0 = i2;
            }
        }
        this.e = i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.c;
        sb.append(i == 0 ? "Horizontal" : i == 1 ? "Vertical" : i == 2 ? "Both" : "Unknown");
        sb.append(" [");
        String strG = gg0.g(sb, this.b, "] <");
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            StringBuilder sbO = c40.o(strG, " ");
            sbO.append(((sj) obj).h0);
            strG = sbO.toString();
        }
        return strG.concat(" >");
    }
}
