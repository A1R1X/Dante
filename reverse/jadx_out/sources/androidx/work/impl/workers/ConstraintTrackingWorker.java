package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.c;
import defpackage.f4;
import defpackage.nl;
import defpackage.ym;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ConstraintTrackingWorker extends CoroutineWorker {
    public final WorkerParameters g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.g = workerParameters;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(androidx.work.impl.workers.ConstraintTrackingWorker r4, defpackage.r70 r5, defpackage.s00 r6, defpackage.la1 r7, defpackage.pk r8) {
        /*
            r4.getClass()
            boolean r0 = r8 instanceof defpackage.jj
            if (r0 == 0) goto L16
            r0 = r8
            jj r0 = (defpackage.jj) r0
            int r1 = r0.i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.i = r1
            goto L1b
        L16:
            jj r0 = new jj
            r0.<init>(r4, r8)
        L1b:
            java.lang.Object r4 = r0.g
            int r8 = r0.i
            r1 = 0
            r2 = 1
            if (r8 == 0) goto L2f
            if (r8 != r2) goto L29
            defpackage.z11.R(r4)
            goto L4b
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.s7.q(r4)
            return r1
        L2f:
            defpackage.z11.R(r4)
            lj r4 = new lj
            r4.<init>(r5, r6, r7, r1)
            r0.i = r2
            xr0 r5 = new xr0
            bl r6 = r0.e()
            r5.<init>(r0, r6)
            java.lang.Object r4 = defpackage.ym.L(r5, r5, r4)
            kl r5 = defpackage.kl.d
            if (r4 != r5) goto L4b
            return r5
        L4b:
            r4.getClass()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.workers.ConstraintTrackingWorker.d(androidx.work.impl.workers.ConstraintTrackingWorker, r70, s00, la1, pk):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(androidx.work.impl.workers.ConstraintTrackingWorker r16, defpackage.pk r17) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.workers.ConstraintTrackingWorker.e(androidx.work.impl.workers.ConstraintTrackingWorker, pk):java.lang.Object");
    }

    @Override // androidx.work.CoroutineWorker
    public final Object c(nl nlVar) {
        ExecutorService executorService = this.b.d;
        executorService.getClass();
        return c.U(ym.p(executorService), new f4(this, null, 1), nlVar);
    }
}
