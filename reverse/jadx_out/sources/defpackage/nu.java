package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class nu extends fl implements ao {
    public static final AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(nu.class, Object.class, "_queue");
    public static final AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(nu.class, Object.class, "_delayed");
    public static final AtomicIntegerFieldUpdater k = AtomicIntegerFieldUpdater.newUpdater(nu.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;
    public long f;
    public boolean g;
    public i8 h;

    public final void C() {
        long j2 = this.f - 4294967296L;
        this.f = j2;
        if (j2 <= 0 && this.g) {
            shutdown();
        }
    }

    public final void D(vp vpVar) {
        i8 i8Var = this.h;
        if (i8Var == null) {
            i8Var = new i8();
            this.h = i8Var;
        }
        i8Var.addLast(vpVar);
    }

    public void E(Runnable runnable) {
        if (!F(runnable)) {
            cn.l.E(runnable);
            return;
        }
        Thread threadG = G();
        if (Thread.currentThread() != threadG) {
            LockSupport.unpark(threadG);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x004b, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean F(java.lang.Runnable r7) {
        /*
            r6 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.nu.i
            java.lang.Object r1 = r0.get(r6)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = defpackage.nu.k
            int r2 = r2.get(r6)
            r3 = 0
            if (r2 == 0) goto L10
            return r3
        L10:
            r2 = 1
            if (r1 != 0) goto L22
        L13:
            r1 = 0
            boolean r1 = r0.compareAndSet(r6, r1, r7)
            if (r1 == 0) goto L1b
            goto L62
        L1b:
            java.lang.Object r1 = r0.get(r6)
            if (r1 == 0) goto L13
            goto L0
        L22:
            boolean r4 = r1 instanceof defpackage.y80
            if (r4 == 0) goto L47
            r4 = r1
            y80 r4 = (defpackage.y80) r4
            int r5 = r4.a(r7)
            if (r5 == 0) goto L62
            if (r5 == r2) goto L35
            r0 = 2
            if (r5 == r0) goto L4b
            goto L0
        L35:
            y80 r3 = r4.c()
        L39:
            boolean r2 = r0.compareAndSet(r6, r1, r3)
            if (r2 == 0) goto L40
            goto L0
        L40:
            java.lang.Object r2 = r0.get(r6)
            if (r2 == r1) goto L39
            goto L0
        L47:
            pt r4 = defpackage.z11.c
            if (r1 != r4) goto L4c
        L4b:
            return r3
        L4c:
            y80 r3 = new y80
            r4 = 8
            r3.<init>(r4, r2)
            r4 = r1
            java.lang.Runnable r4 = (java.lang.Runnable) r4
            r3.a(r4)
            r3.a(r7)
        L5c:
            boolean r4 = r0.compareAndSet(r6, r1, r3)
            if (r4 == 0) goto L63
        L62:
            return r2
        L63:
            java.lang.Object r4 = r0.get(r6)
            if (r4 == r1) goto L5c
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu.F(java.lang.Runnable):boolean");
    }

    public abstract Thread G();

    public final void H(boolean z) {
        this.f = (z ? 4294967296L : 1L) + this.f;
        if (z) {
            return;
        }
        this.g = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean I() {
        /*
            r7 = this;
            i8 r0 = r7.h
            r1 = 1
            if (r0 == 0) goto La
            boolean r0 = r0.isEmpty()
            goto Lb
        La:
            r0 = r1
        Lb:
            r2 = 0
            if (r0 != 0) goto Lf
            goto L54
        Lf:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.nu.j
            java.lang.Object r0 = r0.get(r7)
            mu r0 = (defpackage.mu) r0
            if (r0 == 0) goto L27
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = defpackage.lz0.b
            int r0 = r3.get(r0)
            if (r0 != 0) goto L23
            r0 = r1
            goto L24
        L23:
            r0 = r2
        L24:
            if (r0 != 0) goto L27
            goto L54
        L27:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.nu.i
            java.lang.Object r7 = r0.get(r7)
            if (r7 != 0) goto L30
            goto L53
        L30:
            boolean r0 = r7 instanceof defpackage.y80
            if (r0 == 0) goto L4f
            y80 r7 = (defpackage.y80) r7
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.y80.f
            long r3 = r0.get(r7)
            r5 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r5 = r5 & r3
            int r7 = (int) r5
            r5 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r3 = r3 & r5
            r0 = 30
            long r3 = r3 >> r0
            int r0 = (int) r3
            if (r7 != r0) goto L4e
            return r1
        L4e:
            return r2
        L4f:
            pt r0 = defpackage.z11.c
            if (r7 != r0) goto L54
        L53:
            return r1
        L54:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu.I():boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0057, code lost:
    
        r7 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long J() {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu.J():long");
    }

    public final boolean K() {
        i8 i8Var = this.h;
        if (i8Var == null) {
            return false;
        }
        vp vpVar = (vp) (i8Var.isEmpty() ? null : i8Var.removeFirst());
        if (vpVar == null) {
            return false;
        }
        vpVar.run();
        return true;
    }

    public void L(long j2, lu luVar) {
        cn.l.M(j2, luVar);
    }

    public final void M(long j2, lu luVar) {
        int iA;
        Thread threadG;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
        if (k.get(this) != 0) {
            iA = 1;
        } else {
            mu muVar = (mu) atomicReferenceFieldUpdater.get(this);
            if (muVar == null) {
                mu muVar2 = new mu();
                muVar2.c = j2;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, muVar2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                obj.getClass();
                muVar = (mu) obj;
            }
            iA = luVar.a(j2, muVar, this);
        }
        if (iA != 0) {
            if (iA == 1) {
                L(j2, luVar);
                return;
            } else {
                if (iA == 2) {
                    return;
                }
                s7.q("unexpected result");
                return;
            }
        }
        mu muVar3 = (mu) atomicReferenceFieldUpdater.get(this);
        if (muVar3 != null) {
            synchronized (muVar3) {
                lu[] luVarArr = muVar3.a;
                luVar = luVarArr != null ? luVarArr[0] : null;
            }
        }
        if (luVar != luVar || Thread.currentThread() == (threadG = G())) {
            return;
        }
        LockSupport.unpark(threadG);
    }

    @Override // defpackage.ao
    public final void e(long j2, mc mcVar) {
        long j3 = j2 > 0 ? j2 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j2 : 0L;
        if (j3 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            ku kuVar = new ku(this, j3 + jNanoTime, mcVar);
            M(jNanoTime, kuVar);
            mcVar.t(new hc(1, kuVar));
        }
    }

    public void shutdown() {
        lu luVarB;
        kz0.a.set(null);
        k.set(this, 1);
        pt ptVar = z11.c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null) {
                if (!(obj instanceof y80)) {
                    if (obj != ptVar) {
                        y80 y80Var = new y80(8, true);
                        y80Var.a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, y80Var)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((y80) obj).b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, ptVar)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        while (J() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            mu muVar = (mu) j.get(this);
            if (muVar == null) {
                return;
            }
            synchronized (muVar) {
                luVarB = lz0.b.get(muVar) > 0 ? muVar.b(0) : null;
            }
            if (luVarB == null) {
                return;
            } else {
                L(jNanoTime, luVarB);
            }
        }
    }

    @Override // defpackage.fl
    public final void z(bl blVar, Runnable runnable) {
        E(runnable);
    }
}
