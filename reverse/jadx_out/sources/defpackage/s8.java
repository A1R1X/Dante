package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class s8 implements cv0 {
    public final /* synthetic */ int d = 1;
    public final kv0 e;
    public final Object f;

    public s8(OutputStream outputStream, kv0 kv0Var) {
        this.f = outputStream;
        this.e = kv0Var;
    }

    @Override // defpackage.cv0
    public final qz0 a() {
        int i = this.d;
        return this.e;
    }

    @Override // defpackage.cv0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i = this.d;
        Object obj = this.f;
        switch (i) {
            case 0:
                s8 s8Var = (s8) obj;
                kv0 kv0Var = this.e;
                kv0Var.h();
                try {
                    s8Var.close();
                    if (kv0Var.i()) {
                        throw kv0Var.k(null);
                    }
                    return;
                } catch (IOException e) {
                    if (!kv0Var.i()) {
                        throw e;
                    }
                    throw kv0Var.k(e);
                } finally {
                    kv0Var.i();
                }
            default:
                ((OutputStream) obj).close();
                return;
        }
    }

    @Override // defpackage.cv0, java.io.Flushable
    public final void flush() throws IOException {
        int i = this.d;
        Object obj = this.f;
        switch (i) {
            case 0:
                s8 s8Var = (s8) obj;
                kv0 kv0Var = this.e;
                kv0Var.h();
                try {
                    s8Var.flush();
                    if (kv0Var.i()) {
                        throw kv0Var.k(null);
                    }
                    return;
                } catch (IOException e) {
                    if (!kv0Var.i()) {
                        throw e;
                    }
                    throw kv0Var.k(e);
                } finally {
                    kv0Var.i();
                }
            default:
                ((OutputStream) obj).flush();
                return;
        }
    }

    @Override // defpackage.cv0
    public final void k(long j, hb hbVar) throws IOException {
        long j2;
        int i = this.d;
        Object obj = this.f;
        kv0 kv0Var = this.e;
        switch (i) {
            case 0:
                wa.d(hbVar.e, 0L, j);
                for (long j3 = j; j3 > 0; j3 -= j2) {
                    as0 as0Var = hbVar.d;
                    as0Var.getClass();
                    j2 = 0;
                    while (true) {
                        if (j2 < 65536) {
                            j2 += as0Var.c - as0Var.b;
                            if (j2 >= j3) {
                                j2 = j3;
                            } else {
                                as0Var = as0Var.f;
                                as0Var.getClass();
                            }
                        }
                    }
                    s8 s8Var = (s8) obj;
                    kv0Var.h();
                    try {
                        s8Var.k(j2, hbVar);
                        if (kv0Var.i()) {
                            throw kv0Var.k(null);
                        }
                    } catch (IOException e) {
                        if (!kv0Var.i()) {
                            throw e;
                        }
                        throw kv0Var.k(e);
                    } finally {
                        kv0Var.i();
                    }
                }
                return;
            default:
                wa.d(hbVar.e, 0L, j);
                long j4 = j;
                while (j4 > 0) {
                    kv0Var.f();
                    as0 as0Var2 = hbVar.d;
                    as0Var2.getClass();
                    int iMin = (int) Math.min(j4, as0Var2.c - as0Var2.b);
                    ((OutputStream) obj).write(as0Var2.a, as0Var2.b, iMin);
                    int i2 = as0Var2.b + iMin;
                    as0Var2.b = i2;
                    long j5 = iMin;
                    j4 -= j5;
                    hbVar.e -= j5;
                    if (i2 == as0Var2.c) {
                        hbVar.d = as0Var2.a();
                        cs0.a(as0Var2);
                    }
                }
                return;
        }
    }

    public final String toString() {
        int i = this.d;
        Object obj = this.f;
        switch (i) {
            case 0:
                return "AsyncTimeout.sink(" + ((s8) obj) + ')';
            default:
                return "sink(" + ((OutputStream) obj) + ')';
        }
    }

    public s8(kv0 kv0Var, s8 s8Var) {
        this.e = kv0Var;
        this.f = s8Var;
    }
}
