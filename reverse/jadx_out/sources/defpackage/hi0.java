package defpackage;

import com.kiberportal.lite.PortalVpnService;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class hi0 implements cz {
    public final /* synthetic */ int d = 0;
    public final /* synthetic */ ArrayDeque e;
    public final /* synthetic */ ArrayDeque f;
    public final /* synthetic */ ArrayDeque g;

    public /* synthetic */ hi0(ArrayDeque arrayDeque, ArrayDeque arrayDeque2, PortalVpnService portalVpnService, ArrayDeque arrayDeque3) {
        this.e = arrayDeque;
        this.f = arrayDeque2;
        this.g = arrayDeque3;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        int i = this.d;
        boolean z = false;
        ArrayDeque arrayDeque = this.g;
        ArrayDeque arrayDeque2 = this.f;
        ArrayDeque arrayDeque3 = this.e;
        m11 m11Var = (m11) obj;
        switch (i) {
            case 0:
                boolean z2 = PortalVpnService.Y1;
                m11Var.getClass();
                qj0 qj0Var = (qj0) m11Var.d;
                ck0 ck0Var = qj0Var.c;
                if (!arrayDeque3.contains(ck0Var.a) && !arrayDeque2.contains(PortalVpnService.i3(ck0Var)) && !arrayDeque.contains(Integer.valueOf(qj0Var.b))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                boolean z3 = PortalVpnService.Y1;
                m11Var.getClass();
                qj0 qj0Var2 = (qj0) m11Var.d;
                StringBuilder sb = new StringBuilder();
                String str = qj0Var2.a;
                ck0 ck0Var2 = qj0Var2.c;
                sb.append(str);
                sb.append(':');
                sb.append(qj0Var2.b);
                if (!arrayDeque3.contains(sb.toString()) && !arrayDeque2.contains(ck0Var2.a) && !arrayDeque.contains(PortalVpnService.i3(ck0Var2))) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ hi0(ArrayDeque arrayDeque, ArrayDeque arrayDeque2, ArrayDeque arrayDeque3, PortalVpnService portalVpnService) {
        this.e = arrayDeque;
        this.f = arrayDeque2;
        this.g = arrayDeque3;
    }
}
