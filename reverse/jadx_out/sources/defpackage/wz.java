package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import com.kiberportal.lite.MainActivity;
import com.kiberportal.lite.PortalVpnService;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kiberportal.Kiberportal;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class wz implements ry {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wz(Context context, Socket socket) {
        this.d = 1;
        this.e = context;
        this.f = socket;
    }

    @Override // defpackage.ry
    public final Object b() {
        Object rq0Var;
        String strI;
        wu wuVarC;
        HttpURLConnection httpURLConnection;
        String strProbeMasqueHandshake;
        Boolean bool = null;
        switch (this.d) {
            case 0:
                ServerSocket serverSocket = (ServerSocket) this.f;
                Context context = (Context) this.e;
                while (yz.d.get() && !serverSocket.isClosed()) {
                    try {
                        rq0Var = serverSocket.accept();
                    } catch (Throwable th) {
                        rq0Var = new rq0(th);
                    }
                    if (rq0Var instanceof rq0) {
                        rq0Var = null;
                    }
                    Socket socket = (Socket) rq0Var;
                    if (socket != null) {
                        z11.P("PortalGatewayClient", new wz(context, socket));
                    }
                }
                return r21.a;
            case 1:
                Context context2 = (Context) this.e;
                Socket socket2 = (Socket) this.f;
                yz yzVar = yz.a;
                try {
                    yz.b(context2, socket2);
                } catch (Throwable unused) {
                }
                try {
                    socket2.close();
                } catch (Throwable unused2) {
                }
                return r21.a;
            case 2:
                Network network = (Network) this.f;
                String str = (String) this.e;
                int i = MainActivity.J1;
                try {
                    if (network != null) {
                        URLConnection uRLConnectionOpenConnection = network.openConnection(new URL(str));
                        uRLConnectionOpenConnection.getClass();
                        httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    } else {
                        URLConnection uRLConnectionOpenConnection2 = new URL(str).openConnection();
                        uRLConnectionOpenConnection2.getClass();
                        httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection2;
                    }
                    httpURLConnection.setConnectTimeout(4000);
                    httpURLConnection.setReadTimeout(4000);
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setRequestProperty("User-Agent", "KiberportalAndroid/1.12");
                    httpURLConnection.setRequestProperty("Accept", "text/plain,*/*");
                    InputStream inputStream = httpURLConnection.getInputStream();
                    inputStream.getClass();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, rd.a), 8192);
                    try {
                        strI = nf0.I(bufferedReader);
                        bufferedReader.close();
                        httpURLConnection.disconnect();
                    } finally {
                    }
                } catch (Exception unused3) {
                    strI = null;
                }
                if (strI == null || (wuVarC = xu.c(str, strI)) == null) {
                    return null;
                }
                return new t90(wuVarC.a, wuVarC.c);
            case 3:
                tf tfVar = (tf) this.f;
                n nVar = (n) this.e;
                AtomicBoolean atomicBoolean = rf0.c;
                try {
                    rf0.c(tfVar, nVar);
                    atomicBoolean.set(false);
                    return r21.a;
                } catch (Throwable th2) {
                    atomicBoolean.set(false);
                    throw th2;
                }
            case 4:
                PortalVpnService portalVpnService = (PortalVpnService) this.f;
                tf tfVar2 = (tf) this.e;
                boolean z = PortalVpnService.Y1;
                r21 r21Var = r21.a;
                try {
                    if (!portalVpnService.K1 && !portalVpnService.v && !portalVpnService.q.get()) {
                        ConnectivityManager connectivityManager = (ConnectivityManager) portalVpnService.getSystemService(ConnectivityManager.class);
                        Network networkD5 = PortalVpnService.d5(connectivityManager);
                        if (PortalVpnService.Q2(connectivityManager, networkD5)) {
                            String strC1 = tfVar2.c1();
                            if (pw0.s0(strC1)) {
                                strC1 = PortalVpnService.g2;
                            }
                            if (pw0.s0(strC1)) {
                                strC1 = "WARP";
                            }
                            portalVpnService.F = 0;
                            portalVpnService.G = 0;
                            portalVpnService.f5(strC1);
                            z80 z80Var = z80.a;
                            StringBuilder sb = new StringBuilder("Запускаем recovery-реконнект на сети ");
                            String strT0 = PortalVpnService.T0(connectivityManager, networkD5);
                            if (strT0 == null) {
                                strT0 = "unknown";
                            }
                            sb.append(strT0);
                            sb.append('.');
                            z80.c(sb.toString());
                            portalVpnService.A("CONNECTING");
                            int iZ = portalVpnService.z();
                            String strC = np0.c(tfVar2.s0());
                            if (portalVpnService.t5(tfVar2, strC)) {
                                g71 g71VarB2 = tfVar2.B2();
                                if (g71VarB2 != null) {
                                    boolean zY = PortalVpnService.y(tfVar2, strC);
                                    boolean zK5 = portalVpnService.k5(tfVar2, strC);
                                    String str2 = g71VarB2.a;
                                    String str3 = g71VarB2.c;
                                    String str4 = g71VarB2.d;
                                    String str5 = g71VarB2.e;
                                    String str6 = g71VarB2.f;
                                    String str7 = g71VarB2.g;
                                    int iX0 = tfVar2.x0();
                                    String strY0 = tfVar2.y0();
                                    if (!zK5 || zY) {
                                        bool = Boolean.FALSE;
                                    }
                                    PortalVpnService.G0(portalVpnService, str2, str3, str4, str5, str6, str7, iX0, strY0, strC, bool, zY, false, false, 0, iZ, 12288);
                                } else if (portalVpnService.k5(tfVar2, strC)) {
                                    portalVpnService.E0(strC, iZ);
                                } else {
                                    z80.c("Смена сети: выбраны собственные профили, но WARP-конфигурация не зарегистрирована. Встроенную Opera не подставляем.");
                                }
                            } else if (portalVpnService.k5(tfVar2, strC)) {
                                portalVpnService.E0(strC, iZ);
                            }
                        } else {
                            z80 z80Var2 = z80.a;
                            z80.c("Подложная сеть сейчас недоступна. Ложный реконнект не запускаем и не тратим попытки.");
                        }
                    }
                    return r21Var;
                } finally {
                    portalVpnService.R = false;
                }
            case 5:
                PortalVpnService portalVpnService2 = (PortalVpnService) this.f;
                String str8 = (String) this.e;
                boolean z2 = PortalVpnService.Y1;
                List listC0 = jg.c0(1701, 4500, 8095, 8443, 443);
                z80 z80Var3 = z80.a;
                z80.c("ADB debug: проба MASQUE изнутри службы, порты " + listC0 + ". Каждый порт — без предварительной пробы сокета и с ней.");
                portalVpnService2.h5(false);
                Iterator it = listC0.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    Iterator it2 = jg.c0(Boolean.FALSE, Boolean.TRUE).iterator();
                    while (it2.hasNext()) {
                        boolean zBooleanValue = ((Boolean) it2.next()).booleanValue();
                        try {
                            Kiberportal.setMasqueSocketPreprobeEnabled(zBooleanValue);
                        } catch (Throwable unused4) {
                        }
                        try {
                            strProbeMasqueHandshake = Kiberportal.probeMasqueHandshake(str8, "", iIntValue, "");
                        } catch (Exception e) {
                            strProbeMasqueHandshake = "исключение: " + e.getMessage();
                        }
                        z80 z80Var4 = z80.a;
                        StringBuilder sb2 = new StringBuilder("ADB debug: проба MASQUE порт ");
                        sb2.append(iIntValue);
                        sb2.append(", предварительная проба сокета ");
                        sb2.append(zBooleanValue ? "включена" : "выключена");
                        sb2.append(" -> ");
                        sb2.append(strProbeMasqueHandshake);
                        z80.c(sb2.toString());
                    }
                }
                try {
                    Kiberportal.setMasqueSocketPreprobeEnabled(false);
                } catch (Throwable unused5) {
                }
                portalVpnService2.h5(true);
                z80 z80Var5 = z80.a;
                z80.c("ADB debug: проба MASQUE завершена.");
                return r21.a;
            case 6:
                try {
                    return gm0.e((im0) this.f, (dm0) this.e);
                } catch (Exception e2) {
                    z80 z80Var6 = z80.a;
                    gg0.m(e2, new StringBuilder("Proton: /vpn/logicals не ответил — "));
                    return au.d;
                }
            default:
                c31 c31Var = (c31) this.f;
                String str9 = (String) this.e;
                Matcher matcher = ((Pattern) c31Var.e).matcher(str9);
                matcher.getClass();
                return z30.a(matcher, 0, str9);
        }
    }

    public /* synthetic */ wz(MainActivity mainActivity, Network network, String str) {
        this.d = 2;
        this.f = network;
        this.e = str;
    }

    public /* synthetic */ wz(Object obj, int i, Object obj2) {
        this.d = i;
        this.f = obj;
        this.e = obj2;
    }
}
