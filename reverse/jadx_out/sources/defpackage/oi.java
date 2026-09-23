package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class oi implements gs0 {
    public final AtomicReference a;

    public oi(gs0 gs0Var) {
        this.a = new AtomicReference(gs0Var);
    }

    @Override // defpackage.gs0
    public final Iterator iterator() {
        gs0 gs0Var = (gs0) this.a.getAndSet(null);
        if (gs0Var != null) {
            return gs0Var.iterator();
        }
        s7.q("This sequence can be consumed only once.");
        return null;
    }
}
