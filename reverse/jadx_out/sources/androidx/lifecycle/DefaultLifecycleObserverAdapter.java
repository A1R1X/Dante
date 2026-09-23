package androidx.lifecycle;

import defpackage.d60;
import defpackage.f60;
import defpackage.nn;
import defpackage.on;
import defpackage.s7;
import defpackage.z50;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class DefaultLifecycleObserverAdapter implements d60 {
    public final nn d;
    public final d60 e;

    public DefaultLifecycleObserverAdapter(nn nnVar, d60 d60Var) {
        this.d = nnVar;
        this.e = d60Var;
    }

    @Override // defpackage.d60
    public final void c(f60 f60Var, z50 z50Var) {
        int i = on.a[z50Var.ordinal()];
        if (i == 3) {
            this.d.a();
        } else if (i == 7) {
            s7.h("ON_ANY must not been send by anybody");
            return;
        }
        d60 d60Var = this.e;
        if (d60Var != null) {
            d60Var.c(f60Var, z50Var);
        }
    }
}
