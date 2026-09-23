package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class dl0 {
    public static final List a;
    public static final List b;
    public static final Object c;
    public static List d;
    public static String e;
    public static long f;
    public static boolean g;
    public static final Object h;
    public static boolean i;
    public static String j;
    public static long k;
    public static final Object l;
    public static final HashMap m;

    static {
        List listC0 = jg.c0("192.144.59.14", "186.246.49.127");
        a = listC0;
        b = listC0;
        c = new Object();
        d = au.d;
        e = "";
        h = new Object();
        i = true;
        j = "";
        l = new Object();
        m = new HashMap();
    }

    public static List a(String str, cz czVar, cz czVar2) {
        Object rq0Var;
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (c) {
            long j2 = d.isEmpty() ? 60000L : 600000L;
            if (a40.a(e, str)) {
                long j3 = f;
                if (j3 != 0 && jCurrentTimeMillis - j3 < j2) {
                    return d;
                }
            }
            try {
                rq0Var = (List) czVar.h("dns.dns-ai.ru");
            } catch (Throwable th) {
                rq0Var = new rq0(th);
            }
            Object obj = au.d;
            if (rq0Var instanceof rq0) {
                rq0Var = obj;
            }
            Iterable iterable = (Iterable) rq0Var;
            ArrayList arrayList = new ArrayList(kg.h0(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                gg0.p((String) it.next(), arrayList);
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                if (!pw0.s0((String) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            List listM0 = ig.M0(ig.O0(arrayList2));
            boolean zIsEmpty = listM0.isEmpty();
            if (zIsEmpty) {
                listM0 = b;
            }
            synchronized (c) {
                try {
                    z = (a40.a(d, listM0) && g == zIsEmpty && a40.a(e, str)) ? false : true;
                    d = listM0;
                    e = str;
                    f = System.currentTimeMillis();
                    g = zIsEmpty;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (z) {
                czVar2.h(zIsEmpty ? gg0.i(new StringBuilder("Приоритетный DNS dns.dns-ai.ru не развернулся мимо VPN — берём запасные адреса ("), ig.x0(listM0, ",", null, 62), "). Если сервер сменил адрес, DoH не поднимется и резолвинг уйдёт на открытый запасной.") : "Приоритетный DNS dns.dns-ai.ru развёрнут мимо VPN: ".concat(ig.x0(listM0, ",", null, 62)));
            }
            return listM0;
        }
    }

    public static void b() {
        synchronized (c) {
            d = au.d;
            e = "";
            f = 0L;
            g = false;
        }
        synchronized (l) {
            m.clear();
        }
        synchronized (h) {
            i = true;
            j = "";
            k = 0L;
        }
    }
}
