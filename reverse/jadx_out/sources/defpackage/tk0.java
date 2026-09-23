package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.os.ParcelFileDescriptor;
import com.kiberportal.lite.PortalVpnService;
import kiberportal.SocketProtector;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class tk0 implements SocketProtector {
    public final /* synthetic */ int d;
    public final /* synthetic */ PortalVpnService e;

    public /* synthetic */ tk0(PortalVpnService portalVpnService, int i) {
        this.d = i;
        this.e = portalVpnService;
    }

    @Override // kiberportal.SocketProtector
    public final boolean protect(long j) {
        Object rq0Var;
        Object rq0Var2;
        int i = this.d;
        PortalVpnService portalVpnService = this.e;
        switch (i) {
            case 0:
                return portalVpnService.protect((int) j);
            default:
                int i2 = (int) j;
                boolean z = PortalVpnService.Y1;
                try {
                    rq0Var = (ConnectivityManager) portalVpnService.getSystemService(ConnectivityManager.class);
                } catch (Throwable th) {
                    rq0Var = new rq0(th);
                }
                if (rq0Var instanceof rq0) {
                    rq0Var = null;
                }
                Network networkD5 = PortalVpnService.d5((ConnectivityManager) rq0Var);
                if (networkD5 == null) {
                    z80 z80Var = z80.a;
                    z80.c("MASQUE: нижележащая сеть неизвестна — сокет привязать не к чему, помечаем как раньше.");
                    return portalVpnService.protect(i2);
                }
                try {
                    ParcelFileDescriptor parcelFileDescriptorFromFd = ParcelFileDescriptor.fromFd(i2);
                    try {
                        networkD5.bindSocket(parcelFileDescriptorFromFd.getFileDescriptor());
                        parcelFileDescriptorFromFd.close();
                        rq0Var2 = Boolean.TRUE;
                    } finally {
                    }
                } catch (Throwable th2) {
                    rq0Var2 = new rq0(th2);
                }
                Throwable thA = sq0.a(rq0Var2);
                if (thA != null) {
                    z80 z80Var2 = z80.a;
                    z80.c("MASQUE: привязка сокета к нижележащей сети не удалась (" + thA.getMessage() + "). Помечаем как раньше.");
                    rq0Var2 = Boolean.FALSE;
                }
                if (((Boolean) rq0Var2).booleanValue()) {
                    return true;
                }
                return portalVpnService.protect(i2);
        }
    }
}
