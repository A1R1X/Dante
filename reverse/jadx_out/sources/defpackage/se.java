package defpackage;

import com.kiberportal.lite.PortalVpnService;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class se implements cz {
    public final /* synthetic */ int d;
    public final /* synthetic */ m81 e;

    public /* synthetic */ se(m81 m81Var, int i) {
        this.d = i;
        this.e = m81Var;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        int i = this.d;
        boolean z = false;
        m81 m81Var = this.e;
        switch (i) {
            case 0:
                j81 j81Var = (j81) obj;
                j81Var.getClass();
                return j81Var.a == m81Var.e ? 0 : 1;
            default:
                int iIntValue = ((Integer) obj).intValue();
                boolean z2 = PortalVpnService.Y1;
                if (1 <= iIntValue && iIntValue < 65536 && iIntValue != m81Var.e) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
