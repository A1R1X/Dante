package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ou implements cv0 {
    public final cv0 d;
    public final long e;
    public boolean f;
    public long g;
    public boolean h;
    public final /* synthetic */ qu i;

    public ou(qu quVar, cv0 cv0Var, long j) {
        cv0Var.getClass();
        this.i = quVar;
        this.d = cv0Var;
        this.e = j;
    }

    @Override // defpackage.cv0
    public final qz0 a() {
        return this.d.a();
    }

    @Override // defpackage.cv0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.h) {
            return;
        }
        this.h = true;
        long j = this.e;
        if (j != -1 && this.g != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            e();
            h(null);
        } catch (IOException e) {
            throw h(e);
        }
    }

    public final void e() {
        this.d.close();
    }

    @Override // defpackage.cv0, java.io.Flushable
    public final void flush() throws IOException {
        try {
            j();
        } catch (IOException e) {
            throw h(e);
        }
    }

    public final IOException h(IOException iOException) {
        if (this.f) {
            return iOException;
        }
        this.f = true;
        return this.i.a(false, true, iOException);
    }

    public final void j() {
        this.d.flush();
    }

    @Override // defpackage.cv0
    public final void k(long j, hb hbVar) throws IOException {
        if (this.h) {
            s7.q("closed");
            return;
        }
        long j2 = this.e;
        if (j2 == -1 || this.g + j <= j2) {
            try {
                this.d.k(j, hbVar);
                this.g += j;
                return;
            } catch (IOException e) {
                throw h(e);
            }
        }
        throw new ProtocolException("expected " + j2 + " bytes but received " + (this.g + j));
    }

    public final String toString() {
        return ou.class.getSimpleName() + '(' + this.d + ')';
    }
}
