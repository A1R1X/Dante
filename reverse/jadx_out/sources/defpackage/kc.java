package defpackage;

import android.graphics.Typeface;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class kc extends a40 {
    public final Typeface g;
    public final g81 h;
    public boolean i;

    public kc(g81 g81Var, Typeface typeface) {
        this.g = typeface;
        this.h = g81Var;
    }

    @Override // defpackage.a40
    public final void y(int i) {
        if (this.i) {
            return;
        }
        hg hgVar = (hg) this.h.e;
        if (hgVar.j(this.g)) {
            hgVar.h(false);
        }
    }

    @Override // defpackage.a40
    public final void z(Typeface typeface, boolean z) {
        if (this.i) {
            return;
        }
        hg hgVar = (hg) this.h.e;
        if (hgVar.j(typeface)) {
            hgVar.h(false);
        }
    }
}
