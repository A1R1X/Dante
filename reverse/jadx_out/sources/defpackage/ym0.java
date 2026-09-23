package defpackage;

import java.util.ArrayList;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class ym0 {
    public static final ox0 a = new ox0(new yo(12));

    public static Object a(ArrayList arrayList, ry ryVar) {
        Object rq0Var;
        Object obj = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        boolean z = true;
        if (arrayList.size() == 1) {
            return ((ry) ig.s0(arrayList)).b();
        }
        Object value = a.getValue();
        value.getClass();
        ExecutorCompletionService executorCompletionService = new ExecutorCompletionService((ExecutorService) value);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            executorCompletionService.submit(new xm0(0, (ry) obj2));
        }
        int size2 = arrayList.size();
        while (true) {
            if (size2 <= 0) {
                break;
            }
            size2--;
            try {
                try {
                    rq0Var = executorCompletionService.take().get();
                } catch (Throwable th) {
                    rq0Var = new rq0(th);
                }
                if (rq0Var instanceof rq0) {
                    rq0Var = null;
                }
                if (rq0Var != null) {
                    obj = rq0Var;
                    break;
                }
            } catch (InterruptedException unused) {
            }
        }
        z = false;
        if (obj != null || z) {
            try {
                ryVar.b();
            } catch (Throwable unused2) {
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }
}
