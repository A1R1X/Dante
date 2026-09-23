package defpackage;

import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class z60 implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ g70 d;

    public z60(g70 g70Var) {
        this.d = g70Var;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        es esVar;
        if (i == -1 || (esVar = this.d.f) == null) {
            return;
        }
        esVar.setListSelectionHidden(false);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
