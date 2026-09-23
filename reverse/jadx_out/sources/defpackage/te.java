package defpackage;

import com.kiberportal.lite.PortalVpnService;
import com.kiberportal.lite.WarpConfigsActivity;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class te implements cz {
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;

    public /* synthetic */ te(int i, PortalVpnService portalVpnService, String str) {
        this.d = i;
        this.e = str;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) throws JSONException {
        int iIntValue;
        int i = this.d;
        boolean z = false;
        String str = this.e;
        switch (i) {
            case 0:
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                jSONObject.put("opera_bundled_endpoints_version", str);
                return r21.a;
            case 1:
                JSONObject jSONObject2 = (JSONObject) obj;
                jSONObject2.getClass();
                if (str.length() == 0) {
                    jSONObject2.remove("opera_custom_api_proxy");
                } else {
                    jSONObject2.put("opera_custom_api_proxy", str);
                }
                return r21.a;
            case 2:
                JSONObject jSONObject3 = (JSONObject) obj;
                jSONObject3.getClass();
                jSONObject3.remove(str);
                return r21.a;
            case 3:
                JSONObject jSONObject4 = (JSONObject) obj;
                jSONObject4.getClass();
                jSONObject4.remove(str);
                return r21.a;
            case 4:
                String str2 = (String) obj;
                str2.getClass();
                return Boolean.valueOf(xw0.j0(str2, str, false));
            case 5:
                String str3 = (String) obj;
                str3.getClass();
                return Boolean.valueOf(xw0.j0(str3, str, false));
            case 6:
                ((x70) obj).getClass();
                return Boolean.valueOf(!r6.a().equals(str));
            case 7:
                boolean z2 = PortalVpnService.Y1;
                ((String) obj).getClass();
                return Boolean.valueOf(!r6.equals(str));
            case 8:
                String str4 = (String) obj;
                boolean z3 = PortalVpnService.Y1;
                str4.getClass();
                ug0 ug0VarX3 = PortalVpnService.x3(pw0.L0(pw0.H0(str4, '|')).toString());
                String strE = gg0.e((String) ug0VarX3.d, "[", "]");
                Integer num = null;
                if (pw0.s0(strE)) {
                    return null;
                }
                Integer num2 = (Integer) ug0VarX3.e;
                if (num2 != null && 1 <= (iIntValue = num2.intValue()) && iIntValue < 65536) {
                    num = num2;
                }
                return new tj0(num, strE, str);
            case 9:
                boolean z4 = PortalVpnService.Y1;
                ((qj0) obj).getClass();
                return Boolean.valueOf(!xw0.d0(r6.c.a, str));
            case 10:
                String str5 = (String) obj;
                boolean z5 = PortalVpnService.Y1;
                str5.getClass();
                z80 z80Var = z80.a;
                z80.c("[" + str + "] " + str5);
                return r21.a;
            case 11:
                qj0 qj0Var = (qj0) obj;
                boolean z6 = PortalVpnService.Y1;
                qj0Var.getClass();
                return Boolean.valueOf(xw0.d0(qj0Var.c.a, str));
            case 12:
                qj0 qj0Var2 = (qj0) obj;
                boolean z7 = PortalVpnService.Y1;
                qj0Var2.getClass();
                if (xw0.d0(pw0.L0(qj0Var2.a).toString(), str) && qs0.V(443, 8443, 4443, 8095).contains(Integer.valueOf(qj0Var2.b))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 13:
                qj0 qj0Var3 = (qj0) obj;
                boolean z8 = PortalVpnService.Y1;
                qj0Var3.getClass();
                return Boolean.valueOf(xw0.d0(qj0Var3.c.a, str));
            case 14:
                m81 m81Var = (m81) obj;
                boolean z9 = PortalVpnService.Y1;
                m81Var.getClass();
                return Boolean.valueOf(a40.a(PortalVpnService.B1(m81Var.g), str));
            case 15:
                JSONObject jSONObject5 = (JSONObject) obj;
                jSONObject5.getClass();
                if (!a40.a(jSONObject5.optString("alt_host"), str)) {
                    jSONObject5.put("alt_host", str);
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                String str6 = (String) obj;
                List list = WarpConfigsActivity.c0;
                str6.getClass();
                return (!xw0.j0(pw0.L0(str6).toString(), "DNS =", true) || pw0.s0(str)) ? str6 : "DNS = ".concat(str);
        }
    }

    public /* synthetic */ te(String str, int i) {
        this.d = i;
        this.e = str;
    }
}
