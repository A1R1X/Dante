package com.kiberportal.lite;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import defpackage.o70;
import defpackage.p70;
import defpackage.pw0;
import defpackage.q61;
import defpackage.q70;
import defpackage.tf;
import defpackage.u61;
import defpackage.wa;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class VlessSubscriptionWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VlessSubscriptionWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    @Override // androidx.work.Worker
    public final q70 c() {
        Context context = this.a;
        context.getClass();
        u61 u61VarZ1 = new tf(context).z1();
        String str = u61VarZ1 != null ? u61VarZ1.a : null;
        if (str == null) {
            str = "";
        }
        return pw0.s0(str) ? new p70() : wa.s(context, str, false, null) instanceof q61 ? new o70() : new p70();
    }
}
