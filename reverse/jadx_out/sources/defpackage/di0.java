package defpackage;

import com.kiberportal.lite.PortalVpnService;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class di0 implements cz {
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;

    public /* synthetic */ di0(boolean z, List list, int i) {
        this.d = i;
        this.e = z;
        this.f = list;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        Integer numValueOf;
        int i = this.d;
        List list = this.f;
        boolean z = this.e;
        qj0 qj0Var = (qj0) obj;
        switch (i) {
            case 0:
                boolean z2 = PortalVpnService.Y1;
                qj0Var.getClass();
                if (!z) {
                    list = qj0Var.c.e;
                }
                int iIndexOf = list.indexOf(Integer.valueOf(qj0Var.b));
                numValueOf = iIndexOf >= 0 ? Integer.valueOf(iIndexOf) : null;
                if (numValueOf != null) {
                    return numValueOf;
                }
                return Integer.MAX_VALUE;
            default:
                boolean z3 = PortalVpnService.Y1;
                qj0Var.getClass();
                if (!z) {
                    list = qj0Var.c.e;
                }
                int iIndexOf2 = list.indexOf(Integer.valueOf(qj0Var.b));
                numValueOf = iIndexOf2 >= 0 ? Integer.valueOf(iIndexOf2) : null;
                return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE);
        }
    }
}
