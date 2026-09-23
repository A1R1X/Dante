package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ib implements v61 {
    public Object d = nb.p;
    public mc e;
    public final /* synthetic */ lb f;

    public ib(lb lbVar) {
        this.f = lbVar;
    }

    @Override // defpackage.v61
    public final void a(bs0 bs0Var, int i) {
        mc mcVar = this.e;
        if (mcVar != null) {
            mcVar.a(bs0Var, i);
        }
    }

    public final Object b(pk pkVar) throws Throwable {
        pd pdVarO;
        Boolean bool;
        pd pdVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = lb.j;
        lb lbVar = this.f;
        pd pdVar2 = (pd) atomicReferenceFieldUpdater.get(lbVar);
        while (!lbVar.t(lb.e.get(lbVar), true)) {
            long andIncrement = lb.f.getAndIncrement(lbVar);
            long j = nb.b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (pdVar2.f != j2) {
                pdVarO = lbVar.o(j2, pdVar2);
                if (pdVarO == null) {
                    continue;
                }
            } else {
                pdVarO = pdVar2;
            }
            Object objE = lbVar.E(pdVarO, i, andIncrement, null);
            pt ptVar = nb.m;
            if (objE == ptVar) {
                s7.q("unreachable");
                return null;
            }
            pt ptVar2 = nb.o;
            if (objE != ptVar2) {
                if (objE != nb.n) {
                    pdVarO.a();
                    this.d = objE;
                    return Boolean.TRUE;
                }
                mc mcVarQ = nf0.q(wa.k(pkVar));
                try {
                    this.e = mcVarQ;
                    Object objE2 = lbVar.E(pdVarO, i, andIncrement, this);
                    if (objE2 == ptVar) {
                        a(pdVarO, i);
                    } else {
                        if (objE2 == ptVar2) {
                            if (andIncrement < lbVar.r()) {
                                pdVarO.a();
                            }
                            pd pdVar3 = (pd) lb.j.get(lbVar);
                            while (true) {
                                if (lbVar.t(lb.e.get(lbVar), true)) {
                                    mc mcVar = this.e;
                                    mcVar.getClass();
                                    this.e = null;
                                    this.d = nb.l;
                                    Throwable thP = lbVar.p();
                                    if (thP == null) {
                                        mcVar.f(Boolean.FALSE);
                                    } else {
                                        mcVar.f(new rq0(thP));
                                    }
                                } else {
                                    long andIncrement2 = lb.f.getAndIncrement(lbVar);
                                    long j3 = nb.b;
                                    long j4 = andIncrement2 / j3;
                                    int i2 = (int) (andIncrement2 % j3);
                                    if (pdVar3.f != j4) {
                                        pd pdVarO2 = lbVar.o(j4, pdVar3);
                                        if (pdVarO2 != null) {
                                            pdVar = pdVarO2;
                                        }
                                    } else {
                                        pdVar = pdVar3;
                                    }
                                    Object objE3 = lbVar.E(pdVar, i2, andIncrement2, this);
                                    pd pdVar4 = pdVar;
                                    if (objE3 == nb.m) {
                                        a(pdVar4, i2);
                                        break;
                                    }
                                    if (objE3 == nb.o) {
                                        if (andIncrement2 < lbVar.r()) {
                                            pdVar4.a();
                                        }
                                        pdVar3 = pdVar4;
                                    } else {
                                        if (objE3 == nb.n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        pdVar4.a();
                                        this.d = objE3;
                                        this.e = null;
                                        bool = Boolean.TRUE;
                                    }
                                }
                            }
                        } else {
                            pdVarO.a();
                            this.d = objE2;
                            this.e = null;
                            bool = Boolean.TRUE;
                        }
                        mcVarQ.y(bool, mcVarQ.f, null);
                    }
                    return mcVarQ.q();
                } catch (Throwable th) {
                    mcVarQ.x();
                    throw th;
                }
            }
            if (andIncrement < lbVar.r()) {
                pdVarO.a();
            }
            pdVar2 = pdVarO;
        }
        this.d = nb.l;
        Throwable thP2 = lbVar.p();
        if (thP2 == null) {
            return Boolean.FALSE;
        }
        int i3 = vv0.a;
        throw thP2;
    }

    public final Object c() throws Throwable {
        Object obj = this.d;
        pt ptVar = nb.p;
        if (obj == ptVar) {
            s7.q("`hasNext()` has not been invoked");
            return null;
        }
        this.d = ptVar;
        if (obj != nb.l) {
            return obj;
        }
        Throwable thP = this.f.p();
        if (thP == null) {
            thP = new xf("Channel was closed");
        }
        int i = vv0.a;
        throw thP;
    }
}
