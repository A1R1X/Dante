package defpackage;

import com.kiberportal.lite.PortalVpnService;
import java.util.Comparator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class sf implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ tf b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sf(Object obj, tf tfVar, long j, int i) {
        this.a = i;
        this.d = obj;
        this.b = tfVar;
        this.c = j;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.a;
        long j = this.c;
        tf tfVar = this.b;
        Object obj3 = this.d;
        switch (i) {
            case 0:
                int iCompare = ((e9) obj3).compare(obj, obj2);
                return iCompare != 0 ? iCompare : z11.h(Integer.valueOf(tfVar.K1((m81) obj2, j)), Integer.valueOf(tfVar.K1((m81) obj, j)));
            case 1:
                int iCompare2 = ((sf) obj3).compare(obj, obj2);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                tfVar.getClass();
                return z11.h(Integer.valueOf(tf.F5((m81) obj2, j)), Integer.valueOf(tf.F5((m81) obj, j)));
            case 2:
                int iCompare3 = ((sf) obj3).compare(obj, obj2);
                return iCompare3 != 0 ? iCompare3 : z11.h(Boolean.valueOf(tfVar.b2((m81) obj2, j)), Boolean.valueOf(tfVar.b2((m81) obj, j)));
            case 3:
                int iCompare4 = ((of) obj3).compare(obj, obj2);
                return iCompare4 != 0 ? iCompare4 : z11.h(Double.valueOf(tfVar.I1((m81) obj2, j)), Double.valueOf(tfVar.I1((m81) obj, j)));
            default:
                PortalVpnService portalVpnService = (PortalVpnService) obj3;
                return z11.h(Boolean.valueOf(!PortalVpnService.e(portalVpnService, tfVar, (qj0) obj2, j)), Boolean.valueOf(!PortalVpnService.e(portalVpnService, tfVar, (qj0) obj, j)));
        }
    }
}
