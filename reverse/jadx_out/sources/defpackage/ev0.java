package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ev0 extends so0 {
    public boolean a = false;
    public final /* synthetic */ rg0 b;

    public ev0(rg0 rg0Var) {
        this.b = rg0Var;
    }

    @Override // defpackage.so0
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0 && this.a) {
            this.a = false;
            this.b.f();
        }
    }

    @Override // defpackage.so0
    public final void b(RecyclerView recyclerView, int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.a = true;
    }
}
