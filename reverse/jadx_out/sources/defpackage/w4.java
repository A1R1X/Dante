package defpackage;

import android.view.ViewGroup;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class w4 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ j5 e;

    public /* synthetic */ w4(j5 j5Var, int i) {
        this.d = i;
        this.e = j5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        int i = this.d;
        j5 j5Var = this.e;
        switch (i) {
            case 0:
                if ((j5Var.b0 & 1) != 0) {
                    j5Var.u(0);
                }
                if ((j5Var.b0 & 4096) != 0) {
                    j5Var.u(108);
                }
                j5Var.a0 = false;
                j5Var.b0 = 0;
                break;
            default:
                j5Var.y.showAtLocation(j5Var.x, 55, 0, 0);
                l51 l51Var = j5Var.A;
                if (l51Var != null) {
                    l51Var.b();
                }
                if (!j5Var.B || (viewGroup = j5Var.C) == null || !viewGroup.isLaidOut()) {
                    j5Var.x.setAlpha(1.0f);
                    j5Var.x.setVisibility(0);
                    break;
                } else {
                    j5Var.x.setAlpha(0.0f);
                    l51 l51VarA = w41.a(j5Var.x);
                    l51VarA.a(1.0f);
                    j5Var.A = l51VarA;
                    l51VarA.d(new y4(0, this));
                    break;
                }
                break;
        }
    }
}
