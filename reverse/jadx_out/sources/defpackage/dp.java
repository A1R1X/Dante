package defpackage;

import android.app.Dialog;
import android.view.View;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class dp extends c {
    public final /* synthetic */ fx u;
    public final /* synthetic */ ep v;

    public dp(ep epVar, fx fxVar) {
        this.v = epVar;
        this.u = fxVar;
    }

    @Override // defpackage.c
    public final View H(int i) {
        fx fxVar = this.u;
        if (fxVar.I()) {
            return fxVar.H(i);
        }
        Dialog dialog = this.v.f0;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    @Override // defpackage.c
    public final boolean I() {
        return this.u.I() || this.v.i0;
    }
}
