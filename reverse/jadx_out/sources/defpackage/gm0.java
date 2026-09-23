package defpackage;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class gm0 {
    public static final List a = jg.c0("https://vpn-api.proton.me", "https://api.protonvpn.ch");
    public static final pb0 b;
    public static final ox0 c;
    public static volatile te0 d;
    public static volatile String e;
    public static volatile String f;
    public static volatile boolean g;
    public static final ConcurrentHashMap h;

    static {
        Pattern pattern = pb0.c;
        b = z30.t("application/json");
        c = new ox0(new yo(9));
        h = new ConcurrentHashMap();
    }

    public static l5 a(String str, String str2, JSONObject jSONObject, im0 im0Var, dm0 dm0Var) {
        yh yhVar = new yh(4);
        yhVar.g(str + str2);
        yhVar.d("x-pm-appversion", "android-vpn@5.4.44.0");
        yhVar.d("x-pm-apiversion", "3");
        yhVar.d("Accept", "application/vnd.protonmail.v1+json");
        yhVar.d("User-Agent", "ProtonVPN/5.4.44.0 (Android " + im0Var.b + "; " + im0Var.a + ')');
        if (dm0Var != null) {
            yhVar.d("x-pm-uid", dm0Var.a);
            yhVar.d("Authorization", "Bearer ".concat(dm0Var.b));
        }
        if (jSONObject != null) {
            String string = jSONObject.toString();
            string.getClass();
            yhVar.e("POST", a40.l(string, b));
        } else {
            yhVar.e("GET", null);
        }
        return yhVar.b();
    }

    public static JSONObject b(String str, JSONObject jSONObject, im0 im0Var, dm0 dm0Var) throws Throwable {
        zl0 zl0Var;
        String str2;
        boolean z;
        String str3;
        zl0 zl0Var2;
        String str4;
        JSONObject jSONObjectF;
        Object obj = new Object();
        c31 c31Var = new c31(false);
        c31Var.e = "нет ответа";
        hp0 hp0Var = new hp0();
        yl0 yl0Var = new yl0(obj, c31Var, hp0Var);
        String strG0 = pw0.G0(str, "?", str);
        zl0 zl0Var3 = new zl0(System.nanoTime());
        if (g) {
            JSONObject jSONObjectF2 = f(str, jSONObject, im0Var, dm0Var, yl0Var, strG0, zl0Var3);
            zl0Var = zl0Var3;
            str2 = strG0;
            if (jSONObjectF2 != null) {
                return jSONObjectF2;
            }
            z = true;
        } else {
            zl0Var = zl0Var3;
            str2 = strG0;
            z = false;
        }
        List listG0 = ig.G0(a, new xk0(3));
        ArrayList arrayList = new ArrayList(listG0.size() + 1);
        String str5 = e;
        if (str5 != null) {
            arrayList.add(new em0((te0) lm0.d.getValue(), "https://".concat(str5)));
        }
        Iterator it = listG0.iterator();
        while (it.hasNext()) {
            arrayList.add(new em0((te0) c.getValue(), (String) it.next()));
        }
        fm0 fm0VarG = g(arrayList, str, jSONObject, im0Var, dm0Var, yl0Var);
        if (fm0VarG != null) {
            if (a.contains(fm0VarG.a) && !a40.a(f, fm0VarG.a)) {
                f = fm0VarG.a;
                z80 z80Var = z80.a;
                StringBuilder sb = new StringBuilder("Proton: прямой хост ");
                String str6 = fm0VarG.a;
                sb.append(pw0.E0(str6, "://", str6));
                sb.append(" отвечает — с него и начинаем дальше.");
                z80.c(sb.toString());
            }
            return fm0VarG.b;
        }
        if (Thread.currentThread().isInterrupted()) {
            z80 z80Var2 = z80.a;
            StringBuilder sbK = gg0.k("Proton ", str2, ": шаг прерван снаружи за ");
            sbK.append(((Number) zl0Var.b()).longValue());
            sbK.append(" мс, запасные узлы не опрашиваем.");
            z80.c(sbK.toString());
            throw new bm0("шаг прерван");
        }
        if (!hp0Var.d) {
            z80 z80Var3 = z80.a;
            StringBuilder sbK2 = gg0.k("Proton ", str2, ": прямые хосты отказали за ");
            sbK2.append(((Number) zl0Var.b()).longValue());
            sbK2.append(" мс без транспортной ошибки (");
            c40.q(sbK2, (String) c31Var.e, "). Запасные узлы повторят тот же ответ, поэтому пробуем только релей.");
            if (z || (jSONObjectF = f(str, jSONObject, im0Var, dm0Var, yl0Var, str2, zl0Var)) == null) {
                throw new bm0((String) c31Var.e);
            }
            return jSONObjectF;
        }
        String str7 = str2;
        zl0 zl0Var4 = zl0Var;
        z80 z80Var4 = z80.a;
        StringBuilder sbK3 = gg0.k("Proton ", str7, ": прямые хосты не ответили за ");
        sbK3.append(((Number) zl0Var4.b()).longValue());
        sbK3.append(" мс (");
        c40.q(sbK3, (String) c31Var.e, "), идём через релей и запасные узлы.");
        if (z) {
            str3 = "Proton ";
            zl0Var2 = zl0Var4;
            str4 = str7;
        } else {
            str3 = "Proton ";
            JSONObject jSONObjectF3 = f(str, jSONObject, im0Var, dm0Var, yl0Var, str7, zl0Var4);
            zl0Var2 = zl0Var4;
            str4 = str7;
            if (jSONObjectF3 != null) {
                return jSONObjectF3;
            }
        }
        Set set = lm0.a;
        String str8 = (String) ig.s0(a);
        String strE0 = pw0.E0(str8, "://", str8);
        StringBuilder sb2 = new StringBuilder("d");
        byte[] bytes = strE0.getBytes(rd.a);
        bytes.getClass();
        StringBuilder sb3 = new StringBuilder();
        int length = bytes.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            i3 = (i3 << 8) | (bytes[i] & 255);
            byte[] bArr = bytes;
            int i4 = i2 + 8;
            while (i4 >= 5) {
                sb3.append("ABCDEFGHIJKLMNOPQRSTUVWXYZ234567".charAt((i3 >> (i4 - 5)) & 31));
                i4 -= 5;
            }
            i++;
            i2 = i4;
            bytes = bArr;
        }
        if (i2 > 0) {
            sb3.append("ABCDEFGHIJKLMNOPQRSTUVWXYZ234567".charAt((i3 << (5 - i2)) & 31));
        }
        sb2.append(sb3.toString());
        sb2.append(".protonpro.xyz");
        String string = sb2.toString();
        List list = lm0.b;
        ArrayList arrayList2 = new ArrayList(kg.h0(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str9 = (String) it2.next();
            te0 te0Var = (te0) lm0.c.getValue();
            yh yhVar = new yh(4);
            StringBuilder sb4 = new StringBuilder();
            sb4.append(str9);
            Iterator it3 = it2;
            sb4.append("?name=");
            sb4.append(string);
            sb4.append("&type=TXT");
            yhVar.g(sb4.toString());
            yhVar.d("Accept", "application/dns-json");
            l5 l5VarB = yhVar.b();
            te0Var.getClass();
            arrayList2.add(new ug0(str9, new xn0(te0Var, l5VarB)));
            it2 = it3;
        }
        int i5 = 0;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ox0 ox0Var = ym0.a;
        ArrayList arrayList3 = new ArrayList(kg.h0(arrayList2, 10));
        int size = arrayList2.size();
        while (i5 < size) {
            Object obj2 = arrayList2.get(i5);
            i5++;
            ug0 ug0Var = (ug0) obj2;
            String str10 = string;
            AtomicBoolean atomicBoolean2 = atomicBoolean;
            arrayList3.add(new tf0((String) ug0Var.d, (xn0) ug0Var.e, str10, atomicBoolean2, 1));
            atomicBoolean = atomicBoolean2;
            string = str10;
        }
        Iterable<String> iterable = (List) ym0.a(arrayList3, new am0(atomicBoolean, arrayList2, 1));
        if (iterable == null) {
            z80 z80Var5 = z80.a;
            gg0.o("Proton DoH: запасных узлов для ", strE0, " не нашлось ни на одном резолвере — обхода нет");
            iterable = au.d;
        } else {
            z80 z80Var6 = z80.a;
            StringBuilder sbK4 = gg0.k("Proton DoH: для ", strE0, " выданы запасные узлы ");
            sbK4.append(ig.x0(iterable, ",", null, 62));
            z80.c(sbK4.toString());
        }
        ArrayList arrayList4 = new ArrayList(kg.h0(iterable, 10));
        for (String str11 : iterable) {
            arrayList4.add(new em0((te0) lm0.d.getValue(), "https://" + str11));
        }
        fm0 fm0VarG2 = g(arrayList4, str, jSONObject, im0Var, dm0Var, yl0Var);
        if (fm0VarG2 != null) {
            String str12 = fm0VarG2.a;
            String strE02 = pw0.E0(str12, "://", str12);
            if (!a40.a(e, strE02)) {
                z80 z80Var7 = z80.a;
                z80.c("Proton: работаем через запасной узел " + strE02 + '.');
                e = strE02;
            }
            z80 z80Var8 = z80.a;
            StringBuilder sbK5 = gg0.k(str3, str4, ": ответ через запасной узел за ");
            sbK5.append(((Number) zl0Var2.b()).longValue());
            sbK5.append(" мс.");
            z80.c(sbK5.toString());
            return fm0VarG2.b;
        }
        z80 z80Var9 = z80.a;
        StringBuilder sbK6 = gg0.k(str3, str4, ": не ответил ни один из ");
        sbK6.append(arrayList4.size());
        sbK6.append(" запасных узлов, весь шаг занял ");
        sbK6.append(((Number) zl0Var2.b()).longValue());
        sbK6.append(" мс.");
        z80.c(sbK6.toString());
        te0 te0Var2 = d;
        if (te0Var2 != null) {
            z80.c(str3 + str4 + ": пробуем по сети под туннелем, минуя собственный VPN.");
            ArrayList arrayList5 = new ArrayList(kg.h0(listG0, 10));
            Iterator it4 = listG0.iterator();
            while (it4.hasNext()) {
                arrayList5.add(new em0(te0Var2, (String) it4.next()));
            }
            fm0 fm0VarG3 = g(arrayList5, str, jSONObject, im0Var, dm0Var, yl0Var);
            if (fm0VarG3 != null) {
                z80 z80Var10 = z80.a;
                StringBuilder sbK7 = gg0.k(str3, str4, ": ответ мимо собственного VPN через ");
                String str13 = fm0VarG3.a;
                sbK7.append(pw0.E0(str13, "://", str13));
                sbK7.append(" за ");
                sbK7.append(((Number) zl0Var2.b()).longValue());
                sbK7.append(" мс.");
                z80.c(sbK7.toString());
                return fm0VarG3.b;
            }
        }
        throw new bm0((String) c31Var.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v17, types: [au] */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.util.ArrayList] */
    public static dm0 c(im0 im0Var) throws Throwable {
        ?? arrayList;
        JSONObject jSONObjectB = b("/auth/v4/sessions", new JSONObject(), im0Var, null);
        String strOptString = jSONObjectB.optString("UID");
        strOptString.getClass();
        String strOptString2 = jSONObjectB.optString("AccessToken");
        strOptString2.getClass();
        String strOptString3 = jSONObjectB.optString("RefreshToken");
        strOptString3.getClass();
        dm0 dm0Var = new dm0(strOptString, strOptString2, strOptString3);
        if (pw0.s0(strOptString) || pw0.s0(strOptString2)) {
            throw new bm0("сессия без UID/токена");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("v", "2.0.7");
        jSONObject.put("appLang", im0Var.c);
        jSONObject.put("timezone", im0Var.e);
        jSONObject.put("deviceName", im0Var.h);
        jSONObject.put("regionCode", im0Var.d);
        jSONObject.put("timezoneOffset", im0Var.f);
        jSONObject.put("isJailbreak", false);
        jSONObject.put("preferredContentSize", "1.0");
        jSONObject.put("storageCapacity", im0Var.g);
        jSONObject.put("isDarkmodeOn", true);
        jSONObject.put("keyboards", new JSONArray((Collection) im0Var.i));
        JSONObject jSONObjectB2 = b("/auth/v4/credentialless", new JSONObject().put("Payload", new JSONObject().put("vpn-android-v4-challenge-0", jSONObject)), im0Var, dm0Var);
        JSONArray jSONArrayOptJSONArray = jSONObjectB2.optJSONArray("Scopes");
        if (jSONArrayOptJSONArray != null) {
            w30 w30VarP = ym.P(0, jSONArrayOptJSONArray.length());
            arrayList = new ArrayList(kg.h0(w30VarP, 10));
            Iterator it = w30VarP.iterator();
            while (true) {
                v30 v30Var = (v30) it;
                if (!v30Var.f) {
                    break;
                }
                arrayList.add(jSONArrayOptJSONArray.optString(v30Var.nextInt()));
            }
        } else {
            arrayList = 0;
        }
        if (arrayList == 0) {
            arrayList = au.d;
        }
        if (!arrayList.contains("vpn")) {
            throw new bm0(c40.l(new StringBuilder("сессия без scope vpn (получено: "), ig.x0(arrayList, ",", null, 62), ')'));
        }
        String strOptString4 = jSONObjectB2.optString("UID");
        strOptString4.getClass();
        String strOptString5 = jSONObjectB2.optString("AccessToken");
        strOptString5.getClass();
        String strOptString6 = jSONObjectB2.optString("RefreshToken");
        strOptString6.getClass();
        return new dm0(strOptString4, strOptString5, strOptString6);
    }

    public static JSONObject d(xn0 xn0Var, String str, AtomicBoolean atomicBoolean, yl0 yl0Var) {
        JSONObject jSONObject;
        try {
            lq0 lq0VarD = xn0Var.d();
            try {
                int i = lq0VarD.g;
                oq0 oq0Var = lq0VarD.j;
                String strL = oq0Var != null ? oq0Var.l() : null;
                if (strL == null) {
                    strL = "";
                }
                if (!pw0.s0(strL)) {
                    jSONObject = new JSONObject(strL);
                    if (!lq0VarD.h()) {
                        StringBuilder sb = new StringBuilder("HTTP ");
                        sb.append(i);
                        sb.append(": ");
                        String strOptString = jSONObject.optString("Error");
                        if (pw0.s0(strOptString)) {
                            strOptString = pw0.J0(strL, 200);
                        }
                        sb.append(strOptString);
                        yl0Var.g(sb.toString(), Boolean.FALSE);
                    }
                    lq0VarD.close();
                    return jSONObject;
                }
                yl0Var.g("HTTP " + i + ", пустой ответ", Boolean.FALSE);
                jSONObject = null;
                lq0VarD.close();
                return jSONObject;
            } finally {
            }
        } catch (Exception e2) {
            if (atomicBoolean == null || !atomicBoolean.get()) {
                yl0Var.g(pw0.E0(str, "://", str) + ": " + e2.getMessage(), Boolean.TRUE);
            }
            return null;
        }
    }

    public static List e(im0 im0Var, dm0 dm0Var) {
        JSONArray jSONArrayOptJSONArray;
        dm0Var.getClass();
        JSONArray jSONArrayOptJSONArray2 = b("/vpn/logicals?Tier=0", null, im0Var, dm0Var).optJSONArray("LogicalServers");
        if (jSONArrayOptJSONArray2 == null) {
            return au.d;
        }
        ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray2.length());
        int length = jSONArrayOptJSONArray2.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optInt("Tier", -1) == 0 && jSONObjectOptJSONObject.optInt("Status", 0) == 1 && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("Servers")) != null) {
                int length2 = jSONArrayOptJSONArray.length();
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        break;
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                    if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.optInt("Status", 0) == 1) {
                        String strOptString = jSONObjectOptJSONObject2.optString("EntryIP");
                        String strOptString2 = jSONObjectOptJSONObject2.optString("X25519PublicKey");
                        strOptString.getClass();
                        if (pw0.s0(strOptString)) {
                            continue;
                        } else {
                            strOptString2.getClass();
                            if (!pw0.s0(strOptString2)) {
                                String strOptString3 = jSONObjectOptJSONObject.optString("Name");
                                if (pw0.s0(strOptString3)) {
                                    strOptString3 = "PROTON";
                                }
                                String str = strOptString3;
                                String strOptString4 = jSONObjectOptJSONObject.optString("ExitCountry");
                                if (pw0.s0(strOptString4)) {
                                    strOptString4 = "??";
                                }
                                String str2 = strOptString4;
                                String strOptString5 = jSONObjectOptJSONObject.optString("City");
                                if (strOptString5 == null) {
                                    strOptString5 = "";
                                }
                                arrayList.add(new cm0(str, str2, strOptString5, strOptString, strOptString2, jSONObjectOptJSONObject.optInt("Load", 100), jSONObjectOptJSONObject.optDouble("Score", Double.MAX_VALUE)));
                            }
                        }
                    }
                    i2++;
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [te0] */
    /* JADX WARN: Type inference failed for: r16v6, types: [java.lang.Throwable, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r1v1, types: [au] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r2v7, types: [te0] */
    public static JSONObject f(String str, JSONObject jSONObject, im0 im0Var, dm0 dm0Var, yl0 yl0Var, String str2, zl0 zl0Var) throws Throwable {
        ArrayList arrayList;
        Throwable th;
        Throwable th2;
        Throwable th3 = null;
        if (mh0.d()) {
            if (h.putIfAbsent("outdated", Boolean.TRUE) == null) {
                z80 z80Var = z80.a;
                z80.c("Proton: релей не примет эту сборку. Регистрация через наш relay доступна только для последней версии приложения, обновите его и повторите попытку.");
            }
            return null;
        }
        ?? arrayList2 = au.d;
        ox0 ox0Var = an0.a;
        if (mh0.c()) {
            String strE = mh0.e();
            String string = pw0.L0("PkZoJVMNlwnnmDWXobQbTVGPDCT53yeH").toString();
            Charset charset = StandardCharsets.ISO_8859_1;
            charset.getClass();
            strE.getClass();
            string.getClass();
            byte[] bytes = (strE + ':' + string).getBytes(charset);
            bytes.getClass();
            String strConcat = "Basic ".concat(new rb(bytes).a());
            List list = (List) an0.a.getValue();
            arrayList = new ArrayList();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    Throwable th4 = th3;
                    jg.g0();
                    throw th4;
                }
                zm0 zm0Var = (zm0) obj;
                ?? r12 = zm0Var.b;
                if (r12 == 0) {
                    ug0 ug0Var = (ug0) mh0.a.get(i);
                    String str3 = (String) ug0Var.d;
                    int iIntValue = ((Number) ug0Var.e).intValue();
                    uz0 uz0VarD = zm0Var.a.d("https://" + str3 + ':' + iIntValue, new pf(1, z80.a, z80.class, "log", "log(Ljava/lang/String;)V", 0, 0, 26));
                    if (uz0VarD == null) {
                        Throwable th5 = th3;
                        th = th5;
                        th2 = th5;
                    } else {
                        se0 se0Var = new se0();
                        th = th3;
                        se0Var.b(new Proxy(Proxy.Type.HTTP, new InetSocketAddress("127.0.0.1", uz0VarD.a)));
                        se0Var.c(new pt(strConcat, 1));
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        se0Var.a(8L, timeUnit);
                        se0Var.y = j31.b(20L, timeUnit);
                        se0Var.w = j31.b(30L, timeUnit);
                        se0Var.f = true;
                        ?? te0Var = new te0(se0Var);
                        zm0Var.b = te0Var;
                        th2 = te0Var;
                    }
                } else {
                    th = th3;
                    th2 = r12;
                }
                if (th2 != null) {
                    arrayList.add(th2);
                }
                i = i2;
                th3 = th;
            }
        } else {
            arrayList = arrayList2;
        }
        ?? r16 = th3;
        if (!arrayList.isEmpty()) {
            arrayList2 = new ArrayList(kg.h0(arrayList, 10));
            int i3 = 0;
            for (Object obj2 : arrayList) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    jg.g0();
                    throw r16;
                }
                List list2 = a;
                arrayList2.add(new em0((te0) obj2, (String) list2.get(i3 % list2.size())));
                i3 = i4;
            }
        }
        List list3 = arrayList2;
        if (list3.isEmpty()) {
            ox0 ox0Var2 = an0.a;
            if (h.putIfAbsent(mh0.c() ? "no-bridge" : "no-key", Boolean.TRUE) == null) {
                z80 z80Var2 = z80.a;
                z80.c(!mh0.c() ? "Proton: релеи API не настроены — сборка без ключа. Остаются прямые хосты и запасные узлы Proton." : "Proton: релеи настроены, но ни один локальный мост не поднялся — заход через релей пропущен.");
            }
            return r16;
        }
        fm0 fm0VarG = g(list3, str, jSONObject, im0Var, dm0Var, yl0Var);
        if (fm0VarG == null) {
            z80 z80Var3 = z80.a;
            StringBuilder sbK = gg0.k("Proton ", str2, ": релеи не ответили, весь заход занял ");
            sbK.append(((Number) zl0Var.b()).longValue());
            sbK.append(" мс.");
            z80.c(sbK.toString());
            if (g) {
                g = false;
                z80.c("Proton: релей перестал отвечать — со следующего шага снова начинаем с прямых хостов.");
            }
            return r16;
        }
        mh0.a();
        if (!g) {
            g = true;
            z80 z80Var4 = z80.a;
            z80.c("Proton: API идёт через релей — прямой путь отсюда закрыт, дальше начинаем с него.");
        }
        z80 z80Var5 = z80.a;
        StringBuilder sbK2 = gg0.k("Proton ", str2, ": ответ через релей за ");
        sbK2.append(((Number) zl0Var.b()).longValue());
        sbK2.append(" мс.");
        z80.c(sbK2.toString());
        return fm0VarG.b;
    }

    public static fm0 g(List list, String str, JSONObject jSONObject, im0 im0Var, dm0 dm0Var, yl0 yl0Var) {
        if (!list.isEmpty()) {
            if (jSONObject != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    em0 em0Var = (em0) it.next();
                    String str2 = em0Var.b;
                    l5 l5VarA = a(str2, str, jSONObject, im0Var, dm0Var);
                    te0 te0Var = em0Var.a;
                    te0Var.getClass();
                    JSONObject jSONObjectD = d(new xn0(te0Var, l5VarA), str2, null, yl0Var);
                    if (jSONObjectD != null) {
                        return new fm0(str2, jSONObjectD);
                    }
                }
            } else {
                ArrayList arrayList = new ArrayList(kg.h0(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    em0 em0Var2 = (em0) it2.next();
                    te0 te0Var2 = em0Var2.a;
                    l5 l5VarA2 = a(em0Var2.b, str, null, im0Var, dm0Var);
                    te0Var2.getClass();
                    arrayList.add(new xn0(te0Var2, l5VarA2));
                }
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                ox0 ox0Var = ym0.a;
                w30 w30Var = new w30(0, list.size() - 1, 1);
                ArrayList arrayList2 = new ArrayList(kg.h0(w30Var, 10));
                Iterator it3 = w30Var.iterator();
                while (true) {
                    v30 v30Var = (v30) it3;
                    if (!v30Var.f) {
                        return (fm0) ym0.a(arrayList2, new am0(atomicBoolean, arrayList, 0));
                    }
                    arrayList2.add(new lj0(arrayList, v30Var.nextInt(), list, atomicBoolean, yl0Var));
                }
            }
        }
        return null;
    }
}
