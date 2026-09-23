package defpackage;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Base64;
import com.kiberportal.lite.PortalVpnService;
import com.kiberportal.lite.WarpConfigsActivity;
import java.net.NetworkInterface;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class n implements cz {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ n(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        Object rq0Var;
        String str;
        String str2;
        String str3;
        int i = this.d;
        int i2 = 2;
        Object obj2 = this.e;
        switch (i) {
            case 0:
                if (obj != ((u) obj2)) {
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                PackageManager packageManager = (PackageManager) obj2;
                ApplicationInfo applicationInfo = (ApplicationInfo) obj;
                try {
                    String str4 = applicationInfo.packageName;
                    str4.getClass();
                    String string = packageManager.getApplicationLabel(applicationInfo).toString();
                    int i3 = applicationInfo.flags;
                    break;
                } catch (Exception unused) {
                    return null;
                }
            case 3:
                JSONObject jSONObjectOptJSONObject = ((JSONObject) obj2).optJSONObject((String) obj);
                break;
            case 4:
                mo moVar = (mo) obj2;
                NetworkInterface networkInterface = (NetworkInterface) obj;
                try {
                    rq0Var = networkInterface.getName();
                } catch (Throwable th) {
                    rq0Var = new rq0(th);
                }
                String str5 = (String) (rq0Var instanceof rq0 ? null : rq0Var);
                if (str5 == null) {
                    str5 = "";
                }
                if (str5.length() == 0) {
                    str5 = "?";
                }
                List list = uz.a;
                networkInterface.getClass();
                String strE = uz.e(networkInterface);
                if (uz.f(str5)) {
                    str = "служебный";
                } else if (!uz.g(networkInterface)) {
                    str = "выключен";
                } else if (strE == null) {
                    str = "без IPv4";
                } else if (((Set) moVar.e).contains(str5)) {
                    str = "аплинк";
                } else if (((Set) moVar.d).contains(str5)) {
                    str = "общая сеть";
                } else {
                    str = "раздача:" + uz.a(str5);
                }
                StringBuilder sb = new StringBuilder();
                sb.append(str5);
                sb.append('=');
                if (strE == null) {
                    strE = "-";
                }
                sb.append(strE);
                sb.append('(');
                sb.append(str);
                sb.append(')');
                break;
            case 5:
                ((x70) obj).getClass();
                break;
            case 6:
                String str6 = (String) obj;
                str6.getClass();
                ((cz) obj2).h(str6);
                break;
            case 7:
                xj0 xj0Var = (xj0) obj;
                boolean z = PortalVpnService.Y1;
                xj0Var.getClass();
                ((c31) obj2).e = xj0Var;
                break;
            case 8:
                d30 d30Var = (d30) obj;
                boolean z2 = PortalVpnService.Y1;
                d30Var.getClass();
                ck0 ck0Var = ((qj0) d30Var.b).c;
                String lowerCase = ck0Var.a.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (((Set) obj2).contains(lowerCase)) {
                    i2 = 0;
                } else if (PortalVpnService.i3(ck0Var).equals("awg")) {
                    i2 = 1;
                } else if (!PortalVpnService.i3(ck0Var).equals("reserved")) {
                    i2 = 8;
                }
                break;
            case 9:
                qj0 qj0Var = (qj0) obj;
                boolean z3 = PortalVpnService.Y1;
                qj0Var.getClass();
                String lowerCase2 = pw0.L0(qj0Var.a).toString().toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                Integer num = (Integer) ((LinkedHashMap) obj2).get(lowerCase2);
                if (num == null) {
                    break;
                }
                break;
            case 10:
                boolean z4 = PortalVpnService.Y1;
                ((m11) obj).getClass();
                break;
            case 11:
                vm0 vm0Var = (vm0) obj2;
                pm0 pm0Var = (pm0) obj;
                boolean z5 = PortalVpnService.Y1;
                pm0Var.getClass();
                String str7 = pm0Var.b;
                if (pm0Var.c) {
                    vm0Var.b(new ye(3, 0L));
                    z80 z80Var = z80.a;
                    str2 = "Proton: фоновая подготовка закончена — ";
                    str3 = ". Выбор Proton теперь поднимется без ожидания.";
                } else {
                    vm0Var.b(new ye(3, System.currentTimeMillis()));
                    z80 z80Var2 = z80.a;
                    str2 = "Proton: фоновая подготовка не удалась (";
                    str3 = "). Продолжим на следующем подключении.";
                }
                gg0.o(str2, str7, str3);
                break;
            case 12:
                sm0 sm0Var = (sm0) obj2;
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                jSONObject.put("seed", Base64.encodeToString(sm0Var.a, 2));
                jSONObject.put("uid", sm0Var.b);
                jSONObject.put("access_token", sm0Var.c);
                jSONObject.put("refresh_token", sm0Var.d);
                jSONObject.put("cert_expires_at", sm0Var.e);
                JSONObject jSONObject2 = new JSONObject();
                im0 im0Var = sm0Var.f;
                jSONObject2.put("model", im0Var.a);
                jSONObject2.put("android_version", im0Var.b);
                jSONObject2.put("language", im0Var.c);
                jSONObject2.put("region_code", im0Var.d);
                jSONObject2.put("timezone", im0Var.e);
                jSONObject2.put("timezone_offset", im0Var.f);
                jSONObject2.put("storage_bytes", im0Var.g);
                jSONObject2.put("device_name_hash", im0Var.h);
                jSONObject2.put("keyboards", new JSONArray((Collection) im0Var.i));
                jSONObject.put("device", jSONObject2);
                break;
            case 13:
                ((sv) obj2).h(obj);
                break;
            case 14:
                m81 m81Var = (m81) obj;
                List list2 = WarpConfigsActivity.c0;
                m81Var.getClass();
                break;
            case 15:
                e81 e81Var = (e81) obj2;
                JSONObject jSONObject3 = (JSONObject) obj;
                jSONObject3.getClass();
                jSONObject3.put("options", new JSONObject().put("use_generated", e81Var.a).put("avoid_colo", e81Var.b));
                break;
            default:
                d81 d81Var = (d81) obj2;
                JSONObject jSONObject4 = (JSONObject) obj;
                jSONObject4.getClass();
                jSONObject4.put("identity", new JSONObject().put("private_key", d81Var.a).put("public_key", d81Var.b).put("ipv4", d81Var.c).put("ipv6", d81Var.d).put("peer_public_key", d81Var.e).put("reserved", d81Var.f).put("created_at", d81Var.g));
                break;
        }
        return r21.a;
    }

    public /* synthetic */ n(Collection collection, PortalVpnService portalVpnService, int i) {
        this.d = i;
        this.e = collection;
    }
}
