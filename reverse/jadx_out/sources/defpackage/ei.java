package defpackage;

import go.kiberportal.gojni.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class ei {
    public static final List a = jg.c0("auto", "ru", "masque", "opera", "proton");
    public static final List b = jg.c0("AUTO", "WARP", "MASQUE", "CONNECT", "GATE");
    public static final List c = jg.c0(3, 2);
    public static final List d = jg.c0(new ug0("eu", "EU"), new ug0("us", "US"));
    public static final List e = jg.c0(Integer.valueOf(R.id.rb_exit_auto), Integer.valueOf(R.id.rb_exit_ru), Integer.valueOf(R.id.rb_exit_masque), Integer.valueOf(R.id.rb_exit_opera), Integer.valueOf(R.id.rb_exit_proton));

    public static di a(boolean z, boolean z2, String str) {
        int i = 0;
        List list = a;
        if (z2) {
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            while (i < size) {
                arrayList.add(Boolean.FALSE);
                i++;
            }
            return new di(arrayList, null, "Идёт регистрация устройства — выбор протокола станет доступен, когда она закончится.");
        }
        if (z) {
            int size2 = list.size();
            ArrayList arrayList2 = new ArrayList(size2);
            while (i < size2) {
                arrayList2.add(Boolean.TRUE);
                i++;
            }
            return new di(arrayList2, null, "");
        }
        String strC = np0.c(str);
        ArrayList arrayList3 = new ArrayList(kg.h0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(Boolean.valueOf(!a40.a((String) it.next(), "opera")));
        }
        return new di(arrayList3, (strC.equals("eu") || strC.equals("us")) ? "auto" : null, "");
    }

    public static int b(String str) {
        String strC = np0.c(str);
        boolean zEquals = strC.equals("eu");
        List list = a;
        if (zEquals || strC.equals("us")) {
            return list.indexOf("opera");
        }
        int iIndexOf = list.indexOf(strC);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return 0;
    }

    public static String c(String str) {
        String lowerCase;
        String string = pw0.L0(str).toString();
        if (string != null) {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        List list = d;
        if (list != null && list.isEmpty()) {
            return "eu";
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (a40.a(((ug0) it.next()).d, lowerCase)) {
                return lowerCase;
            }
        }
        return "eu";
    }

    public static String d(int i, boolean z) {
        return (z ? "TOR: собираем мосты" : i > 0 ? c40.k("TOR: мостов уже собрано ", i) : "TOR: мостов пока нет").concat(". Сам транспорт появится в следующей сборке, поэтому протокол остался прежним.");
    }
}
