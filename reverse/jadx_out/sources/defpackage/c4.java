package defpackage;

import android.content.pm.PackageInfo;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.kiberportal.lite.PortalVpnService;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class c4 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ c4(int i) {
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return z11.h(((PackageInfo) obj).packageName, ((PackageInfo) obj2).packageName);
            case 1:
                String str = ((z3) obj).b;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = ((z3) obj2).b.toLowerCase(locale);
                lowerCase2.getClass();
                return z11.h(lowerCase, lowerCase2);
            case 2:
                return z11.h(Integer.valueOf(((c9) obj).b), Integer.valueOf(((c9) obj2).b));
            case 3:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                str2.getClass();
                str3.getClass();
                int iMin = Math.min(str2.length(), str3.length());
                int i = 4;
                while (true) {
                    if (i >= iMin) {
                        int length = str2.length();
                        int length2 = str3.length();
                        if (length == length2) {
                            return 0;
                        }
                        if (length < length2) {
                            return -1;
                        }
                    } else {
                        char cCharAt = str2.charAt(i);
                        char cCharAt2 = str3.charAt(i);
                        if (cCharAt == cCharAt2) {
                            i++;
                        } else if (a40.j(cCharAt, cCharAt2) < 0) {
                            return -1;
                        }
                    }
                }
                return 1;
            case 4:
                return z11.h((Comparable) ((Map.Entry) obj2).getValue(), (Comparable) ((Map.Entry) obj).getValue());
            case 5:
                return z11.h(Integer.valueOf(((rf) obj2).b), Integer.valueOf(((rf) obj).b));
            case 6:
                return z11.h(Integer.valueOf(((mf) ((ug0) obj2).e).a), Integer.valueOf(((mf) ((ug0) obj).e).a));
            case 7:
                return z11.h(Double.valueOf(((m81) obj).r), Double.valueOf(((m81) obj2).r));
            case 8:
                j81 j81Var = (j81) obj2;
                j81 j81Var2 = (j81) obj;
                return z11.h(Boolean.valueOf(j81Var.b > 0 || j81Var.e > 0), Boolean.valueOf(j81Var2.b > 0 || j81Var2.e > 0));
            case 9:
                return z11.h(Boolean.valueOf(!((m81) obj2).n), Boolean.valueOf(!((m81) obj).n));
            case 10:
                WeakHashMap weakHashMap = w41.a;
                float fM = l41.m((View) obj);
                float fM2 = l41.m((View) obj2);
                if (fM > fM2) {
                    return -1;
                }
                return fM < fM2 ? 1 : 0;
            case 11:
                gp gpVar = (gp) obj;
                gp gpVar2 = (gp) obj2;
                int i2 = gpVar.a - gpVar2.a;
                return i2 == 0 ? gpVar.b - gpVar2.b : i2;
            case 12:
                return z11.h(Boolean.valueOf(((e7) obj2).f), Boolean.valueOf(((e7) obj).f));
            case 13:
                String str4 = ((e7) obj).b;
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = str4.toLowerCase(locale2);
                lowerCase3.getClass();
                String lowerCase4 = ((e7) obj2).b.toLowerCase(locale2);
                lowerCase4.getClass();
                return z11.h(lowerCase3, lowerCase4);
            case 14:
                rz rzVar = (rz) obj;
                rz rzVar2 = (rz) obj2;
                RecyclerView recyclerView = rzVar.d;
                if ((recyclerView == null) == (rzVar2.d == null)) {
                    boolean z = rzVar.a;
                    if (z == rzVar2.a) {
                        int i3 = rzVar2.b - rzVar.b;
                        if (i3 != 0) {
                            return i3;
                        }
                        int i4 = rzVar.c - rzVar2.c;
                        if (i4 != 0) {
                            return i4;
                        }
                        return 0;
                    }
                    if (z) {
                        return -1;
                    }
                } else if (recyclerView != null) {
                    return -1;
                }
                return 1;
            case 15:
                return z11.h(Long.valueOf(((m81) obj2).j), Long.valueOf(((m81) obj).j));
            case 16:
                return z11.h(Integer.valueOf(dg0.a((yf0) ((d30) obj).b)), Integer.valueOf(dg0.a((yf0) ((d30) obj2).b)));
            case 17:
                return z11.h(Integer.valueOf(!((xf0) obj).a.equals("api-legacy") ? 1 : 0), Integer.valueOf(!((xf0) obj2).a.equals("api-legacy") ? 1 : 0));
            case 18:
                return z11.h(Integer.valueOf(((ak0) obj).b), Integer.valueOf(((ak0) obj2).b));
            case 19:
                return z11.h(Integer.valueOf(PortalVpnService.a6(((Number) obj).intValue())), Integer.valueOf(PortalVpnService.a6(((Number) obj2).intValue())));
            case 20:
                return z11.h(Integer.valueOf(PortalVpnService.a6(((qj0) obj).b)), Integer.valueOf(PortalVpnService.a6(((qj0) obj2).b)));
            case 21:
                return z11.h((Double) ((ug0) obj).e, (Double) ((ug0) obj2).e);
            case 22:
                return z11.h(Integer.valueOf(((m81) obj).k), Integer.valueOf(((m81) obj2).k));
            case 23:
                Integer num = 0;
                String str5 = ((qj0) obj2).d;
                Integer num2 = xw0.d0(str5, "last-success-exact") ? 3 : xw0.d0(str5, "last-success") ? 2 : xw0.d0(str5, "verified-config") ? 1 : num;
                String str6 = ((qj0) obj).d;
                if (xw0.d0(str6, "last-success-exact")) {
                    num = 3;
                } else if (xw0.d0(str6, "last-success")) {
                    num = 2;
                } else if (xw0.d0(str6, "verified-config")) {
                    num = 1;
                }
                return z11.h(num2, num);
            case 24:
                return z11.h(Boolean.valueOf(((m81) obj2).o), Boolean.valueOf(((m81) obj).o));
            case 25:
                return z11.h((Comparable) ((m11) obj2).e, (Comparable) ((m11) obj).e);
            case 26:
                return z11.h(Integer.valueOf(((mm0) obj).g), Integer.valueOf(((mm0) obj2).g));
            case 27:
                return z11.h(Integer.valueOf(((mm0) obj).g), Integer.valueOf(((mm0) obj2).g));
            case 28:
                return z11.h(Integer.valueOf(((mm0) obj).i), Integer.valueOf(((mm0) obj2).i));
            default:
                return z11.h(Long.valueOf(((m81) obj2).j), Long.valueOf(((m81) obj).j));
        }
    }

    public /* synthetic */ c4(PortalVpnService portalVpnService, int i) {
        this.a = i;
    }
}
