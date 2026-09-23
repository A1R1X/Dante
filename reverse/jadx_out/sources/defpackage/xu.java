package defpackage;

import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class xu {
    public static final List a = jg.c0("https://whatismyip.help/txt", "https://www.cloudflare.com/cdn-cgi/trace");

    public static boolean a(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == '.') {
                i++;
            }
        }
        return i == 3 && !pw0.m0(str, ':');
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009c A[EDGE_INSN: B:50:0x009c->B:51:0x009d BREAK  A[LOOP:4: B:42:0x007f->B:48:0x0097]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean b(java.lang.String r6) {
        /*
            r0 = 0
            r1 = r0
        L2:
            int r2 = r6.length()
            if (r1 >= r2) goto L1f
            char r2 = r6.charAt(r1)
            boolean r3 = defpackage.z30.M(r2)
            if (r3 != 0) goto La2
            r3 = 60
            if (r2 == r3) goto La2
            r3 = 62
            if (r2 != r3) goto L1c
            goto La2
        L1c:
            int r1 = r1 + 1
            goto L2
        L1f:
            r1 = r0
            r2 = r1
        L21:
            int r3 = r6.length()
            r4 = 46
            if (r1 >= r3) goto L34
            char r3 = r6.charAt(r1)
            if (r3 != r4) goto L31
            int r2 = r2 + 1
        L31:
            int r1 = r1 + 1
            goto L21
        L34:
            r1 = 3
            r3 = 1
            if (r2 != r1) goto L75
            char[] r1 = new char[r3]
            r1[r0] = r4
            r2 = 6
            java.util.List r1 = defpackage.pw0.B0(r6, r1, r2)
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L48
            goto L73
        L48:
            java.util.Iterator r1 = r1.iterator()
        L4c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L73
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            int r4 = r2.length()
            if (r4 <= 0) goto L75
            r4 = r0
        L5f:
            int r5 = r2.length()
            if (r4 >= r5) goto L4c
            char r5 = r2.charAt(r4)
            boolean r5 = java.lang.Character.isDigit(r5)
            if (r5 != 0) goto L70
            goto L75
        L70:
            int r4 = r4 + 1
            goto L5f
        L73:
            r1 = r3
            goto L76
        L75:
            r1 = r0
        L76:
            r2 = 58
            boolean r2 = defpackage.pw0.m0(r6, r2)
            if (r2 == 0) goto L9c
            r2 = r0
        L7f:
            int r4 = r6.length()
            if (r2 >= r4) goto L9a
            char r4 = r6.charAt(r2)
            boolean r5 = java.lang.Character.isDigit(r4)
            if (r5 != 0) goto L97
            java.lang.String r5 = "abcdefABCDEF:."
            boolean r4 = defpackage.pw0.m0(r5, r4)
            if (r4 == 0) goto L9c
        L97:
            int r2 = r2 + 1
            goto L7f
        L9a:
            r6 = r3
            goto L9d
        L9c:
            r6 = r0
        L9d:
            if (r1 != 0) goto La3
            if (r6 == 0) goto La2
            goto La3
        La2:
            return r0
        La3:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu.b(java.lang.String):boolean");
    }

    public static wu c(String str, String str2) {
        int i;
        str.getClass();
        if (!str.equals("https://www.cloudflare.com/cdn-cgi/trace")) {
            return d(str2);
        }
        String str3 = null;
        if (!pw0.s0(str2)) {
            s60 s60Var = new s60(str2);
            String string = "";
            String upperCase = string;
            while (true) {
                i = 0;
                if (!s60Var.hasNext()) {
                    break;
                }
                String string2 = pw0.L0((String) s60Var.next()).toString();
                if (xw0.j0(string2, "ip=", false)) {
                    string = pw0.L0(pw0.x0(string2, "ip=")).toString();
                } else if (xw0.j0(string2, "loc=", false)) {
                    upperCase = pw0.L0(pw0.x0(string2, "loc=")).toString().toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                }
            }
            if (string.length() != 0 && b(string)) {
                if (upperCase.length() == 2) {
                    while (true) {
                        if (i >= upperCase.length()) {
                            str3 = upperCase;
                            break;
                        }
                        char cCharAt = upperCase.charAt(i);
                        if ('A' > cCharAt || cCharAt >= '[') {
                            break;
                        }
                        i++;
                    }
                }
                return new wu(string, a(string) ? "ipv4" : "ipv6", str3 != null ? str3 : "");
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.wu d(java.lang.String r7) {
        /*
            java.lang.CharSequence r7 = defpackage.pw0.L0(r7)
            java.lang.String r7 = r7.toString()
            r0 = 0
            if (r7 == 0) goto L32
            s60 r1 = new s60
            r1.<init>(r7)
        L10:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L24
            java.lang.Object r7 = r1.next()
            r2 = r7
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = defpackage.pw0.s0(r2)
            if (r2 != 0) goto L10
            goto L25
        L24:
            r7 = r0
        L25:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L32
            java.lang.CharSequence r7 = defpackage.pw0.L0(r7)
            java.lang.String r7 = r7.toString()
            goto L33
        L32:
            r7 = r0
        L33:
            java.lang.String r1 = ""
            if (r7 != 0) goto L38
            r7 = r1
        L38:
            int r2 = r7.length()
            if (r2 != 0) goto L3f
            goto L6e
        L3f:
            r2 = 1
            char[] r3 = new char[r2]
            r4 = 124(0x7c, float:1.74E-43)
            r5 = 0
            r3[r5] = r4
            r4 = 6
            java.util.List r7 = defpackage.pw0.B0(r7, r3, r4)
            java.lang.Object r3 = defpackage.ig.u0(r7, r5)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L5d
            java.lang.CharSequence r3 = defpackage.pw0.L0(r3)
            java.lang.String r3 = r3.toString()
            goto L5e
        L5d:
            r3 = r0
        L5e:
            if (r3 != 0) goto L61
            r3 = r1
        L61:
            int r4 = r3.length()
            if (r4 != 0) goto L68
            goto L6e
        L68:
            boolean r4 = b(r3)
            if (r4 != 0) goto L6f
        L6e:
            return r0
        L6f:
            java.lang.Object r2 = defpackage.ig.u0(r7, r2)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L8b
            java.lang.CharSequence r2 = defpackage.pw0.L0(r2)
            java.lang.String r2 = r2.toString()
            if (r2 == 0) goto L8b
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toLowerCase(r4)
            r2.getClass()
            goto L8c
        L8b:
            r2 = r0
        L8c:
            if (r2 != 0) goto L8f
            r2 = r1
        L8f:
            r4 = 3
            java.lang.Object r7 = defpackage.ig.u0(r7, r4)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto Lac
            java.lang.CharSequence r7 = defpackage.pw0.L0(r7)
            java.lang.String r7 = r7.toString()
            if (r7 == 0) goto Lac
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toUpperCase(r4)
            r7.getClass()
            goto Lad
        Lac:
            r7 = r0
        Lad:
            if (r7 != 0) goto Lb0
            r7 = r1
        Lb0:
            int r4 = r7.length()
            r6 = 2
            if (r4 != r6) goto Lcd
        Lb7:
            int r4 = r7.length()
            if (r5 >= r4) goto Lcc
            char r4 = r7.charAt(r5)
            r6 = 65
            if (r6 > r4) goto Lcd
            r6 = 91
            if (r4 >= r6) goto Lcd
            int r5 = r5 + 1
            goto Lb7
        Lcc:
            r0 = r7
        Lcd:
            if (r0 != 0) goto Ld0
            goto Ld1
        Ld0:
            r1 = r0
        Ld1:
            wu r7 = new wu
            r7.<init>(r3, r2, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu.d(java.lang.String):wu");
    }
}
