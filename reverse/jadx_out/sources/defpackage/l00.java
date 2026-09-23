package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class l00 extends p50 implements cz {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l00(Object obj, int i, Object obj2) {
        super(1);
        this.e = i;
        this.f = obj;
        this.g = obj2;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        int i = this.e;
        r21 r21Var = r21.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        switch (i) {
            case 0:
                ((m00) obj3).f.removeCallbacks((w1) obj2);
                break;
            case 1:
                ak akVar = (ak) obj;
                akVar.getClass();
                ((cw0) obj3).i(null);
                ((ml0) obj2).g(akVar);
                break;
            default:
                Throwable th = (Throwable) obj;
                if (th instanceof ua1) {
                    ((r70) obj3).c.compareAndSet(-256, ((ua1) th).d);
                }
                ((i70) obj2).cancel(false);
                break;
        }
        return r21Var;
    }
}
