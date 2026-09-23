package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class ap {
    public static final String a = sb.i("DiagnosticsWrkr");

    public static final String a(fa1 fa1Var, pa1 pa1Var, vx0 vx0Var, ArrayList arrayList) {
        String str;
        StringBuilder sb = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            la1 la1Var = (la1) obj;
            aa1 aa1VarB = jc1.B(la1Var);
            String str2 = la1Var.a;
            tx0 tx0VarL = vx0Var.l(aa1VarB);
            Integer numValueOf = tx0VarL != null ? Integer.valueOf(tx0VarL.c) : null;
            fa1Var.getClass();
            vq0 vq0VarJ = vq0.j("SELECT name FROM workname WHERE work_spec_id=?", 1);
            vq0VarJ.r(str2, 1);
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) fa1Var.b;
            workDatabase_Impl.b();
            Cursor cursorM = workDatabase_Impl.m(vq0VarJ);
            try {
                ArrayList arrayList2 = new ArrayList(cursorM.getCount());
                while (cursorM.moveToNext()) {
                    arrayList2.add(cursorM.getString(0));
                }
                cursorM.close();
                vq0VarJ.l();
                String strX0 = ig.x0(arrayList2, ",", null, 62);
                String strX02 = ig.x0(pa1Var.l(str2), ",", null, 62);
                StringBuilder sbK = gg0.k("\n", str2, "\t ");
                sbK.append(la1Var.c);
                sbK.append("\t ");
                sbK.append(numValueOf);
                sbK.append("\t ");
                switch (la1Var.b) {
                    case 1:
                        str = "ENQUEUED";
                        break;
                    case 2:
                        str = "RUNNING";
                        break;
                    case 3:
                        str = "SUCCEEDED";
                        break;
                    case 4:
                        str = "FAILED";
                        break;
                    case 5:
                        str = "BLOCKED";
                        break;
                    case 6:
                        str = "CANCELLED";
                        break;
                    default:
                        throw null;
                }
                sbK.append(str);
                sbK.append("\t ");
                sbK.append(strX0);
                sbK.append("\t ");
                sbK.append(strX02);
                sbK.append('\t');
                sb.append(sbK.toString());
            } catch (Throwable th) {
                cursorM.close();
                vq0VarJ.l();
                throw th;
            }
        }
        return sb.toString();
    }
}
