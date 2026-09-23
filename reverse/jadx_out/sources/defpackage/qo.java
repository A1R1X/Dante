package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.widget.TextView;
import android.widget.Toast;
import com.example.operaproxy.ProxyVpnService;
import com.kiberportal.lite.GlowPillButton;
import com.kiberportal.lite.LatencyGraphView;
import com.kiberportal.lite.MainActivity;
import com.kiberportal.lite.PortalVpnService;
import com.kiberportal.lite.StrokeTextView;
import go.kiberportal.gojni.R;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class qo implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ qo(int i, MainActivity mainActivity, ip0 ip0Var) {
        this.d = 1;
        this.e = i;
        this.f = mainActivity;
        this.g = ip0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        switch (this.d) {
            case 0:
                ((ro) this.f).b.e(this.e, this.g);
                return;
            case 1:
                int i = this.e;
                MainActivity mainActivity = (MainActivity) this.f;
                ip0 ip0Var = (ip0) this.g;
                if (i != mainActivity.K0.get()) {
                    return;
                }
                if (!mainActivity.c0()) {
                    mainActivity.O0();
                    return;
                }
                TextView textView = (TextView) mainActivity.findViewById(R.id.tv_internet_label);
                int i2 = ip0Var.d;
                mainActivity.T0 = i2;
                LatencyGraphView latencyGraphView = mainActivity.N;
                if (i2 >= 0) {
                    if (latencyGraphView == null) {
                        a40.H("latencyGraph");
                        throw null;
                    }
                    latencyGraphView.a(i2);
                    textView.setText(ip0Var.d + " мс");
                    textView.setTextColor(Color.parseColor("#7CFFC4"));
                } else {
                    if (latencyGraphView == null) {
                        a40.H("latencyGraph");
                        throw null;
                    }
                    latencyGraphView.a(-1);
                    textView.setText("—");
                    textView.setTextColor(Color.parseColor("#4A7A68"));
                }
                mainActivity.u0();
                return;
            case 2:
                MainActivity mainActivity2 = (MainActivity) this.f;
                int i3 = this.e;
                c31 c31Var = (c31) this.g;
                int i4 = MainActivity.J1;
                if (!mainActivity2.b0(i3)) {
                    mainActivity2.i0("выход на главный поток", i3);
                    return;
                }
                Object obj = c31Var.e;
                tf tfVar = mainActivity2.T;
                if (obj != null) {
                    if (tfVar == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    int iX0 = tfVar.x0();
                    tf tfVar2 = mainActivity2.T;
                    if (tfVar2 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    String strY0 = tfVar2.y0();
                    try {
                        mainActivity2.a1 = "Подключение...";
                        mainActivity2.f0 = "WARP";
                        mainActivity2.k0("WARP");
                        mainActivity2.k1("CONNECTING");
                        Intent intent = new Intent(mainActivity2, (Class<?>) PortalVpnService.class);
                        Object obj2 = c31Var.e;
                        obj2.getClass();
                        intent.putExtra("PRIVATE_KEY", ((g71) obj2).a);
                        Object obj3 = c31Var.e;
                        obj3.getClass();
                        intent.putExtra("IPV4", ((g71) obj3).c);
                        Object obj4 = c31Var.e;
                        obj4.getClass();
                        intent.putExtra("IPV6", ((g71) obj4).d);
                        Object obj5 = c31Var.e;
                        obj5.getClass();
                        intent.putExtra("PEER_PUB", ((g71) obj5).e);
                        Object obj6 = c31Var.e;
                        obj6.getClass();
                        intent.putExtra("PEER_ENDPOINT", ((g71) obj6).f);
                        Object obj7 = c31Var.e;
                        obj7.getClass();
                        intent.putExtra("RESERVED", ((g71) obj7).g);
                        intent.putExtra("PORT", iX0);
                        intent.putExtra("PROTOCOL", strY0);
                        mainActivity2.v(intent);
                        mainActivity2.f1(intent);
                        return;
                    } catch (Exception e) {
                        mainActivity2.l0();
                        mainActivity2.G();
                        z80 z80Var = z80.a;
                        gg0.m(e, new StringBuilder("Ошибка запуска VPN-сервиса: "));
                        StrokeTextView strokeTextView = mainActivity2.G;
                        if (strokeTextView == null) {
                            a40.H("tvStatus");
                            throw null;
                        }
                        strokeTextView.setText("ОШИБКА");
                        GlowPillButton glowPillButton = mainActivity2.H;
                        if (glowPillButton == null) {
                            a40.H("btnConnect");
                            throw null;
                        }
                        glowPillButton.setEnabled(true);
                        GlowPillButton glowPillButton2 = mainActivity2.H;
                        if (glowPillButton2 != null) {
                            glowPillButton2.setText("ПОВТОРИТЬ");
                            return;
                        } else {
                            a40.H("btnConnect");
                            throw null;
                        }
                    }
                }
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                String lowerCase = pw0.L0(tfVar.s0()).toString().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (lowerCase.equals("auto")) {
                    tf tfVar3 = mainActivity2.T;
                    if (tfVar3 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    if (tfVar3.i5()) {
                        Object obj8 = dg0.a;
                        if (!dg0.y(mainActivity2)) {
                            mainActivity2.l0();
                            mainActivity2.G();
                            z80 z80Var2 = z80.a;
                            StringBuilder sb = new StringBuilder("Регистрация WARP в AUTO не удалась, но Opera fallback недоступен для ABI ");
                            String[] strArr = Build.SUPPORTED_ABIS;
                            strArr.getClass();
                            sb.append(o8.V(strArr, null, 63));
                            sb.append('.');
                            z80.c(sb.toString());
                            Toast.makeText(mainActivity2, "На этом устройстве доступен только WARP: встроенный Opera runtime недоступен.", 1).show();
                            StrokeTextView strokeTextView2 = mainActivity2.G;
                            if (strokeTextView2 == null) {
                                a40.H("tvStatus");
                                throw null;
                            }
                            strokeTextView2.setText("ОШИБКА РЕГИСТРАЦИИ");
                            GlowPillButton glowPillButton3 = mainActivity2.H;
                            if (glowPillButton3 == null) {
                                a40.H("btnConnect");
                                throw null;
                            }
                            glowPillButton3.setEnabled(true);
                            GlowPillButton glowPillButton4 = mainActivity2.H;
                            if (glowPillButton4 != null) {
                                glowPillButton4.setText("ПОВТОРИТЬ");
                                return;
                            } else {
                                a40.H("btnConnect");
                                throw null;
                            }
                        }
                        z80 z80Var3 = z80.a;
                        z80.c("Регистрация WARP в AUTO не удалась. Переходим к Opera fallback: EU -> US.");
                        mainActivity2.G();
                        try {
                            tf tfVar4 = mainActivity2.T;
                            if (tfVar4 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            String strConcat = "OPERA-".concat(tfVar4.R0());
                            mainActivity2.f0 = strConcat;
                            mainActivity2.k0(strConcat);
                            mainActivity2.a1 = "Подключение...";
                            mainActivity2.k1("CONNECTING");
                            Intent intent2 = new Intent(mainActivity2, (Class<?>) PortalVpnService.class);
                            intent2.setAction("START_OPERA_ONLY");
                            mainActivity2.v(intent2);
                            mainActivity2.f1(intent2);
                            return;
                        } catch (Exception e2) {
                            mainActivity2.l0();
                            StrokeTextView strokeTextView3 = mainActivity2.G;
                            if (strokeTextView3 == null) {
                                a40.H("tvStatus");
                                throw null;
                            }
                            strokeTextView3.setText("ОШИБКА");
                            GlowPillButton glowPillButton5 = mainActivity2.H;
                            if (glowPillButton5 == null) {
                                a40.H("btnConnect");
                                throw null;
                            }
                            glowPillButton5.setEnabled(true);
                            GlowPillButton glowPillButton6 = mainActivity2.H;
                            if (glowPillButton6 == null) {
                                a40.H("btnConnect");
                                throw null;
                            }
                            glowPillButton6.setText("ПОВТОРИТЬ");
                            z80 z80Var4 = z80.a;
                            gg0.m(e2, new StringBuilder("Ошибка запуска Opera fallback после неудачной регистрации: "));
                            return;
                        }
                    }
                }
                mainActivity2.G();
                StrokeTextView strokeTextView4 = mainActivity2.G;
                if (strokeTextView4 == null) {
                    a40.H("tvStatus");
                    throw null;
                }
                strokeTextView4.setText("ОШИБКА РЕГИСТРАЦИИ");
                GlowPillButton glowPillButton7 = mainActivity2.H;
                if (glowPillButton7 == null) {
                    a40.H("btnConnect");
                    throw null;
                }
                glowPillButton7.setEnabled(true);
                GlowPillButton glowPillButton8 = mainActivity2.H;
                if (glowPillButton8 != null) {
                    glowPillButton8.setText("ПОВТОРИТЬ");
                    return;
                } else {
                    a40.H("btnConnect");
                    throw null;
                }
            case 3:
                PortalVpnService portalVpnService = (PortalVpnService) this.f;
                String str = (String) this.g;
                int i5 = this.e;
                boolean z = PortalVpnService.Y1;
                try {
                    int iC = ProxyVpnService.Companion.c(portalVpnService, str, i5, true, (char) 1420, 0, 3);
                    portalVpnService.x = Integer.valueOf(iC);
                    z80 z80Var5 = z80.a;
                    z80.c("[tun2proxy] Opera fallback завершён с кодом " + iC);
                    return;
                } catch (Throwable th) {
                    portalVpnService.x = -1;
                    z80 z80Var6 = z80.a;
                    gg0.q(th, new StringBuilder("[tun2proxy] Ошибка Opera fallback: "));
                    return;
                }
            case 4:
                tf tfVar5 = (tf) this.f;
                Context context = (Context) this.g;
                int i6 = this.e;
                boolean zEquals = tfVar5.d1().equals("STOPPED");
                boolean zG = os0.g(context, tfVar5);
                if ((zEquals && !zG) || i6 >= 28) {
                    os0.b.postDelayed(new t4(tfVar5, 12, context), 800L);
                    return;
                } else {
                    int i7 = i6 + 1;
                    os0.b.postDelayed(new qo(tfVar5, context, i7, 4), i7 == 0 ? 220L : 160L);
                    return;
                }
            default:
                String str2 = (String) this.f;
                int i8 = this.e;
                ArrayList arrayList = (ArrayList) this.g;
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    Socket socket = new Socket();
                    socket.connect(new InetSocketAddress(str2, i8), 1500);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    socket.close();
                    synchronized (arrayList) {
                        arrayList.add(new ug0(new ug0(str2, Integer.valueOf(i8)), Long.valueOf(jCurrentTimeMillis2)));
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }

    public /* synthetic */ qo(Object obj, int i, Object obj2, int i2) {
        this.d = i2;
        this.f = obj;
        this.e = i;
        this.g = obj2;
    }

    public /* synthetic */ qo(Object obj, Object obj2, int i, int i2) {
        this.d = i2;
        this.f = obj;
        this.g = obj2;
        this.e = i;
    }
}
