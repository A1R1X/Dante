package defpackage;

import androidx.appcompat.widget.Toolbar;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class zz0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ Toolbar e;

    public /* synthetic */ zz0(Toolbar toolbar, int i) {
        this.d = i;
        this.e = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.d;
        Toolbar toolbar = this.e;
        switch (i) {
            case 0:
                c01 c01Var = toolbar.O;
                xb0 xb0Var = c01Var == null ? null : c01Var.e;
                if (xb0Var != null) {
                    xb0Var.collapseActionView();
                    break;
                }
                break;
            default:
                toolbar.n();
                break;
        }
    }
}
