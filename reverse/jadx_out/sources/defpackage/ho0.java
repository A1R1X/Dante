package defpackage;

import android.database.Observable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ho0 extends Observable {
    public final boolean a() {
        return !((Observable) this).mObservers.isEmpty();
    }

    public final void b() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            RecyclerView recyclerView = ((xo0) ((Observable) this).mObservers.get(size)).a;
            recyclerView.i(null);
            recyclerView.i0.f = true;
            recyclerView.V(true);
            if (!recyclerView.g.k()) {
                recyclerView.requestLayout();
            }
        }
    }

    public final void c(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            xo0 xo0Var = (xo0) ((Observable) this).mObservers.get(size);
            RecyclerView recyclerView = xo0Var.a;
            recyclerView.i(null);
            r2 r2Var = recyclerView.g;
            ArrayList arrayList = (ArrayList) r2Var.c;
            if (i != i2) {
                arrayList.add(r2Var.m(null, 8, i, i2));
                r2Var.a |= 8;
                if (arrayList.size() == 1) {
                    xo0Var.a();
                }
            }
        }
    }

    public final void d(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            xo0 xo0Var = (xo0) ((Observable) this).mObservers.get(size);
            RecyclerView recyclerView = xo0Var.a;
            recyclerView.i(null);
            r2 r2Var = recyclerView.g;
            ArrayList arrayList = (ArrayList) r2Var.c;
            if (i2 >= 1) {
                arrayList.add(r2Var.m(null, 4, i, i2));
                r2Var.a |= 4;
                if (arrayList.size() == 1) {
                    xo0Var.a();
                }
            }
        }
    }

    public final void e(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            xo0 xo0Var = (xo0) ((Observable) this).mObservers.get(size);
            RecyclerView recyclerView = xo0Var.a;
            recyclerView.i(null);
            r2 r2Var = recyclerView.g;
            ArrayList arrayList = (ArrayList) r2Var.c;
            if (i2 >= 1) {
                arrayList.add(r2Var.m(null, 1, i, i2));
                r2Var.a |= 1;
                if (arrayList.size() == 1) {
                    xo0Var.a();
                }
            }
        }
    }

    public final void f(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            xo0 xo0Var = (xo0) ((Observable) this).mObservers.get(size);
            RecyclerView recyclerView = xo0Var.a;
            recyclerView.i(null);
            r2 r2Var = recyclerView.g;
            ArrayList arrayList = (ArrayList) r2Var.c;
            if (i2 >= 1) {
                arrayList.add(r2Var.m(null, 2, i, i2));
                r2Var.a |= 2;
                if (arrayList.size() == 1) {
                    xo0Var.a();
                }
            }
        }
    }
}
