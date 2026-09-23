package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class b6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ b6(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 0:
                k6 k6Var = (k6) obj;
                if (!k6Var.getInternalPopup().b()) {
                    k6Var.i.n(k6Var.getTextDirection(), k6Var.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = k6Var.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    break;
                }
                break;
            case 1:
                h6 h6Var = (h6) obj;
                k6 k6Var2 = h6Var.J;
                if (!k6Var2.isAttachedToWindow() || !k6Var2.getGlobalVisibleRect(h6Var.H)) {
                    h6Var.dismiss();
                    break;
                } else {
                    h6Var.s();
                    h6Var.d();
                    break;
                }
                break;
            case 2:
                xc xcVar = (xc) obj;
                ArrayList arrayList = xcVar.k;
                if (xcVar.b() && arrayList.size() > 0) {
                    int i2 = 0;
                    if (!((wc) arrayList.get(0)).a.B) {
                        View view = xcVar.r;
                        if (view != null && view.isShown()) {
                            int size = arrayList.size();
                            while (i2 < size) {
                                Object obj2 = arrayList.get(i2);
                                i2++;
                                ((wc) obj2).a.d();
                            }
                            break;
                        } else {
                            xcVar.dismiss();
                            break;
                        }
                    }
                }
                break;
            default:
                fw0 fw0Var = (fw0) obj;
                ic0 ic0Var = fw0Var.k;
                if (fw0Var.b() && !ic0Var.B) {
                    View view2 = fw0Var.p;
                    if (view2 != null && view2.isShown()) {
                        ic0Var.d();
                        break;
                    } else {
                        fw0Var.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
