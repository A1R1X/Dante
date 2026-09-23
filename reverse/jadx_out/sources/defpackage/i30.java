package defpackage;

import android.net.ConnectivityManager;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class i30 extends p50 implements ry {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i30(Object obj, Object obj2, Object obj3, int i) {
        super(0);
        this.e = i;
        this.f = obj;
        this.g = obj2;
        this.h = obj3;
    }

    @Override // defpackage.ry
    public final Object b() {
        switch (this.e) {
            case 0:
                if (((hp0) this.f).d) {
                    sb.g().c(v91.a, "NetworkRequestConstraintController unregister callback");
                    ((ConnectivityManager) this.g).unregisterNetworkCallback((j30) this.h);
                }
                return r21.a;
            case 1:
                z11 z11Var = ((yc) this.f).b;
                z11Var.getClass();
                return z11Var.f(((s2) this.h).i.d, ((p00) this.g).a());
            default:
                Object obj = tu0.b;
                l00 l00Var = (l00) this.f;
                ConnectivityManager connectivityManager = (ConnectivityManager) this.g;
                tu0 tu0Var = (tu0) this.h;
                synchronized (obj) {
                    LinkedHashMap linkedHashMap = tu0.c;
                    linkedHashMap.remove(l00Var);
                    if (linkedHashMap.isEmpty()) {
                        sb.g().c(v91.a, "NetworkRequestConstraintController unregister shared callback");
                        connectivityManager.unregisterNetworkCallback(tu0Var);
                        tu0.a.getClass();
                        tu0.d = null;
                        tu0.e = false;
                    }
                }
                return r21.a;
        }
    }
}
