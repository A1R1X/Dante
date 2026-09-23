package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class v8 {
    public static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(v8.class, Object.class, "_consensus");
    private volatile Object _consensus = z30.a;

    public abstract void a(Object obj, Object obj2);

    public final Object b(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        pt ptVar = z30.a;
        if (obj2 == ptVar) {
            pt ptVarC = c(obj);
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 == ptVar) {
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, ptVar, ptVarC)) {
                        obj2 = ptVarC;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != ptVar) {
                        obj2 = atomicReferenceFieldUpdater.get(this);
                        break;
                    }
                }
            }
        }
        a(obj, obj2);
        return obj2;
    }

    public abstract pt c(Object obj);

    public final String toString() {
        return getClass().getSimpleName() + '@' + ym.s(this);
    }
}
