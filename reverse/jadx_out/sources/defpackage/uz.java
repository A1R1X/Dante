package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class uz {
    public static final List a = jg.c0("lo", "dummy", "sit", "ip6tnl", "ip_vti", "ip6_vti", "tun", "tap", "ppp", "v4-", "clat", "rmnet", "ccmni", "wwan", "seth", "epdg", "ims", "aware_data", "nan", "ifb", "gre");

    public static vz a(String str) {
        Locale locale = Locale.US;
        String strJ = gg0.j(locale, str, locale);
        return (xw0.j0(strJ, "rndis", false) || xw0.j0(strJ, "usb", false) || xw0.j0(strJ, "ncm", false)) ? vz.g : (xw0.j0(strJ, "bt-pan", false) || xw0.j0(strJ, "bnep", false)) ? vz.h : xw0.j0(strJ, "p2p", false) ? vz.i : (xw0.j0(strJ, "ap", false) || xw0.j0(strJ, "softap", false) || xw0.j0(strJ, "swlan", false) || xw0.j0(strJ, "wlan", false) || xw0.j0(strJ, "wigig", false)) ? vz.f : xw0.j0(strJ, "eth", false) ? vz.j : vz.k;
    }

    public static mo b(Context context) {
        Object rq0Var;
        Object rq0Var2;
        Object rq0Var3;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        if (connectivityManager == null) {
            du duVar = du.d;
            return new mo(duVar, duVar);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        try {
            rq0Var = connectivityManager.getAllNetworks();
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        Object obj = new Network[0];
        if (rq0Var instanceof rq0) {
            rq0Var = obj;
        }
        for (Network network : (Network[]) rq0Var) {
            try {
                LinkProperties linkProperties = connectivityManager.getLinkProperties(network);
                rq0Var2 = linkProperties != null ? linkProperties.getInterfaceName() : null;
            } catch (Throwable th2) {
                rq0Var2 = new rq0(th2);
            }
            if (rq0Var2 instanceof rq0) {
                rq0Var2 = null;
            }
            String str = (String) rq0Var2;
            String string = str != null ? pw0.L0(str).toString() : null;
            if (string == null) {
                string = "";
            }
            if (string.length() != 0) {
                try {
                    rq0Var3 = connectivityManager.getNetworkCapabilities(network);
                } catch (Throwable th3) {
                    rq0Var3 = new rq0(th3);
                }
                NetworkCapabilities networkCapabilities = (NetworkCapabilities) (rq0Var3 instanceof rq0 ? null : rq0Var3);
                if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                    if (!networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(4)) {
                        linkedHashSet2.add(string);
                    } else {
                        linkedHashSet.add(string);
                    }
                }
            }
        }
        return new mo(linkedHashSet, linkedHashSet2);
    }

    public static String c(Context context) {
        Object rq0Var;
        mo moVarB = b(context);
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                rq0Var = Collections.list(networkInterfaces);
                rq0Var.getClass();
            } else {
                rq0Var = null;
            }
            if (rq0Var == null) {
                rq0Var = au.d;
            }
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        Throwable thA = sq0.a(rq0Var);
        if (thA == null) {
            List list = (List) rq0Var;
            return list.isEmpty() ? "интерфейсы не перечислились (пустой список)" : ig.x0(list, "; ", new n(4, moVarB), 30);
        }
        return "перечислить интерфейсы не удалось: " + thA.getMessage();
    }

    public static List d(Context context) {
        Object rq0Var;
        Object rq0Var2;
        String strE;
        Object obj = au.d;
        mo moVarB = b(context);
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                rq0Var = Collections.list(networkInterfaces);
                rq0Var.getClass();
            } else {
                rq0Var = null;
            }
            if (rq0Var == null) {
                rq0Var = obj;
            }
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (!(rq0Var instanceof rq0)) {
            obj = rq0Var;
        }
        ArrayList arrayList = new ArrayList();
        for (NetworkInterface networkInterface : (List) obj) {
            try {
                rq0Var2 = networkInterface.getName();
            } catch (Throwable th2) {
                rq0Var2 = new rq0(th2);
            }
            if (rq0Var2 instanceof rq0) {
                rq0Var2 = null;
            }
            String str = (String) rq0Var2;
            String string = str != null ? pw0.L0(str).toString() : null;
            if (string == null) {
                string = "";
            }
            if (string.length() != 0 && !f(string)) {
                networkInterface.getClass();
                if (g(networkInterface) && (strE = e(networkInterface)) != null && !((Set) moVarB.e).contains(string)) {
                    arrayList.add(new tz(strE, string, ((Set) moVarB.d).contains(string) ? vz.l : a(string)));
                }
            }
        }
        return ig.G0(arrayList, z11.g(new j7(21), new j7(22)));
    }

    public static String e(NetworkInterface networkInterface) {
        Object rq0Var;
        Object obj;
        String hostAddress;
        byte[] address;
        Object obj2 = au.d;
        try {
            Enumeration<InetAddress> inetAddresses = networkInterface.getInetAddresses();
            if (inetAddresses != null) {
                rq0Var = Collections.list(inetAddresses);
                rq0Var.getClass();
            } else {
                rq0Var = null;
            }
            if (rq0Var == null) {
                rq0Var = obj2;
            }
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (!(rq0Var instanceof rq0)) {
            obj2 = rq0Var;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : (List) obj2) {
            if (obj3 instanceof Inet4Address) {
                arrayList.add(obj3);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            Inet4Address inet4Address = (Inet4Address) obj;
            if (!inet4Address.isLoopbackAddress() && !inet4Address.isAnyLocalAddress() && !inet4Address.isLinkLocalAddress() && ((address = inet4Address.getAddress()) == null || address.length != 4 || (address[0] & 255) != 192 || (address[1] & 255) != 0 || (address[2] & 255) != 0 || (address[3] & 255) >= 8)) {
                break;
            }
        }
        Inet4Address inet4Address2 = (Inet4Address) obj;
        if (inet4Address2 == null || (hostAddress = inet4Address2.getHostAddress()) == null || pw0.s0(hostAddress)) {
            return null;
        }
        return hostAddress;
    }

    public static boolean f(String str) {
        Locale locale = Locale.US;
        String strJ = gg0.j(locale, str, locale);
        List list = a;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (xw0.j0(strJ, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean g(NetworkInterface networkInterface) {
        Object rq0Var;
        try {
            rq0Var = Boolean.valueOf(networkInterface.isUp() && !networkInterface.isLoopback());
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        Object obj = Boolean.FALSE;
        if (rq0Var instanceof rq0) {
            rq0Var = obj;
        }
        return ((Boolean) rq0Var).booleanValue();
    }
}
