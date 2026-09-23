package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class y4 extends nf0 {
    public final /* synthetic */ int s;
    public final /* synthetic */ Object t;

    public /* synthetic */ y4(int i, Object obj) {
        this.s = i;
        this.t = obj;
    }

    @Override // defpackage.n51
    public final void a() {
        int i = this.s;
        Object obj = this.t;
        switch (i) {
            case 0:
                j5 j5Var = ((w4) obj).e;
                j5Var.x.setAlpha(1.0f);
                j5Var.A.d(null);
                j5Var.A = null;
                break;
            case 1:
                j5 j5Var2 = (j5) obj;
                j5Var2.x.setAlpha(1.0f);
                j5Var2.A.d(null);
                j5Var2.A = null;
                break;
            default:
                j5 j5Var3 = (j5) ((bl0) obj).e;
                j5Var3.x.setVisibility(8);
                PopupWindow popupWindow = j5Var3.y;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (j5Var3.x.getParent() instanceof View) {
                    View view = (View) j5Var3.x.getParent();
                    WeakHashMap weakHashMap = w41.a;
                    j41.c(view);
                }
                j5Var3.x.e();
                j5Var3.A.d(null);
                j5Var3.A = null;
                ViewGroup viewGroup = j5Var3.C;
                WeakHashMap weakHashMap2 = w41.a;
                j41.c(viewGroup);
                break;
        }
    }

    @Override // defpackage.nf0, defpackage.n51
    public void c() {
        int i = this.s;
        Object obj = this.t;
        switch (i) {
            case 0:
                ((w4) obj).e.x.setVisibility(0);
                break;
            case 1:
                j5 j5Var = (j5) obj;
                j5Var.x.setVisibility(0);
                if (j5Var.x.getParent() instanceof View) {
                    View view = (View) j5Var.x.getParent();
                    WeakHashMap weakHashMap = w41.a;
                    j41.c(view);
                    break;
                }
                break;
        }
    }
}
