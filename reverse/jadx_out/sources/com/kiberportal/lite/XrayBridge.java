package com.kiberportal.lite;

import android.net.VpnService;
import defpackage.ox0;
import defpackage.ry;
import defpackage.xm0;
import defpackage.yo;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class XrayBridge {
    public static volatile boolean b = false;
    public static volatile String c = "";
    public static final XrayBridge a = new XrayBridge();
    public static final ox0 d = new ox0(new yo(15));

    public static String a() {
        return nativeVersion();
    }

    public static String b(String str) {
        if (nativeIsRunning()) {
            nativeStop();
        }
        return nativeStart(str);
    }

    public static void c() {
        nativeStop();
    }

    public static void d(PortalVpnService portalVpnService) {
        nativeSetProtector(portalVpnService);
    }

    public static Object f(long j, ry ryVar, String str) {
        try {
            Object value = d.getValue();
            value.getClass();
            return ((ExecutorService) value).submit(new xm0(1, ryVar)).get(j, TimeUnit.SECONDS);
        } catch (Throwable unused) {
            return str;
        }
    }

    public static void g() {
        if (b) {
            yo yoVar = new yo(16);
            try {
                Object value = d.getValue();
                value.getClass();
                ((ExecutorService) value).submit(new xm0(1, yoVar)).get(10L, TimeUnit.SECONDS);
            } catch (Throwable unused) {
            }
        }
    }

    private static final native boolean nativeIsRunning();

    private static final native void nativeSetProtector(VpnService vpnService);

    private static final native String nativeStart(String str);

    private static final native void nativeStop();

    private static final native String nativeVersion();

    public final synchronized boolean e() {
        try {
            boolean z = true;
            if (b) {
                return true;
            }
            try {
                System.loadLibrary("novaxray");
                System.loadLibrary("novaxrayjni");
                b = true;
            } catch (Throwable th) {
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                c = message;
                z = false;
            }
            return z;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
