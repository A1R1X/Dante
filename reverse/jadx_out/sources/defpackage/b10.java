package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class b10 implements nv0 {
    public final dx d;
    public boolean e;
    public final /* synthetic */ h10 f;

    public b10(h10 h10Var) {
        this.f = h10Var;
        this.d = new dx(h10Var.c.a());
    }

    @Override // defpackage.nv0
    public final qz0 a() {
        return this.d;
    }

    @Override // defpackage.nv0
    public long b(long j, hb hbVar) throws IOException {
        h10 h10Var = this.f;
        hbVar.getClass();
        try {
            return h10Var.c.b(j, hbVar);
        } catch (IOException e) {
            h10Var.b.k();
            this.e();
            throw e;
        }
    }

    public final void e() {
        h10 h10Var = this.f;
        int i = h10Var.e;
        if (i == 6) {
            return;
        }
        if (i != 5) {
            throw new IllegalStateException("state: " + h10Var.e);
        }
        dx dxVar = this.d;
        qz0 qz0Var = dxVar.e;
        dxVar.e = qz0.d;
        qz0Var.a();
        qz0Var.b();
        h10Var.e = 6;
    }
}
