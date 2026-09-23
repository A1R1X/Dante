package defpackage;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class j61 {
    public static final c31 a = new c31("^[A-Za-z0-9+/=_-]+$", 2, (byte) 0);

    public static String a(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (!z30.M(cCharAt) && cCharAt != '=') {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        if (string.length() == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(((string.length() * 3) / 4) + 3);
        int length2 = string.length();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length2; i4++) {
            char cCharAt2 = string.charAt(i4);
            if (cCharAt2 == '-') {
                cCharAt2 = '+';
            } else if (cCharAt2 == '_') {
                cCharAt2 = '/';
            }
            int iP0 = pw0.p0("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", cCharAt2, 0, 6);
            if (iP0 < 0) {
                return null;
            }
            i2 = (i2 << 6) | iP0;
            int i5 = i3 + 6;
            if (i5 >= 8) {
                i3 -= 2;
                byteArrayOutputStream.write((i2 >> i3) & 255);
            } else {
                i3 = i5;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArray.getClass();
        String str2 = new String(byteArray, rd.a);
        if (str2.length() > 0) {
            return str2;
        }
        return null;
    }

    public static i61 b(Map map) {
        ug0 ug0Var;
        String strC = c("profile-title", map);
        if (xw0.j0(strC, "base64:", true)) {
            String strA = a(strC.substring(7));
            strC = strA != null ? pw0.L0(strA).toString() : null;
            if (strC == null) {
                strC = "";
            }
        }
        String str = strC;
        List<String> listB0 = pw0.B0(c("subscription-userinfo", map), new char[]{';'}, 6);
        ArrayList arrayList = new ArrayList();
        for (String str2 : listB0) {
            int iP0 = pw0.p0(str2, '=', 0, 6);
            if (iP0 <= 0) {
                ug0Var = null;
            } else {
                String string = pw0.L0(str2.substring(0, iP0)).toString();
                Locale locale = Locale.US;
                ug0Var = new ug0(gg0.j(locale, string, locale), pw0.L0(str2.substring(iP0 + 1)).toString());
            }
            if (ug0Var != null) {
                arrayList.add(ug0Var);
            }
        }
        Map mapX = na0.X(arrayList);
        Integer numZ = ww0.Z(pw0.L0(c("profile-update-interval", map)).toString());
        return new i61(str, numZ != null ? numZ.intValue() : 0, d("upload", mapX), d("download", mapX), d("total", mapX), d("expire", mapX), c("profile-web-page-url", map));
    }

    public static final String c(String str, Map map) {
        Object next;
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (xw0.d0((String) ((Map.Entry) next).getKey(), str)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        String str2 = entry != null ? (String) entry.getValue() : null;
        return str2 == null ? "" : str2;
    }

    public static final long d(String str, Map map) {
        Long lB0;
        String str2 = (String) map.get(str);
        if (str2 == null || (lB0 = ww0.b0(str2)) == null) {
            return -1L;
        }
        return lB0.longValue();
    }

    public static h61 e(BufferedReader bufferedReader, k7 k7Var) throws JSONException, IOException {
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iMin = Math.min(20000, 65536);
        ge geVar = new ge();
        int i = 16;
        while (i < iMin * 2) {
            i <<= 1;
        }
        geVar.c = new long[i];
        int i2 = 1;
        geVar.b = i - 1;
        boolean z2 = false;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                z = z2 ? 1 : 0;
                break;
            }
            String string = pw0.L0(line).toString();
            if (string.length() == 0 || xw0.j0(string, "#", z2) || xw0.j0(string, "//", z2)) {
                i5 = i5;
                i2 = 1;
                z2 = false;
            } else {
                i3++;
                int iQ0 = pw0.q0(string, "://", z2 ? 1 : 0, z2, 6);
                String str = null;
                if (iQ0 > 0) {
                    String strSubstring = string.substring(z2 ? 1 : 0, iQ0);
                    Locale locale = Locale.US;
                    String strJ = gg0.j(locale, strSubstring, locale);
                    if (!strJ.equals("vless") && strJ.length() != 0) {
                        int i8 = z2 ? 1 : 0;
                        while (true) {
                            if (i8 >= strJ.length()) {
                                str = strJ;
                                break;
                            }
                            char cCharAt = strJ.charAt(i8);
                            if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '+' && cCharAt != '-' && cCharAt != '.') {
                                break;
                            }
                            i8++;
                        }
                    }
                }
                if (str != null) {
                    Integer num = (Integer) linkedHashMap.get(str);
                    linkedHashMap.put(str, Integer.valueOf((num != null ? num.intValue() : z2 ? 1 : 0) + i2));
                } else {
                    Set set = g61.v;
                    g61 g61VarG = v21.g(string);
                    if (g61VarG == null) {
                        i5++;
                    } else {
                        i4++;
                        int length = g61VarG.c().length();
                        long jCharAt = -3750763034362895579L;
                        int i9 = z2 ? 1 : 0;
                        while (i9 < length) {
                            jCharAt = 1099511628211L * (r11.charAt(i9) ^ jCharAt);
                            i9++;
                            i3 = i3;
                        }
                        int i10 = i3;
                        if (jCharAt == 0) {
                            jCharAt = 1;
                        }
                        if (!geVar.a(jCharAt)) {
                            i7++;
                        } else {
                            if (i6 >= 20000) {
                                i3 = i10;
                                z = true;
                                break;
                            }
                            i6++;
                            k7Var.h(g61VarG);
                        }
                        i3 = i10;
                        i2 = 1;
                        z2 = false;
                    }
                }
            }
        }
        return new h61(i3, i4, i5, i7, i6, 0, z, linkedHashMap);
    }

    public static ug0 f(BufferedReader bufferedReader) throws IOException {
        String strA;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(10);
        nf0.n(bufferedReader, new et0(arrayList, new ip0(), arrayList2, new hp0(), sb));
        if (arrayList.isEmpty() && sb.length() > 0 && (strA = a(sb.toString())) != null) {
            Iterator it = hs0.G(hs0.E(new vv(new fq(new vv(new fq(new p8(5, strA), new gj0(17), 1), true, new gj0(18)), new n(13, new sv(arrayList2, 1)), 1), false, new gj0(19)), new gj0(20)), 20000).iterator();
            while (it.hasNext()) {
                arrayList.add((g61) it.next());
            }
        }
        return new ug0(arrayList, b(na0.W(hs0.E(new fq(new vv(new fq(new p8(1, arrayList2), new gj0(21), 1), true, new gj0(22)), new gj0(23), 1), new gj0(24)))));
    }
}
