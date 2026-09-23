package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class il implements Executor, Closeable {
    public static final AtomicLongFieldUpdater k = AtomicLongFieldUpdater.newUpdater(il.class, "parkedWorkersStack");
    public static final AtomicLongFieldUpdater l = AtomicLongFieldUpdater.newUpdater(il.class, "controlState");
    public static final AtomicIntegerFieldUpdater m = AtomicIntegerFieldUpdater.newUpdater(il.class, "_isTerminated");
    public static final pt n = new pt("NOT_IN_STACK", 3);
    private volatile int _isTerminated;
    private volatile long controlState;
    public final int d;
    public final int e;
    public final long f;
    public final String g;
    public final c00 h;
    public final c00 i;
    public final wp0 j;
    private volatile long parkedWorkersStack;

    public il(int i, int i2, long j, String str) {
        this.d = i;
        this.e = i2;
        this.f = j;
        this.g = str;
        if (i < 1) {
            s7.c(gg0.b(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            s7.c(c40.j(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            s7.c(gg0.b(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
        }
        this.h = new c00();
        this.i = new c00();
        this.j = new wp0((i + 1) * 2);
        this.controlState = i << 42;
        this._isTerminated = 0;
    }

    public static /* synthetic */ void j(il ilVar, Runnable runnable, int i) {
        ilVar.h(runnable, ry0.g, (i & 4) == 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0083  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() throws java.lang.InterruptedException {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = defpackage.il.m
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof defpackage.hl
            r3 = 0
            if (r1 == 0) goto L17
            hl r0 = (defpackage.hl) r0
            goto L18
        L17:
            r0 = r3
        L18:
            if (r0 == 0) goto L1e
            il r1 = r0.k
            if (r1 == r8) goto L1f
        L1e:
            r0 = r3
        L1f:
            wp0 r1 = r8.j
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = defpackage.il.l     // Catch: java.lang.Throwable -> Lbb
            long r4 = r4.get(r8)     // Catch: java.lang.Throwable -> Lbb
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r4 = (int) r4
            monitor-exit(r1)
            if (r2 > r4) goto L71
            r1 = r2
        L31:
            wp0 r5 = r8.j
            java.lang.Object r5 = r5.b(r1)
            r5.getClass()
            hl r5 = (defpackage.hl) r5
            if (r5 == r0) goto L6c
        L3e:
            boolean r6 = r5.isAlive()
            if (r6 == 0) goto L4d
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r6 = 10000(0x2710, double:4.9407E-320)
            r5.join(r6)
            goto L3e
        L4d:
            ia1 r5 = r5.d
            c00 r6 = r8.i
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = defpackage.ia1.b
            java.lang.Object r7 = r7.getAndSet(r5, r3)
            ny0 r7 = (defpackage.ny0) r7
            if (r7 == 0) goto L61
            r6.a(r7)
        L61:
            ny0 r7 = r5.b()
            if (r7 != 0) goto L68
            goto L6c
        L68:
            r6.a(r7)
            goto L61
        L6c:
            if (r1 == r4) goto L71
            int r1 = r1 + 1
            goto L31
        L71:
            c00 r1 = r8.i
            r1.b()
            c00 r1 = r8.h
            r1.b()
        L7b:
            if (r0 == 0) goto L83
            ny0 r1 = r0.a(r2)
            if (r1 != 0) goto Laa
        L83:
            c00 r1 = r8.h
            java.lang.Object r1 = r1.d()
            ny0 r1 = (defpackage.ny0) r1
            if (r1 != 0) goto Laa
            c00 r1 = r8.i
            java.lang.Object r1 = r1.d()
            ny0 r1 = (defpackage.ny0) r1
            if (r1 != 0) goto Laa
            if (r0 == 0) goto L9d
            r1 = 5
            r0.h(r1)
        L9d:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.il.k
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.il.l
            r0.set(r8, r1)
            return
        Laa:
            r1.run()     // Catch: java.lang.Throwable -> Lae
            goto L7b
        Lae:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L7b
        Lbb:
            r8 = move-exception
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.il.close():void");
    }

    public final int e() {
        synchronized (this.j) {
            try {
                if (m.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = l;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.d) {
                    return 0;
                }
                if (i >= this.e) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.j.b(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                hl hlVar = new hl(this, i3);
                this.j.c(i3, hlVar);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i4 = i2 + 1;
                hlVar.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        j(this, runnable, 6);
    }

    public final void h(Runnable runnable, sb sbVar, boolean z) {
        ny0 oy0Var;
        int i;
        ry0.f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof ny0) {
            oy0Var = (ny0) runnable;
            oy0Var.d = jNanoTime;
            oy0Var.e = sbVar;
        } else {
            oy0Var = new oy0(runnable, jNanoTime, sbVar);
        }
        boolean z2 = false;
        boolean z3 = oy0Var.e.e == 1;
        AtomicLongFieldUpdater atomicLongFieldUpdater = l;
        long jAddAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        hl hlVar = threadCurrentThread instanceof hl ? (hl) threadCurrentThread : null;
        if (hlVar == null || hlVar.k != this) {
            hlVar = null;
        }
        if (hlVar != null && (i = hlVar.f) != 5 && (oy0Var.e.e != 0 || i != 2)) {
            hlVar.j = true;
            ia1 ia1Var = hlVar.d;
            if (z) {
                oy0Var = ia1Var.a(oy0Var);
            } else {
                ia1Var.getClass();
                ny0 ny0Var = (ny0) ia1.b.getAndSet(ia1Var, oy0Var);
                oy0Var = ny0Var == null ? null : ia1Var.a(ny0Var);
            }
        }
        if (oy0Var != null) {
            if (!(oy0Var.e.e == 1 ? this.i.a(oy0Var) : this.h.a(oy0Var))) {
                throw new RejectedExecutionException(gg0.i(new StringBuilder(), this.g, " was terminated"));
            }
        }
        if (z && hlVar != null) {
            z2 = true;
        }
        if (z3) {
            if (z2 || z() || p(jAddAndGet)) {
                return;
            }
            z();
            return;
        }
        if (z2 || z() || p(atomicLongFieldUpdater.get(this))) {
            return;
        }
        z();
    }

    public final void l(hl hlVar, int i, int i2) {
        while (true) {
            long j = k.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object objC = hlVar.c();
                    while (true) {
                        if (objC == n) {
                            i3 = -1;
                            break;
                        }
                        if (objC == null) {
                            i3 = 0;
                            break;
                        }
                        hl hlVar2 = (hl) objC;
                        int iB = hlVar2.b();
                        if (iB != 0) {
                            i3 = iB;
                            break;
                        }
                        objC = hlVar2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                il ilVar = this;
                if (k.compareAndSet(ilVar, j, i3 | j2)) {
                    return;
                } else {
                    this = ilVar;
                }
            }
        }
    }

    public final boolean p(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.d;
        if (i < i2) {
            int iE = e();
            if (iE == 1 && i2 > 1) {
                e();
            }
            if (iE > 0) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        wp0 wp0Var = this.j;
        int iA = wp0Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iA; i6++) {
            hl hlVar = (hl) wp0Var.b(i6);
            if (hlVar != null) {
                ia1 ia1Var = hlVar.d;
                ia1Var.getClass();
                int i7 = ia1.b.get(ia1Var) != null ? (ia1.c.get(ia1Var) - ia1.d.get(ia1Var)) + 1 : ia1.c.get(ia1Var) - ia1.d.get(ia1Var);
                int iU = gg0.u(hlVar.f);
                if (iU == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i7);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iU == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i7);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iU == 2) {
                    i3++;
                } else if (iU == 3) {
                    i4++;
                    if (i7 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i7);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (iU == 4) {
                    i5++;
                }
            }
        }
        long j = l.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.g);
        sb4.append('@');
        sb4.append(ym.s(this));
        sb4.append("[Pool Size {core = ");
        int i8 = this.d;
        sb4.append(i8);
        sb4.append(", max = ");
        sb4.append(this.e);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i);
        sb4.append(", blocking = ");
        sb4.append(i2);
        sb4.append(", parked = ");
        sb4.append(i3);
        sb4.append(", dormant = ");
        sb4.append(i4);
        sb4.append(", terminated = ");
        sb4.append(i5);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.h.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.i.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i8 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }

    public final boolean z() {
        il ilVar;
        pt ptVar;
        int iB;
        while (true) {
            long j = k.get(this);
            hl hlVar = (hl) this.j.b((int) (2097151 & j));
            if (hlVar == null) {
                hlVar = null;
                ilVar = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object objC = hlVar.c();
                while (true) {
                    ptVar = n;
                    if (objC == ptVar) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    hl hlVar2 = (hl) objC;
                    iB = hlVar2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = hlVar2.c();
                    j = j;
                }
                if (iB >= 0) {
                    il ilVar2 = this;
                    boolean zCompareAndSet = k.compareAndSet(ilVar2, j, iB | j2);
                    ilVar = ilVar2;
                    if (zCompareAndSet) {
                        hlVar.g(ptVar);
                    }
                    this = ilVar;
                } else {
                    continue;
                }
            }
            if (hlVar == null) {
                return false;
            }
            if (hl.l.compareAndSet(hlVar, -1, 0)) {
                LockSupport.unpark(hlVar);
                return true;
            }
            this = ilVar;
        }
    }
}
