package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class vp extends ny0 {
    public int f;

    public vp(int i) {
        super(0L, ry0.g);
        this.f = i;
    }

    public abstract void b(Object obj, CancellationException cancellationException);

    public abstract ok d();

    public Throwable g(Object obj) {
        ch chVar = obj instanceof ch ? (ch) obj : null;
        if (chVar != null) {
            return chVar.a;
        }
        return null;
    }

    public final void i(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            wa.b(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        th.getClass();
        jc1.I(d().e(), new ol("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object j();

    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r13 = this;
            r21 r0 = defpackage.r21.a
            sb r1 = r13.e
            ok r2 = r13.d()     // Catch: java.lang.Throwable -> L23
            r2.getClass()     // Catch: java.lang.Throwable -> L23
            tp r2 = (defpackage.tp) r2     // Catch: java.lang.Throwable -> L23
            pk r3 = r2.h     // Catch: java.lang.Throwable -> L23
            java.lang.Object r2 = r2.j     // Catch: java.lang.Throwable -> L23
            bl r4 = r3.e()     // Catch: java.lang.Throwable -> L23
            java.lang.Object r2 = defpackage.nf0.R(r4, r2)     // Catch: java.lang.Throwable -> L23
            pt r5 = defpackage.nf0.r     // Catch: java.lang.Throwable -> L23
            r6 = 0
            if (r2 == r5) goto L26
            l21 r5 = defpackage.sn0.Y(r3, r4, r2)     // Catch: java.lang.Throwable -> L23
            goto L27
        L23:
            r2 = move-exception
            goto La1
        L26:
            r5 = r6
        L27:
            bl r7 = r3.e()     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r8 = r13.j()     // Catch: java.lang.Throwable -> L4a
            java.lang.Throwable r9 = r13.g(r8)     // Catch: java.lang.Throwable -> L4a
            if (r9 != 0) goto L4c
            int r10 = r13.f     // Catch: java.lang.Throwable -> L4a
            r11 = 1
            if (r10 == r11) goto L3f
            r12 = 2
            if (r10 != r12) goto L3e
            goto L3f
        L3e:
            r11 = 0
        L3f:
            if (r11 == 0) goto L4c
            vs r10 = defpackage.vs.h     // Catch: java.lang.Throwable -> L4a
            zk r7 = r7.l(r10)     // Catch: java.lang.Throwable -> L4a
            d50 r7 = (defpackage.d50) r7     // Catch: java.lang.Throwable -> L4a
            goto L4d
        L4a:
            r3 = move-exception
            goto L95
        L4c:
            r7 = r6
        L4d:
            if (r7 == 0) goto L65
            boolean r10 = r7.H()     // Catch: java.lang.Throwable -> L4a
            if (r10 != 0) goto L65
            java.util.concurrent.CancellationException r7 = r7.y()     // Catch: java.lang.Throwable -> L4a
            r13.b(r8, r7)     // Catch: java.lang.Throwable -> L4a
            rq0 r8 = new rq0     // Catch: java.lang.Throwable -> L4a
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L4a
            r3.f(r8)     // Catch: java.lang.Throwable -> L4a
            goto L77
        L65:
            if (r9 == 0) goto L70
            rq0 r7 = new rq0     // Catch: java.lang.Throwable -> L4a
            r7.<init>(r9)     // Catch: java.lang.Throwable -> L4a
            r3.f(r7)     // Catch: java.lang.Throwable -> L4a
            goto L77
        L70:
            java.lang.Object r7 = r13.h(r8)     // Catch: java.lang.Throwable -> L4a
            r3.f(r7)     // Catch: java.lang.Throwable -> L4a
        L77:
            if (r5 == 0) goto L7f
            boolean r3 = r5.V()     // Catch: java.lang.Throwable -> L23
            if (r3 == 0) goto L82
        L7f:
            defpackage.nf0.J(r4, r2)     // Catch: java.lang.Throwable -> L23
        L82:
            r1.getClass()     // Catch: java.lang.Throwable -> L86
            goto L8d
        L86:
            r0 = move-exception
            rq0 r1 = new rq0
            r1.<init>(r0)
            r0 = r1
        L8d:
            java.lang.Throwable r0 = defpackage.sq0.a(r0)
            r13.i(r6, r0)
            goto Lb3
        L95:
            if (r5 == 0) goto L9d
            boolean r5 = r5.V()     // Catch: java.lang.Throwable -> L23
            if (r5 == 0) goto La0
        L9d:
            defpackage.nf0.J(r4, r2)     // Catch: java.lang.Throwable -> L23
        La0:
            throw r3     // Catch: java.lang.Throwable -> L23
        La1:
            r1.getClass()     // Catch: java.lang.Throwable -> La5
            goto Lac
        La5:
            r0 = move-exception
            rq0 r1 = new rq0
            r1.<init>(r0)
            r0 = r1
        Lac:
            java.lang.Throwable r0 = defpackage.sq0.a(r0)
            r13.i(r2, r0)
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp.run():void");
    }

    public Object h(Object obj) {
        return obj;
    }
}
