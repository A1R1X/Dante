package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class tn0 implements ob {
    public final cv0 d;
    public final hb e;
    public boolean f;

    public tn0(cv0 cv0Var) {
        cv0Var.getClass();
        this.d = cv0Var;
        this.e = new hb();
    }

    @Override // defpackage.cv0
    public final qz0 a() {
        return this.d.a();
    }

    @Override // defpackage.ob
    public final ob c(long j) {
        if (this.f) {
            s7.q("closed");
            return null;
        }
        this.e.F(j);
        e();
        return this;
    }

    @Override // defpackage.cv0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        cv0 cv0Var = this.d;
        if (this.f) {
            return;
        }
        try {
            hb hbVar = this.e;
            long j = hbVar.e;
            if (j > 0) {
                cv0Var.k(j, hbVar);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            cv0Var.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f = true;
        if (th != null) {
            throw th;
        }
    }

    public final ob e() {
        if (this.f) {
            s7.q("closed");
            return null;
        }
        hb hbVar = this.e;
        long j = hbVar.e;
        if (j == 0) {
            j = 0;
        } else {
            as0 as0Var = hbVar.d;
            as0Var.getClass();
            as0 as0Var2 = as0Var.g;
            as0Var2.getClass();
            if (as0Var2.c < 8192 && as0Var2.e) {
                j -= r6 - as0Var2.b;
            }
        }
        if (j > 0) {
            this.d.k(j, hbVar);
        }
        return this;
    }

    @Override // defpackage.ob, defpackage.cv0, java.io.Flushable
    public final void flush() {
        if (this.f) {
            s7.q("closed");
            return;
        }
        hb hbVar = this.e;
        long j = hbVar.e;
        cv0 cv0Var = this.d;
        if (j > 0) {
            cv0Var.k(j, hbVar);
        }
        cv0Var.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f;
    }

    @Override // defpackage.cv0
    public final void k(long j, hb hbVar) {
        hbVar.getClass();
        if (this.f) {
            s7.q("closed");
        } else {
            this.e.k(j, hbVar);
            e();
        }
    }

    @Override // defpackage.ob
    public final ob t(String str) {
        str.getClass();
        if (this.f) {
            s7.q("closed");
            return null;
        }
        this.e.J(str);
        e();
        return this;
    }

    public final String toString() {
        return "buffer(" + this.d + ')';
    }

    @Override // defpackage.ob
    public final ob v(rb rbVar) {
        rbVar.getClass();
        if (this.f) {
            s7.q("closed");
            return null;
        }
        rbVar.j(this.e, rbVar.b());
        e();
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (this.f) {
            s7.q("closed");
            return 0;
        }
        int iWrite = this.e.write(byteBuffer);
        e();
        return iWrite;
    }

    @Override // defpackage.ob
    public final ob writeByte(int i) {
        if (this.f) {
            s7.q("closed");
            return null;
        }
        this.e.E(i);
        e();
        return this;
    }

    @Override // defpackage.ob
    public final ob writeInt(int i) {
        if (this.f) {
            s7.q("closed");
            return null;
        }
        this.e.G(i);
        e();
        return this;
    }

    @Override // defpackage.ob
    public final ob writeShort(int i) {
        if (this.f) {
            s7.q("closed");
            return null;
        }
        this.e.H(i);
        e();
        return this;
    }

    @Override // defpackage.ob
    public final ob write(byte[] bArr) {
        if (!this.f) {
            this.e.C(bArr.length, bArr);
            e();
            return this;
        }
        s7.q("closed");
        return null;
    }
}
