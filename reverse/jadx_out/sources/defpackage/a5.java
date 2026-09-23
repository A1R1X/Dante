package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class a5 {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static s80 b(Configuration configuration) {
        return s80.a(configuration.getLocales().toLanguageTags());
    }

    public static void c(s80 s80Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(s80Var.a.a.toLanguageTags()));
    }

    public static void d(Configuration configuration, s80 s80Var) {
        configuration.setLocales(LocaleList.forLanguageTags(s80Var.a.a.toLanguageTags()));
    }
}
