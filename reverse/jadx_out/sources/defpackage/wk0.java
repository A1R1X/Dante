package defpackage;

import android.net.Network;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class wk0 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wk0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.a;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                int iCompare = ((vk0) obj3).compare(obj, obj2);
                return iCompare != 0 ? iCompare : z11.h(Integer.valueOf(((m81) obj2).q), Integer.valueOf(((m81) obj).q));
            case 1:
                int iCompare2 = ((bg0) obj3).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : z11.h(Long.valueOf(((m81) obj2).i), Long.valueOf(((m81) obj).i));
            case 2:
                int iCompare3 = ((wk0) obj3).compare(obj, obj2);
                return iCompare3 != 0 ? iCompare3 : z11.h(Boolean.valueOf(((m81) obj2).o), Boolean.valueOf(((m81) obj).o));
            case 3:
                int iCompare4 = ((xk0) obj3).compare(obj, obj2);
                return iCompare4 != 0 ? iCompare4 : z11.h(Double.valueOf(((cm0) obj).g), Double.valueOf(((cm0) obj2).g));
            case 4:
                int iCompare5 = ((vk0) obj3).compare(obj, obj2);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                String string = ((Network) obj).toString();
                string.getClass();
                Integer numA0 = ww0.a0(string, 10);
                Integer numValueOf = Integer.valueOf(numA0 != null ? numA0.intValue() : -1);
                String string2 = ((Network) obj2).toString();
                string2.getClass();
                Integer numA02 = ww0.a0(string2, 10);
                return z11.h(numValueOf, Integer.valueOf(numA02 != null ? numA02.intValue() : -1));
            case 5:
                int iCompare6 = ((vk0) obj3).compare(obj, obj2);
                if (iCompare6 != 0) {
                    return iCompare6;
                }
                String string3 = ((Network) obj).toString();
                string3.getClass();
                Integer numA03 = ww0.a0(string3, 10);
                Integer numValueOf2 = Integer.valueOf(numA03 != null ? numA03.intValue() : -1);
                String string4 = ((Network) obj2).toString();
                string4.getClass();
                Integer numA04 = ww0.a0(string4, 10);
                return z11.h(numValueOf2, Integer.valueOf(numA04 != null ? numA04.intValue() : -1));
            case 6:
                int iCompare7 = ((xk0) obj3).compare(obj, obj2);
                if (iCompare7 != 0) {
                    return iCompare7;
                }
                String str = ((e7) obj).b;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = ((e7) obj2).b.toLowerCase(locale);
                lowerCase2.getClass();
                return z11.h(lowerCase, lowerCase2);
            case 7:
                int iCompare8 = ((xk0) obj3).compare(obj, obj2);
                return iCompare8 != 0 ? iCompare8 : z11.h(Integer.valueOf(((t01) ((Map.Entry) obj2).getKey()).e), Integer.valueOf(((t01) ((Map.Entry) obj).getKey()).e));
            case 8:
                int iCompare9 = ((wk0) obj3).compare(obj, obj2);
                return iCompare9 != 0 ? iCompare9 : z11.h(Integer.valueOf(((m81) obj).k), Integer.valueOf(((m81) obj2).k));
            case 9:
                int iCompare10 = ((wk0) obj3).compare(obj, obj2);
                return iCompare10 != 0 ? iCompare10 : z11.h(((m81) obj).c, ((m81) obj2).c);
            case 10:
                int iCompare11 = ((wk0) obj3).compare(obj, obj2);
                return iCompare11 != 0 ? iCompare11 : z11.h(((m81) obj).d, ((m81) obj2).d);
            case 11:
                int iCompare12 = ((wk0) obj3).compare(obj, obj2);
                return iCompare12 != 0 ? iCompare12 : z11.h(Integer.valueOf(((m81) obj).e), Integer.valueOf(((m81) obj2).e));
            case 12:
                int iCompare13 = ((vk0) obj3).compare(obj, obj2);
                return iCompare13 != 0 ? iCompare13 : z11.h(Long.valueOf(((m81) obj2).i), Long.valueOf(((m81) obj).i));
            case 13:
                int iCompare14 = ((wk0) obj3).compare(obj, obj2);
                return iCompare14 != 0 ? iCompare14 : z11.h(Boolean.valueOf(((m81) obj2).o), Boolean.valueOf(((m81) obj).o));
            case 14:
                int iCompare15 = ((wk0) obj3).compare(obj, obj2);
                return iCompare15 != 0 ? iCompare15 : z11.h(Boolean.valueOf(!((m81) obj2).n), Boolean.valueOf(!((m81) obj).n));
            case 15:
                int iCompare16 = ((vk0) obj3).compare(obj, obj2);
                return iCompare16 != 0 ? iCompare16 : z11.h(Long.valueOf(((m81) obj2).i), Long.valueOf(((m81) obj).i));
            default:
                List list = (List) obj3;
                String string5 = pw0.L0(((m81) obj).b).toString();
                Locale locale2 = Locale.US;
                locale2.getClass();
                String lowerCase3 = string5.toLowerCase(locale2);
                lowerCase3.getClass();
                int iIndexOf = list.indexOf(lowerCase3);
                if (iIndexOf < 0) {
                    iIndexOf = list.size();
                }
                Integer numValueOf3 = Integer.valueOf(iIndexOf);
                String lowerCase4 = pw0.L0(((m81) obj2).b).toString().toLowerCase(locale2);
                lowerCase4.getClass();
                int iIndexOf2 = list.indexOf(lowerCase4);
                if (iIndexOf2 < 0) {
                    iIndexOf2 = list.size();
                }
                return z11.h(numValueOf3, Integer.valueOf(iIndexOf2));
        }
    }
}
