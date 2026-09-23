package defpackage;

import com.kiberportal.lite.PortalVpnService;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class wi0 implements ry {
    public final /* synthetic */ int d = 0;
    public final /* synthetic */ PortalVpnService e;
    public final /* synthetic */ int f;
    public final /* synthetic */ tf g;
    public final /* synthetic */ Object h;

    public /* synthetic */ wi0(pq0 pq0Var, PortalVpnService portalVpnService, int i, tf tfVar) {
        this.h = pq0Var;
        this.e = portalVpnService;
        this.f = i;
        this.g = tfVar;
    }

    @Override // defpackage.ry
    public final Object b() throws Throwable {
        int i = this.d;
        r21 r21Var = r21.a;
        tf tfVar = this.g;
        Object obj = this.h;
        switch (i) {
            case 0:
                g71 g71Var = (g71) obj;
                boolean z = PortalVpnService.Y1;
                PortalVpnService.G0(this.e, g71Var.a, g71Var.c, g71Var.d, g71Var.e, g71Var.f, g71Var.g, tfVar.x0(), tfVar.y0(), "ru", Boolean.FALSE, true, false, true, 0, this.f, 8192);
                break;
            default:
                pq0 pq0Var = (pq0) obj;
                boolean z2 = PortalVpnService.Y1;
                String str = pq0Var.a;
                String str2 = pq0Var.b;
                boolean zA = a40.a(str, "opera");
                PortalVpnService portalVpnService = this.e;
                int i2 = this.f;
                if (!zA) {
                    if (a40.a(str, "warp")) {
                        boolean zY = PortalVpnService.y(tfVar, str2);
                        boolean zL5 = PortalVpnService.l5(portalVpnService, str2);
                        String str3 = pq0Var.c;
                        String str4 = str3 == null ? "" : str3;
                        String str5 = pq0Var.d;
                        String str6 = str5 == null ? "" : str5;
                        String str7 = pq0Var.e;
                        String str8 = str7 == null ? "" : str7;
                        String str9 = pq0Var.f;
                        String str10 = str9 == null ? "" : str9;
                        String str11 = pq0Var.g;
                        String str12 = str11 == null ? "" : str11;
                        String str13 = pq0Var.h;
                        Integer num = pq0Var.i;
                        int iIntValue = num != null ? num.intValue() : -1;
                        String str14 = pq0Var.j;
                        String str15 = str14 != null ? str14 : "";
                        if (pw0.s0(str15)) {
                            str15 = "MASQUE";
                        }
                        String str16 = str15;
                        String str17 = pq0Var.b;
                        boolean z3 = false;
                        if (zL5 && !zY) {
                            z3 = true;
                        }
                        PortalVpnService.G0(portalVpnService, str4, str6, str8, str10, str12, str13, iIntValue, str16, str17, Boolean.valueOf(z3), zY, false, false, 0, i2, 12288);
                        break;
                    }
                } else {
                    portalVpnService.E0(str2, i2);
                    break;
                }
                break;
        }
        return r21Var;
    }

    public /* synthetic */ wi0(PortalVpnService portalVpnService, g71 g71Var, tf tfVar, int i) {
        this.e = portalVpnService;
        this.h = g71Var;
        this.g = tfVar;
        this.f = i;
    }
}
