package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.example.operaproxy.ProxyVpnService;
import java.io.File;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class dn0 {
    public static int a(cz czVar) {
        czVar.getClass();
        if (!ProxyVpnService.nativeLoaded) {
            czVar.h("tun2proxy_stop пропущен: нативная библиотека не загружена.");
            return 0;
        }
        ProxyVpnService.lastForceStopAtMs = SystemClock.elapsedRealtime();
        czVar.h("Зовём tun2proxy_stop. Через 2 секунды библиотека выполнит exit(-1).");
        try {
            try {
                int iOrdinal = ProxyVpnService.wrapperMode.ordinal();
                if (iOrdinal == 0) {
                    return ProxyVpnService.nativeStopTun2proxy();
                }
                if (iOrdinal == 1) {
                    return ProxyVpnService.stopTun2proxy();
                }
                throw new eh();
            } catch (UnsatisfiedLinkError unused) {
                ProxyVpnService.nativeLoaded = false;
                return 0;
            }
        } catch (UnsatisfiedLinkError unused2) {
            ProxyVpnService.wrapperMode = cn0.e;
            return ProxyVpnService.stopTun2proxy();
        }
    }

    public static boolean b(Context context) {
        context.getClass();
        String str = context.getApplicationInfo().nativeLibraryDir;
        if (str == null) {
            str = "";
        }
        File file = new File(str);
        if (file.exists()) {
            boolean zExists = new File(file, "libtun2proxy.so").exists();
            boolean z = new File(file, "libtun2proxy_jni.so").exists() || new File(file, "libnative-lib.so").exists();
            if (zExists && z) {
                return true;
            }
        }
        return false;
    }

    public final int c(ProxyVpnService proxyVpnService, String str, int i, boolean z, char c, int i2, int i3) {
        cn0 cn0Var;
        proxyVpnService.getClass();
        str.getClass();
        synchronized (this) {
            try {
                if (!ProxyVpnService.nativeLoaded) {
                    String str2 = proxyVpnService.getApplicationInfo().nativeLibraryDir;
                    if (str2 == null) {
                        str2 = "";
                    }
                    File file = new File(str2);
                    boolean zExists = new File(file, "libtun2proxy_jni.so").exists();
                    boolean zExists2 = new File(file, "libnative-lib.so").exists();
                    System.loadLibrary("tun2proxy");
                    if (zExists) {
                        System.loadLibrary("tun2proxy_jni");
                        cn0Var = cn0.d;
                    } else if (zExists2) {
                        System.loadLibrary("native-lib");
                        cn0Var = cn0.e;
                    } else {
                        cn0Var = cn0.d;
                    }
                    ProxyVpnService.wrapperMode = cn0Var;
                    ProxyVpnService.nativeLoaded = true;
                }
            } finally {
            }
        }
        try {
            try {
                int iOrdinal = ProxyVpnService.wrapperMode.ordinal();
                if (iOrdinal == 0) {
                    return ProxyVpnService.nativeStartTun2proxy(proxyVpnService, str, i, z, c, i2, i3);
                }
                if (iOrdinal != 1) {
                    throw new eh();
                }
                proxyVpnService.onTun2ProxyLog("Используем legacy JNI-обёртку tun2proxy для текущего ABI.");
                return ProxyVpnService.startTun2proxy(proxyVpnService, str, i, z, c, i2, i3);
            } catch (UnsatisfiedLinkError e) {
                ProxyVpnService.nativeLoaded = false;
                proxyVpnService.onTun2ProxyLog("JNI-обёртка tun2proxy недоступна для текущего ABI: " + e.getMessage());
                return -1;
            }
        } catch (UnsatisfiedLinkError unused) {
            cn0 cn0Var2 = ProxyVpnService.wrapperMode;
            cn0 cn0Var3 = cn0.e;
            if (cn0Var2 != cn0Var3) {
                ProxyVpnService.wrapperMode = cn0Var3;
            }
            proxyVpnService.onTun2ProxyLog("Переходим на legacy JNI-обёртку tun2proxy для arm64.");
            return ProxyVpnService.startTun2proxy(proxyVpnService, str, i, z, c, i2, i3);
        }
    }
}
