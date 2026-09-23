package defpackage;

import com.kiberportal.lite.PortalVpnService;
import java.util.Comparator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class rk0 implements Comparator {
    public final /* synthetic */ c4 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ LinkedHashMap c;

    public rk0(c4 c4Var, boolean z, LinkedHashMap linkedHashMap) {
        this.a = c4Var;
        this.b = z;
        this.c = linkedHashMap;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer numValueOf;
        int iValueOf = Integer.MAX_VALUE;
        int iCompare = this.a.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        qj0 qj0Var = (qj0) obj;
        LinkedHashMap linkedHashMap = this.c;
        boolean z = this.b;
        if (z || !xw0.d0(qj0Var.d, "verified-config")) {
            numValueOf = Integer.MAX_VALUE;
        } else {
            Integer num = (Integer) linkedHashMap.get(PortalVpnService.r1(qj0Var));
            numValueOf = Integer.valueOf(num != null ? num.intValue() : Integer.MAX_VALUE);
        }
        qj0 qj0Var2 = (qj0) obj2;
        if (!z && xw0.d0(qj0Var2.d, "verified-config")) {
            Integer num2 = (Integer) linkedHashMap.get(PortalVpnService.r1(qj0Var2));
            iValueOf = Integer.valueOf(num2 != null ? num2.intValue() : Integer.MAX_VALUE);
        }
        return z11.h(numValueOf, iValueOf);
    }
}
