package defpackage;

import com.kiberportal.lite.PortalVpnService;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class xi0 implements cz {
    public final /* synthetic */ int d = 0;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xi0(PortalVpnService portalVpnService, long j) {
        this.f = portalVpnService;
        this.e = j;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        Object rq0Var;
        int i = this.d;
        Object obj2 = this.f;
        switch (i) {
            case 0:
                m81 m81Var = (m81) obj;
                boolean z = PortalVpnService.Y1;
                m81Var.getClass();
                return Boolean.valueOf(((PortalVpnService) obj2).N2(m81Var.e, this.e, "wireguard", m81Var.c, m81Var.d));
            default:
                tf tfVar = (tf) obj2;
                long j = this.e;
                m81 m81Var2 = (m81) obj;
                boolean z2 = PortalVpnService.Y1;
                m81Var2.getClass();
                try {
                    rq0Var = Double.valueOf(tfVar.I1(m81Var2, j));
                } catch (Throwable th) {
                    rq0Var = new rq0(th);
                }
                Object objValueOf = Double.valueOf(0.0d);
                if (rq0Var instanceof rq0) {
                    rq0Var = objValueOf;
                }
                double dDoubleValue = ((Number) rq0Var).doubleValue();
                String str = m81Var2.d;
                int i2 = m81Var2.e;
                int i3 = (int) ((-dDoubleValue) * 1000.0d);
                int i4 = m81Var2.k;
                if (i4 > 1000) {
                    i4 = 1000;
                }
                return new x70(i2, i3 + i4, str);
        }
    }

    public /* synthetic */ xi0(PortalVpnService portalVpnService, tf tfVar, long j) {
        this.f = tfVar;
        this.e = j;
    }
}
