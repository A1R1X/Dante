package defpackage;

import android.net.ConnectivityManager;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class pd0 implements ri {
    public final ConnectivityManager a;

    public pd0(ConnectivityManager connectivityManager) {
        this.a = connectivityManager;
    }

    @Override // defpackage.ri
    public final ac a(vj vjVar) {
        vjVar.getClass();
        return new ac(new b4(vjVar, this, null, 4), yt.d, -2, 1);
    }

    @Override // defpackage.ri
    public final boolean b(la1 la1Var) {
        la1Var.getClass();
        return la1Var.j.a() != null;
    }

    @Override // defpackage.ri
    public final boolean c(la1 la1Var) {
        if (!b(la1Var)) {
            return false;
        }
        s7.q("isCurrentlyConstrained() must never be called onNetworkRequestConstraintController. isCurrentlyConstrained() is called only on older platforms where NetworkRequest isn't supported");
        return false;
    }
}
