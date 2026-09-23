package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class qq0 {
    public static final List a = jg.c0(new ug0("1.1.1.1", 443), new ug0("1.0.0.1", 443), new ug0("8.8.8.8", 443));

    public static String a(Network network) {
        String string;
        String string2 = network.toString();
        if (string2 == null || (string = pw0.L0(string2).toString()) == null || pw0.s0(string)) {
            return null;
        }
        return string;
    }

    public static Boolean b(ConnectivityManager connectivityManager, Network network, boolean z) {
        boolean zIsConnected;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
        if (networkCapabilities == null) {
            return null;
        }
        boolean z2 = false;
        if ((z && !networkCapabilities.hasTransport(0)) || networkCapabilities.hasTransport(4)) {
            return null;
        }
        List list = a;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ug0 ug0Var = (ug0) it.next();
                String str = (String) ug0Var.d;
                int iIntValue = ((Number) ug0Var.e).intValue();
                try {
                    Socket socketCreateSocket = network.getSocketFactory().createSocket();
                    try {
                        socketCreateSocket.connect(new InetSocketAddress(str, iIntValue), 700);
                        zIsConnected = socketCreateSocket.isConnected();
                        socketCreateSocket.close();
                    } finally {
                    }
                } catch (Throwable unused) {
                    zIsConnected = false;
                }
                if (zIsConnected) {
                    z2 = true;
                    break;
                }
            }
        }
        return Boolean.valueOf(true ^ z2);
    }
}
