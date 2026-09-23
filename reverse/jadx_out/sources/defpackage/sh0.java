package defpackage;

import com.kiberportal.lite.PortalVpnService;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class sh0 implements cz {
    public final /* synthetic */ int d;
    public final /* synthetic */ qj0 e;

    public /* synthetic */ sh0(qj0 qj0Var, int i) {
        this.d = i;
        this.e = qj0Var;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        int i = this.d;
        qj0 qj0Var = this.e;
        m81 m81Var = (m81) obj;
        switch (i) {
            case 0:
                boolean z = PortalVpnService.Y1;
                m81Var.getClass();
                if (xw0.d0(m81Var.c, qj0Var.c.a) && gg0.e(m81Var.d, "[", "]").equalsIgnoreCase(pw0.y0(pw0.x0(pw0.L0(qj0Var.a).toString(), "["), "]")) && m81Var.e == qj0Var.b) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                boolean z2 = PortalVpnService.Y1;
                m81Var.getClass();
                return Boolean.valueOf(m81Var.e == qj0Var.b);
        }
    }
}
