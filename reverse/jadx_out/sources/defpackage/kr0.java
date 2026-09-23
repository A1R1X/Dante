package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class kr0 extends lr0 implements Iterator {
    public jr0 d;
    public boolean e = true;
    public final /* synthetic */ mr0 f;

    public kr0(mr0 mr0Var) {
        this.f = mr0Var;
    }

    @Override // defpackage.lr0
    public final void a(jr0 jr0Var) {
        jr0 jr0Var2 = this.d;
        if (jr0Var == jr0Var2) {
            jr0 jr0Var3 = jr0Var2.g;
            this.d = jr0Var3;
            this.e = jr0Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.e) {
            return this.f.d != null;
        }
        jr0 jr0Var = this.d;
        return (jr0Var == null || jr0Var.f == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.e) {
            this.e = false;
            this.d = this.f.d;
        } else {
            jr0 jr0Var = this.d;
            this.d = jr0Var != null ? jr0Var.f : null;
        }
        return this.d;
    }
}
