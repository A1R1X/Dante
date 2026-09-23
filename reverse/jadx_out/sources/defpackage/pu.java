package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class pu implements nv0 {
    public final nv0 d;
    public final long e;
    public long f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final /* synthetic */ qu j;

    public pu(qu quVar, nv0 nv0Var, long j) {
        nv0Var.getClass();
        this.j = quVar;
        this.d = nv0Var;
        this.e = j;
        this.g = true;
        if (j == 0) {
            h(null);
        }
    }

    @Override // defpackage.nv0
    public final qz0 a() {
        return this.d.a();
    }

    @Override // defpackage.nv0
    public final long b(long j, hb hbVar) throws IOException {
        hbVar.getClass();
        if (this.i) {
            s7.q("closed");
            return 0L;
        }
        try {
            long jB = this.d.b(8192L, hbVar);
            if (this.g) {
                this.g = false;
            }
            if (jB == -1) {
                h(null);
                return -1L;
            }
            long j2 = this.f + jB;
            long j3 = this.e;
            if (j3 == -1 || j2 <= j3) {
                this.f = j2;
                if (j2 == j3) {
                    h(null);
                }
                return jB;
            }
            throw new ProtocolException("expected " + j3 + " bytes but received " + j2);
        } catch (IOException e) {
            throw h(e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.i) {
            return;
        }
        this.i = true;
        try {
            e();
            h(null);
        } catch (IOException e) {
            throw h(e);
        }
    }

    public final void e() throws IOException {
        this.d.close();
    }

    public final IOException h(IOException iOException) {
        if (this.h) {
            return iOException;
        }
        this.h = true;
        if (iOException == null && this.g) {
            this.g = false;
        }
        return this.j.a(true, false, iOException);
    }

    public final String toString() {
        return pu.class.getSimpleName() + '(' + this.d + ')';
    }
}
