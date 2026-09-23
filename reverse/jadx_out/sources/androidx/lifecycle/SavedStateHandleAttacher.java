package androidx.lifecycle;

import android.os.Bundle;
import defpackage.d60;
import defpackage.f60;
import defpackage.or0;
import defpackage.s7;
import defpackage.z50;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class SavedStateHandleAttacher implements d60 {
    public final or0 d;

    public SavedStateHandleAttacher(or0 or0Var) {
        this.d = or0Var;
    }

    @Override // defpackage.d60
    public final void c(f60 f60Var, z50 z50Var) {
        if (z50Var != z50.ON_CREATE) {
            s7.w(z50Var, "Next event must be ON_CREATE, it was ");
            return;
        }
        f60Var.e().f(this);
        or0 or0Var = this.d;
        if (or0Var.b) {
            return;
        }
        Bundle bundleC = or0Var.a.c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = or0Var.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleC != null) {
            bundle.putAll(bundleC);
        }
        or0Var.c = bundle;
        or0Var.b = true;
    }
}
