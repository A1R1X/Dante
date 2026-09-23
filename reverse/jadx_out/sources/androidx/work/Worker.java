package androidx.work;

import android.content.Context;
import defpackage.ec;
import defpackage.jc;
import defpackage.k70;
import defpackage.q70;
import defpackage.r70;
import defpackage.sa1;
import defpackage.z30;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class Worker extends r70 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    @Override // defpackage.r70
    public final ec a() {
        ExecutorService executorService = this.b.d;
        executorService.getClass();
        return z30.w(new k70(executorService, 2, new sa1(0)));
    }

    @Override // defpackage.r70
    public final ec b() {
        ExecutorService executorService = this.b.d;
        executorService.getClass();
        return z30.w(new k70(executorService, 2, new jc(6, this)));
    }

    public abstract q70 c();
}
