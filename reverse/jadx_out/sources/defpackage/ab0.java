package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ab0 extends LinearLayoutManager {
    public final /* synthetic */ int E;
    public final /* synthetic */ db0 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab0(db0 db0Var, int i, int i2) {
        super(i);
        this.F = db0Var;
        this.E = i2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.oo0
    public final void B0(RecyclerView recyclerView, int i) {
        rc rcVar = new rc(recyclerView.getContext());
        rcVar.a = i;
        C0(rcVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void E0(bp0 bp0Var, int[] iArr) {
        db0 db0Var = this.F;
        RecyclerView recyclerView = db0Var.d0;
        if (this.E == 0) {
            iArr[0] = recyclerView.getWidth();
            iArr[1] = db0Var.d0.getWidth();
        } else {
            iArr[0] = recyclerView.getHeight();
            iArr[1] = db0Var.d0.getHeight();
        }
    }
}
