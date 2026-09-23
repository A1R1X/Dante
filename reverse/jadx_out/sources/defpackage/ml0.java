package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ml0 extends o implements jd, es0 {
    public final lb g;

    public ml0(bl blVar, lb lbVar) {
        super(blVar, true);
        this.g = lbVar;
    }

    @Override // defpackage.o
    public final void S(Throwable th, boolean z) {
        if (this.g.j(th, false) || z) {
            return;
        }
        jc1.I(this.f, th);
    }

    @Override // defpackage.o
    public final void T(Object obj) {
        this.g.h(null);
    }

    public final void V(m70 m70Var) {
        lb lbVar = this.g;
        lbVar.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = lb.m;
        while (!atomicReferenceFieldUpdater.compareAndSet(lbVar, null, m70Var)) {
            if (atomicReferenceFieldUpdater.get(lbVar) != null) {
                while (true) {
                    Object obj = atomicReferenceFieldUpdater.get(lbVar);
                    pt ptVar = nb.q;
                    if (obj != ptVar) {
                        if (obj == nb.r) {
                            s7.q("Another handler was already registered and successfully invoked");
                            return;
                        } else {
                            s7.t(obj, "Another handler is already registered: ");
                            return;
                        }
                    }
                    pt ptVar2 = nb.r;
                    while (!atomicReferenceFieldUpdater.compareAndSet(lbVar, ptVar, ptVar2)) {
                        if (atomicReferenceFieldUpdater.get(lbVar) != ptVar) {
                            break;
                        }
                    }
                    m70Var.h(lbVar.p());
                    return;
                }
            }
        }
    }

    @Override // defpackage.es0
    public final Object a(ok okVar, Object obj) {
        return this.g.a(okVar, obj);
    }

    @Override // defpackage.jd
    public final Object d() {
        return this.g.d();
    }

    @Override // defpackage.es0
    public final Object g(Object obj) {
        return this.g.g(obj);
    }

    @Override // defpackage.d50, defpackage.jd
    public final void i(CancellationException cancellationException) {
        if (I()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new v40(t(), null, this);
        }
        r(cancellationException);
    }

    @Override // defpackage.jd
    public final ib iterator() {
        lb lbVar = this.g;
        lbVar.getClass();
        return new ib(lbVar);
    }

    @Override // defpackage.jd
    public final Object k(vg vgVar) {
        lb lbVar = this.g;
        lbVar.getClass();
        return lb.z(lbVar, vgVar);
    }

    @Override // defpackage.d50
    public final void r(CancellationException cancellationException) {
        this.g.j(cancellationException, true);
        q(cancellationException);
    }
}
