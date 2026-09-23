package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class xo0 {
    public final /* synthetic */ RecyclerView a;

    public xo0(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    public final void a() {
        int[] iArr = RecyclerView.y0;
        RecyclerView recyclerView = this.a;
        if (!recyclerView.u || !recyclerView.t) {
            recyclerView.B = true;
            recyclerView.requestLayout();
        } else {
            eo0 eo0Var = recyclerView.k;
            WeakHashMap weakHashMap = w41.a;
            recyclerView.postOnAnimation(eo0Var);
        }
    }
}
