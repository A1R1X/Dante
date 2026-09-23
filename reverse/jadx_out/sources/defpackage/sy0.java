package defpackage;

import android.graphics.Typeface;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class sy0 extends nf0 {
    public final /* synthetic */ a40 s;
    public final /* synthetic */ uy0 t;

    public sy0(uy0 uy0Var, a40 a40Var) {
        this.t = uy0Var;
        this.s = a40Var;
    }

    @Override // defpackage.nf0
    public final void A(Typeface typeface) {
        uy0 uy0Var = this.t;
        Typeface typefaceCreate = Typeface.create(typeface, uy0Var.c);
        uy0Var.n = typefaceCreate;
        uy0Var.m = true;
        this.s.z(typefaceCreate, false);
    }

    @Override // defpackage.nf0
    public final void z(int i) {
        this.t.m = true;
        this.s.y(i);
    }
}
