package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class ko0 {
    public fo0 a;
    public ArrayList b;
    public long c;
    public long d;
    public long e;
    public long f;

    public static void b(ep0 ep0Var) {
        int i = ep0Var.j;
        if (!ep0Var.g() && (i & 4) == 0) {
            ep0Var.b();
        }
    }

    public abstract boolean a(ep0 ep0Var, ep0 ep0Var2, mb1 mb1Var, mb1 mb1Var2);

    public final void c(ep0 ep0Var) {
        fo0 fo0Var = this.a;
        if (fo0Var != null) {
            RecyclerView recyclerView = fo0Var.a;
            boolean z = true;
            ep0Var.o(true);
            View view = ep0Var.a;
            if (ep0Var.h != null && ep0Var.i == null) {
                ep0Var.h = null;
            }
            ep0Var.i = null;
            if ((ep0Var.j & 16) != 0) {
                return;
            }
            vo0 vo0Var = recyclerView.e;
            recyclerView.e0();
            pa1 pa1Var = recyclerView.h;
            zd zdVar = (zd) pa1Var.c;
            fo0 fo0Var2 = (fo0) pa1Var.b;
            int iIndexOfChild = fo0Var2.a.indexOfChild(view);
            if (iIndexOfChild == -1) {
                pa1Var.s(view);
            } else if (zdVar.d(iIndexOfChild)) {
                zdVar.g(iIndexOfChild);
                pa1Var.s(view);
                fo0Var2.h(iIndexOfChild);
            } else {
                z = false;
            }
            if (z) {
                ep0 ep0VarJ = RecyclerView.J(view);
                vo0Var.j(ep0VarJ);
                vo0Var.g(ep0VarJ);
            }
            recyclerView.f0(!z);
            if (z || !ep0Var.k()) {
                return;
            }
            recyclerView.removeDetachedView(view, false);
        }
    }

    public abstract void d(ep0 ep0Var);

    public abstract void e();

    public abstract boolean f();
}
