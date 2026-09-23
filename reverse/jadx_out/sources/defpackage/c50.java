package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class c50 extends v8 {
    public final y40 b;
    public ud0 c;
    public final /* synthetic */ d50 d;
    public final /* synthetic */ b30 e;

    public c50(y40 y40Var, d50 d50Var, b30 b30Var) {
        this.d = d50Var;
        this.e = b30Var;
        this.b = y40Var;
    }

    @Override // defpackage.v8
    public final void a(Object obj, Object obj2) {
        v80 v80Var = (v80) obj;
        boolean z = obj2 == null;
        y40 y40Var = this.b;
        Object obj3 = z ? y40Var : this.c;
        if (obj3 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = v80.d;
            while (!atomicReferenceFieldUpdater.compareAndSet(v80Var, this, obj3)) {
                if (atomicReferenceFieldUpdater.get(v80Var) != this) {
                    return;
                }
            }
            if (z) {
                ud0 ud0Var = this.c;
                ud0Var.getClass();
                y40Var.l(ud0Var);
            }
        }
    }

    @Override // defpackage.v8
    public final pt c(Object obj) {
        if (this.d.C() == this.e) {
            return null;
        }
        return wa.h;
    }
}
