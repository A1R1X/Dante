package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class rd0 extends gj {
    public final ConnectivityManager f;
    public final j30 g;

    public rd0(Context context, vx0 vx0Var) {
        super(context, vx0Var);
        Object systemService = this.b.getSystemService("connectivity");
        systemService.getClass();
        this.f = (ConnectivityManager) systemService;
        this.g = new j30(2, this);
    }

    @Override // defpackage.gj
    public final Object a() {
        return sd0.a(this.f);
    }

    @Override // defpackage.gj
    public final void c() {
        try {
            sb.g().c(sd0.a, "Registering network callback");
            ConnectivityManager connectivityManager = this.f;
            j30 j30Var = this.g;
            connectivityManager.getClass();
            j30Var.getClass();
            connectivityManager.registerDefaultNetworkCallback(j30Var);
        } catch (IllegalArgumentException e) {
            sb.g().f(sd0.a, "Received exception while registering network callback", e);
        } catch (SecurityException e2) {
            sb.g().f(sd0.a, "Received exception while registering network callback", e2);
        }
    }

    @Override // defpackage.gj
    public final void d() {
        try {
            sb.g().c(sd0.a, "Unregistering network callback");
            ConnectivityManager connectivityManager = this.f;
            j30 j30Var = this.g;
            connectivityManager.getClass();
            j30Var.getClass();
            connectivityManager.unregisterNetworkCallback(j30Var);
        } catch (IllegalArgumentException e) {
            sb.g().f(sd0.a, "Received exception while unregistering network callback", e);
        } catch (SecurityException e2) {
            sb.g().f(sd0.a, "Received exception while unregistering network callback", e2);
        }
    }
}
