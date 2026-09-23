package defpackage;

import com.kiberportal.lite.PortalVpnService;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class nk0 implements Comparator {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ List b;
    public final /* synthetic */ Integer c;
    public final /* synthetic */ int d;

    public nk0(Integer num, List list, Integer num2, PortalVpnService portalVpnService, int i) {
        this.a = num;
        this.b = list;
        this.c = num2;
        this.d = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        Integer num = this.a;
        int i = (num != null && iIntValue == num.intValue()) ? 40 : 0;
        Integer numValueOf = Integer.valueOf(iIntValue);
        List list = this.b;
        if (list.contains(numValueOf)) {
            i += 16;
        }
        Integer num2 = this.c;
        if (num2 != null && iIntValue == num2.intValue()) {
            i += PortalVpnService.A2(iIntValue) ? 4 : 1;
        }
        int i2 = this.d;
        if (iIntValue == i2) {
            i++;
        }
        Integer numValueOf2 = Integer.valueOf(i - PortalVpnService.a6(iIntValue));
        int iIntValue2 = ((Number) obj).intValue();
        int i3 = (num == null || iIntValue2 != num.intValue()) ? 0 : 40;
        if (list.contains(Integer.valueOf(iIntValue2))) {
            i3 += 16;
        }
        if (num2 != null && iIntValue2 == num2.intValue()) {
            i3 += PortalVpnService.A2(iIntValue2) ? 4 : 1;
        }
        if (iIntValue2 == i2) {
            i3++;
        }
        return z11.h(numValueOf2, Integer.valueOf(i3 - PortalVpnService.a6(iIntValue2)));
    }
}
