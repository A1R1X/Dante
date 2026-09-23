package defpackage;

import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class jp {
    public static volatile Set a;
    public static volatile long b;
    public static volatile Set c;
    public static volatile boolean d;
    public static volatile Set e;

    static {
        du duVar = du.d;
        a = duVar;
        c = duVar;
        e = duVar;
    }

    public static boolean a(PackageManager packageManager, String str) {
        Object rq0Var;
        try {
            packageManager.getPackageInfo(str, 0);
            rq0Var = Boolean.TRUE;
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        Object obj = Boolean.FALSE;
        if (rq0Var instanceof rq0) {
            rq0Var = obj;
        }
        return ((Boolean) rq0Var).booleanValue();
    }

    public static Set b(ContextWrapper contextWrapper, tf tfVar) {
        Object rq0Var;
        tfVar.getClass();
        Set setJ0 = tfVar.j0();
        Set setK0 = tfVar.k0();
        boolean zQ2 = tfVar.q2();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (b != 0 && d == zQ2 && c.equals(setJ0) && e.equals(setK0) && jCurrentTimeMillis - b < 30000) {
            return a;
        }
        PackageManager packageManager = contextWrapper.getPackageManager();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setJ0) {
            packageManager.getClass();
            if (a(packageManager, (String) obj)) {
                arrayList.add(obj);
            }
        }
        Set setP0 = ig.P0(arrayList);
        if (zQ2) {
            LinkedHashSet linkedHashSetU = qs0.U(br0.a, br0.b);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : linkedHashSetU) {
                String str = (String) obj2;
                if (!setK0.contains(str)) {
                    packageManager.getClass();
                    if (a(packageManager, str)) {
                        Set set = br0.a;
                        str.getClass();
                        if (br0.a.contains(str)) {
                            try {
                                rq0Var = Build.VERSION.SDK_INT >= 30 ? packageManager.getInstallSourceInfo(str).getInstallingPackageName() : packageManager.getInstallerPackageName(str);
                            } catch (Throwable th) {
                                rq0Var = new rq0(th);
                            }
                            if (rq0Var instanceof rq0) {
                                rq0Var = null;
                            }
                            if (!a40.a((String) rq0Var, "com.android.vending")) {
                            }
                        }
                        arrayList2.add(obj2);
                    }
                }
            }
            setP0 = qs0.U(ig.P0(arrayList2), setP0);
        }
        a = setP0;
        c = setJ0;
        e = setK0;
        d = zQ2;
        b = jCurrentTimeMillis;
        return setP0;
    }
}
