package defpackage;

import android.content.ContextWrapper;
import android.net.Network;
import com.kiberportal.lite.MainActivity;
import com.kiberportal.lite.PortalVpnService;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.net.Socket;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class ri0 implements cz {
    public final /* synthetic */ int d;
    public final /* synthetic */ ContextWrapper e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ int g;

    public /* synthetic */ ri0(ContextWrapper contextWrapper, Object obj, int i, int i2) {
        this.d = i2;
        this.e = contextWrapper;
        this.f = obj;
        this.g = i;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        Object rq0Var;
        String string;
        Object rq0Var2;
        Object rq0Var3;
        Object rq0Var4;
        int i = this.d;
        Boolean boolValueOf = null;
        Object obj2 = r21.a;
        int i2 = this.g;
        Object obj3 = this.f;
        ContextWrapper contextWrapper = this.e;
        switch (i) {
            case 0:
                Network network = (Network) obj3;
                DatagramSocket datagramSocket = (DatagramSocket) obj;
                boolean z = PortalVpnService.Y1;
                datagramSocket.getClass();
                boolean zProtect = ((PortalVpnService) contextWrapper).protect(datagramSocket);
                if (network != null) {
                    try {
                        network.bindSocket(datagramSocket);
                        rq0Var = obj2;
                    } catch (Throwable th) {
                        rq0Var = new rq0(th);
                    }
                    boolValueOf = Boolean.valueOf(!(rq0Var instanceof rq0));
                }
                if (i2 == 0) {
                    z80 z80Var = z80.a;
                    StringBuilder sb = new StringBuilder("Proton probe: protect=");
                    sb.append(zProtect);
                    sb.append(", bindSocket=");
                    sb.append(boolValueOf);
                    sb.append(", сеть=");
                    if (network == null || (string = network.toString()) == null) {
                        string = "нет";
                    }
                    sb.append(string);
                    sb.append('.');
                    z80.c(sb.toString());
                    break;
                }
                break;
            case 1:
                PortalVpnService portalVpnService = (PortalVpnService) contextWrapper;
                Network network2 = (Network) obj3;
                Socket socket = (Socket) obj;
                boolean z2 = PortalVpnService.Y1;
                socket.getClass();
                try {
                    socket.bind(new InetSocketAddress(0));
                    rq0Var2 = obj2;
                } catch (Throwable th2) {
                    rq0Var2 = new rq0(th2);
                }
                boolean z3 = !(rq0Var2 instanceof rq0);
                try {
                    rq0Var3 = Boolean.valueOf(portalVpnService.protect(socket));
                } catch (Throwable th3) {
                    rq0Var3 = new rq0(th3);
                }
                Object obj4 = Boolean.FALSE;
                if (rq0Var3 instanceof rq0) {
                    rq0Var3 = obj4;
                }
                boolean zBooleanValue = ((Boolean) rq0Var3).booleanValue();
                if (network2 != null) {
                    try {
                        network2.bindSocket(socket);
                        rq0Var4 = obj2;
                    } catch (Throwable th4) {
                        rq0Var4 = new rq0(th4);
                    }
                    boolValueOf = Boolean.valueOf(!(rq0Var4 instanceof rq0));
                }
                if (i2 == 0) {
                    z80 z80Var2 = z80.a;
                    z80.c("Proton probe TCP: bind=" + z3 + ", protect=" + zBooleanValue + ", bindSocket=" + boolValueOf + '.');
                    break;
                }
                break;
            default:
                int iIntValue = ((Integer) obj).intValue();
                int i3 = MainActivity.J1;
                ((MainActivity) contextWrapper).j1("РЕГИСТРАЦИЯ (" + ((ip0) obj3).d + "/3)... " + iIntValue + '%', i2);
                break;
        }
        return obj2;
    }
}
