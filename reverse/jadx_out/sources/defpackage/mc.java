package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class mc extends vp implements ll, v61, ok {
    public static final AtomicIntegerFieldUpdater i = AtomicIntegerFieldUpdater.newUpdater(mc.class, "_decisionAndIndex");
    public static final AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(mc.class, Object.class, "_state");
    public static final AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(mc.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;
    public final ok g;
    public final bl h;

    public mc(int i2, ok okVar) {
        super(i2);
        this.g = okVar;
        this.h = okVar.e();
        this._decisionAndIndex = 536870911;
        this._state = d2.d;
    }

    public static Object A(xd0 xd0Var, Object obj, int i2, cz czVar) {
        if (obj instanceof ch) {
            return obj;
        }
        if (i2 != 1 && i2 != 2) {
            return obj;
        }
        if (czVar != null || (xd0Var instanceof hc)) {
            return new ah(obj, xd0Var instanceof hc ? (hc) xd0Var : null, czVar, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void w(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    @Override // defpackage.v61
    public final void a(bs0 bs0Var, int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = i;
            i3 = atomicIntegerFieldUpdater.get(this);
            if ((i3 & 536870911) != 536870911) {
                s7.q("invokeOnCancellation should be called at most once");
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, ((i3 >> 29) << 29) + i2));
        u(bs0Var);
    }

    @Override // defpackage.vp
    public final void b(Object obj, CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof xd0) {
                s7.q("Not completed");
                return;
            }
            if (obj2 instanceof ch) {
                return;
            }
            if (!(obj2 instanceof ah)) {
                cancellationException2 = cancellationException;
                ah ahVar = new ah(obj2, (hc) null, (cz) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, ahVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                return;
            }
            ah ahVar2 = (ah) obj2;
            if (ahVar2.e != null) {
                s7.q("Must be called at most once");
                return;
            }
            ah ahVarA = ah.a(ahVar2, null, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, ahVarA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    cancellationException2 = cancellationException;
                }
            }
            hc hcVar = ahVar2.b;
            if (hcVar != null) {
                k(hcVar, cancellationException);
            }
            cz czVar = ahVar2.c;
            if (czVar != null) {
                l(czVar, cancellationException);
                return;
            }
            return;
            cancellationException = cancellationException2;
        }
    }

    @Override // defpackage.ll
    public final ll c() {
        ok okVar = this.g;
        if (okVar instanceof ll) {
            return (ll) okVar;
        }
        return null;
    }

    @Override // defpackage.vp
    public final ok d() {
        return this.g;
    }

    @Override // defpackage.ok
    public final bl e() {
        return this.h;
    }

    @Override // defpackage.ok
    public final void f(Object obj) {
        Throwable thA = sq0.a(obj);
        if (thA != null) {
            obj = new ch(thA, false);
        }
        y(obj, this.f, null);
    }

    @Override // defpackage.vp
    public final Throwable g(Object obj) {
        Throwable thG = super.g(obj);
        if (thG != null) {
            return thG;
        }
        return null;
    }

    @Override // defpackage.vp
    public final Object h(Object obj) {
        return obj instanceof ah ? ((ah) obj).a : obj;
    }

    @Override // defpackage.vp
    public final Object j() {
        return j.get(this);
    }

    public final void k(hc hcVar, Throwable th) {
        try {
            hcVar.c(th);
        } catch (Throwable th2) {
            jc1.I(this.h, new eh("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void l(cz czVar, Throwable th) {
        try {
            czVar.h(th);
        } catch (Throwable th2) {
            jc1.I(this.h, new eh("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void m(bs0 bs0Var, Throwable th) {
        bl blVar = this.h;
        int i2 = i.get(this) & 536870911;
        if (i2 == 536870911) {
            s7.q("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            bs0Var.g(i2, blVar);
        } catch (Throwable th2) {
            jc1.I(blVar, new eh("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean n(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof xd0)) {
                return false;
            }
            pc pcVar = new pc(this, th, (obj instanceof hc) || (obj instanceof bs0));
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, pcVar)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            xd0 xd0Var = (xd0) obj;
            if (xd0Var instanceof hc) {
                k((hc) obj, th);
            } else if (xd0Var instanceof bs0) {
                m((bs0) obj, th);
            }
            if (!v()) {
                o();
            }
            p(this.f);
            return true;
        }
    }

    public final void o() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
        aq aqVar = (aq) atomicReferenceFieldUpdater.get(this);
        if (aqVar == null) {
            return;
        }
        aqVar.c();
        atomicReferenceFieldUpdater.set(this, vd0.d);
    }

    public final void p(int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = i;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 != 1) {
                    s7.q("Already resumed");
                    return;
                }
                boolean z = i2 == 4;
                ok okVar = this.g;
                if (!z && (okVar instanceof tp)) {
                    boolean z2 = i2 == 1 || i2 == 2;
                    int i5 = this.f;
                    if (z2 == (i5 == 1 || i5 == 2)) {
                        tp tpVar = (tp) okVar;
                        fl flVar = tpVar.g;
                        bl blVarE = tpVar.h.e();
                        if (flVar.B(blVarE)) {
                            flVar.z(blVarE, this);
                            return;
                        }
                        nu nuVarA = kz0.a();
                        if (nuVarA.f >= 4294967296L) {
                            nuVarA.D(this);
                            return;
                        }
                        nuVarA.H(true);
                        try {
                            sn0.N(this, okVar, true);
                            do {
                            } while (nuVarA.K());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                sn0.N(this, okVar, z);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 1073741824 + (536870911 & i3)));
    }

    public final Object q() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        d50 d50Var;
        boolean zV = v();
        do {
            atomicIntegerFieldUpdater = i;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 2) {
                    s7.q("Already suspended");
                    return null;
                }
                if (zV) {
                    x();
                }
                Object obj = j.get(this);
                if (obj instanceof ch) {
                    throw ((ch) obj).a;
                }
                int i4 = this.f;
                if ((i4 != 1 && i4 != 2) || (d50Var = (d50) this.h.l(vs.h)) == null || d50Var.H()) {
                    return h(obj);
                }
                CancellationException cancellationExceptionY = d50Var.y();
                b(obj, cancellationExceptionY);
                throw cancellationExceptionY;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 536870912 + (536870911 & i2)));
        if (((aq) k.get(this)) == null) {
            s();
        }
        if (zV) {
            x();
        }
        return kl.d;
    }

    public final void r() {
        aq aqVarS = s();
        if (aqVarS == null || (j.get(this) instanceof xd0)) {
            return;
        }
        aqVarS.c();
        k.set(this, vd0.d);
    }

    public final aq s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        d50 d50Var = (d50) this.h.l(vs.h);
        if (d50Var == null) {
            return null;
        }
        aq aqVarG = d50Var.G((2 & 1) == 0, (2 & 2) != 0, new wd(this));
        do {
            atomicReferenceFieldUpdater = k;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, aqVarG)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return aqVarG;
    }

    public final void t(cz czVar) {
        u(czVar instanceof hc ? (hc) czVar : new hc(2, czVar));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CancellableContinuation(");
        sb.append(ym.N(this.g));
        sb.append("){");
        Object obj = j.get(this);
        sb.append(obj instanceof xd0 ? "Active" : obj instanceof pc ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(ym.s(this));
        return sb.toString();
    }

    public final void u(xd0 xd0Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof d2) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, xd0Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            boolean z = true;
            if (obj instanceof hc ? true : obj instanceof bs0) {
                w(xd0Var, obj);
                throw null;
            }
            if (obj instanceof ch) {
                ch chVar = (ch) obj;
                if (!ch.b.compareAndSet(chVar, 0, 1)) {
                    w(xd0Var, obj);
                    throw null;
                }
                if (obj instanceof pc) {
                    Throwable th = chVar.a;
                    if (xd0Var instanceof hc) {
                        k((hc) xd0Var, th);
                        return;
                    } else {
                        xd0Var.getClass();
                        m((bs0) xd0Var, th);
                        return;
                    }
                }
                return;
            }
            if (obj instanceof ah) {
                ah ahVar = (ah) obj;
                if (ahVar.b != null) {
                    w(xd0Var, obj);
                    throw null;
                }
                if (xd0Var instanceof bs0) {
                    return;
                }
                xd0Var.getClass();
                hc hcVar = (hc) xd0Var;
                Throwable th2 = ahVar.e;
                if (th2 != null) {
                    k(hcVar, th2);
                    return;
                }
                ah ahVarA = ah.a(ahVar, hcVar, null, 29);
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, ahVarA)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj) {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    return;
                }
            } else {
                if (xd0Var instanceof bs0) {
                    return;
                }
                xd0Var.getClass();
                ah ahVar2 = new ah(obj, (hc) xd0Var, (cz) null, (CancellationException) null, 28);
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, ahVar2)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj) {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    return;
                }
            }
        }
    }

    public final boolean v() {
        if (this.f != 2) {
            return false;
        }
        ok okVar = this.g;
        okVar.getClass();
        return tp.k.get((tp) okVar) != null;
    }

    public final void x() {
        ok okVar = this.g;
        Throwable th = null;
        tp tpVar = okVar instanceof tp ? (tp) okVar : null;
        if (tpVar != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = tp.k;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(tpVar);
                pt ptVar = z30.c;
                if (obj == ptVar) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(tpVar, ptVar, this)) {
                        if (atomicReferenceFieldUpdater.get(tpVar) != ptVar) {
                            break;
                        }
                    }
                    break loop0;
                } else {
                    if (!(obj instanceof Throwable)) {
                        s7.t(obj, "Inconsistent state ");
                        return;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(tpVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(tpVar) != obj) {
                            s7.h("Failed requirement.");
                            return;
                        }
                    }
                    th = (Throwable) obj;
                }
            }
            if (th == null) {
                return;
            }
            o();
            n(th);
        }
    }

    public final void y(Object obj, int i2, cz czVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof xd0) {
                Object objA = A((xd0) obj2, obj, i2, czVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, objA)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!v()) {
                    o();
                }
                p(i2);
                return;
            }
            if (obj2 instanceof pc) {
                pc pcVar = (pc) obj2;
                if (pc.c.compareAndSet(pcVar, 0, 1)) {
                    if (czVar != null) {
                        l(czVar, pcVar.a);
                        return;
                    }
                    return;
                }
            }
            s7.t(obj, "Already resumed, but proposed with update ");
            return;
        }
    }

    public final void z(fl flVar) {
        ok okVar = this.g;
        tp tpVar = okVar instanceof tp ? (tp) okVar : null;
        y(r21.a, (tpVar != null ? tpVar.g : null) == flVar ? 4 : this.f, null);
    }
}
