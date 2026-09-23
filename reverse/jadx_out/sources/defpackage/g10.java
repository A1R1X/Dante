package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class g10 extends b10 {
    public boolean g;

    @Override // defpackage.b10, defpackage.nv0
    public final long b(long j, hb hbVar) throws IOException {
        hbVar.getClass();
        if (this.e) {
            s7.q("closed");
            return 0L;
        }
        if (this.g) {
            return -1L;
        }
        long jB = super.b(8192L, hbVar);
        if (jB != -1) {
            return jB;
        }
        this.g = true;
        e();
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.e) {
            return;
        }
        if (!this.g) {
            e();
        }
        this.e = true;
    }
}
