package androidx.lifecycle;

import defpackage.d60;
import defpackage.f60;
import defpackage.z50;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class SavedStateHandleController implements d60 {
    public boolean d;

    @Override // defpackage.d60
    public final void c(f60 f60Var, z50 z50Var) {
        if (z50Var == z50.ON_DESTROY) {
            this.d = false;
            f60Var.e().f(this);
        }
    }
}
