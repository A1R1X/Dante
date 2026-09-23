package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class yl0 implements gz {
    public final /* synthetic */ Object d;
    public final /* synthetic */ c31 e;
    public final /* synthetic */ hp0 f;

    public /* synthetic */ yl0(Object obj, c31 c31Var, hp0 hp0Var) {
        this.d = obj;
        this.e = c31Var;
        this.f = hp0Var;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        Object obj3 = this.d;
        c31 c31Var = this.e;
        hp0 hp0Var = this.f;
        String str = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        str.getClass();
        synchronized (obj3) {
            c31Var.e = str;
            if (zBooleanValue) {
                hp0Var.d = true;
            }
        }
        return r21.a;
    }
}
