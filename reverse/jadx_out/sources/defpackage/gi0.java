package defpackage;

import com.kiberportal.lite.PortalVpnService;
import java.io.Serializable;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class gi0 implements cz {
    public final /* synthetic */ int d = 1;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Serializable g;
    public final /* synthetic */ Object h;

    public /* synthetic */ gi0(PortalVpnService portalVpnService, String str, String str2, tf tfVar) {
        this.e = portalVpnService;
        this.f = str;
        this.g = str2;
        this.h = tfVar;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        int i = this.d;
        Object obj2 = this.h;
        Serializable serializable = this.g;
        Serializable serializable2 = this.f;
        Object obj3 = this.e;
        switch (i) {
            case 0:
                ArrayDeque arrayDeque = (ArrayDeque) serializable2;
                ArrayDeque arrayDeque2 = (ArrayDeque) serializable;
                ArrayDeque arrayDeque3 = (ArrayDeque) obj2;
                m11 m11Var = (m11) obj;
                boolean z = PortalVpnService.Y1;
                m11Var.getClass();
                qj0 qj0Var = (qj0) m11Var.d;
                StringBuilder sb = new StringBuilder();
                String str = qj0Var.a;
                ck0 ck0Var = qj0Var.c;
                sb.append(str);
                sb.append(':');
                int i2 = qj0Var.b;
                sb.append(i2);
                return Boolean.valueOf((((ArrayDeque) obj3).contains(sb.toString()) || arrayDeque.contains(Integer.valueOf(i2)) || arrayDeque2.contains(ck0Var.a) || arrayDeque3.contains(PortalVpnService.i3(ck0Var))) ? false : true);
            default:
                tf tfVar = (tf) obj2;
                qj0 qj0Var2 = (qj0) obj;
                boolean z2 = PortalVpnService.Y1;
                qj0Var2.getClass();
                return ((PortalVpnService) obj3).y1(tfVar, qj0Var2, (String) serializable2, (String) serializable);
        }
    }

    public /* synthetic */ gi0(ArrayDeque arrayDeque, ArrayDeque arrayDeque2, ArrayDeque arrayDeque3, ArrayDeque arrayDeque4, PortalVpnService portalVpnService) {
        this.e = arrayDeque;
        this.f = arrayDeque2;
        this.g = arrayDeque3;
        this.h = arrayDeque4;
    }
}
