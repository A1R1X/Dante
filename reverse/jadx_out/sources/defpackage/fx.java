package defpackage;

import android.view.View;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class fx extends c {
    public final /* synthetic */ hx u;

    public fx(hx hxVar) {
        this.u = hxVar;
    }

    @Override // defpackage.c
    public final View H(int i) {
        hx hxVar = this.u;
        View view = hxVar.H;
        if (view != null) {
            return view.findViewById(i);
        }
        s7.f(hxVar, " does not have a view", "Fragment ");
        return null;
    }

    @Override // defpackage.c
    public final boolean I() {
        return this.u.H != null;
    }
}
