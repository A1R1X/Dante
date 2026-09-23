package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class y40 extends v80 implements aq, b30, cz {
    public d50 g;

    @Override // defpackage.aq
    public final void c() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        d50 d50VarP = p();
        while (true) {
            Object objC = d50VarP.C();
            if (objC instanceof y40) {
                if (objC != this) {
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = d50.d;
                wt wtVar = c.m;
                while (!atomicReferenceFieldUpdater2.compareAndSet(d50VarP, objC, wtVar)) {
                    if (atomicReferenceFieldUpdater2.get(d50VarP) != objC) {
                        break;
                    }
                }
                return;
            }
            if (!(objC instanceof b30) || ((b30) objC).i() == null) {
                return;
            }
            while (true) {
                Object objM = m();
                if (objM instanceof pp0) {
                    return;
                }
                if (objM == this) {
                    return;
                }
                objM.getClass();
                v80 v80Var = (v80) objM;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = v80.f;
                pp0 pp0Var = (pp0) atomicReferenceFieldUpdater3.get(v80Var);
                if (pp0Var == null) {
                    pp0Var = new pp0(v80Var);
                    atomicReferenceFieldUpdater3.lazySet(v80Var, pp0Var);
                }
                do {
                    atomicReferenceFieldUpdater = v80.d;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, objM, pp0Var)) {
                        v80Var.k();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == objM);
            }
        }
    }

    @Override // defpackage.b30
    public final boolean e() {
        return true;
    }

    public d50 getParent() {
        return p();
    }

    @Override // defpackage.b30
    public final ud0 i() {
        return null;
    }

    public final d50 p() {
        d50 d50Var = this.g;
        if (d50Var != null) {
            return d50Var;
        }
        a40.H("job");
        throw null;
    }

    public abstract void q(Throwable th);

    @Override // defpackage.v80
    public final String toString() {
        return getClass().getSimpleName() + '@' + ym.s(this) + "[job@" + ym.s(p()) + ']';
    }
}
