package defpackage;

import android.content.pm.ApplicationInfo;
import com.kiberportal.lite.PortalVpnService;
import com.kiberportal.lite.SettingsActivity;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class gj0 implements cz {
    public final /* synthetic */ int d;

    public /* synthetic */ gj0(int i) {
        this.d = i;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        String string;
        switch (this.d) {
            case 0:
                qj0 qj0Var = (qj0) obj;
                boolean z = PortalVpnService.Y1;
                qj0Var.getClass();
                return qj0Var.c.a + '@' + qj0Var.a + ':' + qj0Var.b;
            case 1:
                boolean z2 = PortalVpnService.Y1;
                ((m81) obj).getClass();
                return Boolean.valueOf(!r9.n);
            case 2:
                qj0 qj0Var2 = (qj0) obj;
                boolean z3 = PortalVpnService.Y1;
                qj0Var2.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append(qj0Var2.a);
                sb.append(':');
                sb.append(qj0Var2.b);
                sb.append('(');
                return c40.l(sb, qj0Var2.d, ')');
            case 3:
                Byte b = (Byte) obj;
                b.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b}, 1));
            case 4:
                return Boolean.valueOf(obj == null);
            case 5:
                return obj;
            case 6:
                af afVar = (af) obj;
                int i = SettingsActivity.N0;
                afVar.getClass();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(afVar.b);
                sb2.append(" — ");
                String str = afVar.a;
                sb2.append(pw0.F0(str, '|', str));
                return sb2.toString();
            case 7:
                String str2 = ((ApplicationInfo) obj).packageName;
                if (str2 == null || (string = pw0.L0(str2).toString()) == null) {
                    return null;
                }
                String lowerCase = string.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                return lowerCase;
            case 8:
                String str3 = (String) obj;
                str3.getClass();
                Collection collectionValues = u01.a.values();
                collectionValues.getClass();
                if (!collectionValues.isEmpty()) {
                    Iterator it = collectionValues.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            List list = (List) it.next();
                            list.getClass();
                            if (!list.isEmpty()) {
                                Iterator it2 = list.iterator();
                                while (it2.hasNext()) {
                                    if (pw0.l0(str3, (CharSequence) it2.next(), false)) {
                                        z = true;
                                    }
                                }
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 9:
                String str4 = (String) obj;
                return gg0.d(str4, str4);
            case 10:
                String str5 = (String) obj;
                str5.getClass();
                return pw0.L0(pw0.H0(str5, '#')).toString();
            case 11:
                ((String) obj).getClass();
                return Boolean.valueOf(!pw0.s0(r9));
            case 12:
                String str6 = (String) obj;
                str6.getClass();
                String lowerCase2 = str6.toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                String strM0 = pw0.M0(pw0.H0(pw0.H0(pw0.H0(pw0.x0(pw0.x0(lowerCase2, "https://"), "http://"), '/'), '?'), '#'), '.');
                if (!pw0.s0(strM0)) {
                    Pattern patternCompile = Pattern.compile("^[a-z0-9.-]+$");
                    patternCompile.getClass();
                    if (patternCompile.matcher(strM0).matches() && pw0.m0(strM0, '.') && !pw0.l0(strM0, "..", false) && !xw0.j0(strM0, "-", false) && !xw0.c0(strM0, "-", false)) {
                        return strM0;
                    }
                }
                return "";
            case 13:
                ((String) obj).getClass();
                return Boolean.valueOf(!pw0.s0(r9));
            case 14:
                ug0 ug0Var = (ug0) obj;
                ug0Var.getClass();
                return (CharSequence) ug0Var.d;
            case 15:
                ug0 ug0Var2 = (ug0) obj;
                ug0Var2.getClass();
                return (CharSequence) ug0Var2.d;
            case 16:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object key = entry.getKey();
                key.getClass();
                Object value = entry.getValue();
                value.getClass();
                StringBuilder sb3 = new StringBuilder();
                Set set = g61.v;
                sb3.append(v21.a((String) key));
                sb3.append('=');
                sb3.append(v21.a((String) value));
                return sb3.toString();
            case 17:
                String str7 = (String) obj;
                return gg0.d(str7, str7);
            case 18:
                String str8 = (String) obj;
                str8.getClass();
                return Boolean.valueOf(str8.length() > 0);
            case 19:
                String str9 = (String) obj;
                str9.getClass();
                return Boolean.valueOf(xw0.j0(str9, "#", false));
            case 20:
                String str10 = (String) obj;
                str10.getClass();
                Set set2 = g61.v;
                return v21.g(str10);
            case 21:
                String str11 = (String) obj;
                return gg0.d(str11, str11);
            case 22:
                String str12 = (String) obj;
                str12.getClass();
                return Boolean.valueOf(xw0.j0(str12, "#", false) || xw0.j0(str12, "//", false));
            case 23:
                String str13 = (String) obj;
                str13.getClass();
                return pw0.L0(pw0.P0(str13, '#', '/')).toString();
            case 24:
                String str14 = (String) obj;
                str14.getClass();
                int iP0 = pw0.p0(str14, ':', 0, 6);
                if (iP0 <= 0) {
                    return null;
                }
                return new ug0(pw0.L0(str14.substring(0, iP0)).toString(), pw0.L0(str14.substring(iP0 + 1)).toString());
            case 25:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                return ((String) entry2.getKey()) + " — " + ((Number) entry2.getValue()).intValue();
            case 26:
                InetAddress inetAddress = (InetAddress) obj;
                inetAddress.getClass();
                String hostAddress = inetAddress.getHostAddress();
                if (hostAddress != null) {
                    return hostAddress;
                }
                String string2 = inetAddress.toString();
                string2.getClass();
                return string2;
            case 27:
                ((Integer) obj).getClass();
                return r21.a;
            case 28:
                f71 f71Var = (f71) obj;
                f71Var.getClass();
                return f71Var.a;
            default:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
        }
    }
}
