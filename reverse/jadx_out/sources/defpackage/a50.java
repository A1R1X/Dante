package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class a50 extends y40 {
    public final d50 h;
    public final b50 i;
    public final yd j;
    public final Object k;

    public a50(d50 d50Var, b50 b50Var, yd ydVar, Object obj) {
        this.h = d50Var;
        this.i = b50Var;
        this.j = ydVar;
        this.k = obj;
    }

    @Override // defpackage.cz
    public final /* bridge */ /* synthetic */ Object h(Object obj) {
        q((Throwable) obj);
        return r21.a;
    }

    @Override // defpackage.y40
    public final void q(Throwable th) {
        yd ydVarL = d50.L(this.j);
        d50 d50Var = this.h;
        b50 b50Var = this.i;
        Object obj = this.k;
        if (ydVarL != null) {
            while (ydVarL.h.G((2 & 1) == 0, (2 & 2) != 0, new a50(d50Var, b50Var, ydVarL, obj)) == vd0.d) {
                ydVarL = d50.L(ydVarL);
                if (ydVarL == null) {
                }
            }
            return;
        }
        d50Var.n(d50Var.x(b50Var, obj));
    }
}
