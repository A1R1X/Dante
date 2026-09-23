package defpackage;

import java.io.InterruptedIOException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class w10 implements cv0 {
    public final boolean d;
    public final hb e = new hb();
    public boolean f;
    public final /* synthetic */ z10 g;

    public w10(z10 z10Var, boolean z) {
        this.g = z10Var;
        this.d = z;
    }

    @Override // defpackage.cv0
    public final qz0 a() {
        return this.g.l;
    }

    @Override // defpackage.cv0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        z10 z10Var = this.g;
        byte[] bArr = j31.a;
        synchronized (z10Var) {
            if (this.f) {
                return;
            }
            synchronized (z10Var) {
                z = z10Var.m == 0;
            }
            z10 z10Var2 = this.g;
            if (!z10Var2.j.d) {
                if (this.e.e > 0) {
                    while (this.e.e > 0) {
                        e(true);
                    }
                } else if (z) {
                    z10Var2.b.z(z10Var2.a, true, null, 0L);
                }
            }
            synchronized (this.g) {
                this.f = true;
            }
            this.g.b.flush();
            this.g.a();
        }
    }

    /* JADX WARN: Finally extract failed */
    public final void e(boolean z) {
        long jMin;
        boolean z2;
        z10 z10Var = this.g;
        synchronized (z10Var) {
            z10Var.l.h();
            while (z10Var.e >= z10Var.f && !this.d && !this.f) {
                try {
                    synchronized (z10Var) {
                        int i = z10Var.m;
                        if (i != 0) {
                            break;
                        }
                        try {
                            z10Var.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    }
                } catch (Throwable th) {
                    z10Var.l.k();
                    throw th;
                }
            }
            z10Var.l.k();
            z10Var.b();
            jMin = Math.min(z10Var.f - z10Var.e, this.e.e);
            z10Var.e += jMin;
            z2 = z && jMin == this.e.e;
        }
        this.g.l.h();
        try {
            z10 z10Var2 = this.g;
            z10Var2.b.z(z10Var2.a, z2, this.e, jMin);
        } finally {
            this.g.l.k();
        }
    }

    @Override // defpackage.cv0, java.io.Flushable
    public final void flush() {
        z10 z10Var = this.g;
        byte[] bArr = j31.a;
        synchronized (z10Var) {
            z10Var.b();
        }
        while (this.e.e > 0) {
            e(false);
            this.g.b.flush();
        }
    }

    @Override // defpackage.cv0
    public final void k(long j, hb hbVar) {
        byte[] bArr = j31.a;
        hb hbVar2 = this.e;
        hbVar2.k(j, hbVar);
        while (hbVar2.e >= 16384) {
            e(false);
        }
    }
}
