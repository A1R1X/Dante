package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class th {
    public static final AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(th.class, Object.class, "_next");
    public static final AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(th.class, Object.class, "_prev");
    private volatile Object _next;
    private volatile Object _prev;

    public th(pd pdVar) {
        this._prev = pdVar;
    }

    public final void a() {
        e.lazySet(this, null);
    }

    public final th b() {
        Object obj = d.get(this);
        if (obj == jc1.a) {
            return null;
        }
        return (th) obj;
    }

    public abstract boolean c();

    public final void d() {
        th thVarB;
        if (b() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
            th thVar = (th) atomicReferenceFieldUpdater.get(this);
            while (thVar != null && thVar.c()) {
                thVar = (th) atomicReferenceFieldUpdater.get(thVar);
            }
            th thVarB2 = b();
            thVarB2.getClass();
            while (thVarB2.c() && (thVarB = thVarB2.b()) != null) {
                thVarB2 = thVarB;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(thVarB2);
                th thVar2 = ((th) obj) == null ? null : thVar;
                while (!atomicReferenceFieldUpdater.compareAndSet(thVarB2, obj, thVar2)) {
                    if (atomicReferenceFieldUpdater.get(thVarB2) != obj) {
                        break;
                    }
                }
            }
            if (thVar != null) {
                d.set(thVar, thVarB2);
            }
            if (!thVarB2.c() || thVarB2.b() == null) {
                if (thVar == null || !thVar.c()) {
                    return;
                }
            }
        }
    }
}
