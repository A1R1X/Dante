package defpackage;

import com.kiberportal.lite.PortalVpnService;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class vi0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ PortalVpnService e;
    public final /* synthetic */ int f;

    public /* synthetic */ vi0(PortalVpnService portalVpnService, int i, int i2) {
        this.d = i2;
        this.e = portalVpnService;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                PortalVpnService portalVpnService = this.e;
                int i = this.f;
                if (!PortalVpnService.Y1 && !a40.a(PortalVpnService.f2, "CONNECTED") && !a40.a(PortalVpnService.f2, "CONNECTING")) {
                    z80 z80Var = z80.a;
                    z80.c("Proton probe: замер снят, VPN не активен — останавливаем службу.");
                    portalVpnService.P1();
                    portalVpnService.stopSelfResult(i);
                    break;
                } else {
                    z80 z80Var2 = z80.a;
                    z80.c("Proton probe: замер снят, но подключение уже начато — службу не гасим.");
                    break;
                }
            default:
                PortalVpnService portalVpnService2 = this.e;
                int i2 = this.f;
                if (!PortalVpnService.Y1 && !a40.a(PortalVpnService.f2, "CONNECTED") && !a40.a(PortalVpnService.f2, "CONNECTING")) {
                    z80 z80Var3 = z80.a;
                    z80.c("WARP-генератор: выпуск закончен, VPN не активен — останавливаем службу.");
                    portalVpnService2.P1();
                    portalVpnService2.stopSelfResult(i2);
                    break;
                }
                break;
        }
    }
}
