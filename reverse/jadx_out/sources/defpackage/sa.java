package defpackage;

import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class sa {
    public final boolean a;
    public final Object b;

    public sa(vs vsVar, boolean z) {
        this.b = vsVar;
        this.a = z;
    }

    public boolean a() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean b(java.lang.CharSequence r7, int r8) {
        /*
            r6 = this;
            if (r7 == 0) goto L45
            if (r8 < 0) goto L45
            int r0 = r7.length()
            int r0 = r0 - r8
            if (r0 < 0) goto L45
            java.lang.Object r0 = r6.b
            vs r0 = (defpackage.vs) r0
            if (r0 != 0) goto L16
            boolean r6 = r6.a()
            return r6
        L16:
            r0 = 0
            r1 = 2
            r2 = r0
            r3 = r1
        L1a:
            r4 = 1
            if (r2 >= r8) goto L3a
            if (r3 != r1) goto L3a
            char r3 = r7.charAt(r2)
            byte r3 = java.lang.Character.getDirectionality(r3)
            sa r5 = defpackage.vy0.a
            if (r3 == 0) goto L36
            if (r3 == r4) goto L34
            if (r3 == r1) goto L34
            switch(r3) {
                case 14: goto L36;
                case 15: goto L36;
                case 16: goto L34;
                case 17: goto L34;
                default: goto L32;
            }
        L32:
            r3 = r1
            goto L37
        L34:
            r3 = r0
            goto L37
        L36:
            r3 = r4
        L37:
            int r2 = r2 + 1
            goto L1a
        L3a:
            if (r3 == 0) goto L44
            if (r3 == r4) goto L43
            boolean r6 = r6.a()
            return r6
        L43:
            return r0
        L44:
            return r4
        L45:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa.b(java.lang.CharSequence, int):boolean");
    }

    public sa(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public sa(BottomSheetBehavior bottomSheetBehavior, boolean z) {
        this.b = bottomSheetBehavior;
        this.a = z;
    }
}
