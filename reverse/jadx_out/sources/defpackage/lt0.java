package defpackage;

import com.kiberportal.lite.SettingsActivity;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class lt0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ SettingsActivity e;

    public /* synthetic */ lt0(SettingsActivity settingsActivity, int i) {
        this.d = i;
        this.e = settingsActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r6 = this;
            int r0 = r6.d
            com.kiberportal.lite.SettingsActivity r1 = r6.e
            switch(r0) {
                case 0: goto L90;
                default: goto L7;
            }
        L7:
            boolean r0 = r1.isFinishing()
            if (r0 != 0) goto L8f
            boolean r0 = r1.isDestroyed()
            if (r0 != 0) goto L8f
            android.widget.Switch r0 = r1.I
            r2 = 0
            if (r0 == 0) goto L89
            android.widget.RadioGroup r3 = r1.J
            if (r3 == 0) goto L83
            android.widget.EditText r4 = r1.K
            if (r4 == 0) goto L7d
            android.widget.TextView r5 = r1.M
            if (r5 == 0) goto L77
            r1.Y(r0, r3, r4, r5)
            tf r0 = r1.B
            java.lang.String r3 = "clientData"
            if (r0 == 0) goto L73
            java.lang.String r0 = r0.d1()
            java.lang.String r4 = "CONNECTING"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L6b
            tf r0 = r1.B
            if (r0 == 0) goto L67
            boolean r0 = r0.s2()
            if (r0 != 0) goto L6b
            tf r0 = r1.B
            if (r0 == 0) goto L63
            boolean r0 = r0.r2()
            if (r0 != 0) goto L6b
            tf r0 = r1.B
            if (r0 == 0) goto L5f
            java.lang.String r0 = r0.C1()
            boolean r0 = defpackage.pw0.s0(r0)
            if (r0 != 0) goto L5c
            goto L6b
        L5c:
            r2 = 1200(0x4b0, double:5.93E-321)
            goto L6d
        L5f:
            defpackage.a40.H(r3)
            throw r2
        L63:
            defpackage.a40.H(r3)
            throw r2
        L67:
            defpackage.a40.H(r3)
            throw r2
        L6b:
            r2 = 350(0x15e, double:1.73E-321)
        L6d:
            android.os.Handler r0 = r1.a0
            r0.postDelayed(r6, r2)
            goto L8f
        L73:
            defpackage.a40.H(r3)
            throw r2
        L77:
            java.lang.String r6 = "tvTrafficMaskActive"
            defpackage.a40.H(r6)
            throw r2
        L7d:
            java.lang.String r6 = "etTrafficMaskHost"
            defpackage.a40.H(r6)
            throw r2
        L83:
            java.lang.String r6 = "rgTrafficMaskMode"
            defpackage.a40.H(r6)
            throw r2
        L89:
            java.lang.String r6 = "swTrafficMask"
            defpackage.a40.H(r6)
            throw r2
        L8f:
            return
        L90:
            boolean r0 = r1.isFinishing()
            if (r0 != 0) goto La7
            boolean r0 = r1.isDestroyed()
            if (r0 != 0) goto La7
            r0 = 0
            r1.W(r0)
            android.os.Handler r0 = r1.a0
            r1 = 900(0x384, double:4.447E-321)
            r0.postDelayed(r6, r1)
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lt0.run():void");
    }
}
