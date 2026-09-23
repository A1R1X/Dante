package defpackage;

import android.content.ContextWrapper;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.kiberportal.lite.DomainBypassActivity;
import com.kiberportal.lite.PortalVpnService;
import com.kiberportal.lite.SettingsActivity;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class nr implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ ContextWrapper f;

    public /* synthetic */ nr(ContextWrapper contextWrapper, boolean z, int i) {
        this.d = i;
        this.f = contextWrapper;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Object rq0Var;
        Object rq0Var2;
        switch (this.d) {
            case 0:
                DomainBypassActivity domainBypassActivity = (DomainBypassActivity) this.f;
                boolean z = this.e;
                int i = DomainBypassActivity.Q;
                try {
                    rq0Var = domainBypassActivity.t(z);
                } catch (Throwable th) {
                    rq0Var = new rq0(th);
                }
                Throwable thA = sq0.a(rq0Var);
                if (thA != null) {
                    z80 z80Var = z80.a;
                    gg0.q(thA, new StringBuilder("Обход по доменам: состояние ядра не прочиталось — "));
                    rq0Var = "";
                }
                domainBypassActivity.O = (String) rq0Var;
                domainBypassActivity.M.post(new or(domainBypassActivity, 1));
                break;
            case 1:
                PortalVpnService portalVpnService = (PortalVpnService) this.f;
                boolean z2 = this.e;
                boolean z3 = PortalVpnService.Y1;
                try {
                    rq0Var2 = PortalVpnService.d5((ConnectivityManager) portalVpnService.getSystemService(ConnectivityManager.class));
                } catch (Throwable th2) {
                    rq0Var2 = new rq0(th2);
                }
                if (rq0Var2 instanceof rq0) {
                    rq0Var2 = null;
                }
                portalVpnService.J4((Network) rq0Var2);
                if (z2 && !PortalVpnService.Y1 && !a40.a(PortalVpnService.f2, "CONNECTED") && !a40.a(PortalVpnService.f2, "CONNECTING")) {
                    z80 z80Var2 = z80.a;
                    z80.c("Proton probe control: замер снят, VPN не активен — останавливаем службу.");
                    new Handler(Looper.getMainLooper()).post(new ai0(portalVpnService, 3));
                    break;
                }
                break;
            default:
                SettingsActivity settingsActivity = (SettingsActivity) this.f;
                boolean z4 = this.e;
                int i2 = SettingsActivity.N0;
                try {
                    Toast.makeText(settingsActivity, z4 ? "Подключаемся к самому быстрому профилю Proton..." : "Подключаемся к наименее загруженному профилю Proton...", 0).show();
                    break;
                } catch (Throwable unused) {
                    return;
                }
        }
    }
}
