package defpackage;

import android.content.Context;
import com.kiberportal.lite.PortalVpnService;
import java.net.DatagramSocket;
import java.net.Socket;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class qh0 implements cz {
    public final /* synthetic */ int d;
    public final /* synthetic */ PortalVpnService e;

    public /* synthetic */ qh0(PortalVpnService portalVpnService, int i) {
        this.d = i;
        this.e = portalVpnService;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        int i = this.d;
        PortalVpnService portalVpnService = this.e;
        switch (i) {
            case 0:
                cz czVar = (cz) obj;
                boolean z = PortalVpnService.Y1;
                czVar.getClass();
                Context applicationContext = portalVpnService.getApplicationContext();
                applicationContext.getClass();
                return ga1.C(new ga1(applicationContext, new pf(1, z80.a, z80.class, "log", "log(Ljava/lang/String;)V", 0, 0, 16), new wh0(portalVpnService, 3)), czVar, 2);
            case 1:
                DatagramSocket datagramSocket = (DatagramSocket) obj;
                boolean z2 = PortalVpnService.Y1;
                datagramSocket.getClass();
                return Boolean.valueOf(portalVpnService.protect(datagramSocket));
            case 2:
                qj0 qj0Var = (qj0) obj;
                boolean z3 = PortalVpnService.Y1;
                qj0Var.getClass();
                String str = qj0Var.d;
                portalVpnService.getClass();
                return Integer.valueOf(PortalVpnService.e1(str));
            case 3:
                qj0 qj0Var2 = (qj0) obj;
                boolean z4 = PortalVpnService.Y1;
                qj0Var2.getClass();
                String str2 = qj0Var2.c.a;
                portalVpnService.getClass();
                return Integer.valueOf(PortalVpnService.Y5(str2));
            case 4:
                qj0 qj0Var3 = (qj0) obj;
                boolean z5 = PortalVpnService.Y1;
                qj0Var3.getClass();
                int i2 = qj0Var3.b;
                portalVpnService.getClass();
                return Integer.valueOf(PortalVpnService.a6(i2));
            case 5:
                Socket socket = (Socket) obj;
                boolean z6 = PortalVpnService.Y1;
                socket.getClass();
                portalVpnService.protect(socket);
                return r21.a;
            case 6:
                DatagramSocket datagramSocket2 = (DatagramSocket) obj;
                boolean z7 = PortalVpnService.Y1;
                datagramSocket2.getClass();
                return Boolean.valueOf(portalVpnService.protect(datagramSocket2));
            case 7:
                m81 m81Var = (m81) obj;
                boolean z8 = PortalVpnService.Y1;
                m81Var.getClass();
                String str3 = m81Var.c;
                String str4 = m81Var.d;
                int i3 = m81Var.e;
                portalVpnService.getClass();
                return PortalVpnService.f0(i3, str3, str4);
            case 8:
                cz czVar2 = (cz) obj;
                boolean z9 = PortalVpnService.Y1;
                czVar2.getClass();
                Context applicationContext2 = portalVpnService.getApplicationContext();
                applicationContext2.getClass();
                return ga1.C(new ga1(applicationContext2, new pf(1, z80.a, z80.class, "log", "log(Ljava/lang/String;)V", 0, 0, 6), new wh0(portalVpnService, 15)), czVar2, 2);
            case 9:
                m81 m81Var2 = (m81) obj;
                boolean z10 = PortalVpnService.Y1;
                m81Var2.getClass();
                String str5 = m81Var2.c;
                String str6 = m81Var2.d;
                int i4 = m81Var2.e;
                portalVpnService.getClass();
                return PortalVpnService.f0(i4, str5, str6);
            default:
                qj0 qj0Var4 = (qj0) obj;
                boolean z11 = PortalVpnService.Y1;
                qj0Var4.getClass();
                portalVpnService.getClass();
                return PortalVpnService.w(qj0Var4);
        }
    }
}
