package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class s10 implements Closeable {
    public static final rs0 C;
    public final n10 A;
    public final LinkedHashSet B;
    public final k10 d;
    public final LinkedHashMap e = new LinkedHashMap();
    public final String f;
    public int g;
    public int h;
    public boolean i;
    public final qy0 j;
    public final py0 k;
    public final py0 l;
    public final py0 m;
    public final vs n;
    public long o;
    public long p;
    public long q;
    public long r;
    public final rs0 s;
    public rs0 t;
    public long u;
    public long v;
    public long w;
    public long x;
    public final Socket y;
    public final a20 z;

    static {
        rs0 rs0Var = new rs0();
        rs0Var.b(7, 65535);
        rs0Var.b(5, 16384);
        C = rs0Var;
    }

    public s10(l5 l5Var) {
        this.d = (k10) l5Var.g;
        String str = (String) l5Var.d;
        if (str == null) {
            a40.H("connectionName");
            throw null;
        }
        this.f = str;
        this.h = 3;
        qy0 qy0Var = (qy0) l5Var.b;
        this.j = qy0Var;
        this.k = qy0Var.e();
        this.l = qy0Var.e();
        this.m = qy0Var.e();
        this.n = vs.m;
        rs0 rs0Var = new rs0();
        rs0Var.b(7, 16777216);
        this.s = rs0Var;
        this.t = C;
        this.x = r0.a();
        Socket socket = (Socket) l5Var.c;
        if (socket == null) {
            a40.H("socket");
            throw null;
        }
        this.y = socket;
        tn0 tn0Var = (tn0) l5Var.f;
        if (tn0Var == null) {
            a40.H("sink");
            throw null;
        }
        this.z = new a20(tn0Var);
        un0 un0Var = (un0) l5Var.e;
        if (un0Var == null) {
            a40.H("source");
            throw null;
        }
        this.A = new n10(this, new v10(un0Var));
        this.B = new LinkedHashSet();
    }

    public final void A(int i, int i2) {
        if (i2 == 0) {
            throw null;
        }
        this.k.c(new m10(this.f + '[' + i + "] writeSynReset", this, i, i2, 2), 0L);
    }

    public final void B(int i, long j) {
        this.k.c(new r10(this.f + '[' + i + "] windowUpdate", this, i, j), 0L);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        e(1, 9, null);
    }

    public final void e(int i, int i2, IOException iOException) throws IOException {
        int i3;
        Object[] array = null;
        if (i == 0 || i2 == 0) {
            throw null;
        }
        byte[] bArr = j31.a;
        try {
            l(i);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (!this.e.isEmpty()) {
                array = this.e.values().toArray(new z10[0]);
                this.e.clear();
            }
        }
        z10[] z10VarArr = (z10[]) array;
        if (z10VarArr != null) {
            for (z10 z10Var : z10VarArr) {
                try {
                    z10Var.c(i2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.z.close();
        } catch (IOException unused3) {
        }
        try {
            this.y.close();
        } catch (IOException unused4) {
        }
        this.k.e();
        this.l.e();
        this.m.e();
    }

    public final void flush() {
        this.z.flush();
    }

    public final synchronized z10 h(int i) {
        return (z10) this.e.get(Integer.valueOf(i));
    }

    public final synchronized z10 j(int i) {
        z10 z10Var;
        z10Var = (z10) this.e.remove(Integer.valueOf(i));
        notifyAll();
        return z10Var;
    }

    public final void l(int i) {
        if (i == 0) {
            throw null;
        }
        synchronized (this.z) {
            synchronized (this) {
                if (this.i) {
                    return;
                }
                this.i = true;
                this.z.l(j31.a, this.g, i);
            }
        }
    }

    public final synchronized void p(long j) {
        long j2 = this.u + j;
        this.u = j2;
        long j3 = j2 - this.v;
        if (j3 >= this.s.a() / 2) {
            B(0, j3);
            this.v += j3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0035, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.z.f);
        r6 = r2;
        r8.w += r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(int r9, boolean r10, defpackage.hb r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            a20 r8 = r8.z
            r8.h(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L68
            monitor-enter(r8)
        L12:
            long r4 = r8.w     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            long r6 = r8.x     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L34
            java.util.LinkedHashMap r2 = r8.e     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            if (r2 == 0) goto L2c
            r8.wait()     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            goto L12
        L2a:
            r9 = move-exception
            goto L66
        L2c:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            throw r9     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
        L34:
            long r6 = r6 - r4
            long r4 = java.lang.Math.min(r12, r6)     // Catch: java.lang.Throwable -> L2a
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L2a
            a20 r4 = r8.z     // Catch: java.lang.Throwable -> L2a
            int r4 = r4.f     // Catch: java.lang.Throwable -> L2a
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L2a
            long r4 = r8.w     // Catch: java.lang.Throwable -> L2a
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L2a
            long r4 = r4 + r6
            r8.w = r4     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r8)
            long r12 = r12 - r6
            a20 r4 = r8.z
            if (r10 == 0) goto L54
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L54
            r5 = 1
            goto L55
        L54:
            r5 = r3
        L55:
            r4.h(r5, r9, r11, r2)
            goto Ld
        L59:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2a
            r9.interrupt()     // Catch: java.lang.Throwable -> L2a
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L2a
            r9.<init>()     // Catch: java.lang.Throwable -> L2a
            throw r9     // Catch: java.lang.Throwable -> L2a
        L66:
            monitor-exit(r8)
            throw r9
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s10.z(int, boolean, hb, long):void");
    }
}
