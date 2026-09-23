package defpackage;

import android.view.ViewGroup;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class fd extends b11 {
    public boolean a = false;
    public final ViewGroup b;

    public fd(ViewGroup viewGroup) {
        this.b = viewGroup;
    }

    @Override // defpackage.b11, defpackage.z01
    public final void b() {
        a40.G(this.b, false);
    }

    @Override // defpackage.b11, defpackage.z01
    public final void c() {
        a40.G(this.b, true);
    }

    @Override // defpackage.z01
    public final void d(a11 a11Var) {
        if (!this.a) {
            a40.G(this.b, false);
        }
        a11Var.x(this);
    }

    @Override // defpackage.b11, defpackage.z01
    public final void f(a11 a11Var) {
        a40.G(this.b, false);
        this.a = true;
    }
}
