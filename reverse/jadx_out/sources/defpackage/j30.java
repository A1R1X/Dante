package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.util.Log;
import com.kiberportal.lite.MainActivity;
import com.kiberportal.lite.PortalVpnService;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class j30 extends ConnectivityManager.NetworkCallback {
    public static final /* synthetic */ int c = 0;
    public final /* synthetic */ int a;
    public final Object b;

    public j30(l00 l00Var) {
        this.a = 0;
        this.b = l00Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 1:
                network.getClass();
                MainActivity mainActivity = (MainActivity) obj;
                mainActivity.X0 = network;
                Log.i("PortalWARP", "VPN Network Available: " + network + " (" + mainActivity.I(network) + ')');
                break;
            case 2:
            default:
                super.onAvailable(network);
                break;
            case 3:
                network.getClass();
                PortalVpnService.a2((PortalVpnService) obj, network, null, 6);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                network.getClass();
                networkCapabilities.getClass();
                sb.g().c(v91.a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
                ((l00) obj).h(yj.a);
                break;
            case 1:
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                break;
            case 2:
                network.getClass();
                networkCapabilities.getClass();
                sb.g().c(sd0.a, "Network capabilities changed: " + networkCapabilities);
                rd0 rd0Var = (rd0) obj;
                rd0Var.b(Build.VERSION.SDK_INT >= 28 ? new qd0(networkCapabilities.hasCapability(12), networkCapabilities.hasCapability(16), !networkCapabilities.hasCapability(11), networkCapabilities.hasCapability(18)) : sd0.a(rd0Var.f));
                break;
            case 3:
                network.getClass();
                networkCapabilities.getClass();
                PortalVpnService.a2((PortalVpnService) obj, network, networkCapabilities, 4);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        int i = this.a;
        Object obj = this.b;
        network.getClass();
        switch (i) {
            case 0:
                sb.g().c(v91.a, "NetworkRequestConstraintController onLost callback");
                ((l00) obj).h(new zj(7));
                break;
            case 1:
                MainActivity mainActivity = (MainActivity) obj;
                if (a40.a(mainActivity.X0, network)) {
                    mainActivity.X0 = null;
                    break;
                }
                break;
            case 2:
                sb.g().c(sd0.a, "Network connection lost");
                rd0 rd0Var = (rd0) obj;
                rd0Var.b(sd0.a(rd0Var.f));
                break;
            default:
                PortalVpnService.a2((PortalVpnService) obj, network, null, 2);
                break;
        }
    }

    public /* synthetic */ j30(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
