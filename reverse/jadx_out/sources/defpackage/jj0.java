package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.kiberportal.lite.PortalVpnService;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class jj0 implements ry {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ PortalVpnService e;
    public final /* synthetic */ int f;

    public /* synthetic */ jj0(boolean z, PortalVpnService portalVpnService, int i) {
        this.d = z;
        this.e = portalVpnService;
        this.f = i;
    }

    @Override // defpackage.ry
    public final Object b() {
        boolean z = this.d;
        PortalVpnService portalVpnService = this.e;
        int i = this.f;
        if (!z) {
            boolean z2 = PortalVpnService.Y1;
        } else if (!PortalVpnService.Y1 && !a40.a(PortalVpnService.f2, "CONNECTED") && !a40.a(PortalVpnService.f2, "CONNECTING")) {
            new Handler(Looper.getMainLooper()).post(new vi0(portalVpnService, i, 0));
        }
        return r21.a;
    }
}
