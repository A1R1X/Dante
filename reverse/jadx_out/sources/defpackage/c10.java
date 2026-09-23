package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class c10 implements cv0 {
    public final dx d;
    public boolean e;
    public final /* synthetic */ h10 f;

    public c10(h10 h10Var) {
        this.f = h10Var;
        this.d = new dx(h10Var.d.a());
    }

    @Override // defpackage.cv0
    public final qz0 a() {
        return this.d;
    }

    @Override // defpackage.cv0, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.f.d.t("0\r\n\r\n");
        dx dxVar = this.d;
        qz0 qz0Var = dxVar.e;
        dxVar.e = qz0.d;
        qz0Var.a();
        qz0Var.b();
        this.f.e = 3;
    }

    @Override // defpackage.cv0, java.io.Flushable
    public final synchronized void flush() {
        if (this.e) {
            return;
        }
        this.f.d.flush();
    }

    @Override // defpackage.cv0
    public final void k(long j, hb hbVar) {
        ob obVar = this.f.d;
        if (this.e) {
            s7.q("closed");
        } else {
            if (j == 0) {
                return;
            }
            obVar.c(j);
            obVar.t("\r\n");
            obVar.k(j, hbVar);
            obVar.t("\r\n");
        }
    }
}
