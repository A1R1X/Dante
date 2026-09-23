package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class c11 extends b11 {
    public final /* synthetic */ l8 a;
    public final /* synthetic */ d11 b;

    public c11(d11 d11Var, l8 l8Var) {
        this.b = d11Var;
        this.a = l8Var;
    }

    @Override // defpackage.z01
    public final void d(a11 a11Var) {
        ((ArrayList) this.a.getOrDefault(this.b.e, null)).remove(a11Var);
        a11Var.x(this);
    }
}
