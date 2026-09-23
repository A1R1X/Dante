package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class v2 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ z2 d;
    public final /* synthetic */ w2 e;

    public v2(w2 w2Var, z2 z2Var) {
        this.e = w2Var;
        this.d = z2Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        w2 w2Var = this.e;
        DialogInterface.OnClickListener onClickListener = w2Var.p;
        z2 z2Var = this.d;
        onClickListener.onClick(z2Var.b, i);
        if (w2Var.r) {
            return;
        }
        z2Var.b.dismiss();
    }
}
