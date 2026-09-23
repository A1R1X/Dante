package defpackage;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class fc implements Runnable {
    public final /* synthetic */ int d;
    public final int e;
    public final Object f;

    public fc(List list, int i, Throwable th) {
        this.d = 1;
        ym.g(list, "initCallbacks cannot be null");
        this.f = new ArrayList(list);
        this.e = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.d;
        int i2 = this.e;
        Object obj = this.f;
        switch (i) {
            case 0:
                nf0 nf0Var = (nf0) ((mf0) obj).d;
                if (nf0Var != null) {
                    nf0Var.z(i2);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i3 = 0;
                if (i2 == 1) {
                    while (i3 < size) {
                        ((ct) arrayList.get(i3)).b();
                        i3++;
                    }
                    break;
                } else {
                    while (i3 < size) {
                        ((ct) arrayList.get(i3)).a();
                        i3++;
                    }
                    break;
                }
            default:
                RecyclerView recyclerView = ((db0) obj).d0;
                if (!recyclerView.y) {
                    oo0 oo0Var = recyclerView.p;
                    if (oo0Var != null) {
                        oo0Var.B0(recyclerView, i2);
                        break;
                    } else {
                        Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ fc(int i, int i2, Object obj) {
        this.d = i2;
        this.f = obj;
        this.e = i;
    }
}
