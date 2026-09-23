package defpackage;

import androidx.work.impl.workers.ConstraintTrackingWorker;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class mj extends pk {
    public ConstraintTrackingWorker g;
    public r70 h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ConstraintTrackingWorker j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj(ConstraintTrackingWorker constraintTrackingWorker, pk pkVar) {
        super(pkVar);
        this.j = constraintTrackingWorker;
    }

    @Override // defpackage.pk
    public final Object m(Object obj) {
        this.i = obj;
        this.k |= Integer.MIN_VALUE;
        return ConstraintTrackingWorker.e(this.j, this);
    }
}
