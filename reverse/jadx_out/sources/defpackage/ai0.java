package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.SystemClock;
import com.kiberportal.lite.PortalVpnService;
import java.io.IOException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class ai0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ PortalVpnService e;

    public /* synthetic */ ai0(PortalVpnService portalVpnService, int i) {
        this.d = i;
        this.e = portalVpnService;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException, IOException {
        uj0 uj0VarI1;
        uj0 uj0Var;
        long j;
        boolean zA;
        boolean zA2;
        boolean zA3 = false;
        boolean z = true;
        switch (this.d) {
            case 0:
                PortalVpnService portalVpnService = this.e;
                boolean z2 = PortalVpnService.Y1;
                try {
                    tf tfVar = new tf(portalVpnService);
                    String strC1 = PortalVpnService.g2;
                    if (pw0.s0(strC1)) {
                        strC1 = tfVar.c1();
                    }
                    String str = strC1;
                    ConnectivityManager connectivityManager = (ConnectivityManager) portalVpnService.getSystemService(ConnectivityManager.class);
                    int i = 0;
                    while (true) {
                        if (i >= 5) {
                            z80 z80Var = z80.a;
                            z80.c("Не удалось обновить внешний IP/регион для UI после успешного подключения.");
                        } else if (a40.a(PortalVpnService.f2, "CONNECTED")) {
                            if (PortalVpnService.I2(str)) {
                                uj0VarI1 = portalVpnService.J1();
                            } else if (PortalVpnService.S2(str)) {
                                uj0VarI1 = portalVpnService.K1();
                            } else {
                                uj0VarI1 = portalVpnService.I1(portalVpnService.L1(connectivityManager));
                                if (uj0VarI1 == null) {
                                    uj0VarI1 = portalVpnService.I1(null);
                                }
                            }
                            if (uj0VarI1 == null) {
                                uj0VarI1 = portalVpnService.F1(tfVar, str);
                            }
                            uj0Var = uj0VarI1;
                            if (uj0Var == null || (pw0.s0(uj0Var.a) && pw0.s0(uj0Var.b) && pw0.s0(uj0Var.c))) {
                                if (i < 4) {
                                    z80 z80Var2 = z80.a;
                                    z80.c("Refresh внешнего IP/региона для UI: попытка " + (i + 1) + "/5 пока без данных.");
                                    Thread.sleep(1500L);
                                }
                                i++;
                            }
                        }
                    }
                    String str2 = !pw0.s0(uj0Var.a) ? uj0Var.a : !pw0.s0(uj0Var.b) ? uj0Var.b : "";
                    String string = pw0.L0(tfVar.u0().c).toString();
                    if (pw0.s0(str2) || !str2.equals(string)) {
                        z = false;
                    }
                    String str3 = uj0Var.c;
                    if (pw0.s0(str3)) {
                        str3 = z ? tfVar.u0().a : "";
                    }
                    String strM3 = portalVpnService.M3();
                    String str4 = pw0.s0(strM3) ? str3 : strM3;
                    if (!pw0.s0(strM3) && !pw0.s0(str3) && !strM3.equalsIgnoreCase(str3)) {
                        z80 z80Var3 = z80.a;
                        z80.c("Proton: узел объявлен как " + strM3 + ", а замер показал " + str3 + " — показываем объявленную страну. Расхождение означает, что замер ушёл не через туннель.");
                    }
                    String strU3 = uj0Var.d;
                    if (pw0.s0(strU3)) {
                        strU3 = uj0Var.e ? portalVpnService.u3(tfVar, portalVpnService.L1(connectivityManager)) : "";
                    }
                    if (!pw0.s0(str2) && uj0Var.e) {
                        tf.r4(tfVar, str2, str4, strU3);
                        portalVpnService.W3(str4);
                        portalVpnService.e3(tfVar, strU3);
                    }
                    if (uj0Var.e) {
                        tf.B4(tfVar, uj0Var.a, uj0Var.b, str4, str, portalVpnService.H);
                    }
                    z80 z80Var4 = z80.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Refresh внешнего IP/региона для UI ");
                    sb.append(uj0Var.e ? "успешен" : "не дал измерения, показано прошлое");
                    sb.append(": ip=");
                    String str5 = "-";
                    if (pw0.s0(str2)) {
                        str2 = "-";
                    }
                    sb.append(str2);
                    sb.append(", country=");
                    String str6 = uj0Var.c;
                    if (!pw0.s0(str6)) {
                        str5 = str6;
                    }
                    sb.append(str5);
                    sb.append(", backend=");
                    sb.append(str);
                    z80.c(sb.toString());
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
            case 1:
                PortalVpnService portalVpnService2 = this.e;
                String str7 = portalVpnService2.c1;
                String str8 = str7 != null ? str7 : "";
                portalVpnService2.c1 = null;
                String str9 = PortalVpnService.f2;
                if (!a40.a(str9, "CONNECTING")) {
                    if (a40.a(str9, "CONNECTED")) {
                        portalVpnService2.z1(str8);
                        return;
                    }
                    return;
                }
                if (!PortalVpnService.Y1 || portalVpnService2.K1 || portalVpnService2.v || portalVpnService2.q.get() || portalVpnService2.z || portalVpnService2.F1.get() || !a40.a(PortalVpnService.f2, "CONNECTING")) {
                    return;
                }
                tf tfVar2 = new tf(portalVpnService2);
                pq0 pq0VarZ0 = tfVar2.Z0();
                ConnectivityManager connectivityManager2 = (ConnectivityManager) portalVpnService2.getSystemService(ConnectivityManager.class);
                Network networkD5 = PortalVpnService.d5(connectivityManager2);
                String string2 = networkD5 != null ? networkD5.toString() : null;
                String strU = PortalVpnService.U(connectivityManager2, networkD5);
                if (string2 == null || pw0.s0(string2)) {
                    z80 z80Var5 = z80.a;
                    z80.c("Во время подключения всё ещё нет доступной подложной сети. Ждём следующего сетевого события.");
                    return;
                }
                if (pq0VarZ0 == null) {
                    z80 z80Var6 = z80.a;
                    z80.c("Подложная сеть уже вернулась, но soft restart session ещё не сохранён. Жёстко перезапускаем connect-flow с начала на новой сети.");
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (portalVpnService2.R || jElapsedRealtime - portalVpnService2.V < 2500) {
                        return;
                    }
                    portalVpnService2.V = jElapsedRealtime;
                    portalVpnService2.S = string2;
                    portalVpnService2.T = strU;
                    portalVpnService2.S5(tfVar2);
                    return;
                }
                String str10 = portalVpnService2.S;
                String str11 = portalVpnService2.T;
                Network networkO1 = str10 != null ? PortalVpnService.O1(connectivityManager2, str10) : null;
                boolean z3 = networkO1 != null && PortalVpnService.Q2(connectivityManager2, networkO1);
                if (networkO1 != null) {
                    NetworkCapabilities networkCapabilities = connectivityManager2.getNetworkCapabilities(networkO1);
                    j = 2500;
                    zA = a40.a(networkCapabilities != null ? Boolean.valueOf(networkCapabilities.hasTransport(1)) : null, Boolean.TRUE);
                } else {
                    j = 2500;
                    zA = false;
                }
                if (networkD5 != null) {
                    NetworkCapabilities networkCapabilities2 = connectivityManager2.getNetworkCapabilities(networkD5);
                    zA2 = a40.a(networkCapabilities2 != null ? Boolean.valueOf(networkCapabilities2.hasTransport(1)) : null, Boolean.TRUE);
                } else {
                    zA2 = false;
                }
                if (networkD5 != null) {
                    NetworkCapabilities networkCapabilities3 = connectivityManager2.getNetworkCapabilities(networkD5);
                    zA3 = a40.a(networkCapabilities3 != null ? Boolean.valueOf(networkCapabilities3.hasTransport(0)) : null, Boolean.TRUE);
                }
                if (str10 != null && !pw0.s0(str10) && !string2.equals(str10) && str11 != null && !pw0.s0(str11) && str11.equals(strU)) {
                    portalVpnService2.S = string2;
                    portalVpnService2.T = strU;
                    z80 z80Var7 = z80.a;
                    z80.c("Во время подключения у подложной сети изменился только системный handle (" + str10 + " -> " + string2 + "), но Wi-Fi/интерфейс прежний. Продолжаем connect-cycle.");
                    return;
                }
                if (str10 != null && !pw0.s0(str10) && z3 && !string2.equals(str10)) {
                    z80 z80Var8 = z80.a;
                    z80.c("Во время подключения система увидела альтернативную подложную сеть (" + str10 + " -> " + string2 + "), но исходная сеть ещё жива. Продолжаем текущий connect-cycle без рестарта.");
                    return;
                }
                if (str10 != null && !pw0.s0(str10) && z3 && zA && zA3 && !zA2) {
                    z80 z80Var9 = z80.a;
                    z80.c("Во время подключения transient cellular-сеть пытается заменить Wi-Fi как подложку (" + str10 + " -> " + string2 + "), но Wi-Fi остаётся живым. Перезапуск не нужен.");
                    return;
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                if (portalVpnService2.R || jElapsedRealtime2 - portalVpnService2.V < j) {
                    return;
                }
                portalVpnService2.V = jElapsedRealtime2;
                portalVpnService2.S = string2;
                portalVpnService2.T = strU;
                z80 z80Var10 = z80.a;
                z80.c(str8.equals("underlying-change-connecting") ? gg0.s("Подложная сеть сменилась во время подключения (", string2, "). Начинаем перебор заново на новой сети.") : "Во время подключения условия сети изменились. Перезапускаем попытки подключения с начала.");
                portalVpnService2.S5(tfVar2);
                return;
            case 2:
                PortalVpnService portalVpnService3 = this.e;
                boolean z4 = PortalVpnService.Y1;
                portalVpnService3.C3(new tf(portalVpnService3), "local-handler", null);
                return;
            default:
                PortalVpnService portalVpnService4 = this.e;
                boolean z5 = PortalVpnService.Y1;
                portalVpnService4.P1();
                portalVpnService4.stopSelf();
                return;
        }
    }
}
