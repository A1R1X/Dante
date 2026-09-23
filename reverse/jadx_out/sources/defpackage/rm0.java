package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Process;
import android.util.AtomicFile;
import com.kiberportal.lite.PortalVpnService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class rm0 {
    public static final AtomicBoolean a = new AtomicBoolean(false);
    public static final AtomicReference b = new AtomicReference("");
    public static final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public static final ExecutorService d = Executors.newSingleThreadExecutor(new y3(5));
    public static final AtomicReference e = new AtomicReference(null);
    public static final AtomicReference f = new AtomicReference("");
    public static final AtomicBoolean g = new AtomicBoolean(false);
    public static volatile vm0 h;

    public static void a(qm0 qm0Var) {
        qm0Var.getClass();
        c.add(qm0Var);
        Object obj = b.get();
        String str = (String) obj;
        str.getClass();
        if (pw0.s0(str)) {
            obj = null;
        }
        String str2 = (String) obj;
        if (str2 != null) {
            qm0Var.a(str2);
        }
    }

    public static List b(vm0 vm0Var, int i) throws InterruptedException {
        long jCurrentTimeMillis = System.currentTimeMillis() + 120000;
        int i2 = -1;
        while (System.currentTimeMillis() < jCurrentTimeMillis) {
            ug0 ug0Var = (ug0) e.get();
            if (ug0Var != null) {
                try {
                    vm0.a(vm0Var, (String) ug0Var.d, ((Number) ug0Var.e).intValue());
                } catch (Throwable unused) {
                }
            }
            tm0 tm0VarE = vm0Var.e();
            if (tm0VarE != null) {
                String str = tm0VarE.a;
                int i3 = tm0VarE.c;
                if (i3 != i2) {
                    StringBuilder sb = new StringBuilder("Proton: проверка ");
                    sb.append(i3);
                    sb.append('/');
                    int i4 = tm0VarE.b;
                    Integer numValueOf = Integer.valueOf(i4);
                    if (i4 <= 0) {
                        numValueOf = null;
                    }
                    sb.append(numValueOf != null ? numValueOf.intValue() : i);
                    j(true, sb.toString());
                    i2 = i3;
                }
                if (str.equals("failed")) {
                    return au.d;
                }
                if (str.equals("done")) {
                    return vm0Var.f(vm0Var.b);
                }
            }
            try {
                Thread.sleep(700L);
            } catch (InterruptedException unused2) {
                Thread.currentThread().interrupt();
            }
        }
        return null;
    }

    public static void c() {
        g.set(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean d(Context context, boolean z, cz czVar, int i) {
        final boolean z2 = (i & 2) == 0;
        final boolean z3 = (i & 4) != 0 ? 0 : z;
        final cz czVar2 = (i & 8) != 0 ? null : czVar;
        context.getClass();
        final Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        final vm0 vm0Var = new vm0(applicationContext);
        int i2 = !z3;
        StringBuilder sb = new StringBuilder();
        sb.append(z3 != 0 ? "bg" : "user");
        sb.append(':');
        sb.append(Process.myPid());
        final String string = sb.toString();
        AtomicBoolean atomicBoolean = a;
        if (!atomicBoolean.compareAndSet(false, true)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (vm0.f) {
            um0 um0VarG = vm0Var.g();
            if (um0VarG != null && jCurrentTimeMillis - um0VarG.c < 90000 && !um0VarG.a.equals(string) && um0VarG.b >= i2) {
                atomicBoolean.set(false);
                z80 z80Var = z80.a;
                StringBuilder sb2 = new StringBuilder("Proton: выпуск уже ведёт другой процесс (");
                um0 um0VarG2 = vm0Var.g();
                c40.q(sb2, um0VarG2 != null ? um0VarG2.a : "?", ") — второй прогон не начинаем.");
                return false;
            }
            AtomicFile atomicFile = vm0Var.e;
            String string2 = new JSONObject().put("owner", string).put("priority", i2).put("heartbeat_at", jCurrentTimeMillis).toString();
            string2.getClass();
            vm0.i(atomicFile, string2);
            e.set(new ug0(string, Integer.valueOf(i2)));
            h = vm0Var;
            f.set("");
            d.execute(new Runnable() { // from class: nm0
                @Override // java.lang.Runnable
                public final void run() {
                    Object rq0Var;
                    Object rq0Var2;
                    Object next;
                    Network network;
                    Object rq0Var3;
                    te0 te0Var;
                    se0 se0Var;
                    SocketFactory socketFactory;
                    pm0 pm0VarN;
                    Context context2 = applicationContext;
                    vm0 vm0Var2 = vm0Var;
                    String str = string;
                    boolean z4 = z2;
                    boolean z5 = z3;
                    cz czVar3 = czVar2;
                    AtomicBoolean atomicBoolean2 = rm0.a;
                    au auVar = au.d;
                    List list = gm0.a;
                    try {
                        rq0Var = (ConnectivityManager) context2.getApplicationContext().getSystemService(ConnectivityManager.class);
                    } catch (Throwable th) {
                        rq0Var = new rq0(th);
                    }
                    if (rq0Var instanceof rq0) {
                        rq0Var = null;
                    }
                    ConnectivityManager connectivityManager = (ConnectivityManager) rq0Var;
                    if (connectivityManager == null) {
                        network = null;
                    } else {
                        try {
                            Network[] allNetworks = connectivityManager.getAllNetworks();
                            allNetworks.getClass();
                            rq0Var2 = o8.a0(allNetworks);
                        } catch (Throwable th2) {
                            rq0Var2 = new rq0(th2);
                        }
                        if (rq0Var2 instanceof rq0) {
                            rq0Var2 = auVar;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : (Iterable) rq0Var2) {
                            Network network2 = (Network) obj;
                            network2.getClass();
                            if (wa.v(connectivityManager, network2) > Integer.MIN_VALUE) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        if (it.hasNext()) {
                            next = it.next();
                            if (it.hasNext()) {
                                Network network3 = (Network) next;
                                network3.getClass();
                                int iV = wa.v(connectivityManager, network3);
                                do {
                                    Object next2 = it.next();
                                    Network network4 = (Network) next2;
                                    network4.getClass();
                                    int iV2 = wa.v(connectivityManager, network4);
                                    if (iV < iV2) {
                                        next = next2;
                                        iV = iV2;
                                    }
                                } while (it.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        network = (Network) next;
                    }
                    if (network == null) {
                        te0Var = null;
                    } else {
                        try {
                            se0Var = new se0();
                            socketFactory = network.getSocketFactory();
                            socketFactory.getClass();
                        } catch (Throwable th3) {
                            rq0Var3 = new rq0(th3);
                        }
                        if (socketFactory instanceof SSLSocketFactory) {
                            throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory");
                        }
                        if (!socketFactory.equals(se0Var.o)) {
                            se0Var.B = null;
                        }
                        se0Var.o = socketFactory;
                        mf0 mf0Var = new mf0(network);
                        if (mf0Var != se0Var.k) {
                            se0Var.B = null;
                        }
                        se0Var.k = mf0Var;
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        se0Var.a(6L, timeUnit);
                        se0Var.y = j31.b(10L, timeUnit);
                        se0Var.w = j31.b(12L, timeUnit);
                        se0Var.f = true;
                        rq0Var3 = new te0(se0Var);
                        if (rq0Var3 instanceof rq0) {
                            rq0Var3 = null;
                        }
                        te0Var = (te0) rq0Var3;
                    }
                    gm0.d = te0Var;
                    try {
                        try {
                            pm0VarN = rm0.n(context2, vm0Var2, str, z4, z5);
                            List list2 = gm0.a;
                            gm0.d = null;
                            rm0.e.set(null);
                            rm0.h = null;
                            vm0Var2.h(str);
                            try {
                                an0.a();
                            } catch (Throwable unused) {
                            }
                            rm0.a.set(false);
                        } catch (Throwable th4) {
                            List list3 = gm0.a;
                            gm0.d = null;
                            rm0.e.set(null);
                            rm0.h = null;
                            vm0Var2.h(str);
                            try {
                                an0.a();
                            } catch (Throwable unused2) {
                            }
                            rm0.a.set(false);
                            throw th4;
                        }
                    } catch (Exception e2) {
                        z80 z80Var2 = z80.a;
                        z80.c("Proton: прогон упал — " + e2.getMessage());
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Proton: ошибка — ");
                        String message = e2.getMessage();
                        if (message == null) {
                            message = e2.getClass().getSimpleName();
                        }
                        sb3.append(pw0.J0(message, 48));
                        pm0 pm0Var = new pm0(auVar, sb3.toString(), false);
                        List list4 = gm0.a;
                        gm0.d = null;
                        rm0.e.set(null);
                        rm0.h = null;
                        vm0Var2.h(str);
                        try {
                            an0.a();
                        } catch (Throwable unused3) {
                        }
                        rm0.a.set(false);
                        pm0VarN = pm0Var;
                    }
                    rm0.j(true, pm0VarN.b);
                    if (czVar3 != null) {
                        try {
                            czVar3.h(pm0VarN);
                        } catch (Throwable unused4) {
                        }
                    }
                }
            });
            return true;
        }
    }

    public static boolean e(vm0 vm0Var, String str) {
        um0 um0VarG = vm0Var.g();
        return a40.a(um0VarG != null ? um0VarG.a : null, str);
    }

    public static boolean f(Context context) {
        context.getClass();
        vm0 vm0Var = new vm0(context);
        sm0 sm0VarC = vm0Var.c();
        if (sm0VarC != null && sm0VarC.e > System.currentTimeMillis() + 2592000000L && vm0Var.f(vm0Var.b).size() >= 50) {
            return !h(vm0Var);
        }
        return false;
    }

    public static boolean g(Context context) {
        vm0 vm0Var = new vm0(context);
        List listF = vm0Var.f(vm0Var.b);
        if (listF.size() < 50) {
            return false;
        }
        if (listF.isEmpty()) {
            return true;
        }
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            if (((mm0) it.next()).g > 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean h(vm0 vm0Var) {
        Object rq0Var;
        String str;
        Object rq0Var2;
        AtomicFile atomicFile = vm0Var.a;
        String strD = vm0Var.d(atomicFile);
        if (strD != null) {
            try {
                rq0Var = new JSONObject(strD).optString("nodes_source");
            } catch (Throwable th) {
                rq0Var = new rq0(th);
            }
            if (rq0Var instanceof rq0) {
                rq0Var = "";
            }
            str = (String) rq0Var;
        } else {
            str = null;
        }
        if (a40.a(pw0.L0(str != null ? str : "").toString(), "live")) {
            return false;
        }
        String strD2 = vm0Var.d(atomicFile);
        long jLongValue = 0;
        if (strD2 != null) {
            try {
                rq0Var2 = Long.valueOf(new JSONObject(strD2).optLong("nodes_checked_at", 0L));
            } catch (Throwable th2) {
                rq0Var2 = new rq0(th2);
            }
            if (rq0Var2 instanceof rq0) {
                rq0Var2 = 0L;
            }
            jLongValue = ((Number) rq0Var2).longValue();
        }
        return System.currentTimeMillis() - jLongValue > 21600000;
    }

    public static pm0 i() {
        z80 z80Var = z80.a;
        z80.c("Proton: выпуск перехватил явный выбор пользователя — фоновый прогон заканчиваем.");
        return new pm0(au.d, "Proton: подготовку продолжает выбор пользователя", false);
    }

    public static void j(boolean z, String str) {
        String strConcat = xw0.j0(str, "Proton:", false) ? "GATE:".concat(pw0.x0(str, "Proton:")) : str;
        b.set(strConcat);
        if (z && !a40.a(f.getAndSet(strConcat), strConcat)) {
            z80 z80Var = z80.a;
            z80.c(str);
        }
        ug0 ug0Var = (ug0) e.get();
        if (ug0Var != null) {
            String str2 = (String) ug0Var.d;
            int iIntValue = ((Number) ug0Var.e).intValue();
            try {
                vm0 vm0Var = h;
                if (vm0Var != null) {
                    vm0.a(vm0Var, str2, iIntValue);
                }
            } catch (Throwable unused) {
            }
        }
        Iterator it = c.iterator();
        while (it.hasNext()) {
            try {
                ((qm0) it.next()).a(strConcat);
            } catch (Throwable unused2) {
            }
        }
    }

    public static Object k(final String str, ry ryVar) {
        j(true, str);
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new y3(6));
        final long jNanoTime = System.nanoTime();
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleWithFixedDelay(new Runnable() { // from class: om0
            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                long jNanoTime2 = (System.nanoTime() - jNanoTime) / 1000000000;
                AtomicBoolean atomicBoolean = rm0.a;
                try {
                    rm0.j(false, str2 + " — " + jNanoTime2 + " с");
                } catch (Throwable unused) {
                }
            }
        }, 2L, 2L, TimeUnit.SECONDS);
        try {
            return ryVar.b();
        } finally {
            scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdownNow();
        }
    }

    public static pm0 l(List list, int i) {
        if (list.isEmpty()) {
            return new pm0(list, "Proton: серверы не отобрались", false);
        }
        if (i == 0) {
            return new pm0(list, "Proton: " + list.size() + " шт., замер не прошёл", true);
        }
        if (list.size() < 50) {
            return new pm0(list, "Proton: только " + list.size() + " из 50", true);
        }
        StringBuilder sb = new StringBuilder("Proton: готово, ");
        sb.append(list.size());
        sb.append(" шт., лучший ");
        return new pm0(list, gg0.g(sb, ((mm0) ig.s0(list)).g, " мс"), true);
    }

    public static boolean m(Context context) {
        Object rq0Var;
        try {
            Intent intent = new Intent(context, (Class<?>) PortalVpnService.class);
            intent.setAction("PROBE_PROTON_PROFILES");
            ym.K(context, intent);
            rq0Var = Boolean.TRUE;
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        Throwable thA = sq0.a(rq0Var);
        if (thA != null) {
            z80 z80Var = z80.a;
            gg0.q(thA, new StringBuilder("Proton: не удалось попросить службу о замере — "));
            rq0Var = Boolean.FALSE;
        }
        return ((Boolean) rq0Var).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x041b  */
    /* JADX WARN: Type inference failed for: r0v92, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v15, types: [rq0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.pm0 n(android.content.Context r44, defpackage.vm0 r45, java.lang.String r46, boolean r47, boolean r48) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rm0.n(android.content.Context, vm0, java.lang.String, boolean, boolean):pm0");
    }
}
