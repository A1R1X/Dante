package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class wq0 extends a40 {
    @Override // defpackage.a40
    public final void s(ru0 ru0Var, float f, float f2) {
        ru0Var.d(f2 * f, 180.0f, 90.0f);
        float f3 = f2 * 2.0f * f;
        nu0 nu0Var = new nu0(0.0f, 0.0f, f3, f3);
        nu0Var.f = 180.0f;
        nu0Var.g = 90.0f;
        ru0Var.f.add(nu0Var);
        lu0 lu0Var = new lu0(nu0Var);
        ru0Var.a(180.0f);
        ru0Var.g.add(lu0Var);
        ru0Var.d = 270.0f;
        float f4 = (0.0f + f3) * 0.5f;
        float f5 = (f3 - 0.0f) / 2.0f;
        ru0Var.b = (((float) Math.cos(Math.toRadians(270.0d))) * f5) + f4;
        ru0Var.c = (f5 * ((float) Math.sin(Math.toRadians(270.0d)))) + f4;
    }
}
