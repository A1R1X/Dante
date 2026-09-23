package defpackage;

import android.net.Network;
import com.kiberportal.lite.PortalVpnService;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class uh0 implements Callable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ Network c;

    public /* synthetic */ uh0(Network network, PortalVpnService portalVpnService, String str) {
        this.b = str;
        this.c = network;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws UnknownHostException {
        InetAddress[] allByName;
        int i = this.a;
        Network network = this.c;
        String str = this.b;
        switch (i) {
            case 0:
                boolean z = PortalVpnService.Y1;
                if (network == null || (allByName = network.getAllByName(str)) == null) {
                    allByName = InetAddress.getAllByName(str);
                }
                allByName.getClass();
                List listA0 = o8.a0(allByName);
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listA0) {
                    InetAddress inetAddress = (InetAddress) obj;
                    String hostAddress = inetAddress.getHostAddress();
                    if (hostAddress == null) {
                        hostAddress = inetAddress.toString();
                        hostAddress.getClass();
                    }
                    if (hashSet.add(hostAddress)) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            default:
                return PortalVpnService.u4(str, network, 2500L);
        }
    }

    public /* synthetic */ uh0(Network network, String str) {
        this.c = network;
        this.b = str;
    }
}
