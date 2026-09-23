package defpackage;

import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class z10 {
    public final int a;
    public final s10 b;
    public long c;
    public long d;
    public long e;
    public long f;
    public final ArrayDeque g;
    public boolean h;
    public final x10 i;
    public final w10 j;
    public final y10 k;
    public final y10 l;
    public int m;
    public IOException n;

    public z10(int i, s10 s10Var, boolean z, boolean z2, t00 t00Var) {
        s10Var.getClass();
        this.a = i;
        this.b = s10Var;
        this.f = s10Var.t.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.g = arrayDeque;
        this.i = new x10(this, s10Var.s.a(), z2);
        this.j = new w10(this, z);
        this.k = new y10(this);
        this.l = new y10(this);
        if (t00Var == null) {
            if (g()) {
                return;
            }
            s7.q("remotely-initiated streams should have headers");
            throw null;
        }
        if (g()) {
            s7.q("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(t00Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r2 = this;
            byte[] r0 = defpackage.j31.a
            monitor-enter(r2)
            x10 r0 = r2.i     // Catch: java.lang.Throwable -> L18
            boolean r1 = r0.e     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L1c
            boolean r0 = r0.h     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L1c
            w10 r0 = r2.j     // Catch: java.lang.Throwable -> L18
            boolean r1 = r0.d     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L1a
            boolean r0 = r0.f     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L1c
            goto L1a
        L18:
            r0 = move-exception
            goto L35
        L1a:
            r0 = 1
            goto L1d
        L1c:
            r0 = 0
        L1d:
            boolean r1 = r2.h()     // Catch: java.lang.Throwable -> L18
            monitor-exit(r2)
            if (r0 == 0) goto L2b
            r0 = 9
            r1 = 0
            r2.c(r0, r1)
            return
        L2b:
            if (r1 != 0) goto L34
            s10 r0 = r2.b
            int r2 = r2.a
            r0.j(r2)
        L34:
            return
        L35:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z10.a():void");
    }

    public final void b() throws IOException {
        w10 w10Var = this.j;
        if (w10Var.f) {
            s7.x("stream closed");
            return;
        }
        if (w10Var.d) {
            s7.x("stream finished");
            return;
        }
        int i = this.m;
        if (i != 0) {
            IOException iOException = this.n;
            if (iOException != null) {
                throw iOException;
            }
            if (i == 0) {
                throw null;
            }
            throw new lw0(i);
        }
    }

    public final void c(int i, IOException iOException) {
        if (i == 0) {
            throw null;
        }
        if (d(i, iOException)) {
            s10 s10Var = this.b;
            s10Var.getClass();
            s10Var.z.A(this.a, i);
        }
    }

    public final boolean d(int i, IOException iOException) {
        byte[] bArr = j31.a;
        synchronized (this) {
            if (this.m != 0) {
                return false;
            }
            this.m = i;
            this.n = iOException;
            notifyAll();
            if (this.i.e) {
                if (this.j.d) {
                    return false;
                }
            }
            this.b.j(this.a);
            return true;
        }
    }

    public final void e(int i) {
        if (i == 0) {
            throw null;
        }
        if (d(i, null)) {
            this.b.A(this.a, i);
        }
    }

    public final w10 f() {
        synchronized (this) {
            if (!this.h && !g()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.j;
    }

    public final boolean g() {
        boolean z = (this.a & 1) == 1;
        this.b.getClass();
        return true == z;
    }

    public final synchronized boolean h() {
        try {
            if (this.m != 0) {
                return false;
            }
            x10 x10Var = this.i;
            if (x10Var.e || x10Var.h) {
                w10 w10Var = this.j;
                if (w10Var.d || w10Var.f) {
                    if (this.h) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void i(t00 t00Var, boolean z) {
        boolean zH;
        t00Var.getClass();
        byte[] bArr = j31.a;
        synchronized (this) {
            try {
                if (this.h && z) {
                    this.i.getClass();
                } else {
                    this.h = true;
                    this.g.add(t00Var);
                }
                if (z) {
                    this.i.e = true;
                }
                zH = h();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zH) {
            return;
        }
        this.b.j(this.a);
    }
}
