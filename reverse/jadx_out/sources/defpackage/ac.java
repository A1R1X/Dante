package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ac extends kd {
    public final gz d;
    public final gz e;

    public ac(gz gzVar, bl blVar, int i, int i2) {
        super(blVar, i, i2);
        this.d = gzVar;
        this.e = gzVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.kd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.ml0 r6, defpackage.ok r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.zb
            if (r0 == 0) goto L13
            r0 = r7
            zb r0 = (defpackage.zb) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L1a
        L13:
            zb r0 = new zb
            pk r7 = (defpackage.pk) r7
            r0.<init>(r5, r7)
        L1a:
            java.lang.Object r7 = r0.h
            int r1 = r0.j
            r2 = 0
            r21 r3 = defpackage.r21.a
            r4 = 1
            if (r1 == 0) goto L32
            if (r1 != r4) goto L2c
            ml0 r6 = r0.g
            defpackage.z11.R(r7)
            goto L48
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.s7.q(r5)
            return r2
        L32:
            defpackage.z11.R(r7)
            r0.g = r6
            r0.j = r4
            gz r5 = r5.d
            java.lang.Object r5 = r5.g(r6, r0)
            kl r7 = defpackage.kl.d
            if (r5 != r7) goto L44
            goto L45
        L44:
            r5 = r3
        L45:
            if (r5 != r7) goto L48
            return r7
        L48:
            lb r5 = r6.g
            boolean r5 = r5.u()
            if (r5 == 0) goto L51
            return r3
        L51:
            java.lang.String r5 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            defpackage.s7.q(r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ac.b(ml0, ok):java.lang.Object");
    }

    @Override // defpackage.kd
    public final kd c(bl blVar, int i, int i2) {
        return new ac(this.e, blVar, i, i2);
    }

    @Override // defpackage.kd
    public final String toString() {
        return "block[" + this.d + "] -> " + super.toString();
    }
}
