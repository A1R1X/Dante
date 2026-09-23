package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ci extends lb {
    public final int n;

    public ci(int i, int i2) {
        super(i);
        this.n = i2;
        if (i2 != 1) {
            if (i >= 1) {
                return;
            }
            s7.c(gg0.b(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + jp0.a(lb.class).b() + " instead").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b3, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object H(java.lang.Object r17, boolean r18) {
        /*
            r16 = this;
            r0 = r16
            r21 r8 = defpackage.r21.a
            int r1 = r0.n
            r9 = 3
            if (r1 != r9) goto L18
            java.lang.Object r0 = super.g(r17)
            boolean r1 = r0 instanceof defpackage.nd
            if (r1 == 0) goto L17
            boolean r1 = r0 instanceof defpackage.md
            if (r1 == 0) goto L16
            goto L17
        L16:
            return r8
        L17:
            return r0
        L18:
            pt r6 = defpackage.nb.d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = defpackage.lb.i
            java.lang.Object r1 = r1.get(r0)
            pd r1 = (defpackage.pd) r1
        L22:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = defpackage.lb.e
            long r2 = r2.getAndIncrement(r0)
            r4 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r4 = r4 & r2
            r7 = 0
            boolean r7 = r0.t(r2, r7)
            int r10 = defpackage.nb.b
            long r11 = (long) r10
            long r2 = r4 / r11
            long r13 = r4 % r11
            int r13 = (int) r13
            long r14 = r1.f
            int r14 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r14 == 0) goto L54
            pd r2 = defpackage.lb.b(r0, r2, r1)
            if (r2 != 0) goto L53
            if (r7 == 0) goto L22
            java.lang.Throwable r0 = r0.q()
            md r1 = new md
            r1.<init>(r0)
            return r1
        L53:
            r1 = r2
        L54:
            r3 = r17
            r2 = r13
            int r13 = defpackage.lb.e(r0, r1, r2, r3, r4, r6, r7)
            if (r13 == 0) goto Lb4
            r3 = 1
            if (r13 == r3) goto Lb3
            r3 = 2
            r14 = 0
            if (r13 == r3) goto L8e
            if (r13 == r9) goto L88
            r2 = 4
            if (r13 == r2) goto L71
            r2 = 5
            if (r13 == r2) goto L6d
            goto L22
        L6d:
            r1.a()
            goto L22
        L71:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = defpackage.lb.f
            long r2 = r2.get(r0)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 >= 0) goto L7e
            r1.a()
        L7e:
            java.lang.Throwable r0 = r0.q()
            md r1 = new md
            r1.<init>(r0)
            return r1
        L88:
            java.lang.String r0 = "unexpected"
            defpackage.s7.q(r0)
            return r14
        L8e:
            if (r7 == 0) goto L9d
            r1.h()
            java.lang.Throwable r0 = r0.q()
            md r1 = new md
            r1.<init>(r0)
            return r1
        L9d:
            boolean r3 = r6 instanceof defpackage.v61
            if (r3 == 0) goto La4
            r14 = r6
            v61 r14 = (defpackage.v61) r14
        La4:
            if (r14 == 0) goto Lab
            int r13 = r2 + r10
            r14.a(r1, r13)
        Lab:
            long r3 = r1.f
            long r3 = r3 * r11
            long r1 = (long) r2
            long r3 = r3 + r1
            r0.m(r3)
        Lb3:
            return r8
        Lb4:
            r1.a()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci.H(java.lang.Object, boolean):java.lang.Object");
    }

    @Override // defpackage.lb, defpackage.es0
    public final Object a(ok okVar, Object obj) throws Throwable {
        if (H(obj, true) instanceof md) {
            throw q();
        }
        return r21.a;
    }

    @Override // defpackage.lb, defpackage.es0
    public final Object g(Object obj) {
        return H(obj, false);
    }

    @Override // defpackage.lb
    public final boolean v() {
        return this.n == 2;
    }
}
