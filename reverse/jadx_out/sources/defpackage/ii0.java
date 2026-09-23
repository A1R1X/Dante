package defpackage;

import com.kiberportal.lite.PortalVpnService;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class ii0 implements cz {
    public final /* synthetic */ int d = 1;
    public final /* synthetic */ ArrayDeque e;
    public final /* synthetic */ ArrayDeque f;

    public /* synthetic */ ii0(ArrayDeque arrayDeque, PortalVpnService portalVpnService, ArrayDeque arrayDeque2) {
        this.e = arrayDeque;
        this.f = arrayDeque2;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        int i = this.d;
        boolean z = false;
        ArrayDeque arrayDeque = this.f;
        ArrayDeque arrayDeque2 = this.e;
        m11 m11Var = (m11) obj;
        switch (i) {
            case 0:
                boolean z2 = PortalVpnService.Y1;
                m11Var.getClass();
                ck0 ck0Var = ((qj0) m11Var.d).c;
                if (!arrayDeque2.contains(ck0Var.a) && !arrayDeque.contains(PortalVpnService.i3(ck0Var))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                boolean z3 = PortalVpnService.Y1;
                m11Var.getClass();
                qj0 qj0Var = (qj0) m11Var.d;
                if (!arrayDeque2.contains(PortalVpnService.i3(qj0Var.c)) && !arrayDeque.contains(Integer.valueOf(qj0Var.b))) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ ii0(ArrayDeque arrayDeque, ArrayDeque arrayDeque2, PortalVpnService portalVpnService) {
        this.e = arrayDeque;
        this.f = arrayDeque2;
    }
}
