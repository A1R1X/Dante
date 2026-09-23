package defpackage;

import com.kiberportal.lite.WarpConfigsActivity;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class k71 implements cz {
    public final /* synthetic */ int d;

    public /* synthetic */ k71(int i) {
        this.d = i;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        z = false;
        z = false;
        boolean z = false;
        z = false;
        boolean z2 = false;
        switch (this.d) {
            case 0:
                String str = (String) obj;
                List list = WarpConfigsActivity.c0;
                return gg0.d(str, str);
            case 1:
                String str2 = (String) obj;
                List list2 = WarpConfigsActivity.c0;
                str2.getClass();
                return Boolean.valueOf(xw0.j0(str2, "vpn://", true));
            case 2:
                String str3 = (String) obj;
                List list3 = WarpConfigsActivity.c0;
                return gg0.d(str3, str3);
            case 3:
                String str4 = (String) obj;
                List list4 = WarpConfigsActivity.c0;
                str4.getClass();
                return Boolean.valueOf(xw0.j0(str4, "warp://", false));
            case 4:
                String str5 = (String) obj;
                List list5 = WarpConfigsActivity.c0;
                return gg0.d(str5, str5);
            case 5:
                String str6 = (String) obj;
                List list6 = WarpConfigsActivity.c0;
                str6.getClass();
                return Boolean.valueOf(xw0.j0(str6, "vless://", true));
            case 6:
                String str7 = (String) obj;
                List list7 = WarpConfigsActivity.c0;
                str7.getClass();
                Set set = g61.v;
                return Boolean.valueOf(v21.g(str7) != null);
            case 7:
                String str8 = (String) obj;
                List list8 = WarpConfigsActivity.c0;
                return pw0.M0(gg0.d(str8, str8), '\"', '\'');
            case 8:
                String str9 = (String) obj;
                List list9 = WarpConfigsActivity.c0;
                return gg0.d(str9, str9);
            case 9:
                String str10 = (String) obj;
                List list10 = WarpConfigsActivity.c0;
                str10.getClass();
                if (!pw0.s0(str10) && pw0.l0(str10, "=", false)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 10:
                ra0 ra0Var = (ra0) obj;
                List list11 = WarpConfigsActivity.c0;
                ra0Var.getClass();
                String strGroup = ra0Var.a.group();
                strGroup.getClass();
                return pw0.L0(strGroup).toString();
            case 11:
                String str11 = (String) obj;
                List list12 = WarpConfigsActivity.c0;
                str11.getClass();
                if (pw0.l0(str11, "[Peer]", true) && pw0.l0(str11, "Endpoint", true) && !pw0.l0(str11, "HOST=", true)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 12:
                ((Integer) obj).getClass();
                AtomicBoolean atomicBoolean = l81.a;
                return r21.a;
            default:
                String str12 = (String) obj;
                String strD = gg0.d(str12, str12);
                if (strD.length() != 0) {
                    String strC = gg0.c(strD, '|');
                    Integer numZ = ww0.Z(pw0.L0(pw0.D0(strD, '|', "")).toString());
                    int iIntValue = numZ != null ? numZ.intValue() : 0;
                    String strM0 = pw0.M0(pw0.L0(pw0.I0(strC)).toString(), '[', ']');
                    Integer numZ2 = ww0.Z(pw0.L0(pw0.F0(strC, ':', strC)).toString());
                    if (numZ2 != null) {
                        int iIntValue2 = numZ2.intValue();
                        if (strM0.length() != 0 && 1 <= iIntValue2 && iIntValue2 < 65536) {
                            return new ug0(new ug0(strM0, numZ2), Integer.valueOf(iIntValue));
                        }
                    }
                }
                return null;
        }
    }
}
