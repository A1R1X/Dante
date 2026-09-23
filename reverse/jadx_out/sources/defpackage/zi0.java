package defpackage;

import android.net.Network;
import com.kiberportal.lite.PortalVpnService;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class zi0 implements cz {
    public final /* synthetic */ int d;
    public final /* synthetic */ Network e;

    public /* synthetic */ zi0(PortalVpnService portalVpnService, Network network, int i) {
        this.d = i;
        this.e = network;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        int i = this.d;
        Network network = this.e;
        String str = (String) obj;
        switch (i) {
            case 0:
                boolean z = PortalVpnService.Y1;
                str.getClass();
                List listV4 = PortalVpnService.v4(4, network, str);
                ArrayList arrayList = new ArrayList();
                Iterator it = listV4.iterator();
                while (it.hasNext()) {
                    String hostAddress = ((InetAddress) it.next()).getHostAddress();
                    String strH0 = hostAddress != null ? pw0.H0(hostAddress, '%') : null;
                    if (strH0 != null) {
                        arrayList.add(strH0);
                    }
                }
                return arrayList;
            default:
                boolean z2 = PortalVpnService.Y1;
                str.getClass();
                List listV42 = PortalVpnService.v4(4, network, str);
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = listV42.iterator();
                while (it2.hasNext()) {
                    String hostAddress2 = ((InetAddress) it2.next()).getHostAddress();
                    String strH02 = hostAddress2 != null ? pw0.H0(hostAddress2, '%') : null;
                    if (strH02 != null) {
                        arrayList2.add(strH02);
                    }
                }
                return arrayList2;
        }
    }
}
