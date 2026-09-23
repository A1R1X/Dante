package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.kiberportal.lite.PortalVpnService;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class pk0 extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public final /* synthetic */ PortalVpnService b;

    public /* synthetic */ pk0(PortalVpnService portalVpnService, int i) {
        this.a = i;
        this.b = portalVpnService;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.a) {
            case 0:
                String action = intent != null ? intent.getAction() : null;
                if (action != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode == -2128145023) {
                        if (action.equals("android.intent.action.SCREEN_OFF")) {
                            this.b.O1 = Long.valueOf(SystemClock.uptimeMillis());
                            PortalVpnService.j(this.b);
                            this.b.b4();
                            break;
                        }
                    } else if (iHashCode == -1454123155) {
                        if (action.equals("android.intent.action.SCREEN_ON")) {
                            this.b.O1 = null;
                            this.b.l4("screen-on");
                            PortalVpnService.j(this.b);
                            this.b.b4();
                            break;
                        }
                    } else if (iHashCode == 823795052 && action.equals("android.intent.action.USER_PRESENT")) {
                        PortalVpnService portalVpnService = this.b;
                        boolean z = PortalVpnService.Y1;
                        portalVpnService.l4("user-present");
                        PortalVpnService.j(this.b);
                        this.b.b4();
                        break;
                    }
                }
                break;
            case 1:
                if (a40.a(intent != null ? intent.getAction() : null, "com.kiberportal.lite.STOP_VPN")) {
                    PortalVpnService.u0(this.b, 55);
                    break;
                }
                break;
            default:
                String action2 = intent != null ? intent.getAction() : null;
                if (action2 == null) {
                    action2 = "";
                }
                if (!pw0.s0(action2)) {
                    PortalVpnService portalVpnService2 = this.b;
                    boolean z2 = PortalVpnService.Y1;
                    portalVpnService2.P5("tether-change");
                    break;
                }
                break;
        }
    }
}
