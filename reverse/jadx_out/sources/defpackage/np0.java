package defpackage;

import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class np0 {
    public static final Set a = qs0.V("auto", "ru", "eu", "us", "masque", "vless", "proton", "tor");

    public static boolean a(String str) {
        return !b(str).equals("auto");
    }

    public static String b(String str) {
        String string;
        if (str == null || (string = pw0.L0(str).toString()) == null) {
            return "auto";
        }
        Locale locale = Locale.US;
        String strJ = gg0.j(locale, string, locale);
        if (strJ.length() <= 0) {
            strJ = null;
        }
        return strJ == null ? "auto" : strJ;
    }

    public static String c(String str) {
        String strB = b(str);
        return a.contains(strB) ? strB : "auto";
    }
}
