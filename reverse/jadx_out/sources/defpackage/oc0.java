package defpackage;

import com.kiberportal.lite.PortalVpnService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class oc0 implements cz {
    public final /* synthetic */ int d;

    public /* synthetic */ oc0(int i) {
        this.d = i;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        Object next;
        ck0 ck0Var;
        String str;
        boolean z = false;
        switch (this.d) {
            case 0:
                String str2 = (String) obj;
                str2.getClass();
                if (!pw0.s0(str2) && pc0.b(str2)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                List list = (List) obj;
                boolean z2 = PortalVpnService.Y1;
                list.getClass();
                ArrayList arrayList = new ArrayList(kg.h0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((qj0) it.next()).b));
                }
                return Integer.valueOf(ig.M0(ig.O0(arrayList)).size());
            case 2:
                List list2 = (List) obj;
                boolean z3 = PortalVpnService.Y1;
                list2.getClass();
                Iterator it2 = list2.iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    if (it2.hasNext()) {
                        int iE1 = PortalVpnService.e1(((qj0) next).d);
                        do {
                            Object next2 = it2.next();
                            int iE12 = PortalVpnService.e1(((qj0) next2).d);
                            if (iE1 > iE12) {
                                next = next2;
                                iE1 = iE12;
                            }
                        } while (it2.hasNext());
                    }
                } else {
                    next = null;
                }
                qj0 qj0Var = (qj0) next;
                str = qj0Var != null ? qj0Var.d : null;
                return Integer.valueOf(-PortalVpnService.e1(str != null ? str : ""));
            case 3:
                List list3 = (List) obj;
                boolean z4 = PortalVpnService.Y1;
                list3.getClass();
                ArrayList arrayList2 = new ArrayList(kg.h0(list3, 10));
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    String lowerCase = ((qj0) it3.next()).c.a.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    arrayList2.add(lowerCase);
                }
                return Integer.valueOf(ig.M0(ig.O0(arrayList2)).size());
            case 4:
                List list4 = (List) obj;
                boolean z5 = PortalVpnService.Y1;
                list4.getClass();
                qj0 qj0Var2 = (qj0) ig.t0(list4);
                return Integer.valueOf(-PortalVpnService.a6(qj0Var2 != null ? qj0Var2.b : 65535));
            case 5:
                List<qj0> list5 = (List) obj;
                boolean z6 = PortalVpnService.Y1;
                list5.getClass();
                ArrayList arrayList3 = new ArrayList(kg.h0(list5, 10));
                for (qj0 qj0Var3 : list5) {
                    StringBuilder sb = new StringBuilder();
                    c40.p(gg0.e(qj0Var3.a, "[", "]"), Locale.ROOT, sb, '|');
                    sb.append(PortalVpnService.o3(qj0Var3.g));
                    arrayList3.add(sb.toString());
                }
                return Integer.valueOf(ig.M0(ig.O0(arrayList3)).size());
            case 6:
                List list6 = (List) obj;
                boolean z7 = PortalVpnService.Y1;
                list6.getClass();
                qj0 qj0Var4 = (qj0) ig.t0(list6);
                if (qj0Var4 != null && (ck0Var = qj0Var4.c) != null) {
                    str = ck0Var.a;
                }
                return Integer.valueOf(PortalVpnService.Y5(str != null ? str : ""));
            case 7:
                qj0 qj0Var5 = (qj0) obj;
                boolean z8 = PortalVpnService.Y1;
                qj0Var5.getClass();
                return qj0Var5.c.a + '@' + qj0Var5.a + ':' + qj0Var5.b;
            case 8:
                m81 m81Var = (m81) obj;
                boolean z9 = PortalVpnService.Y1;
                m81Var.getClass();
                if (tf.Z1(m81Var) && !xw0.d0(m81Var.b, "masque")) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 9:
                m81 m81Var2 = (m81) obj;
                boolean z10 = PortalVpnService.Y1;
                m81Var2.getClass();
                Pattern patternCompile = Pattern.compile("(?im)^PrivateKey\\s*=\\s*(.+)$");
                patternCompile.getClass();
                String str3 = m81Var2.g;
                str3.getClass();
                Matcher matcher = patternCompile.matcher(str3);
                matcher.getClass();
                ra0 ra0VarA = z30.a(matcher, 0, str3);
                if (ra0VarA == null || (str = (String) ig.u0(ra0VarA.a(), 1)) == null) {
                    return null;
                }
                return pw0.L0(str).toString();
            case 10:
                qj0 qj0Var6 = (qj0) obj;
                boolean z11 = PortalVpnService.Y1;
                qj0Var6.getClass();
                return Boolean.valueOf(pw0.m0(qj0Var6.a, ':'));
            case 11:
                qj0 qj0Var7 = (qj0) obj;
                boolean z12 = PortalVpnService.Y1;
                qj0Var7.getClass();
                return qj0Var7.a;
            case 12:
                m11 m11Var = (m11) obj;
                boolean z13 = PortalVpnService.Y1;
                m11Var.getClass();
                return ((String) m11Var.d) + '@' + ((String) m11Var.e) + '=' + String.format("%.1f", Arrays.copyOf(new Object[]{m11Var.f}, 1));
            case 13:
                String str4 = (String) obj;
                boolean z14 = PortalVpnService.Y1;
                return gg0.d(str4, str4);
            case 14:
                boolean z15 = PortalVpnService.Y1;
                ((String) obj).getClass();
                return Boolean.valueOf(!pw0.s0(r9));
            case 15:
                tj0 tj0Var = (tj0) obj;
                boolean z16 = PortalVpnService.Y1;
                tj0Var.getClass();
                return Boolean.valueOf(pw0.m0(tj0Var.a, ':'));
            case 16:
                boolean z17 = PortalVpnService.Y1;
                ((tj0) obj).getClass();
                return Boolean.valueOf(!r9.c.equals("scan"));
            case 17:
                tj0 tj0Var2 = (tj0) obj;
                boolean z18 = PortalVpnService.Y1;
                tj0Var2.getClass();
                Integer num = tj0Var2.b;
                String str5 = num != null ? ":" + num : "";
                StringBuilder sb2 = new StringBuilder();
                sb2.append(tj0Var2.a);
                sb2.append(str5);
                sb2.append('(');
                return c40.l(sb2, tj0Var2.c, ')');
            case 18:
                ak0 ak0Var = (ak0) obj;
                boolean z19 = PortalVpnService.Y1;
                ak0Var.getClass();
                return Integer.valueOf(ak0Var.b);
            case 19:
                ak0 ak0Var2 = (ak0) obj;
                boolean z20 = PortalVpnService.Y1;
                ak0Var2.getClass();
                return PortalVpnService.E4(ak0Var2);
            case 20:
                qj0 qj0Var8 = (qj0) obj;
                boolean z21 = PortalVpnService.Y1;
                qj0Var8.getClass();
                return qj0Var8.c.a + '@' + qj0Var8.a + ':' + qj0Var8.b;
            case 21:
                kk0 kk0Var = (kk0) obj;
                boolean z22 = PortalVpnService.Y1;
                kk0Var.getClass();
                return String.valueOf(kk0Var.c);
            case 22:
                kk0 kk0Var2 = (kk0) obj;
                boolean z23 = PortalVpnService.Y1;
                kk0Var2.getClass();
                StringBuilder sb3 = new StringBuilder();
                String str6 = kk0Var2.a;
                Locale locale = Locale.ROOT;
                c40.p(str6, locale, sb3, '|');
                String lowerCase2 = kk0Var2.b.toLowerCase(locale);
                lowerCase2.getClass();
                sb3.append(lowerCase2);
                return sb3.toString();
            case 23:
                kk0 kk0Var3 = (kk0) obj;
                boolean z24 = PortalVpnService.Y1;
                kk0Var3.getClass();
                String lowerCase3 = kk0Var3.a.toLowerCase(Locale.ROOT);
                lowerCase3.getClass();
                return lowerCase3;
            case 24:
                kk0 kk0Var4 = (kk0) obj;
                boolean z25 = PortalVpnService.Y1;
                kk0Var4.getClass();
                StringBuilder sb4 = new StringBuilder();
                c40.p(kk0Var4.b, Locale.ROOT, sb4, '|');
                sb4.append(kk0Var4.c);
                return sb4.toString();
            case 25:
                kk0 kk0Var5 = (kk0) obj;
                boolean z26 = PortalVpnService.Y1;
                kk0Var5.getClass();
                String strO3 = PortalVpnService.o3(kk0Var5.e);
                boolean zS0 = pw0.s0(strO3);
                String str7 = kk0Var5.b;
                if (zS0) {
                    String lowerCase4 = str7.toLowerCase(Locale.ROOT);
                    lowerCase4.getClass();
                    return lowerCase4;
                }
                StringBuilder sb5 = new StringBuilder();
                String lowerCase5 = str7.toLowerCase(Locale.ROOT);
                lowerCase5.getClass();
                sb5.append(lowerCase5);
                sb5.append("|sni=");
                sb5.append(strO3);
                return sb5.toString();
            case 26:
                kk0 kk0Var6 = (kk0) obj;
                boolean z27 = PortalVpnService.Y1;
                kk0Var6.getClass();
                StringBuilder sb6 = new StringBuilder();
                c40.p(kk0Var6.a, Locale.ROOT, sb6, '|');
                sb6.append(kk0Var6.c);
                return sb6.toString();
            case 27:
                qj0 qj0Var9 = (qj0) obj;
                boolean z28 = PortalVpnService.Y1;
                qj0Var9.getClass();
                return Integer.valueOf(PortalVpnService.e1(qj0Var9.d));
            case 28:
                qj0 qj0Var10 = (qj0) obj;
                boolean z29 = PortalVpnService.Y1;
                qj0Var10.getClass();
                return Integer.valueOf(PortalVpnService.Y5(qj0Var10.c.a));
            default:
                qj0 qj0Var11 = (qj0) obj;
                boolean z30 = PortalVpnService.Y1;
                qj0Var11.getClass();
                return Integer.valueOf(PortalVpnService.a6(qj0Var11.b));
        }
    }

    public /* synthetic */ oc0(int i, Object obj) {
        this.d = i;
    }
}
