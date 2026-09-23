package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class ju {
    public static final String a = sb.i("EnqueueRunnable");

    public static void a(w91 w91Var) {
        boolean z;
        ba1 ba1Var = w91Var.a;
        HashSet hashSet = new HashSet();
        hashSet.addAll(w91Var.e);
        HashSet hashSetB = w91.b(w91Var);
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                hashSet.removeAll(w91Var.e);
                z = false;
                break;
            } else if (hashSetB.contains((String) it.next())) {
                z = true;
                break;
            }
        }
        if (z) {
            s7.f(w91Var, ")", "WorkContinuation has cycles (");
            return;
        }
        WorkDatabase workDatabase = ba1Var.c;
        ai aiVar = ba1Var.b;
        workDatabase.c();
        try {
            jc1.e(workDatabase, aiVar, w91Var);
            boolean zB = b(w91Var);
            workDatabase.p();
            if (zB) {
                wr0.b(aiVar, ba1Var.c, ba1Var.e);
            }
        } finally {
            workDatabase.k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:158:0x015c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01bd  */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean b(defpackage.w91 r24) {
        /*
            Method dump skipped, instructions count: 655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ju.b(w91):boolean");
    }
}
