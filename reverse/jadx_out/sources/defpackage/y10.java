package defpackage;

import java.net.SocketTimeoutException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class y10 extends u8 {
    public final /* synthetic */ z10 m;

    public y10(z10 z10Var) {
        this.m = z10Var;
    }

    @Override // defpackage.u8
    public final void j() {
        this.m.e(9);
        s10 s10Var = this.m.b;
        synchronized (s10Var) {
            long j = s10Var.q;
            long j2 = s10Var.p;
            if (j < j2) {
                return;
            }
            s10Var.p = j2 + 1;
            s10Var.r = System.nanoTime() + 1000000000;
            s10Var.k.c(new q10(gg0.i(new StringBuilder(), s10Var.f, " ping"), s10Var, 0), 0L);
        }
    }

    public final void k() {
        if (i()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
