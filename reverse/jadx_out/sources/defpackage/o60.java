package defpackage;

import android.view.View;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class o60 {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public List k;
    public boolean l;

    public final void a(View view) {
        int iC;
        int size = this.k.size();
        View view2 = null;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((ep0) this.k.get(i2)).a;
            po0 po0Var = (po0) view3.getLayoutParams();
            if (view3 != view && !po0Var.a.i() && (iC = (po0Var.a.c() - this.d) * this.e) >= 0 && iC < i) {
                view2 = view3;
                if (iC == 0) {
                    break;
                } else {
                    i = iC;
                }
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((po0) view2.getLayoutParams()).a.c();
        }
    }

    public final View b(vo0 vo0Var) {
        List list = this.k;
        if (list == null) {
            View view = vo0Var.i(this.d, Long.MAX_VALUE).a;
            this.d += this.e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((ep0) this.k.get(i)).a;
            po0 po0Var = (po0) view2.getLayoutParams();
            if (!po0Var.a.i() && this.d == po0Var.a.c()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
