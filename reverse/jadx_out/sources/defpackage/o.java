package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class o extends d50 implements ok, jl {
    public final bl f;

    public o(bl blVar, boolean z) {
        super(z);
        F((d50) blVar.l(vs.h));
        this.f = blVar.j(this);
    }

    @Override // defpackage.d50
    public final void E(eh ehVar) {
        jc1.I(this.f, ehVar);
    }

    @Override // defpackage.d50
    public final void N(Object obj) {
        if (!(obj instanceof ch)) {
            T(obj);
        } else {
            ch chVar = (ch) obj;
            S(chVar.a, ch.b.get(chVar) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U(int i, o oVar, gz gzVar) {
        int iU = gg0.u(i);
        if (iU == 0) {
            sn0.V(gzVar, oVar, this);
            return;
        }
        if (iU != 1) {
            if (iU == 2) {
                wa.k(((pk) gzVar).k(this, oVar)).f(r21.a);
                return;
            }
            if (iU != 3) {
                s7.s();
                return;
            }
            try {
                bl blVar = this.f;
                Object objR = nf0.R(blVar, null);
                try {
                    z11.c(2, gzVar);
                    Object objG = gzVar.g(oVar, this);
                    if (objG != kl.d) {
                        f(objG);
                    }
                } finally {
                    nf0.J(blVar, objR);
                }
            } catch (Throwable th) {
                f(new rq0(th));
            }
        }
    }

    @Override // defpackage.jl
    public final bl b() {
        return this.f;
    }

    @Override // defpackage.ok
    public final bl e() {
        return this.f;
    }

    @Override // defpackage.ok
    public final void f(Object obj) {
        Throwable thA = sq0.a(obj);
        if (thA != null) {
            obj = new ch(thA, false);
        }
        Object objK = K(obj);
        if (objK == c.h) {
            return;
        }
        o(objK);
    }

    @Override // defpackage.d50
    public final String t() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public void T(Object obj) {
    }

    public void S(Throwable th, boolean z) {
    }
}
