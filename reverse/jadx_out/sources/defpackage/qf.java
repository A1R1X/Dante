package defpackage;

import com.kiberportal.lite.PortalVpnService;
import java.util.Comparator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class qf implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;

    public /* synthetic */ qf(Object obj, long j, int i) {
        this.a = i;
        this.b = obj;
        this.c = j;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.a;
        long j = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                String str = (String) obj2;
                tf tfVar = (tf) obj3;
                String str2 = (String) obj;
                return z11.h(Double.valueOf(Math.max(tf.c(tfVar, str, j), tf.a(tfVar, str, j))), Double.valueOf(Math.max(tf.c(tfVar, str2, j), tf.a(tfVar, str2, j))));
            case 1:
                tf tfVar2 = (tf) obj3;
                return z11.h(Double.valueOf(tf.b(tfVar2, (String) obj2, j)), Double.valueOf(tf.b(tfVar2, (String) obj, j)));
            default:
                m81 m81Var = (m81) obj;
                PortalVpnService portalVpnService = (PortalVpnService) obj3;
                String str3 = m81Var.d;
                int i2 = m81Var.e;
                boolean z = PortalVpnService.Y1;
                m81 m81Var2 = (m81) obj2;
                return z11.h(portalVpnService.M2(i2, j, str3) ? 1 : num, portalVpnService.M2(m81Var2.e, j, m81Var2.d) ? 1 : 0);
        }
    }
}
