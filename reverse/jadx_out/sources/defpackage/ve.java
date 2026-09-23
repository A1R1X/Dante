package defpackage;

import android.net.Network;
import com.kiberportal.lite.PortalVpnService;
import java.net.DatagramSocket;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class ve implements cz {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ve(String str, String str2) {
        this.d = 1;
        this.e = str;
        this.f = str2;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) throws JSONException {
        Object rq0Var;
        int i = this.d;
        Object obj2 = r21.a;
        Object obj3 = this.e;
        Object obj4 = this.f;
        switch (i) {
            case 0:
                List list = (List) obj4;
                String str = (String) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                if (list.isEmpty()) {
                    jSONObject.remove(str);
                } else {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next());
                    }
                    jSONObject.put(str, jSONArray.toString());
                }
                return obj2;
            case 1:
                String str2 = (String) obj3;
                String str3 = (String) obj4;
                JSONObject jSONObject2 = (JSONObject) obj;
                jSONObject2.getClass();
                if (pw0.s0(str2)) {
                    jSONObject2.remove(str3);
                } else {
                    jSONObject2.put(str3, str2);
                }
                return obj2;
            case 2:
                tf tfVar = (tf) obj3;
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object key = entry.getKey();
                key.getClass();
                String strX0 = pw0.x0((String) key, "traffic_mask_stats|");
                if (((List) obj4).contains(strX0)) {
                    mf mfVarK3 = tfVar.K3(strX0);
                    if (mfVarK3.a > 0) {
                        return new ug0(strX0, mfVarK3);
                    }
                }
                return null;
            case 3:
                gf gfVar = (gf) obj4;
                JSONObject jSONObject3 = (JSONObject) obj;
                jSONObject3.getClass();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("attempts", gfVar.a);
                jSONObject4.put("successes", gfVar.b);
                jSONObject4.put("failures", gfVar.c);
                jSONObject4.put("consecutive_failures", gfVar.d);
                jSONObject4.put("avg_success_ms", gfVar.e);
                jSONObject4.put("last_success_at", gfVar.f);
                jSONObject4.put("last_failure_at", gfVar.g);
                String string = jSONObject4.toString();
                string.getClass();
                jSONObject3.put((String) obj3, string);
                return obj2;
            case 4:
                hf hfVar = (hf) obj4;
                JSONObject jSONObject5 = (JSONObject) obj;
                jSONObject5.getClass();
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("attempts", hfVar.a);
                jSONObject6.put("successes", hfVar.b);
                jSONObject6.put("failures", hfVar.c);
                jSONObject6.put("consecutive_failures", hfVar.d);
                jSONObject6.put("avg_success_ms", hfVar.e);
                jSONObject6.put("last_success_at", hfVar.f);
                jSONObject6.put("last_failure_at", hfVar.g);
                String string2 = jSONObject6.toString();
                string2.getClass();
                jSONObject5.put((String) obj3, string2);
                return obj2;
            case 5:
                tf tfVar2 = (tf) obj4;
                String str4 = (String) obj3;
                yf0 yf0Var = (yf0) obj;
                yf0Var.getClass();
                String str5 = yf0Var.a;
                String str6 = yf0Var.b;
                xf0 xf0Var = yf0Var.c;
                double dK0 = tf.K0(tfVar2, str4, str5, str6, xf0Var.a);
                String str7 = xf0Var.a;
                double dN0 = tf.N0(tfVar2, str4, str5, str6, str7);
                StringBuilder sb = new StringBuilder();
                sb.append(str7);
                sb.append('@');
                String str8 = "discover";
                if (str6 != null) {
                    if (pw0.s0(str6)) {
                        str6 = "discover";
                    }
                    str8 = str6;
                }
                sb.append(str8);
                sb.append('/');
                if (pw0.s0(str5)) {
                    str5 = "<none>";
                }
                sb.append(str5);
                sb.append(" reg=");
                Locale locale = Locale.US;
                sb.append(String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dN0)}, 1)));
                sb.append(" launch=");
                sb.append(String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dK0)}, 1)));
                return sb.toString();
            default:
                Network network = (Network) obj3;
                DatagramSocket datagramSocket = (DatagramSocket) obj;
                boolean z = PortalVpnService.Y1;
                datagramSocket.getClass();
                if (!((PortalVpnService) obj4).protect(datagramSocket)) {
                    z80 z80Var = z80.a;
                    z80.c("Proton probe control: protect() не сработал, сокет уйдёт в туннель.");
                }
                if (network != null) {
                    try {
                        network.bindSocket(datagramSocket);
                        rq0Var = obj2;
                    } catch (Throwable th) {
                        rq0Var = new rq0(th);
                    }
                    if (rq0Var instanceof rq0) {
                        z80 z80Var2 = z80.a;
                        z80.c("Proton probe control: bindSocket(" + network + ") не сработал.");
                    }
                }
                return obj2;
        }
    }

    public /* synthetic */ ve(String str, tf tfVar, Object obj, int i) {
        this.d = i;
        this.e = str;
        this.f = obj;
    }

    public /* synthetic */ ve(Object obj, int i, Object obj2) {
        this.d = i;
        this.f = obj;
        this.e = obj2;
    }
}
