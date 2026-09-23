package kiberportal;

import go.Seq;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class Kiberportal {

    /* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
    public static final class proxySocketProtector implements Seq.Proxy, SocketProtector {
        private final int refnum;

        public proxySocketProtector(int i) {
            this.refnum = i;
            Seq.trackGoRef(i, this);
        }

        @Override // go.Seq.GoObject
        public final int incRefnum() {
            Seq.incGoRef(this.refnum, this);
            return this.refnum;
        }

        @Override // kiberportal.SocketProtector
        public native boolean protect(long j);
    }

    static {
        Seq.touch();
        _init();
    }

    private Kiberportal() {
    }

    private static native void _init();

    public static native void cancelRegisterWarp();

    public static native String ensureMasqueConfig(String str, String str2, String str3, String str4);

    public static native boolean forceHandshake();

    public static native void forgetMasqueEnrollResult(String str);

    public static native String generatePrivateKey();

    public static native String generatePublicKey(String str);

    public static native String getDomainBypassStats();

    public static native String getVPNStats();

    public static native String lastMasqueEnrollResult(String str);

    public static native String probeMasqueHandshake(String str, String str2, long j, String str3);

    public static native String registerWarp(String str, String str2, String str3);

    public static native String scanMasqueEndpoints(boolean z, boolean z2, long j, long j2, String str, String str2);

    public static native String scanMasqueEndpointsWithTransport(boolean z, boolean z2, long j, long j2, String str, String str2, String str3);

    public static native String scanWarpEndpoints(String str, String str2, boolean z, boolean z2, long j, long j2);

    public static native void setDnsInterceptConfig(boolean z, String str);

    public static native void setDnsInterceptPolicy(boolean z, String str, String str2, String str3);

    public static native void setDomainBypassPolicy(boolean z, String str, String str2, boolean z2);

    public static native void setLocalCloudflareProxyAddress(String str);

    public static native void setMasqueAwaitSettingsEnabled(boolean z);

    public static native void setMasqueConnectIPOpenTimeoutMs(long j);

    public static native void setMasqueFakeBurstEnabled(boolean z);

    public static native void setMasqueProtectSocketEnabled(boolean z);

    public static native void setMasqueSocketPreprobeEnabled(boolean z);

    public static native void setMasqueSocketProtector(SocketProtector socketProtector);

    public static native void setPlainCloudflareApiPreferred(boolean z);

    public static native void setSocketProtector(SocketProtector socketProtector);

    public static native void setTelegramTransparentProxyConfig(boolean z, String str);

    public static native void setTelegramWsSignatureSecret(String str);

    public static native void setTrafficCamouflageHost(String str);

    public static native String setWarpLicense(String str, String str2, String str3);

    public static native void startMasqueVPN(long j, String str, String str2, long j2);

    public static native void startMasqueVPNWithSNI(long j, String str, String str2, long j2, String str3);

    public static native void startVPN(long j, String str);

    public static native void stopVPN();

    public static native boolean switchPeerEndpoint(String str);

    public static native void updateStrategy(String str);

    public static void touch() {
    }
}
