package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class kb extends pk {
    public /* synthetic */ Object g;
    public final /* synthetic */ lb h;
    public int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb(lb lbVar, pk pkVar) {
        super(pkVar);
        this.h = lbVar;
    }

    @Override // defpackage.pk
    public final Object m(Object obj) {
        this.g = obj;
        this.i |= Integer.MIN_VALUE;
        Object objA = this.h.A(null, 0, 0L, this);
        return objA == kl.d ? objA : new od(objA);
    }
}
