package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class pw0 extends xw0 {
    public static final List A0(CharSequence charSequence, String str, int i) {
        z0(i);
        int iO0 = o0(charSequence, str, 0, false);
        if (iO0 == -1 || i == 1) {
            return sn0.z(charSequence.toString());
        }
        boolean z = i > 0;
        int i2 = 10;
        if (z && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iO0).toString());
            length = str.length() + iO0;
            if (z && arrayList.size() == i - 1) {
                break;
            }
            iO0 = o0(charSequence, str, length, false);
        } while (iO0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List B0(CharSequence charSequence, char[] cArr, int i) {
        int i2 = 3;
        int i3 = (i & 4) != 0 ? 0 : 3;
        charSequence.getClass();
        int i4 = 1;
        if (cArr.length == 1) {
            return A0(charSequence, String.valueOf(cArr[0]), i3);
        }
        z0(i3);
        e30 e30Var = new e30(i4, new ho(charSequence, i3, new np(i2, cArr)));
        ArrayList arrayList = new ArrayList(kg.h0(e30Var, 10));
        Iterator it = e30Var.iterator();
        while (true) {
            go goVar = (go) it;
            if (!goVar.hasNext()) {
                return arrayList;
            }
            w30 w30Var = (w30) goVar.next();
            w30Var.getClass();
            arrayList.add(charSequence.subSequence(w30Var.d, w30Var.e + 1).toString());
        }
    }

    public static List C0(CharSequence charSequence, String[] strArr) {
        charSequence.getClass();
        int i = 1;
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return A0(charSequence, str, 0);
            }
        }
        z0(0);
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        e30 e30Var = new e30(i, new ho(charSequence, 0, new np(4, listAsList)));
        ArrayList arrayList = new ArrayList(kg.h0(e30Var, 10));
        Iterator it = e30Var.iterator();
        while (true) {
            go goVar = (go) it;
            if (!goVar.hasNext()) {
                return arrayList;
            }
            w30 w30Var = (w30) goVar.next();
            w30Var.getClass();
            arrayList.add(charSequence.subSequence(w30Var.d, w30Var.e + 1).toString());
        }
    }

    public static String D0(String str, char c, String str2) {
        str.getClass();
        str2.getClass();
        int iP0 = p0(str, c, 0, 6);
        return iP0 == -1 ? str2 : str.substring(iP0 + 1, str.length());
    }

    public static String E0(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        int iQ0 = q0(str, str2, 0, false, 6);
        return iQ0 == -1 ? str3 : str.substring(str2.length() + iQ0, str.length());
    }

    public static String F0(String str, char c, String str2) {
        str.getClass();
        str2.getClass();
        int iT0 = t0(str, c, 0, 6);
        return iT0 == -1 ? str2 : str.substring(iT0 + 1, str.length());
    }

    public static String G0(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        int iQ0 = q0(str, str2, 0, false, 6);
        return iQ0 == -1 ? str3 : str.substring(0, iQ0);
    }

    public static String H0(String str, char c) {
        str.getClass();
        str.getClass();
        int iP0 = p0(str, c, 0, 6);
        return iP0 == -1 ? str : str.substring(0, iP0);
    }

    public static String I0(String str) {
        str.getClass();
        str.getClass();
        int iT0 = t0(str, ':', 0, 6);
        return iT0 == -1 ? str : str.substring(0, iT0);
    }

    public static String J0(String str, int i) {
        str.getClass();
        if (i < 0) {
            s7.c(gg0.b(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static String K0(String str, int i) {
        if (i < 0) {
            s7.c(gg0.b(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(length - i);
    }

    public static CharSequence L0(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zM = z30.M(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zM) {
                    break;
                }
                length--;
            } else if (zM) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static String M0(String str, char... cArr) {
        str.getClass();
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zK = o8.K(cArr, str.charAt(!z ? i : length));
            if (z) {
                if (!zK) {
                    break;
                }
                length--;
            } else if (zK) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    public static String N0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (!o8.K(cArr, str.charAt(length))) {
                    charSequenceSubSequence = str.subSequence(0, length + 1);
                    break;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
            charSequenceSubSequence = "";
        } else {
            charSequenceSubSequence = "";
        }
        return charSequenceSubSequence.toString();
    }

    public static CharSequence O0(String str) {
        str.getClass();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!z30.M(str.charAt(i))) {
                return str.subSequence(i, str.length());
            }
        }
        return "";
    }

    public static String P0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                charSequenceSubSequence = "";
                break;
            }
            if (!o8.K(cArr, str.charAt(i))) {
                charSequenceSubSequence = str.subSequence(i, str.length());
                break;
            }
            i++;
        }
        return charSequenceSubSequence.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean l0(java.lang.CharSequence r16, java.lang.CharSequence r17, boolean r18) {
        /*
            r2 = r16
            r0 = r17
            r2.getClass()
            r0.getClass()
            boolean r1 = r0 instanceof java.lang.String
            r6 = 0
            r7 = 1
            if (r1 == 0) goto L1d
            java.lang.String r0 = (java.lang.String) r0
            r1 = 2
            r13 = r18
            int r0 = q0(r2, r0, r6, r13, r1)
            if (r0 < 0) goto L7e
            goto L7d
        L1d:
            r13 = r18
            int r3 = r2.length()
            w30 r4 = new w30
            int r5 = r2.length()
            if (r3 <= r5) goto L2c
            r3 = r5
        L2c:
            r4.<init>(r6, r3, r7)
            boolean r3 = r2 instanceof java.lang.String
            int r14 = r4.f
            int r15 = r4.e
            if (r3 == 0) goto L5a
            if (r1 == 0) goto L5a
            if (r14 <= 0) goto L3d
            if (r15 >= 0) goto L41
        L3d:
            if (r14 >= 0) goto L7a
            if (r15 > 0) goto L7a
        L41:
            r9 = r6
        L42:
            r11 = r0
            java.lang.String r11 = (java.lang.String) r11
            r12 = r2
            java.lang.String r12 = (java.lang.String) r12
            int r10 = r11.length()
            r8 = 0
            boolean r1 = defpackage.xw0.e0(r8, r9, r10, r11, r12, r13)
            if (r1 == 0) goto L54
            goto L7b
        L54:
            if (r9 == r15) goto L7a
            int r9 = r9 + r14
            r13 = r18
            goto L42
        L5a:
            if (r14 <= 0) goto L5e
            if (r15 >= 0) goto L62
        L5e:
            if (r14 >= 0) goto L7a
            if (r15 > 0) goto L7a
        L62:
            r3 = r6
        L63:
            r1 = 0
            int r4 = r0.length()
            r5 = r18
            boolean r1 = w0(r0, r1, r2, r3, r4, r5)
            if (r1 == 0) goto L72
            r9 = r3
            goto L7b
        L72:
            if (r3 == r15) goto L7a
            int r3 = r3 + r14
            r2 = r16
            r0 = r17
            goto L63
        L7a:
            r9 = -1
        L7b:
            if (r9 < 0) goto L7e
        L7d:
            return r7
        L7e:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw0.l0(java.lang.CharSequence, java.lang.CharSequence, boolean):boolean");
    }

    public static boolean m0(CharSequence charSequence, char c) {
        charSequence.getClass();
        return p0(charSequence, c, 0, 2) >= 0;
    }

    public static Character n0(CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(0));
    }

    public static final int o0(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i);
        }
        int length = charSequence.length();
        if (i < 0) {
            i = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        w30 w30Var = new w30(i, length, 1);
        boolean z2 = charSequence instanceof String;
        int i2 = w30Var.f;
        int i3 = w30Var.e;
        if (!z2) {
            boolean z3 = z;
            if ((i2 <= 0 || i > i3) && (i2 >= 0 || i3 > i)) {
                return -1;
            }
            while (true) {
                CharSequence charSequence2 = charSequence;
                boolean z4 = z3;
                z3 = z4;
                if (w0(str, 0, charSequence2, i, str.length(), z4)) {
                    return i;
                }
                if (i == i3) {
                    return -1;
                }
                i += i2;
                charSequence = charSequence2;
            }
        } else {
            if ((i2 <= 0 || i > i3) && (i2 >= 0 || i3 > i)) {
                return -1;
            }
            int i4 = i;
            while (true) {
                String str2 = str;
                boolean z5 = z;
                if (xw0.e0(0, i4, str.length(), str2, (String) charSequence, z5)) {
                    return i4;
                }
                if (i4 == i3) {
                    return -1;
                }
                i4 += i2;
                str = str2;
                z = z5;
            }
        }
    }

    public static int p0(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? r0(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int q0(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return o0(charSequence, str, i, z);
    }

    public static final int r0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(o8.X(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (z30.p(c, cCharAt, z)) {
                    return i;
                }
            }
            if (i == length) {
                return -1;
            }
            i++;
        }
    }

    public static boolean s0(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!z30.M(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static int t0(String str, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            str.getClass();
            i = str.length() - 1;
        }
        str.getClass();
        return str.lastIndexOf(c, i);
    }

    public static p8 u0(CharSequence charSequence) {
        charSequence.getClass();
        return new p8(5, charSequence);
    }

    public static List v0(String str) {
        s60 s60Var = new s60(str);
        if (!s60Var.hasNext()) {
            return au.d;
        }
        Object next = s60Var.next();
        if (!s60Var.hasNext()) {
            return sn0.z(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (s60Var.hasNext()) {
            arrayList.add(s60Var.next());
        }
        return arrayList;
    }

    public static final boolean w0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!z30.p(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String x0(String str, String str2) {
        str.getClass();
        return xw0.j0(str, str2, false) ? str.substring(str2.length()) : str;
    }

    public static String y0(String str, String str2) {
        str.getClass();
        return xw0.c0(str, str2, false) ? str.substring(0, str.length() - str2.length()) : str;
    }

    public static final void z0(int i) {
        if (i >= 0) {
            return;
        }
        s7.c(c40.k("Limit must be non-negative, but was ", i));
    }
}
