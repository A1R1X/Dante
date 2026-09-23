package defpackage;

import com.kiberportal.lite.PortalVpnService;
import java.io.IOException;
import java.io.Serializable;
import org.json.JSONException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class dj0 implements hz {
    public final /* synthetic */ int d;
    public final /* synthetic */ PortalVpnService e;
    public final /* synthetic */ Serializable f;

    public /* synthetic */ dj0(PortalVpnService portalVpnService, tf tfVar, String str) {
        this.d = 2;
        this.e = portalVpnService;
        this.f = str;
    }

    @Override // defpackage.hz
    public final Object a(Object obj, Object obj2, Serializable serializable) throws JSONException, IOException {
        switch (this.d) {
            case 0:
                PortalVpnService portalVpnService = this.e;
                ip0 ip0Var = (ip0) this.f;
                qj0 qj0Var = (qj0) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int iIntValue2 = ((Integer) serializable).intValue();
                boolean z = PortalVpnService.Y1;
                qj0Var.getClass();
                portalVpnService.F = iIntValue;
                portalVpnService.G = iIntValue2;
                portalVpnService.B(ip0Var.d, "SNI-подбор " + iIntValue + " из " + iIntValue2 + ": " + qj0Var.c.a + '@' + qj0Var.a + ':' + qj0Var.b + " через " + qj0Var.g, true);
                break;
            case 1:
                PortalVpnService portalVpnService2 = this.e;
                ip0 ip0Var2 = (ip0) this.f;
                qj0 qj0Var2 = (qj0) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int iIntValue4 = ((Integer) serializable).intValue();
                boolean z2 = PortalVpnService.Y1;
                qj0Var2.getClass();
                portalVpnService2.F = iIntValue3;
                portalVpnService2.G = iIntValue4;
                portalVpnService2.B(ip0Var2.d, "Подбор портов " + iIntValue3 + " из " + iIntValue4 + ": " + qj0Var2.c.a + '@' + qj0Var2.a + ':' + qj0Var2.b, true);
                break;
            default:
                PortalVpnService portalVpnService3 = this.e;
                String str = (String) this.f;
                int iIntValue5 = ((Integer) obj).intValue();
                int iIntValue6 = ((Integer) obj2).intValue();
                boolean z3 = PortalVpnService.Y1;
                ((String) serializable).getClass();
                portalVpnService3.G = ym.m(iIntValue6, 1, 240);
                portalVpnService3.F = ym.m(iIntValue5, 0, portalVpnService3.G);
                portalVpnService3.f5("OPERA-" + str);
                portalVpnService3.A("CONNECTING");
                break;
        }
        return r21.a;
    }

    public /* synthetic */ dj0(PortalVpnService portalVpnService, ip0 ip0Var, int i) {
        this.d = i;
        this.e = portalVpnService;
        this.f = ip0Var;
    }
}
