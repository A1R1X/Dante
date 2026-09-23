package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class x10 implements nv0 {
    public final long d;
    public boolean e;
    public final hb f = new hb();
    public final hb g = new hb();
    public boolean h;
    public final /* synthetic */ z10 i;

    public x10(z10 z10Var, long j, boolean z) {
        this.i = z10Var;
        this.d = j;
        this.e = z;
    }

    @Override // defpackage.nv0
    public final qz0 a() {
        return this.i.k;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0032 A[Catch: all -> 0x0027, TryCatch #1 {all -> 0x0027, blocks: (B:6:0x000b, B:8:0x000e, B:11:0x0012, B:13:0x0016, B:15:0x001a, B:16:0x001c, B:18:0x001f, B:20:0x0022, B:24:0x002a, B:27:0x002d, B:28:0x002e, B:30:0x0032, B:32:0x003f, B:34:0x0053, B:36:0x0062, B:37:0x006e, B:40:0x0074, B:43:0x007a, B:44:0x0086, B:57:0x009c, B:58:0x00a3, B:61:0x00a6, B:7:0x000c, B:17:0x001d), top: B:68:0x000b, outer: #2, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x009c A[SYNTHETIC] */
    @Override // defpackage.nv0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long b(long r12, defpackage.hb r14) throws java.lang.Throwable {
        /*
            r11 = this;
            r14.getClass()
        L3:
            z10 r12 = r11.i
            monitor-enter(r12)
            y10 r13 = r12.k     // Catch: java.lang.Throwable -> L9a
            r13.h()     // Catch: java.lang.Throwable -> L9a
            monitor-enter(r12)     // Catch: java.lang.Throwable -> L27
            int r13 = r12.m     // Catch: java.lang.Throwable -> La4
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L27
            r0 = 0
            if (r13 == 0) goto L2e
            boolean r13 = r11.e     // Catch: java.lang.Throwable -> L27
            if (r13 != 0) goto L2e
            java.io.IOException r13 = r12.n     // Catch: java.lang.Throwable -> L27
            if (r13 != 0) goto L25
            lw0 r13 = new lw0     // Catch: java.lang.Throwable -> L27
            monitor-enter(r12)     // Catch: java.lang.Throwable -> L27
            int r1 = r12.m     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L27
            if (r1 == 0) goto L2a
            r13.<init>(r1)     // Catch: java.lang.Throwable -> L27
        L25:
            r0 = r13
            goto L2e
        L27:
            r11 = move-exception
            goto La7
        L2a:
            throw r0     // Catch: java.lang.Throwable -> L27
        L2b:
            r11 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L2b
            throw r11     // Catch: java.lang.Throwable -> L27
        L2e:
            boolean r13 = r11.h     // Catch: java.lang.Throwable -> L27
            if (r13 != 0) goto L9c
            hb r13 = r11.g     // Catch: java.lang.Throwable -> L27
            long r1 = r13.e     // Catch: java.lang.Throwable -> L27
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r4 = -1
            r6 = 0
            if (r3 <= 0) goto L6e
            r7 = 8192(0x2000, double:4.0474E-320)
            long r1 = java.lang.Math.min(r7, r1)     // Catch: java.lang.Throwable -> L27
            long r1 = r13.b(r1, r14)     // Catch: java.lang.Throwable -> L27
            long r7 = r12.c     // Catch: java.lang.Throwable -> L27
            long r7 = r7 + r1
            r12.c = r7     // Catch: java.lang.Throwable -> L27
            long r9 = r12.d     // Catch: java.lang.Throwable -> L27
            long r7 = r7 - r9
            if (r0 != 0) goto L87
            s10 r13 = r12.b     // Catch: java.lang.Throwable -> L27
            rs0 r13 = r13.s     // Catch: java.lang.Throwable -> L27
            int r13 = r13.a()     // Catch: java.lang.Throwable -> L27
            int r13 = r13 / 2
            long r9 = (long) r13     // Catch: java.lang.Throwable -> L27
            int r13 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r13 < 0) goto L87
            s10 r13 = r12.b     // Catch: java.lang.Throwable -> L27
            int r3 = r12.a     // Catch: java.lang.Throwable -> L27
            r13.B(r3, r7)     // Catch: java.lang.Throwable -> L27
            long r7 = r12.c     // Catch: java.lang.Throwable -> L27
            r12.d = r7     // Catch: java.lang.Throwable -> L27
            goto L87
        L6e:
            boolean r13 = r11.e     // Catch: java.lang.Throwable -> L27
            if (r13 != 0) goto L78
            if (r0 != 0) goto L78
            r12.wait()     // Catch: java.lang.Throwable -> L27 java.lang.InterruptedException -> L7a
            r6 = 1
        L78:
            r1 = r4
            goto L87
        L7a:
            java.lang.Thread r11 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L27
            r11.interrupt()     // Catch: java.lang.Throwable -> L27
            java.io.InterruptedIOException r11 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L27
            r11.<init>()     // Catch: java.lang.Throwable -> L27
            throw r11     // Catch: java.lang.Throwable -> L27
        L87:
            y10 r13 = r12.k     // Catch: java.lang.Throwable -> L9a
            r13.k()     // Catch: java.lang.Throwable -> L9a
            monitor-exit(r12)
            if (r6 == 0) goto L91
            goto L3
        L91:
            int r11 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r11 == 0) goto L96
            return r1
        L96:
            if (r0 != 0) goto L99
            return r4
        L99:
            throw r0
        L9a:
            r11 = move-exception
            goto Lad
        L9c:
            java.io.IOException r11 = new java.io.IOException     // Catch: java.lang.Throwable -> L27
            java.lang.String r13 = "stream closed"
            r11.<init>(r13)     // Catch: java.lang.Throwable -> L27
            throw r11     // Catch: java.lang.Throwable -> L27
        La4:
            r11 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> La4
            throw r11     // Catch: java.lang.Throwable -> L27
        La7:
            y10 r13 = r12.k     // Catch: java.lang.Throwable -> L9a
            r13.k()     // Catch: java.lang.Throwable -> L9a
            throw r11     // Catch: java.lang.Throwable -> L9a
        Lad:
            monitor-exit(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x10.b(long, hb):long");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        z10 z10Var = this.i;
        synchronized (z10Var) {
            this.h = true;
            hb hbVar = this.g;
            j = hbVar.e;
            hbVar.skip(j);
            z10Var.notifyAll();
        }
        if (j > 0) {
            z10 z10Var2 = this.i;
            byte[] bArr = j31.a;
            z10Var2.b.p(j);
        }
        this.i.a();
    }
}
