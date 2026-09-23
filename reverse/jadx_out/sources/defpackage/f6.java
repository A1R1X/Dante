package defpackage;

import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class f6 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ f6(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        int i2 = this.d;
        Object obj = this.e;
        switch (i2) {
            case 0:
                h6 h6Var = (h6) obj;
                k6 k6Var = h6Var.J;
                k6Var.setSelection(i);
                if (k6Var.getOnItemClickListener() != null) {
                    k6Var.performItemClick(view, i, h6Var.G.getItemId(i));
                }
                h6Var.dismiss();
                break;
            default:
                ta0 ta0Var = (ta0) obj;
                g70 g70Var = ta0Var.h;
                ta0.a(ta0Var, i < 0 ? !g70Var.C.isShowing() ? null : g70Var.f.getSelectedItem() : ta0Var.getAdapter().getItem(i));
                AdapterView.OnItemClickListener onItemClickListener = ta0Var.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i < 0) {
                        view = !g70Var.C.isShowing() ? null : g70Var.f.getSelectedView();
                        i = !g70Var.C.isShowing() ? -1 : g70Var.f.getSelectedItemPosition();
                        j = !g70Var.C.isShowing() ? Long.MIN_VALUE : g70Var.f.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(g70Var.f, view, i, j);
                }
                g70Var.dismiss();
                break;
        }
    }
}
