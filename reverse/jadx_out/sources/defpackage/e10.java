package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class e10 extends b10 {
    public long g;
    public final /* synthetic */ h10 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e10(h10 h10Var, long j) {
        super(h10Var);
        this.h = h10Var;
        this.g = j;
        if (j == 0) {
            e();
        }
    }

    @Override // defpackage.b10, defpackage.nv0
    public final long b(long j, hb hbVar) throws IOException {
        hbVar.getClass();
        if (this.e) {
            s7.q("closed");
            return 0L;
        }
        long j2 = this.g;
        if (j2 == 0) {
            return -1L;
        }
        long jB = super.b(Math.min(j2, 8192L), hbVar);
        if (jB == -1) {
            this.h.b.k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            e();
            throw protocolException;
        }
        long j3 = this.g - jB;
        this.g = j3;
        if (j3 == 0) {
            e();
        }
        return jB;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zT;
        if (this.e) {
            return;
        }
        if (this.g != 0) {
            byte[] bArr = j31.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zT = j31.t(this, 100);
            } catch (IOException unused) {
                zT = false;
            }
            if (!zT) {
                this.h.b.k();
                e();
            }
        }
        this.e = true;
    }
}
