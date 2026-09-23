package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import com.kiberportal.lite.MainActivity;
import com.kiberportal.lite.PortalVpnService;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class yi0 implements ry {
    public final /* synthetic */ int d;
    public final /* synthetic */ ContextWrapper e;
    public final /* synthetic */ int f;

    public /* synthetic */ yi0(ContextWrapper contextWrapper, int i, int i2) {
        this.d = i2;
        this.e = contextWrapper;
        this.f = i;
    }

    @Override // defpackage.ry
    public final Object b() throws InterruptedException {
        boolean zJ5;
        Object rq0Var;
        switch (this.d) {
            case 0:
                PortalVpnService portalVpnService = (PortalVpnService) this.e;
                int i = this.f;
                boolean z = PortalVpnService.Y1;
                zJ5 = portalVpnService.j5(Integer.valueOf(i));
                break;
            case 1:
                PortalVpnService portalVpnService2 = (PortalVpnService) this.e;
                return Boolean.valueOf(portalVpnService2.E1.get() || portalVpnService2.K1 || portalVpnService2.v || portalVpnService2.q.get() || !portalVpnService2.z2(this.f));
            case 2:
                PortalVpnService portalVpnService3 = (PortalVpnService) this.e;
                return Boolean.valueOf(portalVpnService3.K1 || portalVpnService3.v || portalVpnService3.q.get() || !portalVpnService3.z2(this.f));
            case 3:
                PortalVpnService portalVpnService4 = (PortalVpnService) this.e;
                int i2 = this.f;
                boolean z2 = PortalVpnService.Y1;
                r21 r21Var = r21.a;
                try {
                    Thread.sleep(2200L);
                    if (!portalVpnService4.K1 && !portalVpnService4.v && !portalVpnService4.q.get() && portalVpnService4.z2(i2)) {
                        try {
                            Context applicationContext = portalVpnService4.getApplicationContext();
                            Intent intent = new Intent(portalVpnService4.getApplicationContext(), (Class<?>) PortalVpnService.class);
                            intent.setAction("RESTORE_LAST_SESSION");
                            ym.K(applicationContext, intent);
                            rq0Var = r21Var;
                        } catch (Throwable th) {
                            rq0Var = new rq0(th);
                        }
                        Throwable thA = sq0.a(rq0Var);
                        if (thA != null) {
                            z80 z80Var = z80.a;
                            gg0.q(thA, new StringBuilder("Не удалось запустить WARP recovery после ошибки: "));
                        }
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
                return r21Var;
            default:
                MainActivity mainActivity = (MainActivity) this.e;
                int i3 = this.f;
                int i4 = MainActivity.J1;
                zJ5 = !mainActivity.b0(i3);
                break;
        }
        return Boolean.valueOf(zJ5);
    }
}
