package defpackage;

import android.view.WindowInsets;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class f91 extends h91 {
    public final WindowInsets.Builder c;

    public f91(q91 q91Var) {
        super(q91Var);
        WindowInsets windowInsetsF = q91Var.f();
        this.c = windowInsetsF != null ? u51.d(windowInsetsF) : u51.c();
    }

    @Override // defpackage.h91
    public q91 b() {
        a();
        q91 q91VarG = q91.g(null, this.c.build());
        q91VarG.a.o(this.b);
        return q91VarG;
    }

    @Override // defpackage.h91
    public void d(t30 t30Var) {
        this.c.setMandatorySystemGestureInsets(t30Var.d());
    }

    @Override // defpackage.h91
    public void e(t30 t30Var) {
        this.c.setStableInsets(t30Var.d());
    }

    @Override // defpackage.h91
    public void f(t30 t30Var) {
        this.c.setSystemGestureInsets(t30Var.d());
    }

    @Override // defpackage.h91
    public void g(t30 t30Var) {
        this.c.setSystemWindowInsets(t30Var.d());
    }

    @Override // defpackage.h91
    public void h(t30 t30Var) {
        this.c.setTappableElementInsets(t30Var.d());
    }

    public f91() {
        this.c = u51.c();
    }
}
