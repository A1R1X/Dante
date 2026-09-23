package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class pc0 {
    public static volatile long j;
    public static final pc0 a = new pc0();
    public static final List b = jg.c0("telegram", "whatsapp", "ayugram", "nagram", "nekogram", "kotatogram", "plusmessenger", "bgram", "graphmessenger", "vidogram");
    public static final List c = jg.c0("telegram", "ayugram", "nagram", "nekogram", "kotatogram", "plusmessenger", "bgram", "graphmessenger", "vidogram");
    public static final List d = sn0.z("whatsapp");
    public static final List e = jg.c0("www.google.com", "www.cloudflare.com", "github.com", "www.microsoft.com", "m.2gis.ru", "www.wikipedia.org");
    public static final List f = jg.c0("i.ytimg.com", "www.youtube.com", "www.ozon.ru", "www.avito.ru", "www.rbc.ru", "m.yandex.ru");
    public static final List g = jg.c0("www.google.com", "www.cloudflare.com", "www.microsoft.com", "m.2gis.ru", "www.ozon.ru", "www.avito.ru", "www.rbc.ru", "yandex.ru");
    public static final List h = jg.c0("org.telegram.messenger", "org.telegram.messenger.beta", "org.telegram.plus", "org.thunderdog.challegram", "org.telegram.messenger.web", "nu.gpu.nagram", "nu.gpu.nagramx", "org.nekox.messenger", "nekox.messenger", "com.ayugram", "com.ayugram.messenger", "uz.unnarsx.cherrygram", "org.telegram.BifToGram", "org.grapheneos.apps.messaging", "com.whatsapp", "com.whatsapp.w4b");
    public static volatile Set i = du.d;
    public static final AtomicBoolean k = new AtomicBoolean(false);

    public static boolean b(String str) {
        List list;
        String lowerCase = gg0.d(str, str).toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (!pw0.s0(lowerCase) && ((list = b) == null || !list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (pw0.l0(lowerCase, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void c(Context context, Set set, long j2) {
        context.getSharedPreferences("nova_messenger_obfs_cache", 0).edit().putStringSet("installed_messenger_packages", ig.P0(set)).putLong("installed_messenger_packages_updated_at", j2).apply();
    }

    public static void f(Context context) {
        if (k.compareAndSet(false, true)) {
            Thread thread = new Thread(new q4(context.getApplicationContext(), 1));
            thread.setName("PortalMessengerPackageRefresh");
            thread.setDaemon(true);
            thread.start();
        }
    }

    public final Set a(Context context) {
        Object rq0Var;
        context.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Set set = i;
        if (!set.isEmpty() && jCurrentTimeMillis - j < 21600000) {
            return set;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("nova_messenger_obfs_cache", 0);
        Set<String> set2 = du.d;
        Set<String> stringSet = sharedPreferences.getStringSet("installed_messenger_packages", set2);
        if (stringSet != null) {
            set2 = stringSet;
        }
        ArrayList arrayList = new ArrayList(kg.h0(set2, 10));
        for (String str : set2) {
            str.getClass();
            arrayList.add(pw0.L0(str).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (!pw0.s0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        Set setP0 = ig.P0(arrayList2);
        long j2 = sharedPreferences.getLong("installed_messenger_packages_updated_at", 0L);
        if (!setP0.isEmpty()) {
            i = setP0;
            Long lValueOf = Long.valueOf(j2);
            if (j2 <= 0) {
                lValueOf = null;
            }
            j = lValueOf != null ? lValueOf.longValue() : jCurrentTimeMillis;
            if (jCurrentTimeMillis - j >= 21600000) {
                f(context);
            }
            return setP0;
        }
        PackageManager packageManager = context.getPackageManager();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str2 : h) {
            try {
                rq0Var = packageManager.getPackageInfo(str2, 0);
            } catch (Throwable th) {
                rq0Var = new rq0(th);
            }
            if (!(rq0Var instanceof rq0)) {
                linkedHashSet.add(str2);
            }
        }
        if (linkedHashSet.isEmpty()) {
            Set setE = e(context);
            c(context, setE, jCurrentTimeMillis);
            i = setE;
            j = jCurrentTimeMillis;
            return setE;
        }
        c(context, linkedHashSet, jCurrentTimeMillis);
        i = linkedHashSet;
        j = jCurrentTimeMillis;
        f(context);
        return linkedHashSet;
    }

    public final String d(Context context, String str) {
        boolean z;
        Set<String> setA = a(context);
        boolean zIsEmpty = setA.isEmpty();
        List list = g;
        if (zIsEmpty) {
            return (String) ig.s0(list);
        }
        boolean z2 = true;
        if (setA.isEmpty()) {
            z = false;
        } else {
            loop2: for (String str2 : setA) {
                List list2 = c;
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (pw0.l0(str2, (CharSequence) it.next(), false)) {
                            z = true;
                            break loop2;
                        }
                    }
                }
            }
            z = false;
        }
        if (setA.isEmpty()) {
            z2 = false;
        } else {
            loop0: for (String str3 : setA) {
                List list3 = d;
                if (list3 == null || !list3.isEmpty()) {
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        if (pw0.l0(str3, (CharSequence) it2.next(), false)) {
                            break loop0;
                        }
                    }
                }
            }
            z2 = false;
        }
        if (z && !z2) {
            list = e;
        } else if (z2 && !z) {
            list = f;
        }
        StringBuilder sb = new StringBuilder();
        String lowerCase = pw0.L0(str).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        sb.append(lowerCase);
        sb.append('|');
        sb.append(ig.x0(ig.F0(setA), ",", null, 62));
        return (String) list.get((int) ((sb.toString().hashCode() & Long.MAX_VALUE) % list.size()));
    }

    public final Set e(Context context) {
        Object rq0Var;
        try {
            List<ApplicationInfo> installedApplications = context.getPackageManager().getInstalledApplications(0);
            installedApplications.getClass();
            rq0Var = hs0.J(new vv(hs0.E(new p8(1, installedApplications), new j7(29)), true, new oc0(0, this)));
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (sq0.a(rq0Var) != null) {
            rq0Var = du.d;
        }
        return (Set) rq0Var;
    }
}
