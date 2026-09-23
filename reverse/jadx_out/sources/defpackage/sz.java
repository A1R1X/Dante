package defpackage;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class sz implements Runnable {
    public static final ThreadLocal h = new ThreadLocal();
    public static final c4 i = new c4(14);
    public ArrayList d;
    public long e;
    public long f;
    public ArrayList g;

    public static ep0 c(RecyclerView recyclerView, int i2, long j) {
        int iN = recyclerView.h.n();
        for (int i3 = 0; i3 < iN; i3++) {
            ep0 ep0VarJ = RecyclerView.J(recyclerView.h.m(i3));
            if (ep0VarJ.c == i2 && !ep0VarJ.g()) {
                return null;
            }
        }
        vo0 vo0Var = recyclerView.e;
        try {
            recyclerView.Q();
            ep0 ep0VarI = vo0Var.i(i2, j);
            if (ep0VarI != null) {
                if (!ep0VarI.f() || ep0VarI.g()) {
                    vo0Var.a(ep0VarI, false);
                } else {
                    vo0Var.f(ep0VarI.a);
                }
            }
            recyclerView.R(false);
            return ep0VarI;
        } catch (Throwable th) {
            recyclerView.R(false);
            throw th;
        }
    }

    public final void a(RecyclerView recyclerView, int i2, int i3) {
        if (recyclerView.t && this.e == 0) {
            this.e = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        qz qzVar = recyclerView.h0;
        qzVar.a = i2;
        qzVar.b = i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(long r15) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz.b(long):void");
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.d;
        try {
            int i2 = s01.a;
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long jMax = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i3);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f);
                }
            }
            this.e = 0L;
            Trace.endSection();
        } catch (Throwable th) {
            this.e = 0L;
            int i4 = s01.a;
            Trace.endSection();
            throw th;
        }
    }
}
