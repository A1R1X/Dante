package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ru0 {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();

    public ru0() {
        d(0.0f, 270.0f, 0.0f);
    }

    public final void a(float f) {
        float f2 = this.d;
        if (f2 == f) {
            return;
        }
        float f3 = ((f - f2) + 360.0f) % 360.0f;
        if (f3 > 180.0f) {
            return;
        }
        float f4 = this.b;
        float f5 = this.c;
        nu0 nu0Var = new nu0(f4, f5, f4, f5);
        nu0Var.f = this.d;
        nu0Var.g = f3;
        this.g.add(new lu0(nu0Var));
        this.d = f;
    }

    public final void b(Matrix matrix, Path path) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((pu0) arrayList.get(i)).a(matrix, path);
        }
    }

    public final void c(float f, float f2) {
        ou0 ou0Var = new ou0();
        ou0Var.b = f;
        ou0Var.c = f2;
        this.f.add(ou0Var);
        mu0 mu0Var = new mu0(ou0Var, this.b, this.c);
        float fB = mu0Var.b() + 270.0f;
        float fB2 = mu0Var.b() + 270.0f;
        a(fB);
        this.g.add(mu0Var);
        this.d = fB2;
        this.b = f;
        this.c = f2;
    }

    public final void d(float f, float f2, float f3) {
        this.a = f;
        this.b = 0.0f;
        this.c = f;
        this.d = f2;
        this.e = (f2 + f3) % 360.0f;
        this.f.clear();
        this.g.clear();
    }
}
