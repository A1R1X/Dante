package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class tp extends vp implements ll, ok {
    public static final AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(tp.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;
    public final fl g;
    public final pk h;
    public Object i;
    public final Object j;

    public tp(fl flVar, pk pkVar) {
        super(-1);
        this.g = flVar;
        this.h = pkVar;
        this.i = z30.b;
        this.j = nf0.O(pkVar.e());
    }

    @Override // defpackage.vp
    public final void b(Object obj, CancellationException cancellationException) {
        if (obj instanceof dh) {
            throw null;
        }
    }

    @Override // defpackage.ll
    public final ll c() {
        pk pkVar = this.h;
        if (pkVar != null) {
            return pkVar;
        }
        return null;
    }

    @Override // defpackage.ok
    public final bl e() {
        return this.h.e();
    }

    @Override // defpackage.ok
    public final void f(Object obj) {
        pk pkVar = this.h;
        bl blVarE = pkVar.e();
        Throwable thA = sq0.a(obj);
        Object chVar = thA == null ? obj : new ch(thA, false);
        fl flVar = this.g;
        if (flVar.B(blVarE)) {
            this.i = chVar;
            this.f = 0;
            flVar.z(blVarE, this);
            return;
        }
        nu nuVarA = kz0.a();
        if (nuVarA.f >= 4294967296L) {
            this.i = chVar;
            this.f = 0;
            nuVarA.D(this);
            return;
        }
        nuVarA.H(true);
        try {
            bl blVarE2 = pkVar.e();
            Object objR = nf0.R(blVarE2, this.j);
            try {
                pkVar.f(obj);
                while (nuVarA.K()) {
                }
            } finally {
                nf0.J(blVarE2, objR);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // defpackage.vp
    public final Object j() {
        Object obj = this.i;
        this.i = z30.b;
        return obj;
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.g + ", " + ym.N(this.h) + ']';
    }

    @Override // defpackage.vp
    public final ok d() {
        return this;
    }
}
