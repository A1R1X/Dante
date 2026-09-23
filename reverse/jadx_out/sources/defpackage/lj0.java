package defpackage;

import com.kiberportal.lite.PortalVpnService;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class lj0 implements ry {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ int i;

    public /* synthetic */ lj0(ArrayList arrayList, int i, List list, AtomicBoolean atomicBoolean, yl0 yl0Var) {
        this.d = 2;
        this.e = arrayList;
        this.i = i;
        this.f = list;
        this.g = atomicBoolean;
        this.h = yl0Var;
    }

    @Override // defpackage.ry
    public final Object b() throws Throwable {
        int i = this.d;
        r21 r21Var = r21.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (i) {
            case 0:
                g71 g71Var = (g71) obj3;
                tf tfVar = (tf) obj2;
                boolean z = PortalVpnService.Y1;
                PortalVpnService.G0((PortalVpnService) obj4, g71Var.a, g71Var.c, g71Var.d, g71Var.e, g71Var.f, g71Var.g, tfVar.x0(), tfVar.y0(), (String) obj, null, false, false, false, 0, this.i, 12288);
                break;
            case 1:
                g71 g71Var2 = (g71) obj3;
                tf tfVar2 = (tf) obj2;
                boolean z2 = PortalVpnService.Y1;
                PortalVpnService.G0((PortalVpnService) obj4, g71Var2.a, g71Var2.c, g71Var2.d, g71Var2.e, g71Var2.f, g71Var2.g, tfVar2.x0(), tfVar2.y0(), (String) obj, null, false, false, false, 0, this.i, 12288);
                break;
            default:
                List list = (List) obj3;
                List list2 = gm0.a;
                int i2 = this.i;
                JSONObject jSONObjectD = gm0.d((xn0) ((ArrayList) obj4).get(i2), ((em0) list.get(i2)).b, (AtomicBoolean) obj2, (yl0) obj);
                if (jSONObjectD != null) {
                    break;
                }
                break;
        }
        return r21Var;
    }

    public /* synthetic */ lj0(PortalVpnService portalVpnService, g71 g71Var, tf tfVar, String str, int i, int i2) {
        this.d = i2;
        this.e = portalVpnService;
        this.f = g71Var;
        this.g = tfVar;
        this.h = str;
        this.i = i;
    }
}
