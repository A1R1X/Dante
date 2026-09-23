package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class sl {
    public static final List a = jg.c0("NL", "NO", "PL", "RO", "CH", "US", "CA", "MX", "JP", "SG");
    public static final Set b = qs0.V("AL", "AD", "AT", "BA", "BE", "BG", "BY", "CH", "CY", "CZ", "DE", "DK", "EE", "ES", "FI", "FR", "GB", "GR", "HR", "HU", "IE", "IS", "IT", "LI", "LT", "LU", "LV", "MC", "MD", "ME", "MK", "MT", "NL", "NO", "PL", "PT", "RO", "RS", "RU", "SE", "SI", "SK", "SM", "UA", "VA");
    public static final Set c = qs0.V("AR", "BO", "BR", "CA", "CL", "CO", "CR", "CU", "DO", "EC", "GT", "HN", "JM", "MX", "NI", "PA", "PE", "PR", "PY", "SV", "US", "UY", "VE");
    public static final Set d = qs0.V("AE", "AM", "AZ", "BD", "BH", "BN", "CN", "GE", "HK", "ID", "IL", "IN", "IQ", "IR", "JO", "JP", "KG", "KH", "KP", "KR", "KW", "KZ", "LA", "LB", "LK", "MM", "MN", "MO", "MY", "NP", "OM", "PH", "PK", "QA", "SA", "SG", "SY", "TH", "TJ", "TM", "TR", "TW", "UZ", "VN", "YE");

    public static List a(List list) {
        int i;
        char cCharAt;
        char cCharAt2;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            String upperCase = pw0.L0((String) it.next()).toString().toUpperCase(Locale.ROOT);
            upperCase.getClass();
            if (upperCase.length() == 2 && 'A' <= (cCharAt = upperCase.charAt(0)) && cCharAt < '[' && 'A' <= (cCharAt2 = upperCase.charAt(1)) && cCharAt2 < '[') {
                linkedHashSet.add(upperCase);
            }
        }
        if (linkedHashSet.isEmpty()) {
            return au.d;
        }
        ArrayList arrayList = new ArrayList();
        List list2 = a;
        for (Object obj : list2) {
            if (linkedHashSet.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : linkedHashSet) {
            if (!list2.contains((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            if (b((String) obj3) == rl.d) {
                arrayList3.add(obj3);
            }
        }
        List listF0 = ig.F0(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList2.get(i3);
            i3++;
            if (b((String) obj4) == rl.e) {
                arrayList4.add(obj4);
            }
        }
        List listF02 = ig.F0(arrayList4);
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj5 = arrayList2.get(i4);
            i4++;
            if (b((String) obj5) == rl.f) {
                arrayList5.add(obj5);
            }
        }
        List listF03 = ig.F0(arrayList5);
        ArrayList arrayList6 = new ArrayList();
        int size4 = arrayList2.size();
        while (i < size4) {
            Object obj6 = arrayList2.get(i);
            i++;
            if (b((String) obj6) == rl.g) {
                arrayList6.add(obj6);
            }
        }
        return ig.C0(ig.C0(ig.C0(ig.C0(arrayList, listF0), listF02), listF03), ig.F0(arrayList6));
    }

    public static rl b(String str) {
        String upperCase = gg0.d(str, str).toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return b.contains(upperCase) ? rl.d : c.contains(upperCase) ? rl.e : d.contains(upperCase) ? rl.f : rl.g;
    }
}
