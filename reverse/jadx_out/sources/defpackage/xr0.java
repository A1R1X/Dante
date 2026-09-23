package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class xr0 extends o implements ll {
    public final ok g;

    public xr0(ok okVar, bl blVar) {
        super(blVar, true);
        this.g = okVar;
    }

    @Override // defpackage.d50
    public final boolean J() {
        return true;
    }

    @Override // defpackage.ll
    public final ll c() {
        ok okVar = this.g;
        if (okVar instanceof ll) {
            return (ll) okVar;
        }
        return null;
    }

    @Override // defpackage.d50
    public void n(Object obj) {
        z30.X(wa.k(this.g), jc1.e0(obj));
    }

    @Override // defpackage.d50
    public void o(Object obj) {
        this.g.f(jc1.e0(obj));
    }
}
