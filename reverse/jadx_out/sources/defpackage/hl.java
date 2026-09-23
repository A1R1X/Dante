package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class hl extends Thread {
    public static final AtomicIntegerFieldUpdater l = AtomicIntegerFieldUpdater.newUpdater(hl.class, "workerCtl");
    public final ia1 d;
    public final c31 e;
    public int f;
    public long g;
    public long h;
    public int i;
    private volatile int indexInArray;
    public boolean j;
    public final /* synthetic */ il k;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl;

    public hl(il ilVar, int i) {
        this.k = ilVar;
        setDaemon(true);
        this.d = new ia1();
        this.e = new c31(false);
        this.f = 4;
        this.nextParkedWorker = il.n;
        this.i = on0.d.c();
        f(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        r11 = defpackage.ia1.d.get(r9);
        r0 = defpackage.ia1.c.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        if (r11 == r0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        if (defpackage.ia1.e.get(r9) != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        r0 = r0 - 1;
        r1 = r9.c(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        if (r1 == null) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        r7 = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ny0 a(boolean r11) {
        /*
            r10 = this;
            int r0 = r10.f
            il r2 = r10.k
            r7 = 0
            r8 = 1
            ia1 r9 = r10.d
            if (r0 != r8) goto Lc
            goto L85
        Lc:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.il.l
        Le:
            long r3 = r0.get(r2)
            r5 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
            long r5 = r5 & r3
            r1 = 42
            long r5 = r5 >> r1
            int r1 = (int) r5
            if (r1 != 0) goto L74
            r9.getClass()
        L21:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r11 = defpackage.ia1.b
            java.lang.Object r0 = r11.get(r9)
            ny0 r0 = (defpackage.ny0) r0
            if (r0 != 0) goto L2c
            goto L41
        L2c:
            sb r1 = r0.e
            int r1 = r1.e
            if (r1 != r8) goto L41
        L32:
            boolean r1 = r11.compareAndSet(r9, r0, r7)
            if (r1 == 0) goto L3a
            r7 = r0
            goto L61
        L3a:
            java.lang.Object r1 = r11.get(r9)
            if (r1 == r0) goto L32
            goto L21
        L41:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r11 = defpackage.ia1.d
            int r11 = r11.get(r9)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = defpackage.ia1.c
            int r0 = r0.get(r9)
        L4d:
            if (r11 == r0) goto L61
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = defpackage.ia1.e
            int r1 = r1.get(r9)
            if (r1 != 0) goto L58
            goto L61
        L58:
            int r0 = r0 + (-1)
            ny0 r1 = r9.c(r0, r8)
            if (r1 == 0) goto L4d
            r7 = r1
        L61:
            if (r7 != 0) goto L73
            c00 r11 = r2.i
            java.lang.Object r11 = r11.d()
            ny0 r11 = (defpackage.ny0) r11
            if (r11 != 0) goto L72
            ny0 r10 = r10.i(r8)
            return r10
        L72:
            return r11
        L73:
            return r7
        L74:
            r5 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
            long r5 = r3 - r5
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = defpackage.il.l
            boolean r1 = r1.compareAndSet(r2, r3, r5)
            if (r1 == 0) goto Le
            r10.f = r8
        L85:
            if (r11 == 0) goto Lb9
            int r11 = r2.d
            int r11 = r11 * 2
            int r11 = r10.d(r11)
            if (r11 != 0) goto L92
            goto L93
        L92:
            r8 = 0
        L93:
            if (r8 == 0) goto L9c
            ny0 r11 = r10.e()
            if (r11 == 0) goto L9c
            return r11
        L9c:
            r9.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r11 = defpackage.ia1.b
            java.lang.Object r11 = r11.getAndSet(r9, r7)
            ny0 r11 = (defpackage.ny0) r11
            if (r11 != 0) goto Lad
            ny0 r11 = r9.b()
        Lad:
            if (r11 == 0) goto Lb0
            return r11
        Lb0:
            if (r8 != 0) goto Lc0
            ny0 r11 = r10.e()
            if (r11 == 0) goto Lc0
            return r11
        Lb9:
            ny0 r11 = r10.e()
            if (r11 == 0) goto Lc0
            return r11
        Lc0:
            r11 = 3
            ny0 r10 = r10.i(r11)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl.a(boolean):ny0");
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.i;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.i = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i6 & i5 : (Integer.MAX_VALUE & i5) % i;
    }

    public final ny0 e() {
        int iD = d(2);
        il ilVar = this.k;
        c00 c00Var = ilVar.i;
        c00 c00Var2 = ilVar.h;
        if (iD == 0) {
            ny0 ny0Var = (ny0) c00Var2.d();
            return ny0Var != null ? ny0Var : (ny0) c00Var.d();
        }
        ny0 ny0Var2 = (ny0) c00Var.d();
        return ny0Var2 != null ? ny0Var2 : (ny0) c00Var2.d();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.k.g);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(int i) {
        int i2 = this.f;
        boolean z = i2 == 1;
        if (z) {
            il.l.addAndGet(this.k, 4398046511104L);
        }
        if (i2 != i) {
            this.f = i;
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        r7 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a1, code lost:
    
        r7 = -2;
        r5 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ny0 i(int r26) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl.i(int):ny0");
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl.run():void");
    }
}
