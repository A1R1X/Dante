package defpackage;

import androidx.lifecycle.a;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ks0 implements Runnable {
    public final a d;
    public final z50 e;
    public boolean f;

    public ks0(a aVar, z50 z50Var) {
        aVar.getClass();
        z50Var.getClass();
        this.d = aVar;
        this.e = z50Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f) {
            return;
        }
        this.d.d(this.e);
        this.f = true;
    }
}
