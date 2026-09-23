package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class f11 extends b11 {
    public final /* synthetic */ int a = 1;
    public a11 b;

    public f11(a11 a11Var) {
        this.b = a11Var;
    }

    @Override // defpackage.b11, defpackage.z01
    public void a(a11 a11Var) {
        switch (this.a) {
            case 1:
                a9 a9Var = (a9) this.b;
                if (!a9Var.G) {
                    a9Var.G();
                    a9Var.G = true;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.z01
    public final void d(a11 a11Var) {
        switch (this.a) {
            case 0:
                this.b.z();
                a11Var.x(this);
                break;
            default:
                a9 a9Var = (a9) this.b;
                int i = a9Var.F - 1;
                a9Var.F = i;
                if (i == 0) {
                    a9Var.G = false;
                    a9Var.m();
                }
                a11Var.x(this);
                break;
        }
    }

    public /* synthetic */ f11() {
    }
}
