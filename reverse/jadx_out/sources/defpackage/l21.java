package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class l21 extends xr0 {
    public final ThreadLocal h;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public l21(ok okVar, bl blVar) {
        m21 m21Var = m21.d;
        super(okVar, blVar.l(m21Var) == null ? blVar.j(m21Var) : blVar);
        this.h = new ThreadLocal();
        if (okVar.e().l(vs.d) instanceof fl) {
            return;
        }
        Object objR = nf0.R(blVar, null);
        nf0.J(blVar, objR);
        W(blVar, objR);
    }

    public final boolean V() {
        boolean z = this.threadLocalIsSet && this.h.get() == null;
        this.h.remove();
        return !z;
    }

    public final void W(bl blVar, Object obj) {
        this.threadLocalIsSet = true;
        this.h.set(new ug0(blVar, obj));
    }

    @Override // defpackage.xr0, defpackage.d50
    public final void o(Object obj) {
        if (this.threadLocalIsSet) {
            ug0 ug0Var = (ug0) this.h.get();
            if (ug0Var != null) {
                nf0.J((bl) ug0Var.d, ug0Var.e);
            }
            this.h.remove();
        }
        Object objE0 = jc1.e0(obj);
        ok okVar = this.g;
        bl blVarE = okVar.e();
        Object objR = nf0.R(blVarE, null);
        l21 l21VarY = objR != nf0.r ? sn0.Y(okVar, blVarE, objR) : null;
        try {
            this.g.f(objE0);
            if (l21VarY == null || l21VarY.V()) {
                nf0.J(blVarE, objR);
            }
        } catch (Throwable th) {
            if (l21VarY == null || l21VarY.V()) {
                nf0.J(blVarE, objR);
            }
            throw th;
        }
    }
}
