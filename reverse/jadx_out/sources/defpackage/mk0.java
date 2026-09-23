package defpackage;

import com.kiberportal.lite.PortalVpnService;
import java.util.Comparator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class mk0 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ LinkedHashMap b;

    public mk0(LinkedHashMap linkedHashMap) {
        this.a = 3;
        this.b = linkedHashMap;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.a;
        LinkedHashMap linkedHashMap = this.b;
        switch (i) {
            case 0:
                Integer num = (Integer) linkedHashMap.get(PortalVpnService.v((qj0) obj));
                Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : Integer.MAX_VALUE);
                Integer num2 = (Integer) linkedHashMap.get(PortalVpnService.v((qj0) obj2));
                return z11.h(numValueOf, Integer.valueOf(num2 != null ? num2.intValue() : Integer.MAX_VALUE));
            case 1:
                Integer num3 = (Integer) linkedHashMap.get(PortalVpnService.v((qj0) obj));
                Integer numValueOf2 = Integer.valueOf(num3 != null ? num3.intValue() : Integer.MAX_VALUE);
                Integer num4 = (Integer) linkedHashMap.get(PortalVpnService.v((qj0) obj2));
                return z11.h(numValueOf2, Integer.valueOf(num4 != null ? num4.intValue() : Integer.MAX_VALUE));
            case 2:
                Integer num5 = (Integer) linkedHashMap.get(PortalVpnService.v((qj0) obj));
                Integer numValueOf3 = Integer.valueOf(num5 != null ? num5.intValue() : Integer.MAX_VALUE);
                Integer num6 = (Integer) linkedHashMap.get(PortalVpnService.v((qj0) obj2));
                return z11.h(numValueOf3, Integer.valueOf(num6 != null ? num6.intValue() : Integer.MAX_VALUE));
            default:
                return z11.h((Integer) na0.T(linkedHashMap, ((m81) obj).a), (Integer) na0.T(linkedHashMap, ((m81) obj2).a));
        }
    }

    public /* synthetic */ mk0(LinkedHashMap linkedHashMap, PortalVpnService portalVpnService, int i) {
        this.a = i;
        this.b = linkedHashMap;
    }
}
