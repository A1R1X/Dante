package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.kiberportal.lite.PortalTileService;
import com.kiberportal.lite.WarpConfigsActivity;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class f5 extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f5(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) throws SecurityException {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((g5) obj).h();
                return;
            case 1:
                context.getClass();
                intent.getClass();
                fa faVar = (fa) obj;
                switch (faVar.g) {
                    case 0:
                        String action = intent.getAction();
                        if (action == null) {
                            return;
                        }
                        sb.g().c(ga.a, "Received ".concat(action));
                        switch (action.hashCode()) {
                            case -1886648615:
                                if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                                    faVar.b(Boolean.FALSE);
                                    return;
                                }
                                return;
                            case -54942926:
                                if (action.equals("android.os.action.DISCHARGING")) {
                                    faVar.b(Boolean.FALSE);
                                    return;
                                }
                                return;
                            case 948344062:
                                if (action.equals("android.os.action.CHARGING")) {
                                    faVar.b(Boolean.TRUE);
                                    return;
                                }
                                return;
                            case 1019184907:
                                if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                                    faVar.b(Boolean.TRUE);
                                    return;
                                }
                                return;
                            default:
                                return;
                        }
                    case 1:
                        if (intent.getAction() == null) {
                            return;
                        }
                        sb.g().c(ha.a, "Received " + intent.getAction());
                        String action2 = intent.getAction();
                        if (action2 != null) {
                            int iHashCode = action2.hashCode();
                            if (iHashCode == -1980154005) {
                                if (action2.equals("android.intent.action.BATTERY_OKAY")) {
                                    faVar.b(Boolean.TRUE);
                                    return;
                                }
                                return;
                            } else {
                                if (iHashCode == 490310653 && action2.equals("android.intent.action.BATTERY_LOW")) {
                                    faVar.b(Boolean.FALSE);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    default:
                        if (intent.getAction() == null) {
                            return;
                        }
                        sb.g().c(kw0.a, "Received " + intent.getAction());
                        String action3 = intent.getAction();
                        if (action3 != null) {
                            int iHashCode2 = action3.hashCode();
                            if (iHashCode2 == -1181163412) {
                                if (action3.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                                    faVar.b(Boolean.FALSE);
                                    return;
                                }
                                return;
                            } else {
                                if (iHashCode2 == -730838620 && action3.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                                    faVar.b(Boolean.TRUE);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                }
            case 2:
                if (a40.a(intent != null ? intent.getAction() : null, "com.kiberportal.lite.VPN_STATE")) {
                    String stringExtra = intent.getStringExtra("state");
                    int i2 = PortalTileService.g;
                    ((PortalTileService) obj).f(stringExtra);
                    return;
                }
                return;
            default:
                WarpConfigsActivity warpConfigsActivity = (WarpConfigsActivity) obj;
                String action4 = intent != null ? intent.getAction() : null;
                if (action4 != null && action4.hashCode() == -511147032 && action4.equals("com.kiberportal.lite.WARP_CONFIG_DISCOVERY")) {
                    warpConfigsActivity.L = intent.getBooleanExtra("discovery_running", false);
                    intent.getIntExtra("discovery_found_count", 0);
                    String stringExtra2 = intent.getStringExtra("discovery_message");
                    if (stringExtra2 == null) {
                        stringExtra2 = "";
                    }
                    tf tfVar = warpConfigsActivity.B;
                    if (tfVar == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    int intExtra = intent.getIntExtra("attempt_ordinal", tfVar.a1());
                    tf tfVar2 = warpConfigsActivity.B;
                    if (tfVar2 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    int intExtra2 = intent.getIntExtra("attempt_total", tfVar2.b1());
                    if (pw0.s0(stringExtra2)) {
                        stringExtra2 = warpConfigsActivity.N;
                    }
                    warpConfigsActivity.N = stringExtra2;
                    warpConfigsActivity.d0(intExtra, intExtra2, warpConfigsActivity.N, warpConfigsActivity.L);
                    warpConfigsActivity.X();
                    return;
                }
                return;
        }
    }
}
