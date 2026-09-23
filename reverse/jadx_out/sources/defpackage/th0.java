package defpackage;

import android.content.Context;
import android.content.Intent;
import com.kiberportal.lite.PortalVpnService;
import java.io.IOException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class th0 implements ry {
    public final /* synthetic */ int d;
    public final /* synthetic */ PortalVpnService e;
    public final /* synthetic */ int f;
    public final /* synthetic */ String g;

    public /* synthetic */ th0(PortalVpnService portalVpnService, int i, String str, int i2) {
        this.d = i2;
        this.e = portalVpnService;
        this.f = i;
        this.g = str;
    }

    @Override // defpackage.ry
    public final Object b() throws InterruptedException, IOException {
        r21 r21Var;
        Object rq0Var;
        switch (this.d) {
            case 0:
                PortalVpnService portalVpnService = this.e;
                int i = this.f;
                String str = this.g;
                boolean z = PortalVpnService.Y1;
                r21 r21Var2 = r21.a;
                if (!portalVpnService.W5(i, "opera-only", 2500L, false)) {
                    portalVpnService.W2("opera-only", i);
                    break;
                } else {
                    portalVpnService.E0(str, i);
                    break;
                }
            case 1:
                PortalVpnService portalVpnService2 = this.e;
                int i2 = this.f;
                String str2 = this.g;
                boolean z2 = PortalVpnService.Y1;
                r21Var = r21.a;
                try {
                    Thread.sleep(2600L);
                    if (!portalVpnService2.K1 && !portalVpnService2.v && !portalVpnService2.q.get() && portalVpnService2.z2(i2)) {
                        try {
                            Context applicationContext = portalVpnService2.getApplicationContext();
                            Intent intent = new Intent(portalVpnService2.getApplicationContext(), (Class<?>) PortalVpnService.class);
                            intent.setAction("START_OPERA_ONLY");
                            intent.putExtra("exit_region", str2);
                            ym.K(applicationContext, intent);
                            rq0Var = r21Var;
                        } catch (Throwable th) {
                            rq0Var = new rq0(th);
                        }
                        Throwable thA = sq0.a(rq0Var);
                        if (thA != null) {
                            z80 z80Var = z80.a;
                            gg0.q(thA, new StringBuilder("Не удалось запустить Opera recovery после ошибки: "));
                            break;
                        }
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    break;
                }
                break;
            case 2:
                PortalVpnService portalVpnService3 = this.e;
                String str3 = this.g;
                int i3 = this.f;
                boolean z3 = PortalVpnService.Y1;
                portalVpnService3.E0(str3, i3);
                break;
            default:
                PortalVpnService portalVpnService4 = this.e;
                String str4 = this.g;
                int i4 = this.f;
                boolean z4 = PortalVpnService.Y1;
                portalVpnService4.E0(str4, i4);
                break;
        }
        return r21.a;
        return r21Var;
    }

    public /* synthetic */ th0(PortalVpnService portalVpnService, String str, int i, int i2) {
        this.d = i2;
        this.e = portalVpnService;
        this.g = str;
        this.f = i;
    }
}
