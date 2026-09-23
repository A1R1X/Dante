package defpackage;

import android.view.View;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class js implements View.OnTouchListener {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ js(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            int r8 = r7.d
            r0 = 3
            r1 = 1
            r2 = 0
            java.lang.Object r7 = r7.e
            switch(r8) {
                case 0: goto Lad;
                case 1: goto L24;
                default: goto La;
            }
        La:
            com.kiberportal.lite.SettingsActivity r7 = (com.kiberportal.lite.SettingsActivity) r7
            int r8 = com.kiberportal.lite.SettingsActivity.N0
            int r8 = r9.getActionMasked()
            if (r8 == 0) goto L20
            if (r8 == r1) goto L1c
            r9 = 2
            if (r8 == r9) goto L20
            if (r8 == r0) goto L1c
            goto L23
        L1c:
            r7.N(r2)
            goto L23
        L20:
            r7.N(r1)
        L23:
            return r2
        L24:
            com.kiberportal.lite.MainActivity r7 = (com.kiberportal.lite.MainActivity) r7
            int r8 = com.kiberportal.lite.MainActivity.J1
            int r8 = r9.getActionMasked()
            java.lang.String r9 = "Остановить"
            if (r8 == 0) goto L86
            if (r8 == r0) goto L34
            goto Lac
        L34:
            boolean r8 = r7.n0
            if (r8 == 0) goto Lac
            com.kiberportal.lite.GlowPillButton r8 = r7.H
            if (r8 != 0) goto L3e
            goto Lac
        L3e:
            r7.n0 = r2
            boolean r0 = r7.f0()
            if (r0 != 0) goto L76
            java.lang.String r0 = r7.U
            java.lang.String r1 = "STOPPED"
            boolean r0 = defpackage.a40.a(r0, r1)
            if (r0 == 0) goto L76
            boolean r0 = r7.Z0
            if (r0 != 0) goto L76
            tf r0 = r7.T
            r1 = 0
            java.lang.String r3 = "clientData"
            if (r0 == 0) goto L72
            boolean r0 = r0.s2()
            if (r0 != 0) goto L76
            tf r0 = r7.T
            if (r0 == 0) goto L6e
            boolean r0 = r0.r2()
            if (r0 != 0) goto L76
            java.lang.String r9 = "Подключить"
            goto L7f
        L6e:
            defpackage.a40.H(r3)
            throw r1
        L72:
            defpackage.a40.H(r3)
            throw r1
        L76:
            boolean r0 = r7.f0()
            if (r0 == 0) goto L7d
            goto L7f
        L7d:
            java.lang.String r9 = "Отключить"
        L7f:
            r8.setText(r9)
            r7.y()
            goto Lac
        L86:
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r5 = r7.m0
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 < 0) goto Lac
            com.kiberportal.lite.GlowPillButton r8 = r7.H
            if (r8 != 0) goto L95
            goto Lac
        L95:
            r7.n0 = r1
            boolean r0 = r7.a1()
            if (r0 == 0) goto La7
            boolean r7 = r7.f0()
            if (r7 == 0) goto La4
            goto La9
        La4:
            java.lang.String r9 = "ОТКЛЮЧЕНИЕ..."
            goto La9
        La7:
            java.lang.String r9 = "Подключение..."
        La9:
            r8.setText(r9)
        Lac:
            return r2
        Lad:
            ms r7 = (defpackage.ms) r7
            int r8 = r9.getAction()
            if (r8 != r1) goto Ld5
            long r8 = java.lang.System.currentTimeMillis()
            long r3 = r7.o
            long r8 = r8 - r3
            r3 = 0
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 < 0) goto Lc8
            r3 = 300(0x12c, double:1.48E-321)
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r8 <= 0) goto Lca
        Lc8:
            r7.m = r2
        Lca:
            r7.t()
            r7.m = r1
            long r8 = java.lang.System.currentTimeMillis()
            r7.o = r8
        Ld5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
