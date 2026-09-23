package androidx.activity;

import defpackage.bf0;
import defpackage.cf0;
import defpackage.d60;
import defpackage.f60;
import defpackage.lc;
import defpackage.px;
import defpackage.z50;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
final class OnBackPressedDispatcher$LifecycleOnBackPressedCancellable implements d60, lc {
    public final androidx.lifecycle.a d;
    public final px e;
    public bf0 f;
    public final /* synthetic */ b g;

    public OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(b bVar, androidx.lifecycle.a aVar, px pxVar) {
        pxVar.getClass();
        this.g = bVar;
        this.d = aVar;
        this.e = pxVar;
        aVar.a(this);
    }

    @Override // defpackage.d60
    public final void c(f60 f60Var, z50 z50Var) {
        if (z50Var != z50.ON_START) {
            if (z50Var != z50.ON_STOP) {
                if (z50Var == z50.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                bf0 bf0Var = this.f;
                if (bf0Var != null) {
                    bf0Var.cancel();
                    return;
                }
                return;
            }
        }
        b bVar = this.g;
        bVar.getClass();
        px pxVar = this.e;
        pxVar.getClass();
        bVar.b.addLast(pxVar);
        bf0 bf0Var2 = new bf0(bVar, pxVar);
        pxVar.b.add(bf0Var2);
        bVar.d();
        pxVar.c = new cf0(0, bVar, b.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0, 1);
        this.f = bf0Var2;
    }

    @Override // defpackage.lc
    public final void cancel() {
        this.d.f(this);
        px pxVar = this.e;
        pxVar.getClass();
        pxVar.b.remove(this);
        bf0 bf0Var = this.f;
        if (bf0Var != null) {
            bf0Var.cancel();
        }
        this.f = null;
    }
}
