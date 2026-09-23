package androidx.work;

import android.content.Context;
import defpackage.a40;
import defpackage.bl;
import defpackage.ec;
import defpackage.ml;
import defpackage.nf0;
import defpackage.nl;
import defpackage.r70;
import defpackage.wa;
import defpackage.x40;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class CoroutineWorker extends r70 {
    public final WorkerParameters e;
    public final ml f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.e = workerParameters;
        this.f = ml.f;
    }

    @Override // defpackage.r70
    public final ec a() {
        x40 x40Var = new x40();
        ml mlVar = this.f;
        mlVar.getClass();
        return wa.o(nf0.C(mlVar, x40Var), new nl(this, null, 0));
    }

    @Override // defpackage.r70
    public final ec b() {
        ml mlVar = ml.f;
        bl blVar = this.f;
        if (a40.a(blVar, mlVar)) {
            blVar = this.e.e;
        }
        blVar.getClass();
        return wa.o(blVar.j(new x40()), new nl(this, null, 1));
    }

    public abstract Object c(nl nlVar);
}
