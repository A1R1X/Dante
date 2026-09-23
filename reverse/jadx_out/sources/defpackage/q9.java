package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class q9 implements ri {
    public final gj a;

    public q9(gj gjVar) {
        gjVar.getClass();
        this.a = gjVar;
    }

    @Override // defpackage.ri
    public final ac a(vj vjVar) {
        vjVar.getClass();
        return new ac(new p9(this, null, 0), yt.d, -2, 1);
    }

    @Override // defpackage.ri
    public final boolean c(la1 la1Var) {
        return b(la1Var) && e(this.a.a());
    }

    public abstract int d();

    public abstract boolean e(Object obj);
}
