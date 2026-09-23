package defpackage;

import android.database.DataSetObserver;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class d70 extends DataSetObserver {
    public final /* synthetic */ g70 a;

    public d70(g70 g70Var) {
        this.a = g70Var;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        g70 g70Var = this.a;
        if (g70Var.C.isShowing()) {
            g70Var.d();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.a.dismiss();
    }
}
