package defpackage;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.a;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class jx extends c implements i51, f60, tr0, zx {
    public final j4 u;
    public final j4 v;
    public final Handler w;
    public final wx x;
    public final /* synthetic */ j4 y;

    public jx(j4 j4Var) {
        this.y = j4Var;
        Handler handler = new Handler();
        this.x = new wx();
        this.u = j4Var;
        this.v = j4Var;
        this.w = handler;
    }

    @Override // defpackage.c
    public final View H(int i) {
        return this.y.findViewById(i);
    }

    @Override // defpackage.c
    public final boolean I() {
        Window window = this.y.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // defpackage.tr0
    public final p4 a() {
        return (p4) this.y.h.c;
    }

    @Override // defpackage.i51
    public final h51 d() {
        return this.y.d();
    }

    @Override // defpackage.f60
    public final a e() {
        return this.y.w;
    }

    @Override // defpackage.zx
    public final void b() {
    }
}
