package defpackage;

import android.view.View;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class oe implements View.OnFocusChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ iu b;

    public /* synthetic */ oe(iu iuVar, int i) {
        this.a = i;
        this.b = iuVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i = this.a;
        iu iuVar = this.b;
        switch (i) {
            case 0:
                re reVar = (re) iuVar;
                reVar.s(reVar.t());
                break;
            default:
                ms msVar = (ms) iuVar;
                msVar.l = z;
                msVar.p();
                if (!z) {
                    msVar.s(false);
                    msVar.m = false;
                    break;
                }
                break;
        }
    }
}
