package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ld extends kd {
    public final gw d;

    public ld(gw gwVar, bl blVar, int i, int i2) {
        super(blVar, i, i2);
        this.d = gwVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    @Override // defpackage.kd, defpackage.yv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.aw r7, defpackage.pk r8) throws java.lang.Throwable {
        /*
            r6 = this;
            int r0 = r6.b
            r1 = -3
            kl r2 = defpackage.kl.d
            r21 r3 = defpackage.r21.a
            if (r0 != r1) goto L77
            bl r0 = r8.e()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            cl r4 = defpackage.cl.g
            bl r5 = r6.a
            java.lang.Object r1 = r5.h(r1, r4)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L24
            bl r1 = r0.j(r5)
            goto L29
        L24:
            r1 = 0
            bl r1 = defpackage.sn0.k(r0, r5, r1)
        L29:
            boolean r4 = defpackage.a40.a(r1, r0)
            if (r4 == 0) goto L3c
            gw r6 = r6.d
            java.lang.Object r6 = r6.a(r7, r8)
            if (r6 != r2) goto L38
            goto L39
        L38:
            r6 = r3
        L39:
            if (r6 != r2) goto L7e
            return r6
        L3c:
            vs r4 = defpackage.vs.d
            zk r5 = r1.l(r4)
            zk r0 = r0.l(r4)
            boolean r0 = defpackage.a40.a(r5, r0)
            if (r0 == 0) goto L77
            bl r0 = r8.e()
            boolean r4 = r7 instanceof defpackage.fs0
            if (r4 == 0) goto L56
            r4 = 1
            goto L58
        L56:
            boolean r4 = r7 instanceof defpackage.wd0
        L58:
            if (r4 == 0) goto L5b
            goto L61
        L5b:
            k21 r4 = new k21
            r4.<init>(r7, r0)
            r7 = r4
        L61:
            p9 r0 = new p9
            r4 = 0
            r5 = 2
            r0.<init>(r6, r4, r5)
            java.lang.Object r6 = defpackage.nf0.O(r1)
            java.lang.Object r6 = defpackage.wa.A(r1, r7, r6, r0, r8)
            if (r6 != r2) goto L73
            goto L74
        L73:
            r6 = r3
        L74:
            if (r6 != r2) goto L7e
            return r6
        L77:
            java.lang.Object r6 = super.a(r7, r8)
            if (r6 != r2) goto L7e
            return r6
        L7e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld.a(aw, pk):java.lang.Object");
    }

    @Override // defpackage.kd
    public final Object b(ml0 ml0Var, ok okVar) {
        Object objA = this.d.a(new fs0(ml0Var), (pk) okVar);
        r21 r21Var = r21.a;
        kl klVar = kl.d;
        if (objA != klVar) {
            objA = r21Var;
        }
        return objA == klVar ? objA : r21Var;
    }

    @Override // defpackage.kd
    public final kd c(bl blVar, int i, int i2) {
        return new ld(this.d, blVar, i, i2);
    }

    @Override // defpackage.kd
    public final String toString() {
        return this.d + " -> " + super.toString();
    }
}
