package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class m70 extends p50 implements cz {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m70(int i, Object obj) {
        super(1);
        this.e = i;
        this.f = obj;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        int i = this.e;
        r21 r21Var = r21.a;
        Object obj2 = this.f;
        switch (i) {
            case 0:
                ((i70) obj2).cancel(false);
                break;
            default:
                ((mc) obj2).f(r21Var);
                break;
        }
        return r21Var;
    }
}
