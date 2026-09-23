package defpackage;

import androidx.work.impl.workers.ConstraintTrackingWorker;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class jj extends pk {
    public /* synthetic */ Object g;
    public final /* synthetic */ ConstraintTrackingWorker h;
    public int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj(ConstraintTrackingWorker constraintTrackingWorker, pk pkVar) {
        super(pkVar);
        this.h = constraintTrackingWorker;
    }

    @Override // defpackage.pk
    public final Object m(Object obj) {
        this.g = obj;
        this.i |= Integer.MIN_VALUE;
        return ConstraintTrackingWorker.d(this.h, null, null, null, this);
    }
}
