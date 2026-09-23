package defpackage;

import android.content.Context;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class p01 {
    public static final List a = jg.c0("https://raw.githubusercontent.com/center2055/OnionHop-Bridges-Collector/main/bridge/", "https://center2055.github.io/OnionHop-Bridges-Collector/bridge/", "https://cdn.jsdelivr.net/gh/center2055/OnionHop-Bridges-Collector@main/bridge/", "https://cdn.statically.io/gh/center2055/OnionHop-Bridges-Collector@main/bridge/");
    public static final List b = jg.c0("https://raw.githubusercontent.com/Delta-Kronecker/Tor-Bridges-Collector/main/bridge/", "https://cdn.jsdelivr.net/gh/Delta-Kronecker/Tor-Bridges-Collector@main/bridge/");
    public static final List c = jg.c0("obfs4_tested.txt", "webtunnel_tested.txt", "vanilla_tested.txt");
    public static final AtomicBoolean d = new AtomicBoolean(false);

    /* JADX WARN: Removed duplicated region for block: B:55:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0211  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List a(defpackage.te0 r21) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p01.a(te0):java.util.List");
    }

    public static ug0 b(te0 te0Var, ExecutorService executorService, List list, String str) {
        Object rq0Var;
        ArrayList arrayList = new ArrayList(kg.h0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ki0((String) it.next(), str, te0Var, 2));
        }
        try {
            rq0Var = (ug0) executorService.invokeAny(arrayList, 25000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (rq0Var instanceof rq0) {
            rq0Var = null;
        }
        return (ug0) rq0Var;
    }

    public static List c(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2 = new JSONObject(str).optJSONArray("settings");
        if (jSONArrayOptJSONArray2 == null) {
            return au.d;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray2.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i);
            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("bridges")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("bridge_strings")) != null) {
                int length2 = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    List list = m01.f;
                    m01 m01VarP = wa.p(jSONArrayOptJSONArray.optString(i2));
                    if (m01VarP != null) {
                        arrayList.add(m01VarP);
                    }
                }
            }
        }
        return arrayList;
    }

    public static String d(te0 te0Var, String str) {
        pb0 pb0VarT;
        yh yhVar = new yh(4);
        yhVar.g("https://bridges.torproject.org/moat/circumvention/settings");
        Pattern pattern = pb0.c;
        try {
            pb0VarT = z30.t("application/vnd.api+json");
        } catch (IllegalArgumentException unused) {
            pb0VarT = null;
        }
        yhVar.e("POST", a40.l(str, pb0VarT));
        yhVar.d("User-Agent", "Киберпортал");
        lq0 lq0VarD = new xn0(te0Var, yhVar.b()).d();
        try {
            if (!lq0VarD.h()) {
                throw new IllegalStateException(("HTTP " + lq0VarD.g).toString());
            }
            oq0 oq0Var = lq0VarD.j;
            String strL = oq0Var != null ? oq0Var.l() : null;
            if (strL == null) {
                strL = "";
            }
            lq0VarD.close();
            return strL;
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0149  */
    /* JADX WARN: Type inference failed for: r1v10, types: [rq0] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList e(java.util.List r18, java.util.concurrent.ExecutorService r19) {
        /*
            Method dump skipped, instructions count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p01.e(java.util.List, java.util.concurrent.ExecutorService):java.util.ArrayList");
    }

    public static boolean f(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        q01 q01VarE = z11.E(applicationContext);
        List list = q01VarE.a;
        long jCurrentTimeMillis = System.currentTimeMillis() - q01VarE.b;
        if (list.isEmpty() || 0 > jCurrentTimeMillis || jCurrentTimeMillis >= 86400000) {
            if (!d.compareAndSet(false, true)) {
                z80 z80Var = z80.a;
                gg0.o("Tor: сбор мостов уже идёт — второй не заводим (", str, ").");
                return false;
            }
            Thread thread = new Thread(new t4(applicationContext, 15, str), "PortalTorBridges");
            thread.setDaemon(true);
            thread.setPriority(1);
            thread.start();
            return true;
        }
        z80 z80Var2 = z80.a;
        z80.c("Tor: список мостов свежий (" + list.size() + " шт., " + (jCurrentTimeMillis / 60000) + " мин) — повторный сбор не нужен (" + str + ").");
        return false;
    }

    public static void g(Context context, String str) throws JSONException {
        String string;
        q01 q01VarE = z11.E(context);
        List list = q01VarE.a;
        long j = q01VarE.b;
        String str2 = q01VarE.c;
        list.getClass();
        z11.U(context, new q01(list, j, str2, str));
        z80 z80Var = z80.a;
        if (list.isEmpty()) {
            string = gg0.s("Tor: ", str, ". Сохранённых мостов нет.");
        } else {
            StringBuilder sbK = gg0.k("Tor: ", str, ". Оставляем прошлый список — ");
            sbK.append(list.size());
            sbK.append(" шт.");
            string = sbK.toString();
        }
        z80.c(string);
    }

    public static void h(Context context, String str) {
        te0 te0Var;
        ArrayList arrayList;
        z80 z80Var = z80.a;
        z80.c("Tor: собираем мосты (" + str + ").");
        se0 se0Var = new se0();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        se0Var.a(10L, timeUnit);
        se0Var.y = j31.b(20L, timeUnit);
        se0Var.w = j31.b(40L, timeUnit);
        te0 te0Var2 = new te0(se0Var);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(8, new y3(8));
        try {
            List list = c;
            ArrayList arrayList3 = new ArrayList(kg.h0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList3.add(new ug0(a, (String) it.next()));
            }
            ArrayList arrayListC0 = ig.C0(arrayList3, sn0.z(new ug0(b, "obfs4_tested.txt")));
            int size = arrayListC0.size();
            String str2 = "";
            int i = 0;
            while (i < size) {
                Object obj = arrayListC0.get(i);
                i++;
                ug0 ug0Var = (ug0) obj;
                List list2 = (List) ug0Var.d;
                String str3 = (String) ug0Var.e;
                executorServiceNewFixedThreadPool.getClass();
                ug0 ug0VarB = b(te0Var2, executorServiceNewFixedThreadPool, list2, str3);
                if (ug0VarB == null) {
                    str2 = "список " + str3 + " недоступен ни с одного зеркала";
                    z80 z80Var2 = z80.a;
                    z80.c("Tor: " + str2 + " (" + list2.size() + " шт.).");
                    te0Var = te0Var2;
                    arrayList = arrayListC0;
                } else {
                    String str4 = (String) ug0VarB.d;
                    Iterator it2 = pw0.u0((String) ug0VarB.e).iterator();
                    te0Var = te0Var2;
                    int i2 = 0;
                    int i3 = 0;
                    while (true) {
                        s60 s60Var = (s60) it2;
                        if (!s60Var.hasNext()) {
                            break;
                        }
                        String str5 = (String) s60Var.next();
                        List list3 = m01.f;
                        ArrayList arrayList4 = arrayListC0;
                        m01 m01VarP = wa.p(str5);
                        if (m01VarP != null) {
                            int i4 = i2 + 1;
                            if (linkedHashMap.put(m01VarP.a(), m01VarP) == null) {
                                i3++;
                            }
                            i2 = i4;
                        }
                        arrayListC0 = arrayList4;
                    }
                    arrayList = arrayListC0;
                    if (i3 > 0) {
                        arrayList2.add(i(str4));
                        z80 z80Var3 = z80.a;
                        z80.c("Tor: из списка " + str3 + " (" + i(str4) + ") взято " + i3 + " мостов.");
                    } else if (i2 == 0) {
                        z80 z80Var4 = z80.a;
                        z80.c("Tor: список " + str3 + " (" + i(str4) + ") скачался, но ни одной строки моста в нём не разобрано.");
                    } else {
                        z80 z80Var5 = z80.a;
                        z80.c("Tor: список " + str3 + " (" + i(str4) + ") не добавил новых мостов — все " + i2 + " уже были.");
                    }
                }
                te0Var2 = te0Var;
                arrayListC0 = arrayList;
            }
            List<m01> listA = a(te0Var2);
            for (m01 m01Var : listA) {
                linkedHashMap.putIfAbsent(m01Var.a(), m01Var);
            }
            if (!listA.isEmpty()) {
                arrayList2.add("moat");
            }
            if (linkedHashMap.isEmpty()) {
                if (pw0.s0(str2)) {
                    str2 = "ни один источник не ответил";
                }
                g(context, str2);
                executorServiceNewFixedThreadPool.shutdownNow();
                return;
            }
            Collection collectionValues = linkedHashMap.values();
            collectionValues.getClass();
            List listM0 = ig.M0(collectionValues);
            executorServiceNewFixedThreadPool.getClass();
            ArrayList arrayListE = e(listM0, executorServiceNewFixedThreadPool);
            if (arrayListE.isEmpty()) {
                g(context, "ни один мост не ответил на проверку");
                executorServiceNewFixedThreadPool.shutdownNow();
                return;
            }
            boolean zU = z11.U(context, new q01(ig.H0(arrayListE, 40), System.currentTimeMillis(), ig.x0(ig.M0(ig.O0(arrayList2)), ", ", null, 62), ""));
            z80 z80Var6 = z80.a;
            z80.c(zU ? "Tor: из " + linkedHashMap.size() + " собранных мостов живыми оказались " + arrayListE.size() + ", сохранили " + Math.min(arrayListE.size(), 40) + " (источники: " + ig.x0(ig.M0(ig.O0(arrayList2)), ", ", null, 62) + ")." : "Tor: живых мостов " + arrayListE.size() + ", но записать список не удалось — останется прежний.");
            executorServiceNewFixedThreadPool.shutdownNow();
        } catch (Throwable th) {
            executorServiceNewFixedThreadPool.shutdownNow();
            throw th;
        }
    }

    public static String i(String str) {
        Object rq0Var;
        try {
            rq0Var = new URI(str).getHost();
            if (rq0Var == null) {
                rq0Var = "";
            }
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        String str2 = (CharSequence) (rq0Var instanceof rq0 ? "" : rq0Var);
        if (!pw0.s0(str2)) {
            str = str2;
        }
        return str;
    }
}
