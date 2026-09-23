package androidx.lifecycle;

import defpackage.a40;
import defpackage.a60;
import defpackage.bl;
import defpackage.d60;
import defpackage.f60;
import defpackage.jl;
import defpackage.z50;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class LifecycleCoroutineScopeImpl implements d60, jl {
    public final a d;
    public final bl e;

    public LifecycleCoroutineScopeImpl(a aVar, bl blVar) {
        blVar.getClass();
        this.d = aVar;
        this.e = blVar;
        if (aVar.d == a60.d) {
            a40.c(blVar, null);
        }
    }

    @Override // defpackage.jl
    public final bl b() {
        return this.e;
    }

    @Override // defpackage.d60
    public final void c(f60 f60Var, z50 z50Var) {
        a aVar = this.d;
        if (aVar.d.compareTo(a60.d) <= 0) {
            aVar.f(this);
            a40.c(this.e, null);
        }
    }
}
