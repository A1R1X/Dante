package com.kiberportal.lite;

import defpackage.j4;
import defpackage.tf;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class BackgroundSettingsActivity extends j4 {
    public static final /* synthetic */ int C = 0;
    public tf B;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    @Override // defpackage.j4, androidx.activity.a, defpackage.lh, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r12) {
        /*
            r11 = this;
            super.onCreate(r12)
            z80 r12 = defpackage.z80.a
            defpackage.z80.g(r11)
            r12 = 2131492892(0x7f0c001c, float:1.8609249E38)
            r11.setContentView(r12)
            java.util.Set r12 = defpackage.jh0.a
            r12 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r12 = r11.findViewById(r12)
            r12.getClass()
            defpackage.jh0.a(r12)
            tf r12 = new tf
            r12.<init>(r11)
            r11.B = r12
            r12 = 2131296716(0x7f0901cc, float:1.8211357E38)
            android.view.View r12 = r11.findViewById(r12)
            android.widget.RadioGroup r12 = (android.widget.RadioGroup) r12
            r0 = 2131296688(0x7f0901b0, float:1.82113E38)
            android.view.View r1 = r11.findViewById(r0)
            android.widget.RadioButton r1 = (android.widget.RadioButton) r1
            r1 = 2131296687(0x7f0901af, float:1.8211298E38)
            android.view.View r2 = r11.findViewById(r1)
            android.widget.RadioButton r2 = (android.widget.RadioButton) r2
            r3 = 2131296689(0x7f0901b1, float:1.8211302E38)
            android.view.View r4 = r11.findViewById(r3)
            android.widget.RadioButton r4 = (android.widget.RadioButton) r4
            r4 = 2131296893(0x7f09027d, float:1.8211716E38)
            android.view.View r4 = r11.findViewById(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            java.lang.Class<android.app.ActivityManager> r5 = android.app.ActivityManager.class
            java.lang.Object r5 = r11.getSystemService(r5)
            android.app.ActivityManager r5 = (android.app.ActivityManager) r5
            r6 = 0
            if (r5 == 0) goto L64
            boolean r5 = r5.isLowRamDevice()
            r7 = 1
            if (r5 != r7) goto L64
            goto L65
        L64:
            r7 = r6
        L65:
            r5 = r7 ^ 1
            r8 = 0
            java.lang.String r9 = "none"
            java.lang.String r10 = "clientData"
            if (r7 == 0) goto L9c
            r2.setEnabled(r6)
            r6 = 1055286886(0x3ee66666, float:0.45)
            r2.setAlpha(r6)
            java.lang.String r2 = "Анимация недоступна на этом устройстве. По умолчанию фона нет; изображение можно выбрать вручную."
            r4.setText(r2)
            tf r2 = r11.B
            if (r2 == 0) goto L98
            java.lang.String r2 = r2.G0()
            java.lang.String r4 = "animation"
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L9c
            tf r2 = r11.B
            if (r2 == 0) goto L94
            r2.T4(r9)
            goto L9c
        L94:
            defpackage.a40.H(r10)
            throw r8
        L98:
            defpackage.a40.H(r10)
            throw r8
        L9c:
            tf r2 = r11.B
            if (r2 == 0) goto Lca
            java.lang.String r2 = r2.G0()
            java.lang.String r4 = "image"
            boolean r4 = r2.equals(r4)
            if (r4 == 0) goto Lb0
            r12.check(r0)
            goto Lc1
        Lb0:
            boolean r0 = r2.equals(r9)
            if (r0 == 0) goto Lba
            r12.check(r3)
            goto Lc1
        Lba:
            if (r7 != 0) goto Lbd
            goto Lbe
        Lbd:
            r1 = r3
        Lbe:
            r12.check(r1)
        Lc1:
            k9 r0 = new k9
            r0.<init>()
            r12.setOnCheckedChangeListener(r0)
            return
        Lca:
            defpackage.a40.H(r10)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.BackgroundSettingsActivity.onCreate(android.os.Bundle):void");
    }
}
