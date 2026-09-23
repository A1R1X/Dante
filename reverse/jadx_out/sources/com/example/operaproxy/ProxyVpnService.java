package com.example.operaproxy;

import android.content.Context;
import android.net.VpnService;
import defpackage.cn0;
import defpackage.cz;
import defpackage.dn0;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class ProxyVpnService extends VpnService {
    private static volatile long lastForceStopAtMs;
    private static volatile boolean nativeLoaded;
    public static final dn0 Companion = new dn0();
    private static volatile cn0 wrapperMode = cn0.d;

    public static final int haltTun2proxy(cz czVar) {
        Companion.getClass();
        return dn0.a(czVar);
    }

    public static final boolean isNativeRuntimeAvailable(Context context) {
        Companion.getClass();
        return dn0.b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int nativeStartTun2proxy(ProxyVpnService proxyVpnService, String str, int i, boolean z, char c, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int nativeStopTun2proxy();

    public static final int runTun2proxy(ProxyVpnService proxyVpnService, String str, int i, boolean z, char c, int i2, int i3) {
        return Companion.c(proxyVpnService, str, i, z, c, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int startTun2proxy(ProxyVpnService proxyVpnService, String str, int i, boolean z, char c, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int stopTun2proxy();

    public void onTun2ProxyLog(String str) {
        str.getClass();
    }
}
