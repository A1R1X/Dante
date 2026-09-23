package defpackage;

import android.app.NotificationManager;
import android.net.TrafficStats;
import android.os.SystemClock;
import com.kiberportal.lite.PortalVpnService;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class uk0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ PortalVpnService e;

    public /* synthetic */ uk0(PortalVpnService portalVpnService, int i) {
        this.d = i;
        this.e = portalVpnService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                PortalVpnService portalVpnService = this.e;
                boolean z = PortalVpnService.Y1;
                long uidRxBytes = TrafficStats.getUidRxBytes(portalVpnService.getApplicationInfo().uid);
                long uidTxBytes = TrafficStats.getUidTxBytes(portalVpnService.getApplicationInfo().uid);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (uidRxBytes < 0 || uidTxBytes < 0) {
                    portalVpnService.p1 = "";
                } else {
                    long j = portalVpnService.q1;
                    long j2 = portalVpnService.r1;
                    long j3 = portalVpnService.s1;
                    portalVpnService.q1 = uidRxBytes;
                    portalVpnService.r1 = uidTxBytes;
                    portalVpnService.s1 = jElapsedRealtime;
                    if (j >= 0 && j2 >= 0 && j3 > 0) {
                        long j4 = jElapsedRealtime - j3;
                        if (j4 < 1) {
                            j4 = 1;
                        }
                        long j5 = uidRxBytes - j;
                        if (j5 < 0) {
                            j5 = 0;
                        }
                        long j6 = uidTxBytes - j2;
                        portalVpnService.p1 = "↓ " + PortalVpnService.T1((j5 * 1000) / j4) + "  ↑ " + PortalVpnService.T1(((j6 < 0 ? 0L : j6) * 1000) / j4);
                    }
                }
                try {
                    NotificationManager notificationManager = (NotificationManager) portalVpnService.getSystemService(NotificationManager.class);
                    if (notificationManager != null) {
                        notificationManager.notify(portalVpnService.f, portalVpnService.J0(""));
                    }
                } catch (Throwable unused) {
                }
                portalVpnService.o1.postDelayed(this, portalVpnService.g);
                return;
            default:
                try {
                    PortalVpnService.k(this.e);
                    PortalVpnService.i(this.e);
                    PortalVpnService portalVpnService2 = this.e;
                    try {
                        portalVpnService2.N3(new tf(portalVpnService2), PortalVpnService.g2, false);
                    } catch (Throwable unused2) {
                    }
                    return;
                } finally {
                    PortalVpnService portalVpnService3 = this.e;
                    portalVpnService3.m1.postDelayed(this, PortalVpnService.h(portalVpnService3));
                }
        }
    }
}
