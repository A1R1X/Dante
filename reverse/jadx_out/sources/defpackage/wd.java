package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class wd extends w40 {
    public final mc h;

    public wd(mc mcVar) {
        this.h = mcVar;
    }

    @Override // defpackage.cz
    public final /* bridge */ /* synthetic */ Object h(Object obj) {
        q((Throwable) obj);
        return r21.a;
    }

    @Override // defpackage.y40
    public final void q(Throwable th) {
        CancellationException cancellationExceptionY = p().y();
        mc mcVar = this.h;
        if (mcVar.v()) {
            ok okVar = mcVar.g;
            okVar.getClass();
            tp tpVar = (tp) okVar;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = tp.k;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(tpVar);
                pt ptVar = z30.c;
                if (!a40.a(obj, ptVar)) {
                    if (!(obj instanceof Throwable)) {
                        while (!atomicReferenceFieldUpdater.compareAndSet(tpVar, obj, null)) {
                            if (atomicReferenceFieldUpdater.get(tpVar) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    return;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(tpVar, ptVar, cancellationExceptionY)) {
                    if (atomicReferenceFieldUpdater.get(tpVar) != ptVar) {
                        break;
                    }
                }
                return;
            }
        }
        mcVar.n(cancellationExceptionY);
        if (mcVar.v()) {
            return;
        }
        mcVar.o();
    }
}
