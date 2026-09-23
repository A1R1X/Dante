package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class lb implements jd {
    public static final AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(lb.class, "sendersAndCloseStatus");
    public static final AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(lb.class, "receivers");
    public static final AtomicLongFieldUpdater g = AtomicLongFieldUpdater.newUpdater(lb.class, "bufferEnd");
    public static final AtomicLongFieldUpdater h = AtomicLongFieldUpdater.newUpdater(lb.class, "completedExpandBuffersAndPauseFlag");
    public static final AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(lb.class, Object.class, "sendSegment");
    public static final AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(lb.class, Object.class, "receiveSegment");
    public static final AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(lb.class, Object.class, "bufferEndSegment");
    public static final AtomicReferenceFieldUpdater l = AtomicReferenceFieldUpdater.newUpdater(lb.class, Object.class, "_closeCause");
    public static final AtomicReferenceFieldUpdater m = AtomicReferenceFieldUpdater.newUpdater(lb.class, Object.class, "closeHandler");
    private volatile Object _closeCause;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;
    public final int d;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    public lb(int i2) {
        this.d = i2;
        if (i2 < 0) {
            s7.c(gg0.b(i2, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        pd pdVar = nb.a;
        this.bufferEnd = i2 != 0 ? i2 != Integer.MAX_VALUE ? i2 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag = g.get(this);
        pd pdVar2 = new pd(0L, null, this, 3);
        this.sendSegment = pdVar2;
        this.receiveSegment = pdVar2;
        if (w()) {
            pdVar2 = nb.a;
            pdVar2.getClass();
        }
        this.bufferEndSegment = pdVar2;
        this._closeCause = nb.s;
    }

    public static boolean D(Object obj) {
        if (obj instanceof mc) {
            return nb.a((mc) obj, r21.a, null);
        }
        s7.t(obj, "Unexpected waiter: ");
        return false;
    }

    public static final pd b(lb lbVar, long j2, pd pdVar) {
        Object objY;
        lb lbVar2;
        pd pdVar2 = nb.a;
        mb mbVar = mb.l;
        loop0: while (true) {
            objY = jc1.y(j2, pdVar);
            if (!c.A(objY)) {
                bs0 bs0VarV = c.v(objY);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
                    bs0 bs0Var = (bs0) atomicReferenceFieldUpdater.get(lbVar);
                    if (bs0Var.f >= bs0VarV.f) {
                        break loop0;
                    }
                    if (!bs0VarV.i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(lbVar, bs0Var, bs0VarV)) {
                        if (atomicReferenceFieldUpdater.get(lbVar) != bs0Var) {
                            if (bs0VarV.e()) {
                                bs0VarV.d();
                            }
                        }
                    }
                    if (bs0Var.e()) {
                        bs0Var.d();
                    }
                }
            } else {
                break;
            }
        }
        boolean zA = c.A(objY);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f;
        if (zA) {
            lbVar.u();
            if (pdVar.f * nb.b < atomicLongFieldUpdater.get(lbVar)) {
                pdVar.a();
                return null;
            }
        } else {
            pd pdVar3 = (pd) c.v(objY);
            long j3 = pdVar3.f;
            if (j3 <= j2) {
                return pdVar3;
            }
            long j4 = nb.b * j3;
            while (true) {
                long j5 = e.get(lbVar);
                long j6 = 1152921504606846975L & j5;
                if (j6 >= j4) {
                    lbVar2 = lbVar;
                    break;
                }
                lbVar2 = lbVar;
                if (e.compareAndSet(lbVar2, j5, (((int) (j5 >> 60)) << 60) + j6)) {
                    break;
                }
                lbVar = lbVar2;
            }
            if (j3 * nb.b < atomicLongFieldUpdater.get(lbVar2)) {
                pdVar3.a();
            }
        }
        return null;
    }

    public static final void c(lb lbVar, Object obj, mc mcVar) {
        mcVar.f(new rq0(lbVar.q()));
    }

    public static final int e(lb lbVar, pd pdVar, int i2, Object obj, long j2, Object obj2, boolean z) {
        pdVar.m(i2, obj);
        if (z) {
            return lbVar.F(pdVar, i2, obj, j2, obj2, z);
        }
        Object objK = pdVar.k(i2);
        if (objK == null) {
            if (lbVar.f(j2)) {
                if (pdVar.j(null, i2, nb.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (pdVar.j(null, i2, obj2)) {
                    return 2;
                }
            }
        } else if (objK instanceof v61) {
            pdVar.m(i2, null);
            if (lbVar.C(objK, obj)) {
                pdVar.n(i2, nb.i);
                return 0;
            }
            pt ptVar = nb.k;
            if (pdVar.i.getAndSet((i2 * 2) + 1, ptVar) == ptVar) {
                return 5;
            }
            pdVar.l(i2, true);
            return 5;
        }
        return lbVar.F(pdVar, i2, obj, j2, obj2, z);
    }

    public static void s(lb lbVar) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = h;
        if ((atomicLongFieldUpdater.addAndGet(lbVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(lbVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object z(defpackage.lb r13, defpackage.pk r14) {
        /*
            boolean r0 = r14 instanceof defpackage.jb
            if (r0 == 0) goto L14
            r0 = r14
            jb r0 = (defpackage.jb) r0
            int r1 = r0.i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.i = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            jb r0 = new jb
            r0.<init>(r13, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.g
            int r0 = r6.i
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L32
            if (r0 != r2) goto L2c
            defpackage.z11.R(r14)
            od r14 = (defpackage.od) r14
            java.lang.Object r13 = r14.a
            return r13
        L2c:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.s7.q(r13)
            return r1
        L32:
            defpackage.z11.R(r14)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = defpackage.lb.j
            java.lang.Object r14 = r14.get(r13)
            pd r14 = (defpackage.pd) r14
        L3d:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.lb.e
            long r3 = r0.get(r13)
            boolean r0 = r13.t(r3, r2)
            if (r0 == 0) goto L53
            java.lang.Throwable r13 = r13.p()
            md r14 = new md
            r14.<init>(r13)
            return r14
        L53:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.lb.f
            long r4 = r0.getAndIncrement(r13)
            int r0 = defpackage.nb.b
            long r7 = (long) r0
            long r9 = r4 / r7
            long r7 = r4 % r7
            int r3 = (int) r7
            long r7 = r14.f
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 == 0) goto L70
            pd r0 = r13.o(r9, r14)
            if (r0 != 0) goto L6e
            goto L3d
        L6e:
            r8 = r0
            goto L71
        L70:
            r8 = r14
        L71:
            r12 = 0
            r7 = r13
            r9 = r3
            r10 = r4
            java.lang.Object r13 = r7.E(r8, r9, r10, r12)
            pt r14 = defpackage.nb.m
            if (r13 == r14) goto La5
            pt r14 = defpackage.nb.o
            if (r13 != r14) goto L8f
            long r13 = r7.r()
            int r13 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r13 >= 0) goto L8c
            r8.a()
        L8c:
            r13 = r7
            r14 = r8
            goto L3d
        L8f:
            pt r14 = defpackage.nb.n
            if (r13 != r14) goto La1
            r6.i = r2
            r1 = r7
            r2 = r8
            java.lang.Object r13 = r1.A(r2, r3, r4, r6)
            kl r14 = defpackage.kl.d
            if (r13 != r14) goto La0
            return r14
        La0:
            return r13
        La1:
            r8.a()
            return r13
        La5:
            java.lang.String r13 = "unexpected"
            defpackage.s7.q(r13)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb.z(lb, pk):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object A(defpackage.pd r11, int r12, long r13, defpackage.pk r15) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb.A(pd, int, long, pk):java.lang.Object");
    }

    public final void B(v61 v61Var, boolean z) {
        Throwable thQ;
        if (v61Var instanceof mc) {
            ok okVar = (ok) v61Var;
            if (z) {
                thQ = p();
                if (thQ == null) {
                    thQ = new xf("Channel was closed");
                }
            } else {
                thQ = q();
            }
            okVar.f(new rq0(thQ));
            return;
        }
        if (v61Var instanceof do0) {
            ((do0) v61Var).d.f(new od(new md(p())));
            return;
        }
        if (!(v61Var instanceof ib)) {
            s7.t(v61Var, "Unexpected waiter: ");
            return;
        }
        ib ibVar = (ib) v61Var;
        mc mcVar = ibVar.e;
        mcVar.getClass();
        ibVar.e = null;
        ibVar.d = nb.l;
        Throwable thP = ibVar.f.p();
        if (thP == null) {
            mcVar.f(Boolean.FALSE);
        } else {
            mcVar.f(new rq0(thP));
        }
    }

    public final boolean C(Object obj, Object obj2) {
        if (obj instanceof do0) {
            return nb.a(((do0) obj).d, new od(obj2), null);
        }
        if (!(obj instanceof ib)) {
            if (obj instanceof mc) {
                return nb.a((mc) obj, obj2, null);
            }
            s7.t(obj, "Unexpected receiver type: ");
            return false;
        }
        ib ibVar = (ib) obj;
        mc mcVar = ibVar.e;
        mcVar.getClass();
        ibVar.e = null;
        ibVar.d = obj2;
        return nb.a(mcVar, Boolean.TRUE, null);
    }

    public final Object E(pd pdVar, int i2, long j2, Object obj) {
        Object objK = pdVar.k(i2);
        AtomicReferenceArray atomicReferenceArray = pdVar.i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = e;
        if (objK == null) {
            if (j2 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return nb.n;
                }
                if (pdVar.j(objK, i2, obj)) {
                    n();
                    return nb.m;
                }
            }
        } else if (objK == nb.d && pdVar.j(objK, i2, nb.i)) {
            n();
            Object obj2 = atomicReferenceArray.get(i2 * 2);
            pdVar.m(i2, null);
            return obj2;
        }
        while (true) {
            Object objK2 = pdVar.k(i2);
            if (objK2 == null || objK2 == nb.e) {
                if (j2 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (pdVar.j(objK2, i2, nb.h)) {
                        n();
                        return nb.o;
                    }
                } else {
                    if (obj == null) {
                        return nb.n;
                    }
                    if (pdVar.j(objK2, i2, obj)) {
                        n();
                        return nb.m;
                    }
                }
            } else if (objK2 != nb.d) {
                pt ptVar = nb.j;
                if (objK2 == ptVar) {
                    return nb.o;
                }
                if (objK2 == nb.h) {
                    return nb.o;
                }
                if (objK2 == nb.l) {
                    n();
                    return nb.o;
                }
                if (objK2 != nb.g && pdVar.j(objK2, i2, nb.f)) {
                    boolean z = objK2 instanceof w61;
                    if (z) {
                        objK2 = ((w61) objK2).a;
                    }
                    if (D(objK2)) {
                        pdVar.n(i2, nb.i);
                        n();
                        Object obj3 = atomicReferenceArray.get(i2 * 2);
                        pdVar.m(i2, null);
                        return obj3;
                    }
                    pdVar.n(i2, ptVar);
                    pdVar.h();
                    if (z) {
                        n();
                    }
                    return nb.o;
                }
            } else if (pdVar.j(objK2, i2, nb.i)) {
                n();
                Object obj4 = atomicReferenceArray.get(i2 * 2);
                pdVar.m(i2, null);
                return obj4;
            }
        }
    }

    public final int F(pd pdVar, int i2, Object obj, long j2, Object obj2, boolean z) {
        while (true) {
            Object objK = pdVar.k(i2);
            if (objK == null) {
                if (!f(j2) || z) {
                    if (z) {
                        if (pdVar.j(null, i2, nb.j)) {
                            pdVar.h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (pdVar.j(null, i2, obj2)) {
                            return 2;
                        }
                    }
                } else if (pdVar.j(null, i2, nb.d)) {
                    break;
                }
            } else {
                if (objK != nb.e) {
                    pt ptVar = nb.k;
                    if (objK == ptVar) {
                        pdVar.m(i2, null);
                        return 5;
                    }
                    if (objK == nb.h) {
                        pdVar.m(i2, null);
                        return 5;
                    }
                    if (objK == nb.l) {
                        pdVar.m(i2, null);
                        u();
                        return 4;
                    }
                    pdVar.m(i2, null);
                    if (objK instanceof w61) {
                        objK = ((w61) objK).a;
                    }
                    if (C(objK, obj)) {
                        pdVar.n(i2, nb.i);
                        return 0;
                    }
                    if (pdVar.i.getAndSet((i2 * 2) + 1, ptVar) != ptVar) {
                        pdVar.l(i2, true);
                    }
                    return 5;
                }
                if (pdVar.j(objK, i2, nb.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void G(long j2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        lb lbVar = this;
        if (lbVar.w()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = g;
            if (atomicLongFieldUpdater.get(lbVar) > j2) {
                break;
            } else {
                lbVar = this;
            }
        }
        int i2 = nb.c;
        int i3 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = h;
            if (i3 < i2) {
                long j3 = atomicLongFieldUpdater.get(lbVar);
                if (j3 == (4611686018427387903L & atomicLongFieldUpdater2.get(lbVar)) && j3 == atomicLongFieldUpdater.get(lbVar)) {
                    return;
                } else {
                    i3++;
                }
            } else {
                while (true) {
                    long j4 = atomicLongFieldUpdater2.get(lbVar);
                    if (atomicLongFieldUpdater2.compareAndSet(lbVar, j4, (j4 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        lbVar = this;
                    }
                }
                while (true) {
                    long j5 = atomicLongFieldUpdater.get(lbVar);
                    long j6 = atomicLongFieldUpdater2.get(lbVar);
                    long j7 = j6 & 4611686018427387903L;
                    boolean z = (j6 & 4611686018427387904L) != 0;
                    if (j5 == j7 && j5 == atomicLongFieldUpdater.get(lbVar)) {
                        break;
                    }
                    if (z) {
                        lbVar = this;
                    } else {
                        lbVar = this;
                        atomicLongFieldUpdater2.compareAndSet(lbVar, j6, 4611686018427387904L + j7);
                    }
                }
                while (true) {
                    long j8 = atomicLongFieldUpdater2.get(lbVar);
                    if (atomicLongFieldUpdater2.compareAndSet(lbVar, j8, j8 & 4611686018427387903L)) {
                        return;
                    } else {
                        lbVar = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0144 A[RETURN] */
    @Override // defpackage.es0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(defpackage.ok r24, java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb.a(ok, java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.jd
    public final Object d() {
        pd pdVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f;
        long j2 = atomicLongFieldUpdater.get(this);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = e;
        long j3 = atomicLongFieldUpdater2.get(this);
        if (t(j3, true)) {
            return new md(p());
        }
        long j4 = j3 & 1152921504606846975L;
        nd ndVar = od.b;
        if (j2 >= j4) {
            return ndVar;
        }
        Object obj = nb.k;
        pd pdVar2 = (pd) j.get(this);
        while (!this.t(atomicLongFieldUpdater2.get(this), true)) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j5 = nb.b;
            long j6 = andIncrement / j5;
            int i2 = (int) (andIncrement % j5);
            if (pdVar2.f != j6) {
                pd pdVarO = this.o(j6, pdVar2);
                if (pdVarO == null) {
                    continue;
                } else {
                    pdVar = pdVarO;
                }
            } else {
                pdVar = pdVar2;
            }
            lb lbVar = this;
            Object objE = lbVar.E(pdVar, i2, andIncrement, obj);
            pdVar2 = pdVar;
            if (objE == nb.m) {
                v61 v61Var = obj instanceof v61 ? (v61) obj : null;
                if (v61Var != null) {
                    v61Var.a(pdVar2, i2);
                }
                lbVar.G(andIncrement);
                pdVar2.h();
                return ndVar;
            }
            if (objE != nb.o) {
                if (objE != nb.n) {
                    pdVar2.a();
                    return objE;
                }
                s7.q("unexpected");
                return null;
            }
            if (andIncrement < lbVar.r()) {
                pdVar2.a();
            }
            this = lbVar;
        }
        return new md(this.p());
    }

    public final boolean f(long j2) {
        return j2 < g.get(this) || j2 < f.get(this) + ((long) this.d);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bc A[SYNTHETIC] */
    @Override // defpackage.es0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g(java.lang.Object r16) {
        /*
            r15 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = defpackage.lb.e
            long r1 = r8.get(r15)
            r9 = 0
            boolean r3 = r15.t(r1, r9)
            r10 = 1
            r11 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            if (r3 == 0) goto L15
            r1 = r9
            goto L1b
        L15:
            long r1 = r1 & r11
            boolean r1 = r15.f(r1)
            r1 = r1 ^ r10
        L1b:
            nd r13 = defpackage.od.b
            if (r1 == 0) goto L20
            return r13
        L20:
            pt r6 = defpackage.nb.j
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = defpackage.lb.i
            java.lang.Object r1 = r1.get(r15)
            pd r1 = (defpackage.pd) r1
        L2a:
            long r2 = r8.getAndIncrement(r15)
            long r4 = r2 & r11
            boolean r7 = r15.t(r2, r9)
            int r14 = defpackage.nb.b
            long r2 = (long) r14
            long r11 = r4 / r2
            long r2 = r4 % r2
            int r2 = (int) r2
            long r9 = r1.f
            int r3 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r3 == 0) goto L5d
            pd r3 = b(r15, r11, r1)
            if (r3 != 0) goto L5c
            if (r7 == 0) goto L54
            java.lang.Throwable r0 = r15.q()
            md r1 = new md
            r1.<init>(r0)
            return r1
        L54:
            r9 = 0
            r10 = 1
        L56:
            r11 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            goto L2a
        L5c:
            r1 = r3
        L5d:
            r0 = r15
            r3 = r16
            int r9 = e(r0, r1, r2, r3, r4, r6, r7)
            r21 r3 = defpackage.r21.a
            if (r9 == 0) goto Lbc
            r10 = 1
            if (r9 == r10) goto Lbb
            r3 = 2
            r11 = 0
            if (r9 == r3) goto L9b
            r2 = 3
            if (r9 == r2) goto L95
            r2 = 4
            if (r9 == r2) goto L7e
            r2 = 5
            if (r9 == r2) goto L79
            goto L7c
        L79:
            r1.a()
        L7c:
            r9 = 0
            goto L56
        L7e:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = defpackage.lb.f
            long r2 = r2.get(r15)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 >= 0) goto L8b
            r1.a()
        L8b:
            java.lang.Throwable r0 = r15.q()
            md r1 = new md
            r1.<init>(r0)
            return r1
        L95:
            java.lang.String r0 = "unexpected"
            defpackage.s7.q(r0)
            return r11
        L9b:
            if (r7 == 0) goto Laa
            r1.h()
            java.lang.Throwable r0 = r15.q()
            md r1 = new md
            r1.<init>(r0)
            return r1
        Laa:
            boolean r0 = r6 instanceof defpackage.v61
            if (r0 == 0) goto Lb1
            r11 = r6
            v61 r11 = (defpackage.v61) r11
        Lb1:
            if (r11 == 0) goto Lb7
            int r2 = r2 + r14
            r11.a(r1, r2)
        Lb7:
            r1.h()
            return r13
        Lbb:
            return r3
        Lbc:
            r1.a()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb.g(java.lang.Object):java.lang.Object");
    }

    public final boolean h(Throwable th) {
        return j(th, false);
    }

    @Override // defpackage.jd
    public final void i(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        j(cancellationException, true);
    }

    @Override // defpackage.jd
    public final ib iterator() {
        return new ib(this);
    }

    public final boolean j(Throwable th, boolean z) {
        lb lbVar;
        boolean z2;
        long j2;
        long j3;
        Object obj;
        long j4;
        AtomicLongFieldUpdater atomicLongFieldUpdater = e;
        if (z) {
            while (true) {
                long j5 = atomicLongFieldUpdater.get(this);
                if (((int) (j5 >> 60)) != 0) {
                    break;
                }
                pd pdVar = nb.a;
                lbVar = this;
                if (atomicLongFieldUpdater.compareAndSet(lbVar, j5, (j5 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                this = lbVar;
            }
        } else {
            lbVar = this;
        }
        pt ptVar = nb.s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l;
            if (atomicReferenceFieldUpdater.compareAndSet(lbVar, ptVar, th)) {
                z2 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(lbVar) != ptVar) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                j4 = atomicLongFieldUpdater.get(lbVar);
            } while (!atomicLongFieldUpdater.compareAndSet(lbVar, j4, 3458764513820540928L + (j4 & 1152921504606846975L)));
        } else {
            do {
                j2 = atomicLongFieldUpdater.get(lbVar);
                int i2 = (int) (j2 >> 60);
                if (i2 == 0) {
                    j3 = (j2 & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i2 != 1) {
                        break;
                    }
                    j3 = (j2 & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(lbVar, j2, j3));
        }
        lbVar.u();
        if (z2) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = m;
                obj = atomicReferenceFieldUpdater2.get(lbVar);
                pt ptVar2 = obj == null ? nb.q : nb.r;
                while (!atomicReferenceFieldUpdater2.compareAndSet(lbVar, obj, ptVar2)) {
                    if (atomicReferenceFieldUpdater2.get(lbVar) != obj) {
                        break;
                    }
                }
            }
            if (obj != null) {
                z11.c(1, obj);
                ((cz) obj).h(lbVar.p());
                return z2;
            }
        }
        return z2;
    }

    @Override // defpackage.jd
    public final Object k(vg vgVar) {
        return z(this, vgVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x008d, code lost:
    
        r1 = (defpackage.pd) ((defpackage.th) defpackage.th.e.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.pd l(long r13) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb.l(long):pd");
    }

    public final void m(long j2) {
        pd pdVar = (pd) j.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j3 = atomicLongFieldUpdater.get(this);
            if (j2 < Math.max(this.d + j3, g.get(this))) {
                return;
            }
            lb lbVar = this;
            if (atomicLongFieldUpdater.compareAndSet(lbVar, j3, 1 + j3)) {
                long j4 = nb.b;
                long j5 = j3 / j4;
                int i2 = (int) (j3 % j4);
                if (pdVar.f != j5) {
                    pd pdVarO = lbVar.o(j5, pdVar);
                    if (pdVarO != null) {
                        pdVar = pdVarO;
                    }
                }
                pd pdVar2 = pdVar;
                if (lbVar.E(pdVar2, i2, j3, null) != nb.o || j3 < lbVar.r()) {
                    pdVar2.a();
                }
                this = lbVar;
                pdVar = pdVar2;
            }
            this = lbVar;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x017b, code lost:
    
        s(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x017e, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n() {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb.n():void");
    }

    public final pd o(long j2, pd pdVar) {
        Object objY;
        lb lbVar;
        pd pdVar2 = nb.a;
        mb mbVar = mb.l;
        loop0: while (true) {
            objY = jc1.y(j2, pdVar);
            if (!c.A(objY)) {
                bs0 bs0VarV = c.v(objY);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
                    bs0 bs0Var = (bs0) atomicReferenceFieldUpdater.get(this);
                    if (bs0Var.f >= bs0VarV.f) {
                        break loop0;
                    }
                    if (!bs0VarV.i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, bs0Var, bs0VarV)) {
                        if (atomicReferenceFieldUpdater.get(this) != bs0Var) {
                            if (bs0VarV.e()) {
                                bs0VarV.d();
                            }
                        }
                    }
                    if (bs0Var.e()) {
                        bs0Var.d();
                    }
                }
            } else {
                break;
            }
        }
        if (c.A(objY)) {
            u();
            if (pdVar.f * nb.b < r()) {
                pdVar.a();
                return null;
            }
        } else {
            pd pdVar3 = (pd) c.v(objY);
            long j3 = pdVar3.f;
            if (!w() && j2 <= g.get(this) / nb.b) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = k;
                    bs0 bs0Var2 = (bs0) atomicReferenceFieldUpdater2.get(this);
                    if (bs0Var2.f >= j3 || !pdVar3.i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, bs0Var2, pdVar3)) {
                        if (atomicReferenceFieldUpdater2.get(this) != bs0Var2) {
                            if (pdVar3.e()) {
                                pdVar3.d();
                            }
                        }
                    }
                    if (bs0Var2.e()) {
                        bs0Var2.d();
                    }
                }
            }
            if (j3 <= j2) {
                return pdVar3;
            }
            long j4 = j3 * nb.b;
            while (true) {
                long j5 = f.get(this);
                if (j5 >= j4) {
                    lbVar = this;
                    break;
                }
                lbVar = this;
                if (f.compareAndSet(lbVar, j5, j4)) {
                    break;
                }
                this = lbVar;
            }
            if (j3 * nb.b < lbVar.r()) {
                pdVar3.a();
            }
        }
        return null;
    }

    public final Throwable p() {
        return (Throwable) l.get(this);
    }

    public final Throwable q() {
        Throwable thP = p();
        return thP == null ? new yf("Channel was closed") : thP;
    }

    public final long r() {
        return e.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a2, code lost:
    
        r0 = (defpackage.pd) ((defpackage.th) defpackage.th.e.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean t(long r14, boolean r16) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb.t(long, boolean):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x01a2, code lost:
    
        r3 = (defpackage.pd) r3.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01a9, code lost:
    
        if (r3 != null) goto L89;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb.toString():java.lang.String");
    }

    public final boolean u() {
        return t(e.get(this), false);
    }

    public boolean v() {
        return false;
    }

    public final boolean w() {
        long j2 = g.get(this);
        return j2 == 0 || j2 == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x(long r5, defpackage.pd r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.f
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            th r0 = r7.b()
            pd r0 = (defpackage.pd) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.c()
            if (r5 == 0) goto L22
            th r5 = r7.b()
            pd r5 = (defpackage.pd) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = defpackage.lb.k
            java.lang.Object r6 = r5.get(r4)
            bs0 r6 = (defpackage.bs0) r6
            long r0 = r6.f
            long r2 = r7.f
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r7.i()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = r5.compareAndSet(r4, r6, r7)
            if (r0 == 0) goto L4a
            boolean r4 = r6.e()
            if (r4 == 0) goto L49
            r6.d()
        L49:
            return
        L4a:
            java.lang.Object r0 = r5.get(r4)
            if (r0 == r6) goto L3a
            boolean r5 = r7.e()
            if (r5 == 0) goto L22
            r7.d()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb.x(long, pd):void");
    }

    public final Object y(ok okVar, Object obj) {
        mc mcVar = new mc(1, wa.k(okVar));
        mcVar.r();
        mcVar.f(new rq0(q()));
        Object objQ = mcVar.q();
        return objQ == kl.d ? objQ : r21.a;
    }
}
