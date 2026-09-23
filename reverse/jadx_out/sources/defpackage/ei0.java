package defpackage;

import com.kiberportal.lite.PortalVpnService;
import java.io.IOException;
import java.net.Socket;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class ei0 implements cz {
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    public /* synthetic */ ei0(PortalVpnService portalVpnService, int i) {
        this.d = 0;
        this.e = i;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) throws IOException {
        int i = this.d;
        int i2 = this.e;
        switch (i) {
            case 0:
                String str = (String) obj;
                boolean z = PortalVpnService.Y1;
                str.getClass();
                Socket socketV3 = PortalVpnService.v3(i2, 853, 4000, str);
                if (socketV3 != null) {
                    socketV3.close();
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                qj0 qj0Var = (qj0) obj;
                boolean z2 = PortalVpnService.Y1;
                qj0Var.getClass();
                return Boolean.valueOf(qj0Var.b == i2);
            default:
                qj0 qj0Var2 = (qj0) obj;
                boolean z3 = PortalVpnService.Y1;
                qj0Var2.getClass();
                if (qj0Var2.b == i2 && xw0.d0(qj0Var2.d, "verified-config")) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ ei0(int i, int i2) {
        this.d = i2;
        this.e = i;
    }
}
