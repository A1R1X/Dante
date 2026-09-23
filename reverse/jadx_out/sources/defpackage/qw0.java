package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class qw0 extends z11 {
    public static String X(String str) {
        Comparable comparable;
        String strSubstring;
        List listV0 = pw0.v0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listV0) {
            if (!pw0.s0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kg.h0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str2 = (String) obj2;
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (!z30.M(str2.charAt(length2))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList2.add(Integer.valueOf(length2));
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            comparable = (Comparable) it.next();
            while (it.hasNext()) {
                Comparable comparable2 = (Comparable) it.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listV0.size();
        int size2 = listV0.size() - 1;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listV0) {
            int i3 = i + 1;
            if (i < 0) {
                jg.g0();
                throw null;
            }
            String str3 = (String) obj3;
            if ((i == 0 || i == size2) && pw0.s0(str3)) {
                strSubstring = null;
            } else {
                str3.getClass();
                if (iIntValue < 0) {
                    s7.c(gg0.b(iIntValue, "Requested character count ", " is less than zero."));
                    return null;
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                strSubstring = str3.substring(length4);
            }
            if (strSubstring != null) {
                arrayList3.add(strSubstring);
            }
            i = i3;
        }
        StringBuilder sb = new StringBuilder(length3);
        ig.v0(arrayList3, sb, "\n", "", "", "...", null);
        return sb.toString();
    }

    public static String Y(String str) {
        if (pw0.s0("|")) {
            s7.h("marginPrefix must be non-blank string.");
            return null;
        }
        List listV0 = pw0.v0(str);
        int length = str.length();
        listV0.size();
        int size = listV0.size() - 1;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listV0) {
            int i2 = i + 1;
            if (i < 0) {
                jg.g0();
                throw null;
            }
            String str2 = (String) obj;
            if ((i == 0 || i == size) && pw0.s0(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!z30.M(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                String strSubstring = (i3 != -1 && xw0.i0(i3, str2, "|", false)) ? str2.substring("|".length() + i3) : null;
                if (strSubstring != null) {
                    str2 = strSubstring;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        ig.v0(arrayList, sb, "\n", "", "", "...", null);
        return sb.toString();
    }
}
