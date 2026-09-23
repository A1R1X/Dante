package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class t8 implements nv0 {
    public final /* synthetic */ int d;
    public final Object e;
    public final Object f;

    public /* synthetic */ t8(Object obj, int i, Object obj2) {
        this.d = i;
        this.e = obj;
        this.f = obj2;
    }

    @Override // defpackage.nv0
    public final qz0 a() {
        switch (this.d) {
            case 0:
                return (kv0) this.e;
            default:
                return (qz0) this.f;
        }
    }

    @Override // defpackage.nv0
    public final long b(long j, hb hbVar) throws IOException {
        int i = this.d;
        Object obj = this.e;
        Object obj2 = this.f;
        hbVar.getClass();
        switch (i) {
            case 0:
                kv0 kv0Var = (kv0) obj;
                t8 t8Var = (t8) obj2;
                kv0Var.h();
                try {
                    long jB = t8Var.b(8192L, hbVar);
                    if (kv0Var.i()) {
                        throw kv0Var.k(null);
                    }
                    return jB;
                } catch (IOException e) {
                    if (kv0Var.i()) {
                        throw kv0Var.k(e);
                    }
                    throw e;
                } finally {
                    kv0Var.i();
                }
            default:
                try {
                    ((qz0) obj2).f();
                    as0 as0VarB = hbVar.B(1);
                    int i2 = ((InputStream) obj).read(as0VarB.a, as0VarB.c, (int) Math.min(8192L, 8192 - as0VarB.c));
                    if (i2 == -1) {
                        if (as0VarB.b == as0VarB.c) {
                            hbVar.d = as0VarB.a();
                            cs0.a(as0VarB);
                        }
                        return -1L;
                    }
                    as0VarB.c += i2;
                    long j2 = i2;
                    hbVar.e += j2;
                    return j2;
                } catch (AssertionError e2) {
                    if (wa.l(e2)) {
                        throw new IOException(e2);
                    }
                    throw e2;
                }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 0:
                kv0 kv0Var = (kv0) obj;
                t8 t8Var = (t8) this.f;
                kv0Var.h();
                try {
                    t8Var.close();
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
                ((InputStream) obj).close();
                return;
        }
    }

    public final String toString() {
        switch (this.d) {
            case 0:
                return "AsyncTimeout.source(" + ((t8) this.f) + ')';
            default:
                return "source(" + ((InputStream) this.e) + ')';
        }
    }
}
