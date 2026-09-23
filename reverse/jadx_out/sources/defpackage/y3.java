package defpackage;

import com.kiberportal.lite.DomainBypassActivity;
import com.kiberportal.lite.MainActivity;
import com.kiberportal.lite.PortalVpnService;
import com.kiberportal.lite.XrayBridge;
import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class y3 implements ThreadFactory {
    public final /* synthetic */ int a;

    public /* synthetic */ y3(int i) {
        this.a = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.a) {
            case 0:
                Thread thread = new Thread(runnable, "PortalAppCache");
                thread.setPriority(1);
                thread.setDaemon(true);
                return thread;
            case 1:
                int i = DomainBypassActivity.Q;
                Thread thread2 = new Thread(runnable, "PortalDomainBypassStats");
                thread2.setDaemon(true);
                return thread2;
            case 2:
                int i2 = MainActivity.J1;
                Thread thread3 = new Thread(runnable, "nova-trace");
                thread3.setDaemon(true);
                return thread3;
            case 3:
                boolean z = PortalVpnService.Y1;
                Thread thread4 = new Thread(runnable, "PortalResolveOutsideVpn");
                thread4.setDaemon(true);
                return thread4;
            case 4:
                boolean z2 = PortalVpnService.Y1;
                Thread thread5 = new Thread(runnable, "PortalMasqueIdentity");
                thread5.setDaemon(true);
                return thread5;
            case 5:
                return new Thread(runnable, "ProtonProfiles");
            case 6:
                Thread thread6 = new Thread(runnable, "ProtonStatusTick");
                thread6.setDaemon(true);
                return thread6;
            case 7:
                Thread thread7 = new Thread(runnable, "proton-race");
                thread7.setDaemon(true);
                return thread7;
            case 8:
                Thread thread8 = new Thread(runnable, "PortalTorProbe");
                thread8.setDaemon(true);
                return thread8;
            case 9:
                Thread thread9 = new Thread(runnable, "nova-warp-register");
                thread9.setDaemon(true);
                return thread9;
            default:
                XrayBridge xrayBridge = XrayBridge.a;
                Thread thread10 = new Thread(runnable, "PortalXrayCore");
                thread10.setDaemon(true);
                return thread10;
        }
    }
}
