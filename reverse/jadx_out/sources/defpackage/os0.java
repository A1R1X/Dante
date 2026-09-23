package defpackage;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.Looper;
import com.kiberportal.lite.PortalVpnService;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class os0 {
    public static volatile boolean a;
    public static final Handler b = new Handler(Looper.getMainLooper());

    public static final int a(ConnectivityManager connectivityManager, Context context, Network network) {
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
        if (networkCapabilities == null || !networkCapabilities.hasTransport(4)) {
            return Integer.MIN_VALUE;
        }
        int i = h(connectivityManager, context, network) ? 1000 : 0;
        if (networkCapabilities.hasCapability(16)) {
            i += 200;
        }
        return networkCapabilities.hasCapability(12) ? i + 50 : i;
    }

    public static boolean b(Context context, tf tfVar) {
        tfVar.getClass();
        return m(context, tfVar) ? k(context, tfVar) : l(context, tfVar);
    }

    public static Intent c(Context context, tf tfVar) {
        tfVar.getClass();
        Intent intent = new Intent(context, (Class<?>) PortalVpnService.class);
        intent.setAction("APPLY_DOMAIN_BYPASS");
        intent.putExtra("reapply_domain_bypass_enabled", tfVar.a2());
        intent.putExtra("reapply_domain_bypass_zones", tfVar.q0());
        intent.putExtra("reapply_domain_bypass_custom", tfVar.p0());
        return intent;
    }

    public static Intent d(Context context, tf tfVar) {
        tfVar.getClass();
        Intent intent = new Intent(context, (Class<?>) PortalVpnService.class);
        intent.setAction("REAPPLY_CURRENT_SESSION");
        intent.putExtra("exit_region", tfVar.s0());
        intent.putExtra("imported_config_source_enabled", tfVar.f2());
        intent.putExtra("imported_protocol_preference", tfVar.t0());
        intent.putExtra("reapply_split_mode", tfVar.l1());
        intent.putStringArrayListExtra("reapply_split_apps", new ArrayList<>(tfVar.k1()));
        intent.putStringArrayListExtra("reapply_direct_apps", new ArrayList<>(tfVar.j0()));
        intent.putStringArrayListExtra("reapply_direct_excluded", new ArrayList<>(tfVar.k0()));
        intent.putExtra("reapply_russian_direct_enabled", tfVar.q2());
        intent.putExtra("reapply_traffic_mask_enabled", tfVar.p1());
        intent.putExtra("reapply_traffic_mask_mode", tfVar.s1());
        intent.putExtra("reapply_traffic_mask_host", tfVar.q1());
        intent.putExtra("reapply_sni_mask_mode", tfVar.i1());
        intent.putExtra("reapply_sni_mask_list", tfVar.h1());
        intent.putExtra("reapply_domain_bypass_enabled", tfVar.a2());
        intent.putExtra("reapply_domain_bypass_zones", tfVar.q0());
        intent.putExtra("reapply_domain_bypass_custom", tfVar.p0());
        return intent;
    }

    public static String e(tf tfVar) {
        tfVar.getClass();
        return tfVar.n5() ? "WARP" : "OPERA-".concat(tfVar.R0());
    }

    public static String f(NetworkCapabilities networkCapabilities) {
        Method method;
        Method method2;
        int i = 0;
        try {
            Method[] methods = networkCapabilities.getClass().getMethods();
            methods.getClass();
            int length = methods.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i2];
                if (a40.a(method2.getName(), "getTransportInfo") && method2.getParameterTypes().length == 0) {
                    break;
                }
                i2++;
            }
        } catch (Throwable unused) {
        }
        Object objInvoke = method2 == null ? null : method2.invoke(networkCapabilities, null);
        if (objInvoke == null) {
            return "";
        }
        try {
            Method[] methods2 = objInvoke.getClass().getMethods();
            methods2.getClass();
            int length2 = methods2.length;
            while (true) {
                if (i >= length2) {
                    method = null;
                    break;
                }
                method = methods2[i];
                if (a40.a(method.getName(), "getSessionId") && method.getParameterTypes().length == 0) {
                    break;
                }
                i++;
            }
            Object objInvoke2 = method != null ? method.invoke(objInvoke, null) : null;
            String str = objInvoke2 instanceof String ? (String) objInvoke2 : null;
            if (str != null) {
                String str2 = pw0.s0(str) ? null : str;
                if (str2 != null) {
                    return str2;
                }
            }
            return objInvoke.toString();
        } catch (Throwable unused2) {
            return objInvoke.toString();
        }
    }

    public static boolean g(Context context, tf tfVar) {
        int i;
        boolean zI;
        context.getClass();
        tfVar.getClass();
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        if (connectivityManager != null) {
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || !h(connectivityManager, context, activeNetwork)) {
                Network[] allNetworks = connectivityManager.getAllNetworks();
                allNetworks.getClass();
                ArrayList arrayList = new ArrayList();
                int length = allNetworks.length;
                int i2 = 0;
                while (true) {
                    i = 4;
                    if (i2 >= length) {
                        break;
                    }
                    Network network = allNetworks[i2];
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                    if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                        arrayList.add(network);
                    }
                    i2++;
                }
                Network network2 = (Network) ig.z0(arrayList, new wk0(i, new vk0(connectivityManager, 2, context)));
                if (network2 == null || !h(connectivityManager, context, network2)) {
                    if (network2 != null) {
                        String strD1 = tfVar.d1();
                        if (strD1.equals("CONNECTED") || strD1.equals("CONNECTING") || tfVar.r2() || tfVar.s2()) {
                            zI = i(context);
                        } else {
                            long jCurrentTimeMillis = System.currentTimeMillis() - tfVar.e1();
                            if (jCurrentTimeMillis < 0) {
                                jCurrentTimeMillis = 0;
                            }
                            zI = tfVar.Z0() != null && 0 <= jCurrentTimeMillis && jCurrentTimeMillis < 90001 && i(context);
                        }
                        if (zI) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean h(android.net.ConnectivityManager r7, android.content.Context r8, android.net.Network r9) {
        /*
            android.net.NetworkCapabilities r7 = r7.getNetworkCapabilities(r9)
            r9 = 0
            if (r7 != 0) goto L8
            goto Lf
        L8:
            r0 = 4
            boolean r0 = r7.hasTransport(r0)
            if (r0 != 0) goto L10
        Lf:
            return r9
        L10:
            r0 = 0
            java.lang.Class r1 = r7.getClass()     // Catch: java.lang.Throwable -> L53
            java.lang.reflect.Method[] r1 = r1.getMethods()     // Catch: java.lang.Throwable -> L53
            r1.getClass()     // Catch: java.lang.Throwable -> L53
            int r2 = r1.length     // Catch: java.lang.Throwable -> L53
            r3 = r9
        L1e:
            if (r3 >= r2) goto L39
            r4 = r1[r3]     // Catch: java.lang.Throwable -> L53
            java.lang.String r5 = r4.getName()     // Catch: java.lang.Throwable -> L53
            java.lang.String r6 = "getOwnerUid"
            boolean r5 = defpackage.a40.a(r5, r6)     // Catch: java.lang.Throwable -> L53
            if (r5 == 0) goto L36
            java.lang.Class[] r5 = r4.getParameterTypes()     // Catch: java.lang.Throwable -> L53
            int r5 = r5.length     // Catch: java.lang.Throwable -> L53
            if (r5 != 0) goto L36
            goto L3a
        L36:
            int r3 = r3 + 1
            goto L1e
        L39:
            r4 = r0
        L3a:
            if (r4 == 0) goto L41
            java.lang.Object r1 = r4.invoke(r7, r0)     // Catch: java.lang.Throwable -> L53
            goto L42
        L41:
            r1 = r0
        L42:
            boolean r2 = r1 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L53
            if (r2 == 0) goto L49
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> L53
            goto L4a
        L49:
            r1 = r0
        L4a:
            if (r1 == 0) goto L53
            int r2 = r1.intValue()     // Catch: java.lang.Throwable -> L53
            if (r2 < 0) goto L53
            goto L54
        L53:
            r1 = r0
        L54:
            r2 = 1
            if (r1 == 0) goto L58
            goto L91
        L58:
            java.lang.String r1 = "(?:OwnerUid|EstablishingAppUid):\\s*(\\d+)"
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
            r1.getClass()
            java.lang.String r3 = r7.toString()
            r3.getClass()
            java.util.regex.Matcher r1 = r1.matcher(r3)
            r1.getClass()
            ra0 r1 = defpackage.z30.a(r1, r9, r3)
            if (r1 == 0) goto L90
            java.util.List r1 = r1.a()
            java.lang.Object r1 = defpackage.ig.u0(r1, r2)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L90
            r3 = 10
            java.lang.Integer r1 = defpackage.ww0.a0(r1, r3)
            if (r1 == 0) goto L90
            int r3 = r1.intValue()
            if (r3 < 0) goto L90
            r0 = r1
        L90:
            r1 = r0
        L91:
            android.content.pm.ApplicationInfo r8 = r8.getApplicationInfo()
            int r8 = r8.uid
            if (r1 != 0) goto L9a
            goto La1
        L9a:
            int r0 = r1.intValue()
            if (r0 != r8) goto La1
            return r2
        La1:
            java.lang.String r7 = f(r7)
            java.lang.String r8 = "PortalWARP"
            boolean r8 = defpackage.pw0.l0(r7, r8, r2)
            if (r8 != 0) goto Lb5
            java.lang.String r8 = "PortalCONNECT"
            boolean r7 = defpackage.pw0.l0(r7, r8, r2)
            if (r7 == 0) goto Lb6
        Lb5:
            r9 = r2
        Lb6:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.os0.h(android.net.ConnectivityManager, android.content.Context, android.net.Network):boolean");
    }

    public static boolean i(Context context) {
        List<ActivityManager.RunningServiceInfo> runningServices;
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
        if (activityManager == null || (runningServices = activityManager.getRunningServices(Integer.MAX_VALUE)) == null) {
            runningServices = au.d;
        }
        if (runningServices.isEmpty()) {
            return false;
        }
        Iterator<T> it = runningServices.iterator();
        while (it.hasNext()) {
            ComponentName componentName = ((ActivityManager.RunningServiceInfo) it.next()).service;
            if (a40.a(componentName != null ? componentName.getClassName() : null, PortalVpnService.class.getName())) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(Context context, tf tfVar) {
        context.getClass();
        tfVar.getClass();
        String strD1 = tfVar.d1();
        if (strD1.equals("CONNECTED") || strD1.equals("CONNECTING") || tfVar.Z0() != null) {
            return true;
        }
        return g(context, tfVar);
    }

    public static boolean k(Context context, tf tfVar) {
        Object rq0Var;
        tfVar.getClass();
        if (a) {
            z80 z80Var = z80.a;
            z80.c("Безопасный перезапуск Opera уже запланирован — настройки обновлены, ждём его.");
            return true;
        }
        Context applicationContext = context.getApplicationContext();
        a = true;
        tf.y4(tfVar, "CONNECTING", e(tfVar), 0, 0, null, null, 124);
        tfVar.F2(35000L);
        int i = 0;
        try {
            z80 z80Var2 = z80.a;
            z80.c("Активный Opera-сеанс меняем через безопасный stop-then-start из основного процесса.");
            Intent intent = new Intent(applicationContext, (Class<?>) PortalVpnService.class);
            intent.setAction("STOP_FOR_SOFT_RESTART");
            ym.K(applicationContext, intent);
            applicationContext.getClass();
            b.postDelayed(new qo(tfVar, applicationContext, i, 4), 220L);
            rq0Var = r21.a;
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        Throwable thA = sq0.a(rq0Var);
        if (thA != null) {
            a = false;
            tfVar.v();
            z80 z80Var3 = z80.a;
            gg0.q(thA, new StringBuilder("Не удалось запустить безопасный Opera restart: "));
        }
        return !(rq0Var instanceof rq0);
    }

    public static boolean l(Context context, tf tfVar) {
        Object rq0Var;
        tfVar.getClass();
        Context applicationContext = context.getApplicationContext();
        tf.y4(tfVar, "CONNECTING", e(tfVar), 0, 0, null, null, 124);
        tfVar.F2(15000L);
        try {
            applicationContext.getClass();
            ym.K(applicationContext, d(applicationContext, tfVar));
            rq0Var = r21.a;
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        Throwable thA = sq0.a(rq0Var);
        if (thA != null) {
            tfVar.v();
            z80 z80Var = z80.a;
            gg0.q(thA, new StringBuilder("Мягкое применение настроек VPN не запустилось — "));
        }
        return !(rq0Var instanceof rq0);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m(android.content.Context r9, defpackage.tf r10) {
        /*
            r10.getClass()
            java.lang.String r0 = r10.c1()
            java.lang.CharSequence r0 = defpackage.pw0.L0(r0)
            java.lang.String r0 = r0.toString()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toUpperCase(r1)
            r0.getClass()
            java.lang.String r2 = "OPERA"
            r3 = 0
            boolean r0 = defpackage.xw0.j0(r0, r2, r3)
            r4 = 1
            if (r0 == 0) goto L24
            goto Lae
        L24:
            pq0 r0 = r10.Z0()
            if (r0 == 0) goto L40
            java.lang.String r0 = r0.a
            if (r0 == 0) goto L40
            java.lang.CharSequence r0 = defpackage.pw0.L0(r0)
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L40
            java.lang.String r0 = r0.toUpperCase(r1)
            r0.getClass()
            goto L41
        L40:
            r0 = 0
        L41:
            if (r0 != 0) goto L45
            java.lang.String r0 = ""
        L45:
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L4d
            goto Lae
        L4d:
            java.lang.Class<android.net.ConnectivityManager> r0 = android.net.ConnectivityManager.class
            java.lang.Object r0 = r9.getSystemService(r0)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            if (r0 == 0) goto L89
            android.net.Network[] r1 = r0.getAllNetworks()
            if (r1 == 0) goto L89
            int r5 = r1.length
            r6 = r3
        L5f:
            if (r6 >= r5) goto L84
            r7 = r1[r6]
            android.net.NetworkCapabilities r7 = r0.getNetworkCapabilities(r7)
            if (r7 != 0) goto L6b
        L69:
            r7 = r3
            goto L7d
        L6b:
            r8 = 4
            boolean r8 = r7.hasTransport(r8)
            if (r8 != 0) goto L73
            goto L69
        L73:
            java.lang.String r7 = f(r7)
            java.lang.String r8 = "PortalCONNECT"
            boolean r7 = defpackage.pw0.l0(r7, r8, r4)
        L7d:
            if (r7 == 0) goto L81
            r0 = r4
            goto L85
        L81:
            int r6 = r6 + 1
            goto L5f
        L84:
            r0 = r3
        L85:
            if (r0 != r4) goto L89
            r0 = r4
            goto L8a
        L89:
            r0 = r3
        L8a:
            if (r0 == 0) goto L8d
            goto Lae
        L8d:
            java.lang.String r0 = e(r10)
            java.lang.CharSequence r0 = defpackage.pw0.L0(r0)
            java.lang.String r0 = r0.toString()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toUpperCase(r1)
            r0.getClass()
            boolean r0 = defpackage.xw0.j0(r0, r2, r3)
            if (r0 == 0) goto Laf
            boolean r9 = g(r9, r10)
            if (r9 == 0) goto Laf
        Lae:
            return r4
        Laf:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.os0.m(android.content.Context, tf):boolean");
    }
}
