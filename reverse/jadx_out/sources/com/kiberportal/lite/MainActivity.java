package com.kiberportal.lite;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.VpnService;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.service.quicksettings.TileService;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.kiberportal.lite.GlowPillButton;
import com.kiberportal.lite.MainActivity;
import defpackage.a40;
import defpackage.au;
import defpackage.c40;
import defpackage.cz;
import defpackage.d90;
import defpackage.dg0;
import defpackage.e9;
import defpackage.ef;
import defpackage.ei;
import defpackage.g61;
import defpackage.g71;
import defpackage.gg0;
import defpackage.h90;
import defpackage.i90;
import defpackage.ig;
import defpackage.j30;
import defpackage.j31;
import defpackage.j4;
import defpackage.jg;
import defpackage.k2;
import defpackage.kg;
import defpackage.l2;
import defpackage.l5;
import defpackage.lq0;
import defpackage.m2;
import defpackage.n90;
import defpackage.nf0;
import defpackage.o8;
import defpackage.of;
import defpackage.oq0;
import defpackage.os0;
import defpackage.ox0;
import defpackage.p90;
import defpackage.pg;
import defpackage.pq0;
import defpackage.pw0;
import defpackage.q90;
import defpackage.qm0;
import defpackage.qs0;
import defpackage.r90;
import defpackage.rd;
import defpackage.rm0;
import defpackage.rp;
import defpackage.rq0;
import defpackage.ry;
import defpackage.s50;
import defpackage.s60;
import defpackage.s90;
import defpackage.se0;
import defpackage.t70;
import defpackage.t90;
import defpackage.te0;
import defpackage.tf;
import defpackage.u70;
import defpackage.ug0;
import defpackage.v11;
import defpackage.v21;
import defpackage.v90;
import defpackage.vs;
import defpackage.w90;
import defpackage.wu;
import defpackage.wz;
import defpackage.x20;
import defpackage.x90;
import defpackage.xn0;
import defpackage.xu;
import defpackage.xw0;
import defpackage.yh;
import defpackage.ym;
import defpackage.yo;
import defpackage.z11;
import defpackage.z71;
import defpackage.z80;
import defpackage.zf;
import go.kiberportal.gojni.R;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.InvocationTargetException;
import java.net.Proxy;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class MainActivity extends j4 {
    public static final /* synthetic */ int J1 = 0;
    public final long A1;
    public TextView B;
    public boolean B1;
    public TextView C;
    public int C1;
    public TextView D;
    public int D1;
    public TextView E;
    public final x90 E1;
    public SlidingDotsIndicatorView F;
    public TextView F1;
    public StrokeTextView G;
    public final long G1;
    public GlowPillButton H;
    public int H1;
    public GlowPillButton I;
    public final w90 I1;
    public UpdateChipView J;
    public TextView K;
    public TextView L;
    public volatile long L0;
    public LatencyGraphView N;
    public BackdropRevealImageView O;
    public long O0;
    public PortalNetworkBackgroundView P;
    public volatile long P0;
    public View Q;
    public volatile long Q0;
    public TronRingsView R;
    public long R0;
    public TextView S;
    public long S0;
    public tf T;
    public boolean V;
    public z71 W;
    public boolean X;
    public Network X0;
    public boolean Y;
    public j30 Y0;
    public volatile boolean Z0;
    public long c1;
    public final d90 e1;
    public final d90 f1;
    public int g0;
    public final d90 g1;
    public int h0;
    public final w90 h1;
    public int i0;
    public final x90 i1;
    public int j0;
    public final x90 j1;
    public int k0;
    public final w90 k1;
    public long l0;
    public final x90 l1;
    public long m0;
    public final m2 m1;
    public boolean n0;
    public final m2 n1;
    public boolean o0;
    public View o1;
    public boolean p0;
    public RadioGroup p1;
    public List q1;
    public long r0;
    public TextView r1;
    public long s0;
    public View s1;
    public long t0;
    public TextView t1;
    public Intent u0;
    public FlowRadioGroup u1;
    public boolean v0;
    public String v1;
    public long w0;
    public boolean w1;
    public boolean x0;
    public List x1;
    public boolean y0;
    public TextView y1;
    public final AtomicBoolean z1;
    public final d90 M = new d90(this, 13);
    public String U = "STOPPED";
    public String Z = "...";
    public String a0 = "...";
    public String b0 = "";
    public String c0 = "";
    public final p90 d0 = new qm0() { // from class: p90
        @Override // defpackage.qm0
        public final void a(String str) {
            int i = MainActivity.J1;
            MainActivity mainActivity = this.a;
            mainActivity.runOnUiThread(new t4(mainActivity, 5, str));
        }
    };
    public String e0 = "--";
    public String f0 = "WARP";
    public q90 q0 = q90.d;
    public final s50 z0 = z11.y(new pg(2, this));
    public final Handler A0 = new Handler(Looper.getMainLooper());
    public final d90 B0 = new d90(this, 14);
    public ExecutorService C0 = Executors.newSingleThreadExecutor();
    public final ExecutorService D0 = Executors.newFixedThreadPool(3);
    public final ExecutorService E0 = Executors.newFixedThreadPool(2);
    public final ox0 F0 = new ox0(new yo(7));
    public final ox0 G0 = new ox0(new yo(8));
    public final AtomicBoolean H0 = new AtomicBoolean(false);
    public final AtomicInteger I0 = new AtomicInteger(0);
    public final AtomicBoolean J0 = new AtomicBoolean(false);
    public final AtomicInteger K0 = new AtomicInteger(0);
    public String M0 = "";
    public String N0 = "";
    public int T0 = -1;
    public final s90 U0 = new s90();
    public final s90 V0 = new s90();
    public boolean W0 = true;
    public volatile String a1 = "Подключение...";
    public final AtomicInteger b1 = new AtomicInteger(0);
    public final Handler d1 = new Handler(Looper.getMainLooper());

    /* JADX WARN: Type inference failed for: r1v1, types: [p90] */
    public MainActivity() {
        int i = 2;
        int i2 = 3;
        final int i3 = 0;
        final int i4 = 1;
        this.e1 = new d90(this, i3);
        this.f1 = new d90(this, i4);
        this.g1 = new d90(this, i);
        this.h1 = new w90(this, i);
        this.i1 = new x90(this, i);
        this.j1 = new x90(this, i4);
        this.k1 = new w90(this, i3);
        this.l1 = new x90(this, i2);
        this.m1 = j(new k2(this) { // from class: e90
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.k2
            public final void a(Object obj) throws IllegalAccessException, JSONException, IOException, IllegalArgumentException, InvocationTargetException {
                int i5 = i3;
                MainActivity mainActivity = this.b;
                switch (i5) {
                    case 0:
                        int i6 = MainActivity.J1;
                        if (((j2) obj).d == -1) {
                            z80 z80Var = z80.a;
                            z80.c("Системное разрешение на VPN подтверждено. Возобновляем подключение Киберпортал.");
                            mainActivity.f0 = mainActivity.R0();
                            int iC = mainActivity.C();
                            mainActivity.h0(900L);
                            mainActivity.E0(Integer.valueOf(iC));
                            return;
                        }
                        z80 z80Var2 = z80.a;
                        z80.c("Системное разрешение на VPN не подтверждено. Подключение Киберпортал отменено.");
                        mainActivity.G();
                        mainActivity.l0();
                        mainActivity.I0();
                        int color = Color.parseColor("#F6D365");
                        Color.parseColor("#F6D365");
                        mainActivity.B("РАЗРЕШИ VPN", color);
                        GlowPillButton glowPillButton = mainActivity.H;
                        if (glowPillButton == null) {
                            a40.H("btnConnect");
                            throw null;
                        }
                        glowPillButton.setText("Подключить");
                        mainActivity.y();
                        Toast.makeText(mainActivity, "Разреши VPN в системном окне и попробуй снова", 1).show();
                        return;
                    default:
                        tf tfVar = mainActivity.T;
                        if (tfVar != null) {
                            gg0.l(tfVar.b, "notifications_prompted", true);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                }
            }
        }, new l2(i2));
        this.n1 = j(new k2(this) { // from class: e90
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.k2
            public final void a(Object obj) throws IllegalAccessException, JSONException, IOException, IllegalArgumentException, InvocationTargetException {
                int i5 = i4;
                MainActivity mainActivity = this.b;
                switch (i5) {
                    case 0:
                        int i6 = MainActivity.J1;
                        if (((j2) obj).d == -1) {
                            z80 z80Var = z80.a;
                            z80.c("Системное разрешение на VPN подтверждено. Возобновляем подключение Киберпортал.");
                            mainActivity.f0 = mainActivity.R0();
                            int iC = mainActivity.C();
                            mainActivity.h0(900L);
                            mainActivity.E0(Integer.valueOf(iC));
                            return;
                        }
                        z80 z80Var2 = z80.a;
                        z80.c("Системное разрешение на VPN не подтверждено. Подключение Киберпортал отменено.");
                        mainActivity.G();
                        mainActivity.l0();
                        mainActivity.I0();
                        int color = Color.parseColor("#F6D365");
                        Color.parseColor("#F6D365");
                        mainActivity.B("РАЗРЕШИ VPN", color);
                        GlowPillButton glowPillButton = mainActivity.H;
                        if (glowPillButton == null) {
                            a40.H("btnConnect");
                            throw null;
                        }
                        glowPillButton.setText("Подключить");
                        mainActivity.y();
                        Toast.makeText(mainActivity, "Разреши VPN в системном окне и попробуй снова", 1).show();
                        return;
                    default:
                        tf tfVar = mainActivity.T;
                        if (tfVar != null) {
                            gg0.l(tfVar.b, "notifications_prompted", true);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                }
            }
        }, new l2(i));
        au auVar = au.d;
        this.q1 = auVar;
        this.v1 = "";
        this.x1 = auVar;
        this.z1 = new AtomicBoolean(false);
        this.A1 = 30000L;
        this.E1 = new x90(this, i3);
        qs0.V("eu", "us", "masque", "tor");
        this.G1 = 450L;
        this.I1 = new w90(this, i4);
    }

    public static void D(LinkedHashSet linkedHashSet, String str) {
        linkedHashSet.add(new ug0(str, 443));
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String J(android.net.NetworkCapabilities r9) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            java.lang.String r2 = ""
            if (r0 >= r1) goto L9
            goto L41
        L9:
            r0 = 0
            r1 = 0
            if (r9 != 0) goto Lf
        Ld:
            r9 = r1
            goto L3f
        Lf:
            java.lang.Class r3 = r9.getClass()     // Catch: java.lang.Throwable -> Ld
            java.lang.reflect.Method[] r3 = r3.getMethods()     // Catch: java.lang.Throwable -> Ld
            r3.getClass()     // Catch: java.lang.Throwable -> Ld
            int r4 = r3.length     // Catch: java.lang.Throwable -> Ld
            r5 = r0
        L1c:
            if (r5 >= r4) goto L37
            r6 = r3[r5]     // Catch: java.lang.Throwable -> Ld
            java.lang.String r7 = r6.getName()     // Catch: java.lang.Throwable -> Ld
            java.lang.String r8 = "getTransportInfo"
            boolean r7 = defpackage.a40.a(r7, r8)     // Catch: java.lang.Throwable -> Ld
            if (r7 == 0) goto L34
            java.lang.Class[] r7 = r6.getParameterTypes()     // Catch: java.lang.Throwable -> Ld
            int r7 = r7.length     // Catch: java.lang.Throwable -> Ld
            if (r7 != 0) goto L34
            goto L38
        L34:
            int r5 = r5 + 1
            goto L1c
        L37:
            r6 = r1
        L38:
            if (r6 != 0) goto L3b
            goto Ld
        L3b:
            java.lang.Object r9 = r6.invoke(r9, r1)     // Catch: java.lang.Throwable -> Ld
        L3f:
            if (r9 != 0) goto L42
        L41:
            return r2
        L42:
            java.lang.Class r3 = r9.getClass()     // Catch: java.lang.Throwable -> L83
            java.lang.reflect.Method[] r3 = r3.getMethods()     // Catch: java.lang.Throwable -> L83
            r3.getClass()     // Catch: java.lang.Throwable -> L83
            int r4 = r3.length     // Catch: java.lang.Throwable -> L83
        L4e:
            if (r0 >= r4) goto L69
            r5 = r3[r0]     // Catch: java.lang.Throwable -> L83
            java.lang.String r6 = r5.getName()     // Catch: java.lang.Throwable -> L83
            java.lang.String r7 = "getSessionId"
            boolean r6 = defpackage.a40.a(r6, r7)     // Catch: java.lang.Throwable -> L83
            if (r6 == 0) goto L66
            java.lang.Class[] r6 = r5.getParameterTypes()     // Catch: java.lang.Throwable -> L83
            int r6 = r6.length     // Catch: java.lang.Throwable -> L83
            if (r6 != 0) goto L66
            goto L6a
        L66:
            int r0 = r0 + 1
            goto L4e
        L69:
            r5 = r1
        L6a:
            if (r5 == 0) goto L71
            java.lang.Object r0 = r5.invoke(r9, r1)     // Catch: java.lang.Throwable -> L83
            goto L72
        L71:
            r0 = r1
        L72:
            boolean r3 = r0 instanceof java.lang.String     // Catch: java.lang.Throwable -> L83
            if (r3 == 0) goto L79
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L83
        L79:
            if (r1 == 0) goto L83
            boolean r0 = defpackage.pw0.s0(r1)     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto L82
            goto L83
        L82:
            return r1
        L83:
            java.lang.String r9 = r9.toString()
            if (r9 != 0) goto L8a
            goto L8b
        L8a:
            r2 = r9
        L8b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.MainActivity.J(android.net.NetworkCapabilities):java.lang.String");
    }

    public static boolean T(String str) {
        Locale locale = Locale.getDefault();
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        return pw0.l0(lowerCase, "адаптац", false) || pw0.l0(lowerCase, "data-plane", false);
    }

    public static boolean W(String str) {
        String upperCase = pw0.L0(str).toString().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return xw0.j0(upperCase, "OPERA", false);
    }

    public static boolean X(MainActivity mainActivity) throws IOException {
        try {
            Socket socket = new Socket();
            try {
                Object obj = dg0.a;
                socket.connect(dg0.s(mainActivity), 350);
                socket.close();
                return true;
            } finally {
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean d0(String str) {
        String upperCase = pw0.L0(str).toString().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return xw0.j0(upperCase, "VLESS", false);
    }

    public static void p0(MainActivity mainActivity) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - mainActivity.R0 < 2000) {
            return;
        }
        int i = 1;
        if (!mainActivity.J0.compareAndSet(false, true)) {
            if (!mainActivity.c0() || jElapsedRealtime - mainActivity.Q0 <= 2500) {
                return;
            }
            mainActivity.K0.incrementAndGet();
            mainActivity.J0.set(false);
            if (!mainActivity.J0.compareAndSet(false, true)) {
                return;
            }
            z80 z80Var = z80.a;
            z80.c("UI latency refresh: прерываем зависший ping-probe и запускаем новый.");
        }
        mainActivity.R0 = jElapsedRealtime;
        mainActivity.Q0 = jElapsedRealtime;
        mainActivity.E0.execute(new i90(mainActivity, mainActivity.K0.incrementAndGet(), i));
    }

    public static void s(MainActivity mainActivity, int i, int i2) {
        if (mainActivity.U()) {
            return;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (i < 0) {
            i = 0;
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE;
        if (i > iIntValue) {
            i = iIntValue;
        }
        if (i2 <= 0) {
            return;
        }
        int i3 = mainActivity.j0;
        if (i3 <= 0) {
            mainActivity.j0 = i2;
            mainActivity.i0 = i > 0 ? ym.m(i, 1, i2) : 0;
            mainActivity.k0 = i;
            return;
        }
        if (i3 != i2) {
            mainActivity.j0 = i2;
            int i4 = mainActivity.i0;
            if (i4 > 0) {
                i = i4 > i2 ? i2 : i4;
            } else if (i > 0) {
                i = 1;
            }
            mainActivity.i0 = i;
            mainActivity.k0 = i;
            return;
        }
        if (i <= 1 && 1 <= i2 && i2 < i3 && (i3 >= 32 || i2 <= i3 / 2)) {
            mainActivity.j0 = i2;
            mainActivity.i0 = ym.m(i, 1, i2);
            mainActivity.k0 = i;
            return;
        }
        if (1 > i || i >= 3 || mainActivity.k0 <= i || 1 > i2 || i2 >= i3) {
            if (i2 > i3) {
                mainActivity.j0 = i2;
            }
            int i5 = mainActivity.i0;
            if (i > i5) {
                int i6 = mainActivity.j0;
                if (i <= i6) {
                    i6 = i;
                }
                mainActivity.i0 = Math.min(i6, i5 + 1);
            }
        } else {
            int i7 = mainActivity.i0;
            i = i7 >= 0 ? i7 : 0;
            int i8 = i2 + i;
            if (i8 > i3) {
                mainActivity.j0 = i8;
            }
            int i9 = i + i;
            int i10 = mainActivity.j0;
            if (i9 > i10) {
                i9 = i10;
            }
            if (i9 > i7) {
                mainActivity.i0 = Math.min(i9, i7 + 1);
            }
        }
        mainActivity.k0 = i;
    }

    public static final String s0(String str) {
        String string;
        String strY0 = (str == null || (string = pw0.L0(str).toString()) == null) ? null : pw0.y0(pw0.x0(string, "["), "]");
        return strY0 == null ? "" : strY0;
    }

    public static final int t(ConnectivityManager connectivityManager, MainActivity mainActivity, Network network) {
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
        if (networkCapabilities == null || !networkCapabilities.hasTransport(4)) {
            return Integer.MIN_VALUE;
        }
        int i = mainActivity.e0(network) ? 1000 : 0;
        if (networkCapabilities.hasCapability(16)) {
            i += 200;
        }
        return networkCapabilities.hasCapability(12) ? i + 50 : i;
    }

    public static final int t0(List list, int i, int i2) {
        if (1 > i || i > list.size() || i2 != list.size()) {
            return -1;
        }
        return i - 1;
    }

    public static void u(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (layoutParams.height == i && (marginLayoutParams == null || marginLayoutParams.bottomMargin == i2)) {
            return;
        }
        layoutParams.height = i;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = i2;
        }
        view.setLayoutParams(layoutParams);
    }

    public final void A(String str) throws IOException {
        int i = 1;
        int i2 = 0;
        if (str.equals("proton")) {
            z80 z80Var = z80.a;
            z80.c("Главный экран: выбран PROTON — запускаем выпуск профилей.");
            tf tfVar = this.T;
            if (tfVar == null) {
                a40.H("clientData");
                throw null;
            }
            tfVar.Y4(true);
            AtomicBoolean atomicBoolean = rm0.a;
            rm0.g.set(true);
            if (rm0.d(this, false, new n90(this, i), 2)) {
                Toast.makeText(this, "Готовим профили Proton...", 0).show();
                A0();
                return;
            } else {
                z80.c("Главный экран: выпуск Proton уже идёт — подписываемся на его итог.");
                rm0.a(new v90(this, i2));
                Toast.makeText(this, "Выпуск профилей Proton уже идёт", 0).show();
                A0();
                return;
            }
        }
        tf tfVar2 = this.T;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        String strS0 = tfVar2.s0();
        AtomicBoolean atomicBoolean2 = rm0.a;
        rm0.c();
        tf tfVar3 = this.T;
        if (tfVar3 == null) {
            a40.H("clientData");
            throw null;
        }
        tfVar3.Y4(false);
        tf tfVar4 = this.T;
        if (tfVar4 == null) {
            a40.H("clientData");
            throw null;
        }
        tfVar4.O4(str);
        z80 z80Var2 = z80.a;
        z80.c("Главный экран: протокол/регион изменён на " + str + " (было " + strS0 + ").");
        String str2 = (String) ig.u0(ei.b, ei.b(str));
        if (str2 == null) {
            str2 = "";
        }
        boolean z = os0.a;
        tf tfVar5 = this.T;
        if (tfVar5 == null) {
            a40.H("clientData");
            throw null;
        }
        if (!os0.j(this, tfVar5)) {
            Toast.makeText(this, "Выбрано: ".concat(str2), 0).show();
            A0();
            return;
        }
        tf tfVar6 = this.T;
        if (tfVar6 == null) {
            a40.H("clientData");
            throw null;
        }
        if (os0.b(this, tfVar6)) {
            Toast.makeText(this, "Переключаем VPN на " + str2 + "...", 0).show();
            k1("CONNECTING");
        } else {
            Toast.makeText(this, "Не удалось переключить на " + str2 + " — выбор сохранён, примените переподключением.", 1).show();
        }
        A0();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A0() {
        /*
            Method dump skipped, instructions count: 1040
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.MainActivity.A0():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0138 A[PHI: r2
      0x0138: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v7 java.lang.String), (r2v8 java.lang.String) binds: [B:85:0x0157, B:79:0x0147, B:72:0x0135] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B(java.lang.String r13, int r14) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.MainActivity.B(java.lang.String, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B0() {
        /*
            r10 = this;
            com.kiberportal.lite.SlidingDotsIndicatorView r0 = r10.F
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.String r0 = r10.U
            java.lang.String r1 = "CONNECTING"
            boolean r0 = defpackage.a40.a(r0, r1)
            r1 = 4
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L9a
            z71 r0 = r10.W
            r4 = 1
            if (r0 == 0) goto L1d
            boolean r0 = r0.a
            if (r0 != r4) goto L1d
            goto L9a
        L1d:
            tf r0 = r10.T
            java.lang.String r5 = "clientData"
            if (r0 == 0) goto L96
            boolean r0 = r0.p1()
            if (r0 == 0) goto L9a
            tf r0 = r10.T
            if (r0 == 0) goto L92
            java.lang.String r0 = r0.s1()
            java.lang.String r6 = "auto"
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L9a
            java.lang.Class<android.net.ConnectivityManager> r0 = android.net.ConnectivityManager.class
            java.lang.Object r0 = r10.getSystemService(r0)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            if (r0 == 0) goto L48
            android.net.Network r6 = r0.getActiveNetwork()
            goto L49
        L48:
            r6 = r3
        L49:
            if (r6 == 0) goto L50
            android.net.NetworkCapabilities r0 = r0.getNetworkCapabilities(r6)
            goto L51
        L50:
            r0 = r3
        L51:
            r7 = 45000(0xafc8, double:2.2233E-319)
            if (r6 == 0) goto L7d
            if (r0 == 0) goto L7d
            boolean r9 = r0.hasTransport(r2)
            if (r9 == 0) goto L7d
            boolean r0 = r0.hasTransport(r1)
            if (r0 != 0) goto L7d
            java.lang.String r0 = defpackage.qq0.a(r6)
            if (r0 == 0) goto L7d
            tf r6 = r10.T
            if (r6 == 0) goto L79
            java.lang.Boolean r0 = r6.e0(r7, r0)
            if (r0 == 0) goto L7d
            boolean r0 = r0.booleanValue()
            goto L8b
        L79:
            defpackage.a40.H(r5)
            throw r3
        L7d:
            tf r0 = r10.T
            if (r0 == 0) goto L8e
            java.lang.Boolean r0 = r0.B0(r7)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = defpackage.a40.a(r0, r5)
        L8b:
            if (r0 == 0) goto L9a
            goto L9b
        L8e:
            defpackage.a40.H(r5)
            throw r3
        L92:
            defpackage.a40.H(r5)
            throw r3
        L96:
            defpackage.a40.H(r5)
            throw r3
        L9a:
            r4 = r2
        L9b:
            com.kiberportal.lite.SlidingDotsIndicatorView r0 = r10.F
            java.lang.String r5 = "restrictedMobileDots"
            if (r0 == 0) goto Lb3
            if (r4 == 0) goto La4
            r1 = r2
        La4:
            r0.setVisibility(r1)
            com.kiberportal.lite.SlidingDotsIndicatorView r10 = r10.F
            if (r10 == 0) goto Laf
            r10.setAnimating(r4)
            return
        Laf:
            defpackage.a40.H(r5)
            throw r3
        Lb3:
            defpackage.a40.H(r5)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.MainActivity.B0():void");
    }

    public final int C() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        this.s0 = 0L;
        this.x0 = false;
        this.f0 = R0();
        this.a1 = "Подключение...";
        this.Z0 = true;
        this.U = "CONNECTING";
        tf tfVar = this.T;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        tfVar.H2(60000L);
        k0(this.f0);
        this.g0 = 0;
        this.h0 = 0;
        N0();
        int iIncrementAndGet = this.b1.incrementAndGet();
        String str = this.a1;
        H0(true, pw0.s0(str) ? "Подключение..." : str);
        return iIncrementAndGet;
    }

    public final void C0() {
        if (this.E == null) {
            return;
        }
        String strB = u70.a.e(this).b();
        boolean zS0 = pw0.s0(strB);
        TextView textView = this.E;
        if (zS0) {
            if (textView == null) {
                a40.H("tvTransportNotice");
                throw null;
            }
            textView.setText("");
            TextView textView2 = this.E;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            } else {
                a40.H("tvTransportNotice");
                throw null;
            }
        }
        if (textView == null) {
            a40.H("tvTransportNotice");
            throw null;
        }
        textView.setText(strB);
        TextView textView3 = this.E;
        if (textView3 != null) {
            textView3.setVisibility(0);
        } else {
            a40.H("tvTransportNotice");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D0() {
        /*
            r10 = this;
            tf r0 = r10.T
            r1 = 0
            if (r0 == 0) goto L3b
            z71 r2 = r0.A1()
            if (r2 == 0) goto L38
            boolean r0 = r2.a
            if (r0 == 0) goto L37
            boolean r0 = r10.Y()
            if (r0 != 0) goto L37
            long r0 = java.lang.System.currentTimeMillis()
            long r3 = r2.f
            long r0 = r0 - r3
            r3 = 0
            int r5 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r5 >= 0) goto L23
            r0 = r3
        L23:
            r3 = 3500(0xdac, double:1.729E-320)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 < 0) goto L37
            r7 = 0
            r9 = 62
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            z71 r0 = defpackage.z71.a(r2, r3, r4, r5, r6, r7, r9)
            r1 = r0
            goto L38
        L37:
            r1 = r2
        L38:
            r10.W = r1
            return
        L3b:
            java.lang.String r10 = "clientData"
            defpackage.a40.H(r10)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.MainActivity.D0():void");
    }

    public final boolean E() {
        if (Build.VERSION.SDK_INT >= 33) {
            tf tfVar = this.T;
            if (tfVar == null) {
                a40.H("clientData");
                throw null;
            }
            if (tfVar.b.getBoolean("auto_app_update", false) && checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                tf tfVar2 = this.T;
                if (tfVar2 == null) {
                    a40.H("clientData");
                    throw null;
                }
                if (!tfVar2.b.getBoolean("notifications_prompted", false)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E0(java.lang.Integer r5) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.MainActivity.E0(java.lang.Integer):void");
    }

    public final void F(String str) {
        if (this.v0) {
            this.v0 = false;
            this.d1.removeCallbacks(this.k1);
            z80 z80Var = z80.a;
            z80.c("Перезапуск после обречённого :vpn отменён: " + str + '.');
        }
    }

    public final void F0() {
        ConnectivityManager connectivityManager;
        j30 j30Var = this.Y0;
        if (j30Var != null && (connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class)) != null) {
            connectivityManager.unregisterNetworkCallback(j30Var);
        }
        this.Y0 = null;
        this.X0 = null;
    }

    public final void G() {
        if (this.Z0) {
            try {
                Thread thread = new Thread(new h90(0), "PortalCancelRegister");
                thread.setDaemon(true);
                thread.start();
            } catch (Throwable unused) {
            }
            this.Z0 = false;
            this.b1.incrementAndGet();
        }
        this.x0 = false;
        this.a1 = "Подключение...";
    }

    public final void G0(boolean z, boolean z2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.s0 = 0L;
        this.n0 = false;
        if (!this.p0 || this.S0 == 0) {
            this.S0 = SystemClock.elapsedRealtime();
        }
        this.r0 = 0L;
        s90 s90Var = this.U0;
        s90Var.getClass();
        s90Var.a = "";
        s90Var.b = 0;
        s90 s90Var2 = this.V0;
        s90Var2.getClass();
        s90Var2.a = "";
        s90Var2.b = 0;
        if (!z) {
            this.f0 = S0(null);
            this.Z = "...";
            this.a0 = "...";
            this.e0 = "--";
            this.o0 = false;
        }
        if (!P()) {
            boolean z3 = z && !(a40.a(this.Z, "...") && a40.a(this.a0, "...") && a40.a(this.e0, "--"));
            this.s0 = 0L;
            this.p0 = true;
            this.n0 = false;
            W0(this.q0 != q90.e);
            this.r0 = 0L;
            GlowPillButton glowPillButton = this.H;
            if (glowPillButton == null) {
                a40.H("btnConnect");
                throw null;
            }
            glowPillButton.setText("Отключить");
            X0();
            if (!z3) {
                this.o0 = false;
                this.Z = "...";
                this.a0 = "...";
                this.e0 = "--";
            }
            if (!w()) {
                int color = Color.parseColor("#C99514");
                Color.parseColor("#F1C64A");
                B("ПРОВЕРКА ТУННЕЛЯ...", color);
            }
            h1();
            M0();
            i1();
            H();
            p0(this);
            y();
            return;
        }
        if (z2) {
            V0();
        } else {
            V0();
        }
        this.p0 = false;
        tf tfVar = this.T;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        boolean zO2 = tfVar.o2();
        if (!zO2 && !w()) {
            int color2 = Color.parseColor("#13A10E");
            Color.parseColor("#13A10E");
            B("Подключено", color2);
        }
        h1();
        GlowPillButton glowPillButton2 = this.H;
        if (glowPillButton2 == null) {
            a40.H("btnConnect");
            throw null;
        }
        glowPillButton2.setText("Отключить");
        x();
        X0();
        M0();
        i1();
        if (!zO2) {
            H();
            p0(this);
        }
        y();
    }

    public final void H() {
        String str;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i = 0;
        if (!this.H0.compareAndSet(false, true)) {
            long j = this.L0;
            if (!c0()) {
                return;
            }
            if (j > 0) {
                if (jElapsedRealtime - j <= 12000) {
                    return;
                }
            } else if (jElapsedRealtime - this.P0 <= 16000) {
                return;
            }
            this.I0.incrementAndGet();
            this.H0.set(false);
            if (!this.H0.compareAndSet(false, true)) {
                return;
            }
            z80 z80Var = z80.a;
            if (j > 0) {
                str = "(работала " + (jElapsedRealtime - j) + " мс).";
            } else {
                str = "(стояла в очереди " + (jElapsedRealtime - this.P0) + " мс).";
            }
            z80.c("UI checkCurrentIp: прерываем зависший IP refresh и запускаем новый для живого туннеля ".concat(str));
        }
        this.L0 = 0L;
        this.P0 = jElapsedRealtime;
        this.D0.execute(new i90(this, this.I0.incrementAndGet(), i));
    }

    public final void H0(boolean z, String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        F0();
        W0(z);
        tf tfVar = this.T;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        tfVar.y();
        this.p0 = false;
        this.n0 = false;
        GlowPillButton glowPillButton = this.H;
        if (glowPillButton == null) {
            a40.H("btnConnect");
            throw null;
        }
        glowPillButton.setText("Отключить");
        x();
        X0();
        this.o0 = false;
        this.Z = "...";
        this.a0 = "...";
        this.e0 = "--";
        s90 s90Var = this.U0;
        s90Var.getClass();
        s90Var.a = "";
        s90Var.b = 0;
        s90 s90Var2 = this.V0;
        s90Var2.getClass();
        s90Var2.a = "";
        s90Var2.b = 0;
        if (!w()) {
            int color = Color.parseColor("#C99514");
            Color.parseColor("#F1C64A");
            B(str, color);
        }
        h1();
        O0();
        i1();
        y();
    }

    public final String I(Network network) {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class);
        if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) != null) {
            ArrayList arrayList = new ArrayList();
            if (networkCapabilities.hasTransport(4)) {
                arrayList.add("VPN");
            }
            if (networkCapabilities.hasTransport(0)) {
                arrayList.add("CELLULAR");
            }
            if (networkCapabilities.hasTransport(1)) {
                arrayList.add("WIFI");
            }
            if (networkCapabilities.hasCapability(16)) {
                arrayList.add("VALIDATED");
            }
            String strX0 = ig.x0(arrayList, ",", null, 62);
            if (!pw0.s0(strX0)) {
                return strX0;
            }
        }
        return "unknown";
    }

    public final void I0() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        F0();
        this.q0 = q90.d;
        BackdropRevealImageView backdropRevealImageView = this.O;
        if (backdropRevealImageView == null) {
            a40.H("ivBackgroundArt");
            throw null;
        }
        backdropRevealImageView.animate().cancel();
        TronRingsView tronRingsView = this.R;
        if (tronRingsView == null) {
            a40.H("tronBackdrop");
            throw null;
        }
        tronRingsView.animate().cancel();
        if (j0().equals("image")) {
            R();
            Q();
            BackdropRevealImageView backdropRevealImageView2 = this.O;
            if (backdropRevealImageView2 == null) {
                a40.H("ivBackgroundArt");
                throw null;
            }
            backdropRevealImageView2.setVisibility(0);
        } else {
            BackdropRevealImageView backdropRevealImageView3 = this.O;
            if (backdropRevealImageView3 == null) {
                a40.H("ivBackgroundArt");
                throw null;
            }
            backdropRevealImageView3.setVisibility(8);
            BackdropRevealImageView backdropRevealImageView4 = this.O;
            if (backdropRevealImageView4 == null) {
                a40.H("ivBackgroundArt");
                throw null;
            }
            backdropRevealImageView4.setAlpha(0.0f);
            BackdropRevealImageView backdropRevealImageView5 = this.O;
            if (backdropRevealImageView5 == null) {
                a40.H("ivBackgroundArt");
                throw null;
            }
            backdropRevealImageView5.setRevealProgress(0.0f);
            b1();
        }
        this.I0.incrementAndGet();
        this.H0.set(false);
        this.L0 = 0L;
        this.P0 = 0L;
        this.K0.incrementAndGet();
        this.J0.set(false);
        this.Q0 = 0L;
        this.p0 = false;
        this.n0 = false;
        X0();
        this.o0 = false;
        this.S0 = 0L;
        tf tfVar = this.T;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        tfVar.y();
        tf tfVar2 = this.T;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        rp rpVarL0 = tfVar2.l0();
        if (rpVarL0 == null || (pw0.s0(rpVarL0.a) && pw0.s0(rpVarL0.b) && pw0.s0(rpVarL0.c))) {
            this.Z = "...";
            this.a0 = "...";
            this.e0 = "--";
        } else {
            String str = rpVarL0.a;
            if (pw0.s0(str)) {
                str = "...";
            }
            this.Z = str;
            String str2 = rpVarL0.b;
            this.a0 = pw0.s0(str2) ? "..." : str2;
            String str3 = rpVarL0.c;
            this.e0 = pw0.s0(str3) ? "--" : str3;
        }
        s90 s90Var = this.U0;
        s90Var.getClass();
        s90Var.a = "";
        this.U0.b = 0;
        s90 s90Var2 = this.V0;
        s90Var2.getClass();
        s90Var2.a = "";
        this.V0.b = 0;
        if (!U()) {
            this.g0 = 0;
            this.h0 = 0;
            N0();
        }
        this.r0 = 0L;
        int color = Color.parseColor("#FF4444");
        Color.parseColor("#FF4444");
        B("Не подключено", color);
        h1();
        GlowPillButton glowPillButton = this.H;
        if (glowPillButton == null) {
            a40.H("btnConnect");
            throw null;
        }
        glowPillButton.setText("Подключить");
        x();
        O0();
        i1();
        y();
    }

    public final void J0(String str) {
        if (str.equals("pending-proof-enter") || V()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.S0;
        long j2 = j > 0 ? jElapsedRealtime - j : Long.MAX_VALUE;
        if (!str.equals("foreground-resume") || !c0() || 0 > j2 || j2 >= 10001) {
            boolean zY = Y();
            boolean z = N() != null;
            if (zY || z) {
                if ((O().equals("CONNECTED") || c0()) && jElapsedRealtime - this.t0 >= 5000) {
                    this.t0 = jElapsedRealtime;
                    try {
                        Intent intent = new Intent(this, (Class<?>) PortalVpnService.class);
                        intent.setAction("FORCE_HEALTH_RECHECK");
                        intent.putExtra("force_health_recheck_reason", str);
                        ym.K(this, intent);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public final r90 K(Network network, String str) {
        String str2;
        if (network != null) {
            tf tfVar = this.T;
            if (tfVar == null) {
                a40.H("clientData");
                throw null;
            }
            String strF1 = tfVar.f1();
            if (pw0.s0(strF1)) {
                strF1 = str;
            }
            if (!a40.a(strF1, this.b0)) {
                z80 z80Var = z80.a;
                z80.c("UI checkCurrentIp: трасса не дошла, но транспорт сменился (" + this.b0 + " -> " + strF1 + ") — прошлое наблюдение не подставляем.");
                return null;
            }
            tf tfVar2 = this.T;
            if (tfVar2 == null) {
                a40.H("clientData");
                throw null;
            }
            v11 v11VarV1 = tfVar2.v1();
            if (v11VarV1 != null) {
                String str3 = v11VarV1.c;
                String str4 = v11VarV1.b;
                String str5 = v11VarV1.a;
                if ((!pw0.s0(str5) || !pw0.s0(str4) || !pw0.s0(str3)) && xw0.d0(pw0.L0(v11VarV1.d).toString(), pw0.L0(str).toString())) {
                    z80 z80Var2 = z80.a;
                    z80.c("UI checkCurrentIp: трасса не дошла, показываем прошлый снимок туннеля — не свежее измерение.");
                    tf tfVar3 = this.T;
                    if (tfVar3 != null) {
                        return new r90(str5, str4, str3, tfVar3.u0().b, false);
                    }
                    a40.H("clientData");
                    throw null;
                }
            }
            tf tfVar4 = this.T;
            if (tfVar4 == null) {
                a40.H("clientData");
                throw null;
            }
            ef efVarU0 = tfVar4.u0();
            String string = pw0.L0(efVarU0.c).toString();
            String string2 = pw0.L0(efVarU0.a).toString();
            if (!pw0.s0(string) || !pw0.s0(string2)) {
                z80 z80Var3 = z80.a;
                z80.c("UI checkCurrentIp: трасса не дошла, показываем прошлое наблюдение — не свежее измерение.");
                int i = 0;
                for (int i2 = 0; i2 < string.length(); i2++) {
                    if (string.charAt(i2) == '.') {
                        i++;
                    }
                }
                String str6 = "";
                if (i != 3 || pw0.m0(string, ':')) {
                    str2 = "";
                } else {
                    str2 = "";
                    str6 = string;
                }
                return new r90(str6, pw0.m0(string, ':') ? string : str2, string2, efVarU0.b, false);
            }
        }
        return null;
    }

    public final void K0(String str) {
        try {
            Intent intent = new Intent("com.kiberportal.lite.VPN_STATE");
            intent.putExtra("state", str);
            intent.putExtra("tile_refresh_only", true);
            sendBroadcast(intent);
        } catch (Throwable unused) {
        }
        try {
            TileService.requestListeningState(this, new ComponentName(this, (Class<?>) PortalTileService.class));
        } catch (Throwable unused2) {
        }
    }

    public final r90 L(Network network) {
        t90 t90Var;
        Future futurePoll;
        Object rq0Var;
        List list = xu.a;
        ArrayList arrayList = new ArrayList(kg.h0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new wz(this, network, (String) it.next()));
        }
        Object value = this.G0.getValue();
        value.getClass();
        ExecutorCompletionService executorCompletionService = new ExecutorCompletionService((ExecutorService) value);
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            if (i2 < 0) {
                jg.g0();
                throw null;
            }
            executorCompletionService.submit(new x20(i2, (ry) obj));
            i2 = i4;
        }
        t90[] t90VarArr = new t90[arrayList.size()];
        long jElapsedRealtime = SystemClock.elapsedRealtime() + 6000;
        int size2 = arrayList.size();
        long jElapsedRealtime2 = 0;
        while (size2 > 0) {
            long jMin = (jElapsedRealtime2 == 0 ? jElapsedRealtime : Math.min(jElapsedRealtime2, jElapsedRealtime)) - SystemClock.elapsedRealtime();
            if (jMin <= 0 || (futurePoll = executorCompletionService.poll(jMin, TimeUnit.MILLISECONDS)) == null) {
                break;
            }
            int i5 = size2 - 1;
            try {
                rq0Var = (ug0) futurePoll.get();
            } catch (Throwable th) {
                rq0Var = new rq0(th);
            }
            if (rq0Var instanceof rq0) {
                rq0Var = null;
            }
            ug0 ug0Var = (ug0) rq0Var;
            if (ug0Var != null) {
                int iIntValue = ((Number) ug0Var.d).intValue();
                t90 t90Var2 = (t90) ug0Var.e;
                if (t90Var2 != null) {
                    t90VarArr[iIntValue] = t90Var2;
                    if (iIntValue == 0) {
                        break;
                    }
                    if (jElapsedRealtime2 == 0) {
                        jElapsedRealtime2 = SystemClock.elapsedRealtime() + 2500;
                    }
                } else {
                    continue;
                }
            }
            size2 = i5;
        }
        List listA0 = o8.a0(t90VarArr);
        Iterator it2 = listA0.iterator();
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            }
            if (((t90) it2.next()) != null) {
                break;
            }
            i++;
        }
        if (i >= 0 && (t90Var = (t90) listA0.get(i)) != null) {
            String str = t90Var.a;
            if (i > 0) {
                z80 z80Var = z80.a;
                c40.q(new StringBuilder("UI checkCurrentIp: основной источник адреса молчит, ответ взят у запасного ("), (String) xu.a.get(i), ").");
            }
            if (!pw0.s0(str)) {
                boolean zA = xu.a(str);
                return new r90(zA ? str : "", zA ? "" : str, t90Var.b, "", true);
            }
        }
        return null;
    }

    public final void L0() {
        try {
            Intent intent = new Intent(this, (Class<?>) PortalVpnService.class);
            intent.setAction("CONFIRM_STOP_CLEANUP");
            ym.K(this, intent);
        } catch (Exception unused) {
        }
    }

    public final r90 M() {
        t90 t90Var;
        wu wuVarC;
        Proxy.Type type = Proxy.Type.HTTP;
        Object obj = dg0.a;
        Proxy proxy = new Proxy(type, dg0.s(this));
        Iterator it = xu.a.iterator();
        while (true) {
            if (!it.hasNext()) {
                t90Var = null;
                break;
            }
            String str = (String) it.next();
            String strV0 = v0(proxy, str, 4000);
            t90Var = (strV0 == null || (wuVarC = xu.c(str, strV0)) == null) ? null : new t90(wuVarC.a, wuVarC.c);
            if (t90Var != null) {
                break;
            }
        }
        if (t90Var == null) {
            return null;
        }
        String str2 = t90Var.a;
        boolean zA = xu.a(str2);
        return new r90(zA ? str2 : "", zA ? "" : str2, t90Var.b, "", true);
    }

    public final void M0() {
        if (this.Y0 != null) {
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class);
        Network networkN = N();
        this.X0 = networkN;
        if (networkN != null) {
            Log.i("PortalWARP", "VPN Network Reused: " + networkN + " (" + I(networkN) + ')');
        }
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(4).removeCapability(15).build();
        j30 j30Var = new j30(1, this);
        this.Y0 = j30Var;
        if (connectivityManager != null) {
            connectivityManager.registerNetworkCallback(networkRequestBuild, j30Var);
        }
    }

    public final Network N() {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class);
        if (connectivityManager == null) {
            return null;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null && networkCapabilities.hasTransport(4) && e0(activeNetwork)) {
            return activeNetwork;
        }
        Network[] allNetworks = connectivityManager.getAllNetworks();
        allNetworks.getClass();
        ArrayList arrayList = new ArrayList();
        for (Network network : allNetworks) {
            NetworkCapabilities networkCapabilities2 = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities2 != null && networkCapabilities2.hasTransport(4)) {
                arrayList.add(network);
            }
        }
        Network network2 = (Network) ig.z0(arrayList, new e9(22, new of(connectivityManager, 9, this)));
        if (network2 == null || !e0(network2)) {
            return null;
        }
        return network2;
    }

    public final void N0() {
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = 0;
        this.l0 = 0L;
    }

    public final String O() {
        tf tfVar = this.T;
        if (tfVar != null) {
            return tfVar.d1();
        }
        a40.H("clientData");
        throw null;
    }

    public final void O0() {
        LatencyGraphView latencyGraphView = this.N;
        if (latencyGraphView == null) {
            return;
        }
        this.R0 = 0L;
        this.T0 = -1;
        if (latencyGraphView == null) {
            a40.H("latencyGraph");
            throw null;
        }
        latencyGraphView.f = 0;
        latencyGraphView.invalidate();
        TextView textView = (TextView) findViewById(R.id.tv_internet_label);
        textView.setText("—");
        textView.setTextColor(Color.parseColor("#4A7A68"));
    }

    public final boolean P() {
        if (this.o0 || this.T0 >= 0) {
            return true;
        }
        if (a40.a(this.U, "CONNECTED")) {
            tf tfVar = this.T;
            if (tfVar == null) {
                a40.H("clientData");
                throw null;
            }
            if (tfVar.d1().equals("CONNECTED")) {
                Network networkN = N();
                if (networkN == null ? false : e0(networkN)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String P0(Network network) throws JSONException, IOException {
        String lowerCase;
        String str;
        String string;
        String strQ0 = Q0();
        if (strQ0 != null) {
            return strQ0;
        }
        tf tfVar = this.T;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        String string2 = pw0.L0(tfVar.s0()).toString();
        Locale locale = Locale.ROOT;
        String lowerCase2 = string2.toLowerCase(locale);
        lowerCase2.getClass();
        tf tfVar2 = this.T;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        pq0 pq0VarZ0 = tfVar2.Z0();
        String strS = S(network);
        if (!pw0.s0(strS)) {
            return strS;
        }
        if (pq0VarZ0 == null || (str = pq0VarZ0.a) == null || (string = pw0.L0(str).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(locale);
            lowerCase.getClass();
        }
        if (a40.a(lowerCase, "opera")) {
            String upperCase = pw0.L0(pq0VarZ0.b).toString().toUpperCase(locale);
            upperCase.getClass();
            if (pw0.s0(upperCase)) {
                tf tfVar3 = this.T;
                if (tfVar3 == null) {
                    a40.H("clientData");
                    throw null;
                }
                upperCase = tfVar3.R0();
            }
            return "OPERA-".concat(upperCase);
        }
        if (qs0.V("eu", "us").contains(lowerCase2)) {
            String upperCase2 = lowerCase2.toUpperCase(locale);
            upperCase2.getClass();
            return "OPERA-".concat(upperCase2);
        }
        if (network == null || !X(this)) {
            return S0(null);
        }
        tf tfVar4 = this.T;
        if (tfVar4 != null) {
            return "OPERA-".concat(tfVar4.R0());
        }
        a40.H("clientData");
        throw null;
    }

    public final void Q() {
        View view = this.Q;
        if (view == null) {
            return;
        }
        if (view == null) {
            a40.H("idleGlow");
            throw null;
        }
        view.clearAnimation();
        View view2 = this.Q;
        if (view2 == null) {
            a40.H("idleGlow");
            throw null;
        }
        view2.setVisibility(8);
        View view3 = this.Q;
        if (view3 != null) {
            view3.setAlpha(1.0f);
        } else {
            a40.H("idleGlow");
            throw null;
        }
    }

    public final String Q0() {
        tf tfVar = this.T;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        if (tfVar.e2()) {
            tf tfVar2 = this.T;
            if (tfVar2 == null) {
                a40.H("clientData");
                throw null;
            }
            String strU = tf.U(tfVar2.i4());
            if (!pw0.s0(strU) && !strU.equalsIgnoreCase("AUTO")) {
                return strU;
            }
        }
        return null;
    }

    public final void R() {
        PortalNetworkBackgroundView portalNetworkBackgroundView = this.P;
        if (portalNetworkBackgroundView == null) {
            a40.H("networkBackground");
            throw null;
        }
        portalNetworkBackgroundView.j = false;
        portalNetworkBackgroundView.removeCallbacks(portalNetworkBackgroundView.p);
        portalNetworkBackgroundView.k = 0L;
        PortalNetworkBackgroundView portalNetworkBackgroundView2 = this.P;
        if (portalNetworkBackgroundView2 == null) {
            a40.H("networkBackground");
            throw null;
        }
        portalNetworkBackgroundView2.setVisibility(8);
        PortalNetworkBackgroundView portalNetworkBackgroundView3 = this.P;
        if (portalNetworkBackgroundView3 != null) {
            portalNetworkBackgroundView3.setAlpha(0.0f);
        } else {
            a40.H("networkBackground");
            throw null;
        }
    }

    public final String R0() {
        String strQ0 = Q0();
        if (strQ0 != null) {
            return strQ0;
        }
        tf tfVar = this.T;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        String string = pw0.L0(tfVar.s0()).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string.toLowerCase(locale);
        lowerCase.getClass();
        tf tfVar2 = this.T;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        if (!tfVar2.n5()) {
            tf tfVar3 = this.T;
            if (tfVar3 == null) {
                a40.H("clientData");
                throw null;
            }
            if (tfVar3.i5()) {
                tf tfVar4 = this.T;
                if (tfVar4 != null) {
                    return "OPERA-".concat(tfVar4.R0());
                }
                a40.H("clientData");
                throw null;
            }
        }
        if (!lowerCase.equals("eu") && !lowerCase.equals("us")) {
            return lowerCase.equals("vless") ? "VLESS" : (!W(this.f0) || lowerCase.equals("ru") || lowerCase.equals("auto") || lowerCase.equals("masque")) ? "WARP" : this.f0;
        }
        String upperCase = lowerCase.toUpperCase(locale);
        upperCase.getClass();
        return "OPERA-".concat(upperCase);
    }

    public final String S(Network network) {
        if (network == null) {
            return "";
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class);
        NetworkCapabilities networkCapabilities = connectivityManager != null ? connectivityManager.getNetworkCapabilities(network) : null;
        if (e0(network)) {
            String strQ0 = Q0();
            if (strQ0 != null) {
                return strQ0;
            }
            tf tfVar = this.T;
            if (tfVar == null) {
                a40.H("clientData");
                throw null;
            }
            String strC1 = tfVar.c1();
            if (pw0.s0(strC1)) {
                tf tfVar2 = this.T;
                if (tfVar2 == null) {
                    a40.H("clientData");
                    throw null;
                }
                strC1 = tfVar2.c1();
            }
            if (W(strC1)) {
                return strC1;
            }
            String upperCase = pw0.L0(strC1).toString().toUpperCase(Locale.ROOT);
            upperCase.getClass();
            if (!xw0.j0(upperCase, "WARP", false) && (pw0.l0(J(networkCapabilities), "PortalCONNECT", true) || X(this))) {
                tf tfVar3 = this.T;
                if (tfVar3 != null) {
                    return "OPERA-".concat(tfVar3.R0());
                }
                a40.H("clientData");
                throw null;
            }
        } else {
            String strJ = J(networkCapabilities);
            if (pw0.l0(strJ, "PortalCONNECT", true)) {
                tf tfVar4 = this.T;
                if (tfVar4 != null) {
                    return "OPERA-".concat(tfVar4.R0());
                }
                a40.H("clientData");
                throw null;
            }
            if (!pw0.l0(strJ, "PortalWARP", true)) {
                return "";
            }
        }
        return "WARP";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r18v6 */
    public final String S0(String str) throws JSONException, IOException {
        String strConcat;
        String strConcat2;
        ?? r18;
        Object next;
        Object next2;
        String strQ0 = Q0();
        if (strQ0 != null) {
            return strQ0;
        }
        String string = str != null ? pw0.L0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        tf tfVar = this.T;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        String string2 = pw0.L0(tfVar.s0()).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        lowerCase.getClass();
        tf tfVar2 = this.T;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        pq0 pq0VarZ0 = tfVar2.Z0();
        if (pq0VarZ0 != null) {
            String lowerCase2 = pw0.L0(pq0VarZ0.a).toString().toLowerCase(locale);
            lowerCase2.getClass();
            if (lowerCase2.equals("opera")) {
                String upperCase = pw0.L0(pq0VarZ0.b).toString().toUpperCase(locale);
                upperCase.getClass();
                if (pw0.s0(upperCase)) {
                    tf tfVar3 = this.T;
                    if (tfVar3 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    upperCase = tfVar3.R0();
                }
                strConcat = "OPERA-".concat(upperCase);
            } else {
                strConcat = lowerCase2.equals("warp") ? "WARP" : "";
            }
        } else {
            strConcat = null;
        }
        if (strConcat == null) {
            strConcat = "";
        }
        tf tfVar4 = this.T;
        if (tfVar4 == null) {
            a40.H("clientData");
            throw null;
        }
        if (tfVar4.n5()) {
            strConcat2 = "";
        } else {
            tf tfVar5 = this.T;
            if (tfVar5 == null) {
                a40.H("clientData");
                throw null;
            }
            strConcat2 = "OPERA-".concat(tfVar5.R0());
        }
        Network networkN = N();
        String strS = S(networkN);
        tf tfVar6 = this.T;
        if (tfVar6 == null) {
            a40.H("clientData");
            throw null;
        }
        String string3 = pw0.L0(tfVar6.c1()).toString();
        String strO = O();
        boolean z = c0() || strO.equals("CONNECTED") || strO.equals("CONNECTING");
        if (networkN != null) {
            r18 = 0;
            if (qs0.V("eu", "us").contains(lowerCase)) {
                if (!W(strConcat)) {
                    strConcat = null;
                }
                String str2 = strConcat == null ? "" : strConcat;
                String str3 = this.f0;
                if (!W(str3)) {
                    str3 = null;
                }
                String str4 = str3 == null ? "" : str3;
                if (!W(string3)) {
                    string3 = null;
                }
                String str5 = string3 == null ? "" : string3;
                if (!W(string)) {
                    string = null;
                }
                String str6 = string != null ? string : "";
                String upperCase2 = lowerCase.toUpperCase(locale);
                upperCase2.getClass();
                Iterator it = jg.c0(str2, strConcat2, str4, str5, str6, "OPERA-".concat(upperCase2)).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                    if (!pw0.s0((String) next2)) {
                        break;
                    }
                }
                String str7 = (String) next2;
                return str7 == null ? "OPERA" : str7;
            }
        } else {
            r18 = 0;
        }
        if (networkN == null || !pw0.s0(strS) || !X(this)) {
            if (!z || pw0.s0(strS)) {
                if (!z || pw0.s0(strConcat) || !W(strConcat)) {
                    if (!z || pw0.s0(string3)) {
                        if (!z || pw0.s0(strConcat2)) {
                            if (!pw0.s0(string)) {
                                return string;
                            }
                            if (pw0.s0(strS)) {
                                if (pw0.s0(strConcat)) {
                                    if (pw0.s0(string3)) {
                                        if (pw0.s0(strConcat2)) {
                                            return !pw0.s0(this.f0) ? this.f0 : "WARP";
                                        }
                                    }
                                }
                            }
                        }
                        return strConcat2;
                    }
                    return string3;
                }
                return strConcat;
            }
            return strS;
        }
        if (!W(strConcat)) {
            strConcat = r18;
        }
        String str8 = strConcat == null ? "" : strConcat;
        String str9 = this.f0;
        if (!W(str9)) {
            str9 = r18;
        }
        if (str9 == null) {
            str9 = "";
        }
        if (!W(string3)) {
            string3 = r18;
        }
        String str10 = string3 == null ? "" : string3;
        if (!W(string)) {
            string = r18;
        }
        String str11 = string == null ? "" : string;
        tf tfVar7 = this.T;
        if (tfVar7 == null) {
            a40.H("clientData");
            throw r18;
        }
        Iterator it2 = jg.c0(str8, str9, str10, str11, strConcat2, "OPERA-".concat(tfVar7.R0()), "OPERA").iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = r18;
                break;
            }
            next = it2.next();
            if (!pw0.s0((String) next)) {
                break;
            }
        }
        String str12 = (String) next;
        return str12 == null ? "OPERA" : str12;
    }

    public final void T0() {
        tf tfVar = this.T;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        v11 v11VarV1 = tfVar.v1();
        if (v11VarV1 == null) {
            return;
        }
        String str = v11VarV1.c;
        String str2 = v11VarV1.b;
        String str3 = v11VarV1.a;
        if (pw0.s0(str3) && pw0.s0(str2) && pw0.s0(str)) {
            return;
        }
        this.Z = pw0.s0(str3) ? this.Z : str3;
        this.a0 = pw0.s0(str2) ? this.a0 : str2;
        if (pw0.s0(str)) {
            str = this.e0;
        }
        this.e0 = str;
        this.f0 = S0(v11VarV1.d);
        this.o0 = (pw0.s0(str3) && pw0.s0(str2)) ? false : true;
    }

    public final boolean U() {
        return SystemClock.elapsedRealtime() < this.l0 && this.h0 > 0 && this.g0 > 0;
    }

    public final void U0() {
        tf tfVar = this.T;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        rp rpVarL0 = tfVar.l0();
        if (rpVarL0 == null) {
            return;
        }
        String str = rpVarL0.c;
        String str2 = rpVarL0.b;
        String str3 = rpVarL0.a;
        if (pw0.s0(str3) && pw0.s0(str2) && pw0.s0(str)) {
            return;
        }
        if (pw0.s0(str3)) {
            str3 = "...";
        }
        this.Z = str3;
        if (pw0.s0(str2)) {
            str2 = "...";
        }
        this.a0 = str2;
        if (pw0.s0(str)) {
            str = "--";
        }
        this.e0 = str;
    }

    public final boolean V() {
        return SystemClock.elapsedRealtime() < this.s0;
    }

    public final void V0() {
        this.q0 = q90.f;
        BackdropRevealImageView backdropRevealImageView = this.O;
        if (backdropRevealImageView == null) {
            a40.H("ivBackgroundArt");
            throw null;
        }
        backdropRevealImageView.animate().cancel();
        TronRingsView tronRingsView = this.R;
        if (tronRingsView == null) {
            a40.H("tronBackdrop");
            throw null;
        }
        tronRingsView.animate().cancel();
        TronRingsView tronRingsView2 = this.R;
        if (tronRingsView2 == null) {
            a40.H("tronBackdrop");
            throw null;
        }
        tronRingsView2.setVisibility(8);
        TronRingsView tronRingsView3 = this.R;
        if (tronRingsView3 == null) {
            a40.H("tronBackdrop");
            throw null;
        }
        tronRingsView3.setAlpha(0.0f);
        TronRingsView tronRingsView4 = this.R;
        if (tronRingsView4 == null) {
            a40.H("tronBackdrop");
            throw null;
        }
        TronRingsView.b(tronRingsView4);
        if (!j0().equals("image")) {
            BackdropRevealImageView backdropRevealImageView2 = this.O;
            if (backdropRevealImageView2 == null) {
                a40.H("ivBackgroundArt");
                throw null;
            }
            backdropRevealImageView2.setVisibility(8);
            BackdropRevealImageView backdropRevealImageView3 = this.O;
            if (backdropRevealImageView3 == null) {
                a40.H("ivBackgroundArt");
                throw null;
            }
            backdropRevealImageView3.setAlpha(0.0f);
            BackdropRevealImageView backdropRevealImageView4 = this.O;
            if (backdropRevealImageView4 == null) {
                a40.H("ivBackgroundArt");
                throw null;
            }
            backdropRevealImageView4.setRevealProgress(0.0f);
            Q();
            c1();
            return;
        }
        Q();
        R();
        BackdropRevealImageView backdropRevealImageView5 = this.O;
        if (backdropRevealImageView5 == null) {
            a40.H("ivBackgroundArt");
            throw null;
        }
        if (backdropRevealImageView5.getDrawable() == null) {
            g0();
        }
        BackdropRevealImageView backdropRevealImageView6 = this.O;
        if (backdropRevealImageView6 == null) {
            a40.H("ivBackgroundArt");
            throw null;
        }
        backdropRevealImageView6.setVisibility(0);
        BackdropRevealImageView backdropRevealImageView7 = this.O;
        if (backdropRevealImageView7 == null) {
            a40.H("ivBackgroundArt");
            throw null;
        }
        backdropRevealImageView7.setAlpha(1.0f);
        BackdropRevealImageView backdropRevealImageView8 = this.O;
        if (backdropRevealImageView8 != null) {
            backdropRevealImageView8.setRevealProgress(1.0f);
        } else {
            a40.H("ivBackgroundArt");
            throw null;
        }
    }

    public final void W0(boolean z) {
        q90 q90Var = q90.e;
        if (z || this.q0 != q90Var) {
            this.q0 = q90Var;
            BackdropRevealImageView backdropRevealImageView = this.O;
            if (backdropRevealImageView == null) {
                a40.H("ivBackgroundArt");
                throw null;
            }
            backdropRevealImageView.animate().cancel();
            TronRingsView tronRingsView = this.R;
            if (tronRingsView == null) {
                a40.H("tronBackdrop");
                throw null;
            }
            tronRingsView.animate().cancel();
            TronRingsView tronRingsView2 = this.R;
            if (tronRingsView2 == null) {
                a40.H("tronBackdrop");
                throw null;
            }
            tronRingsView2.setVisibility(8);
            TronRingsView tronRingsView3 = this.R;
            if (tronRingsView3 == null) {
                a40.H("tronBackdrop");
                throw null;
            }
            tronRingsView3.setAlpha(0.0f);
            TronRingsView tronRingsView4 = this.R;
            if (tronRingsView4 == null) {
                a40.H("tronBackdrop");
                throw null;
            }
            TronRingsView.b(tronRingsView4);
            if (j0().equals("image")) {
                Q();
                R();
                BackdropRevealImageView backdropRevealImageView2 = this.O;
                if (backdropRevealImageView2 == null) {
                    a40.H("ivBackgroundArt");
                    throw null;
                }
                if (backdropRevealImageView2.getDrawable() == null) {
                    g0();
                }
                BackdropRevealImageView backdropRevealImageView3 = this.O;
                if (backdropRevealImageView3 != null) {
                    backdropRevealImageView3.setVisibility(0);
                    return;
                } else {
                    a40.H("ivBackgroundArt");
                    throw null;
                }
            }
            BackdropRevealImageView backdropRevealImageView4 = this.O;
            if (backdropRevealImageView4 == null) {
                a40.H("ivBackgroundArt");
                throw null;
            }
            backdropRevealImageView4.setVisibility(8);
            BackdropRevealImageView backdropRevealImageView5 = this.O;
            if (backdropRevealImageView5 == null) {
                a40.H("ivBackgroundArt");
                throw null;
            }
            backdropRevealImageView5.setAlpha(0.0f);
            BackdropRevealImageView backdropRevealImageView6 = this.O;
            if (backdropRevealImageView6 == null) {
                a40.H("ivBackgroundArt");
                throw null;
            }
            backdropRevealImageView6.setRevealProgress(0.0f);
            Q();
            c1();
        }
    }

    public final void X0() {
        GlowPillButton glowPillButton = this.I;
        if (glowPillButton != null) {
            glowPillButton.setVisibility(8);
        }
        TextView textView = this.F1;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public final boolean Y() {
        List<ActivityManager.RunningServiceInfo> runningServices;
        ActivityManager activityManager = (ActivityManager) getSystemService(ActivityManager.class);
        if (activityManager == null || (runningServices = activityManager.getRunningServices(Integer.MAX_VALUE)) == null) {
            runningServices = au.d;
        }
        if (runningServices.isEmpty()) {
            return false;
        }
        Iterator<T> it = runningServices.iterator();
        while (it.hasNext()) {
            ComponentName componentName = ((ActivityManager.RunningServiceInfo) it.next()).service;
            if (a40.a(componentName != null ? componentName.getClassName() : null, PortalVpnService.class.getName())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Y0() {
        /*
            r10 = this;
            android.net.Network r0 = r10.N()
            r1 = 0
            if (r0 == 0) goto L9
            goto Lb8
        L9:
            tf r0 = r10.T
            r2 = 0
            java.lang.String r3 = "clientData"
            if (r0 == 0) goto Lbd
            long r4 = r0.e1()
            long r6 = java.lang.System.currentTimeMillis()
            long r6 = r6 - r4
            r4 = 0
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 >= 0) goto L20
            r6 = r4
        L20:
            boolean r0 = r10.Y()
            tf r4 = r10.T
            if (r4 == 0) goto Lb9
            pq0 r4 = r4.Z0()
            r5 = 1
            if (r4 == 0) goto L31
            r4 = r5
            goto L32
        L31:
            r4 = r1
        L32:
            boolean r8 = r10.Z0
            if (r8 != 0) goto L57
            if (r0 != 0) goto L57
            tf r8 = r10.T
            if (r8 == 0) goto L53
            boolean r8 = r8.s2()
            if (r8 != 0) goto L51
            tf r8 = r10.T
            if (r8 == 0) goto L4d
            boolean r8 = r8.r2()
            if (r8 == 0) goto L57
            goto L51
        L4d:
            defpackage.a40.H(r3)
            throw r2
        L51:
            r8 = r5
            goto L58
        L53:
            defpackage.a40.H(r3)
            throw r2
        L57:
            r8 = r1
        L58:
            boolean r9 = r10.Z0
            if (r9 != 0) goto L7b
            tf r9 = r10.T
            if (r9 == 0) goto L77
            boolean r9 = r9.s2()
            if (r9 != 0) goto L7b
            tf r9 = r10.T
            if (r9 == 0) goto L73
            boolean r2 = r9.r2()
            if (r2 == 0) goto L71
            goto L7b
        L71:
            r2 = r1
            goto L7c
        L73:
            defpackage.a40.H(r3)
            throw r2
        L77:
            defpackage.a40.H(r3)
            throw r2
        L7b:
            r2 = r5
        L7c:
            if (r0 != 0) goto L83
            boolean r3 = r10.Z0
            if (r3 != 0) goto L83
            goto Lb7
        L83:
            if (r8 == 0) goto L8c
            r2 = 1500(0x5dc, double:7.41E-321)
            int r10 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r10 < 0) goto Lb8
            goto Lb7
        L8c:
            if (r2 == 0) goto L96
            r2 = 120000(0x1d4c0, double:5.9288E-319)
            int r10 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r10 < 0) goto Lb8
            goto Lb7
        L96:
            if (r0 != 0) goto L9f
            if (r4 != 0) goto L9f
            boolean r10 = r10.Z0
            if (r10 != 0) goto L9f
            goto Lb7
        L9f:
            if (r0 != 0) goto La8
            r2 = 12000(0x2ee0, double:5.929E-320)
            int r10 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r10 < 0) goto La8
            goto Lb7
        La8:
            if (r0 != 0) goto Lb1
            r2 = 3000(0xbb8, double:1.482E-320)
            int r10 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r10 < 0) goto Lb8
            goto Lb7
        Lb1:
            r2 = 20000(0x4e20, double:9.8813E-320)
            int r10 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r10 < 0) goto Lb8
        Lb7:
            return r5
        Lb8:
            return r1
        Lb9:
            defpackage.a40.H(r3)
            throw r2
        Lbd:
            defpackage.a40.H(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.MainActivity.Y0():boolean");
    }

    public final boolean Z() {
        tf tfVar = this.T;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        if (!tfVar.d1().equals("STOPPED")) {
            return false;
        }
        tf tfVar2 = this.T;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        long jE1 = tfVar2.e1();
        if (jE1 <= 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - jE1;
        return (jCurrentTimeMillis >= 0 ? jCurrentTimeMillis : 0L) <= 8000;
    }

    public final boolean Z0(String str) {
        Network networkN;
        if (!str.equals("CONNECTING") || this.Z0) {
            return false;
        }
        tf tfVar = this.T;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        if (tfVar.s2()) {
            return false;
        }
        tf tfVar2 = this.T;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        if (tfVar2.r2() || Y() || (networkN = N()) == null) {
            return false;
        }
        return e0(networkN);
    }

    public final boolean a0() {
        tf tfVar = this.T;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        if (tfVar.o2()) {
            return true;
        }
        tf tfVar2 = this.T;
        if (tfVar2 != null) {
            return tfVar2.H3().optBoolean("registering", false);
        }
        a40.H("clientData");
        throw null;
    }

    public final boolean a1() {
        if (f0() || this.Z0 || a0() || c0()) {
            return true;
        }
        tf tfVar = this.T;
        if (tfVar != null) {
            return !tfVar.d1().equals("STOPPED");
        }
        a40.H("clientData");
        throw null;
    }

    public final boolean b0(int i) {
        return this.Z0 && this.b1.get() == i;
    }

    public final void b1() {
        TronRingsView tronRingsView = this.R;
        if (tronRingsView == null) {
            a40.H("tronBackdrop");
            throw null;
        }
        tronRingsView.setVisibility(8);
        TronRingsView tronRingsView2 = this.R;
        if (tronRingsView2 == null) {
            a40.H("tronBackdrop");
            throw null;
        }
        tronRingsView2.setAlpha(0.0f);
        TronRingsView tronRingsView3 = this.R;
        if (tronRingsView3 == null) {
            a40.H("tronBackdrop");
            throw null;
        }
        TronRingsView.b(tronRingsView3);
        if (j0().equals("image")) {
            R();
            Q();
        } else {
            Q();
            c1();
        }
    }

    public final boolean c0() {
        return a40.a(this.U, "CONNECTED");
    }

    public final void c1() {
        PortalNetworkBackgroundView portalNetworkBackgroundView = this.P;
        if (portalNetworkBackgroundView == null) {
            a40.H("networkBackground");
            throw null;
        }
        portalNetworkBackgroundView.setVisibility(0);
        PortalNetworkBackgroundView portalNetworkBackgroundView2 = this.P;
        if (portalNetworkBackgroundView2 == null) {
            a40.H("networkBackground");
            throw null;
        }
        portalNetworkBackgroundView2.setAlpha(1.0f);
        PortalNetworkBackgroundView portalNetworkBackgroundView3 = this.P;
        if (portalNetworkBackgroundView3 == null) {
            a40.H("networkBackground");
            throw null;
        }
        if (portalNetworkBackgroundView3.d) {
            portalNetworkBackgroundView3.k = 0L;
            portalNetworkBackgroundView3.b();
        }
    }

    public final String d1(String str, String str2, s90 s90Var) {
        String string = pw0.L0(str).toString();
        String string2 = pw0.L0(str2).toString();
        if (pw0.s0(string)) {
            s90Var.getClass();
            s90Var.a = "";
            s90Var.b = 0;
            if (pw0.s0(string2) || string2.equals("...")) {
                string2 = null;
            }
            return string2 == null ? "—" : string2;
        }
        if (pw0.s0(string2) || string2.equals("...") || string2.equals("—")) {
            s90Var.getClass();
            s90Var.a = "";
            s90Var.b = 0;
            return string;
        }
        if (string.equals(string2)) {
            s90Var.getClass();
            s90Var.a = "";
            s90Var.b = 0;
            return string2;
        }
        if (a40.a(s90Var.a, string)) {
            s90Var.b++;
        } else {
            s90Var.a = string;
            s90Var.b = 1;
        }
        if (s90Var.b < ((!c0() || SystemClock.elapsedRealtime() - this.S0 >= 12000) ? 2 : 3)) {
            return string2;
        }
        s90Var.a = "";
        s90Var.b = 0;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e0(android.net.Network r11) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.MainActivity.e0(android.net.Network):boolean");
    }

    public final void e1() throws IllegalAccessException, JSONException, IOException, IllegalArgumentException, InvocationTargetException {
        t70 t70VarE = u70.a.e(this);
        boolean z = false;
        if (t70VarE.m) {
            C0();
            String strB = t70VarE.b();
            if (pw0.s0(strB)) {
                strB = "Технические работы. Подключение временно недоступно.";
            }
            Toast.makeText(this, strB, 0).show();
            return;
        }
        this.f0 = R0();
        int iC = C();
        h0(900L);
        Integer numValueOf = Integer.valueOf(iC);
        if (N() != null && !this.Z0 && O().equals("STOPPED")) {
            z = true;
        }
        Intent intentPrepare = VpnService.prepare(this);
        if (intentPrepare == null) {
            E0(numValueOf);
            return;
        }
        if (z) {
            z80 z80Var = z80.a;
            z80.c("Обнаружен другой активный VPN. Android попросит заменить его на Киберпортал.");
        }
        if (ym.C(this.m1, intentPrepare)) {
            return;
        }
        G();
        l0();
        I0();
        int color = Color.parseColor("#FF6B6B");
        Color.parseColor("#FF6B6B");
        B("НЕТ ОКНА VPN", color);
        GlowPillButton glowPillButton = this.H;
        if (glowPillButton == null) {
            a40.H("btnConnect");
            throw null;
        }
        glowPillButton.setText("Подключить");
        y();
        Toast.makeText(this, "Прошивка не показывает системное окно согласия на VPN. Обходной путь по ADB: appops set com.kiberportal.lite ACTIVATE_VPN allow", 1).show();
    }

    public final boolean f0() {
        D0();
        z71 z71Var = this.W;
        return z71Var != null && z71Var.a;
    }

    public final void f1(Intent intent) {
        this.u0 = new Intent(intent);
        ym.K(this, intent);
        this.x0 = true;
    }

    public final void g0() {
        Object rq0Var;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        if (i < 1) {
            i = 1;
        }
        int i2 = displayMetrics.heightPixels;
        if (i2 < 1) {
            i2 = 1;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inScaled = false;
        BitmapFactory.decodeResource(getResources(), R.drawable.background, options);
        s50 s50Var = this.z0;
        double d = (((Boolean) s50Var.getValue()).booleanValue() || Build.VERSION.SDK_INT <= 28) ? 1.0d : 1.35d;
        int i3 = options.outWidth;
        if (i3 < 1) {
            i3 = 1;
        }
        int i4 = options.outHeight;
        if (i4 < 1) {
            i4 = 1;
        }
        int i5 = (int) (i * d);
        if (i5 >= i) {
            i = i5;
        }
        int i6 = (int) (i2 * d);
        if (i6 >= i2) {
            i2 = i6;
        }
        int i7 = 1;
        while (true) {
            if (i3 / i7 <= i * 2 && i4 / i7 <= i2 * 2) {
                break;
            } else {
                i7 *= 2;
            }
        }
        if (i7 < 1) {
            i7 = 1;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inScaled = false;
        options2.inSampleSize = i7;
        Bitmap.Config config = (((Boolean) s50Var.getValue()).booleanValue() || Build.VERSION.SDK_INT <= 28) ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
        options2.inPreferredConfig = config;
        options2.inDither = config == Bitmap.Config.RGB_565;
        try {
            rq0Var = BitmapFactory.decodeResource(getResources(), R.drawable.background, options2);
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (rq0Var instanceof rq0) {
            rq0Var = null;
        }
        Bitmap bitmap = (Bitmap) rq0Var;
        BackdropRevealImageView backdropRevealImageView = this.O;
        if (bitmap == null) {
            if (backdropRevealImageView == null) {
                a40.H("ivBackgroundArt");
                throw null;
            }
            backdropRevealImageView.setImageDrawable(null);
            z80 z80Var = z80.a;
            z80.c("Не удалось загрузить фон безопасно. Оставляем однотонный фон.");
            return;
        }
        if (backdropRevealImageView == null) {
            a40.H("ivBackgroundArt");
            throw null;
        }
        backdropRevealImageView.setImageBitmap(bitmap);
        z80 z80Var2 = z80.a;
        z80.c("Фон загружен безопасно: " + bitmap.getWidth() + 'x' + bitmap.getHeight() + ", sampleSize=" + i7 + ", config=" + bitmap.getConfig());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g1(java.lang.String r5) {
        /*
            r4 = this;
            int r0 = r5.hashCode()
            switch(r0) {
                case -1081270014: goto L2c;
                case -500622102: goto L20;
                case -500621608: goto L14;
                case 112293647: goto L8;
                default: goto L7;
            }
        L7:
            goto L37
        L8:
            java.lang.String r0 = "vless"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L11
            goto L37
        L11:
            java.lang.String r0 = "VLESS"
            goto L38
        L14:
            java.lang.String r0 = "opera-us"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L1d
            goto L37
        L1d:
            java.lang.String r0 = "CONNECT US"
            goto L38
        L20:
            java.lang.String r0 = "opera-eu"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L29
            goto L37
        L29:
            java.lang.String r0 = "CONNECT EU"
            goto L38
        L2c:
            java.lang.String r0 = "masque"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L37
            java.lang.String r0 = "MASQUE"
            goto L38
        L37:
            r0 = r5
        L38:
            z80 r1 = defpackage.z80.a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "UI next-profile: ручной шаг цепочки — "
            r1.<init>(r2)
            r1.append(r0)
            r2 = 46
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            defpackage.z80.c(r1)
            java.lang.String r1 = "Пробуем "
            java.lang.String r0 = r1.concat(r0)
            r1 = 0
            android.widget.Toast r0 = android.widget.Toast.makeText(r4, r0, r1)
            r0.show()
            r4.g0 = r1
            r4.h0 = r1
            r4.i0 = r1
            r4.j0 = r1
            long r0 = android.os.SystemClock.elapsedRealtime()
            r2 = 25000(0x61a8, double:1.23516E-319)
            long r0 = r0 + r2
            r4.l0 = r0
            java.lang.String r0 = "CONNECTING"
            r4.k1(r0)
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.kiberportal.lite.PortalVpnService> r1 = com.kiberportal.lite.PortalVpnService.class
            r0.<init>(r4, r1)
            java.lang.String r1 = "REAPPLY_CURRENT_SESSION"
            r0.setAction(r1)
            r4.v(r0)
            java.lang.String r1 = "manual_transport_step"
            r0.putExtra(r1, r5)
            defpackage.ym.K(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.MainActivity.g1(java.lang.String):void");
    }

    public final void h0(long j) {
        this.m0 = Math.max(this.m0, SystemClock.elapsedRealtime() + j);
        y();
        Handler handler = this.d1;
        d90 d90Var = this.e1;
        handler.removeCallbacks(d90Var);
        handler.postDelayed(d90Var, j);
    }

    public final void h1() {
        int i;
        int i2;
        TextView textView = this.D;
        if (textView != null) {
            textView.setVisibility(8);
        }
        AtomicBoolean atomicBoolean = rm0.a;
        if (rm0.a.get()) {
            tf tfVar = this.T;
            if (tfVar == null) {
                a40.H("clientData");
                throw null;
            }
            if (tfVar.o2()) {
                String str = this.c0;
                if (pw0.s0(str)) {
                    Object obj = rm0.b.get();
                    obj.getClass();
                    str = (String) obj;
                }
                if (!pw0.s0(str)) {
                    TextView textView2 = this.D;
                    if (textView2 == null) {
                        a40.H("tvAttemptProgress");
                        throw null;
                    }
                    textView2.setVisibility(8);
                    C0();
                    B0();
                    return;
                }
            }
        }
        tf tfVar2 = this.T;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        String strF1 = tfVar2.f1();
        tf tfVar3 = this.T;
        if (tfVar3 == null) {
            a40.H("clientData");
            throw null;
        }
        String strC1 = tfVar3.c1();
        if (!strF1.equals(this.M0) || !strC1.equals(this.N0)) {
            this.M0 = strF1;
            this.N0 = strC1;
            N0();
            this.g0 = 0;
            this.h0 = 0;
            this.O0 = SystemClock.elapsedRealtime();
        }
        boolean z = SystemClock.elapsedRealtime() - this.O0 < 1500;
        z71 z71Var = this.W;
        if (z71Var != null && z71Var.a) {
            if (U()) {
                int i3 = this.g0;
                if (i3 > 0 && (i2 = this.h0) > 0) {
                    this.i0 = i3;
                    this.j0 = i2;
                }
            } else {
                z71 z71Var2 = this.W;
                int i4 = z71Var2 != null ? z71Var2.d : this.g0;
                int i5 = z71Var2 != null ? z71Var2.e : this.h0;
                if (i5 > 0 || i4 > 0) {
                    s(this, i4, i5);
                } else {
                    N0();
                }
            }
            int i6 = this.j0;
            if (i6 > 0) {
                int iM = ym.m(this.i0, 1, i6);
                TextView textView3 = this.D;
                if (textView3 == null) {
                    a40.H("tvAttemptProgress");
                    throw null;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(iM);
                sb.append('/');
                sb.append(this.j0);
                textView3.setText(sb.toString());
                TextView textView4 = this.D;
                if (textView4 == null) {
                    a40.H("tvAttemptProgress");
                    throw null;
                }
                textView4.setVisibility(0);
            } else {
                TextView textView5 = this.D;
                if (textView5 == null) {
                    a40.H("tvAttemptProgress");
                    throw null;
                }
                textView5.setText("...");
                TextView textView6 = this.D;
                if (textView6 == null) {
                    a40.H("tvAttemptProgress");
                    throw null;
                }
                textView6.setVisibility(0);
            }
        } else if (strF1.equals("VLESS") && a40.a(this.U, "CONNECTING")) {
            tf tfVar4 = this.T;
            if (tfVar4 == null) {
                a40.H("clientData");
                throw null;
            }
            int iA1 = tfVar4.a1();
            tf tfVar5 = this.T;
            if (tfVar5 == null) {
                a40.H("clientData");
                throw null;
            }
            int iB1 = tfVar5.b1();
            if (iA1 <= 0 || iB1 <= 0) {
                TextView textView7 = this.D;
                if (textView7 == null) {
                    a40.H("tvAttemptProgress");
                    throw null;
                }
                textView7.setText("...");
            } else {
                this.i0 = iA1;
                this.j0 = iB1;
                this.g0 = iA1;
                this.h0 = iB1;
                this.k0 = iA1;
                TextView textView8 = this.D;
                if (textView8 == null) {
                    a40.H("tvAttemptProgress");
                    throw null;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(iA1);
                sb2.append('/');
                sb2.append(iB1);
                textView8.setText(sb2.toString());
            }
            TextView textView9 = this.D;
            if (textView9 == null) {
                a40.H("tvAttemptProgress");
                throw null;
            }
            textView9.setVisibility(0);
        } else if (a40.a(this.U, "CONNECTING")) {
            tf tfVar6 = this.T;
            if (tfVar6 == null) {
                a40.H("clientData");
                throw null;
            }
            int iA12 = tfVar6.a1();
            tf tfVar7 = this.T;
            if (tfVar7 == null) {
                a40.H("clientData");
                throw null;
            }
            int iB12 = tfVar7.b1();
            boolean z2 = U() && iA12 < this.g0;
            if (!z2) {
                this.g0 = iA12;
                this.h0 = iB12;
            }
            if (!z2 && iA12 > 0 && iB12 > 0 && !z) {
                this.i0 = iA12;
                this.j0 = iB12;
                this.k0 = iA12;
            } else if (z2) {
                this.i0 = this.g0;
                this.j0 = this.h0;
            } else if (iB12 <= 0) {
                N0();
            }
            int i7 = this.j0;
            if (i7 <= 0 || (i = this.i0) <= 0) {
                TextView textView10 = this.D;
                if (textView10 == null) {
                    a40.H("tvAttemptProgress");
                    throw null;
                }
                textView10.setText("...");
            } else {
                int iM2 = ym.m(i, 1, i7);
                TextView textView11 = this.D;
                if (textView11 == null) {
                    a40.H("tvAttemptProgress");
                    throw null;
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append(iM2);
                sb3.append('/');
                sb3.append(this.j0);
                textView11.setText(sb3.toString());
            }
            TextView textView12 = this.D;
            if (textView12 == null) {
                a40.H("tvAttemptProgress");
                throw null;
            }
            textView12.setVisibility(0);
        } else {
            TextView textView13 = this.D;
            if (textView13 == null) {
                a40.H("tvAttemptProgress");
                throw null;
            }
            textView13.setVisibility(8);
        }
        TextView textView14 = this.D;
        if (textView14 == null) {
            a40.H("tvAttemptProgress");
            throw null;
        }
        textView14.setVisibility(8);
        C0();
        B0();
    }

    public final void i0(String str, int i) {
        z80 z80Var = z80.a;
        StringBuilder sbK = gg0.k("Цикл подключения оборван на этапе «", str, "»: поколение=");
        sbK.append(this.b1.get());
        sbK.append(" ожидалось=");
        sbK.append(i);
        sbK.append(" startFlowActive=");
        sbK.append(this.Z0);
        sbK.append(" manualStopSuppressed=");
        sbK.append(V());
        sbK.append(" transientPending=");
        tf tfVar = this.T;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        sbK.append(tfVar.s2());
        sbK.append(" softReapplyPending=");
        tf tfVar2 = this.T;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        sbK.append(tfVar2.r2());
        sbK.append(" serviceRunning=");
        sbK.append(Y());
        z80.c(sbK.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i1() {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.MainActivity.i1():void");
    }

    public final String j0() {
        tf tfVar = this.T;
        String lowerCase = null;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        String string = pw0.L0(tfVar.G0()).toString();
        if (string != null) {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        String str = a40.a(lowerCase, "image") ? "image" : a40.a(lowerCase, "none") ? "none" : "animation";
        if (str.equals("animation")) {
            ActivityManager activityManager = (ActivityManager) getSystemService(ActivityManager.class);
            boolean z = false;
            if (activityManager != null && activityManager.isLowRamDevice()) {
                z = true;
            }
            if (z) {
                return "none";
            }
        }
        return str;
    }

    public final void j1(String str, int i) {
        this.a1 = str;
        tf tfVar = this.T;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        tfVar.H2(60000L);
        runOnUiThread(new i90(this, i, 4));
    }

    public final void k0(String str) {
        tf tfVar = this.T;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        tfVar.v();
        if (pw0.s0(str)) {
            str = "WARP";
        }
        String str2 = str;
        tf tfVar2 = this.T;
        if (tfVar2 != null) {
            tf.y4(tfVar2, "CONNECTING", str2, 0, 0, null, null, 112);
        } else {
            a40.H("clientData");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k1(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 901
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.MainActivity.k1(java.lang.String):void");
    }

    public final void l0() {
        this.Z0 = false;
        this.g0 = 0;
        this.h0 = 0;
        this.r0 = 0L;
        tf tfVar = this.T;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        tfVar.v();
        tf tfVar2 = this.T;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        tfVar2.w();
        tf tfVar3 = this.T;
        if (tfVar3 != null) {
            tf.y4(tfVar3, "STOPPED", null, 0, 0, null, null, 126);
        } else {
            a40.H("clientData");
            throw null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean m0(Intent intent) throws JSONException, IOException {
        final boolean booleanExtra;
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String action;
        String string = (intent == null || (action = intent.getAction()) == null) ? null : pw0.L0(action).toString();
        if (string == null) {
            string = "";
        }
        if (string.length() > 0) {
            z80 z80Var = z80.a;
            z80.c("MainActivity launched with action: ".concat(string));
        }
        if (this.T == null) {
            this.T = new tf(this);
        }
        switch (string.hashCode()) {
            case -1498719149:
                if (string.equals("SET_AWG_JUNK")) {
                    booleanExtra = intent != null ? intent.getBooleanExtra("junk_disabled", false) : false;
                    tf tfVar = this.T;
                    if (tfVar == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    tfVar.J(new cz() { // from class: ze
                        @Override // defpackage.cz
                        public final Object h(Object obj) throws JSONException {
                            JSONObject jSONObject = (JSONObject) obj;
                            jSONObject.getClass();
                            if (booleanExtra) {
                                jSONObject.put("debug_awg_junk_disabled", "1");
                            } else {
                                jSONObject.remove("debug_awg_junk_disabled");
                            }
                            return r21.a;
                        }
                    });
                    z80 z80Var2 = z80.a;
                    z80.c(booleanExtra ? "ADB debug: junk-пакеты AWG (Jc/Jmin/Jmax/I1..I5) отключены — следующее подключение уйдёт без них." : "ADB debug: junk-пакеты AWG возвращены в конфигурацию.");
                    finish();
                    return true;
                }
                return false;
            case -1241558276:
                if (string.equals("SET_VLESS_PROFILE")) {
                    String string2 = (intent == null || (stringExtra = intent.getStringExtra("vless_link")) == null) ? null : pw0.L0(stringExtra).toString();
                    String str = string2 != null ? string2 : "";
                    if (str.length() == 0) {
                        tf tfVar2 = this.T;
                        if (tfVar2 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar2.f5(null);
                        tf tfVar3 = this.T;
                        if (tfVar3 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        if (tfVar3.s0().equals("vless")) {
                            tf tfVar4 = this.T;
                            if (tfVar4 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tfVar4.O4("auto");
                        }
                        z80 z80Var3 = z80.a;
                        z80.c("ADB debug: профиль VLESS очищен, регион возвращён на auto.");
                    } else {
                        Set set = g61.v;
                        g61 g61VarG = v21.g(str);
                        if (g61VarG == null) {
                            z80 z80Var4 = z80.a;
                            z80.c("ADB debug: ссылка VLESS не разобрана, профиль не сохранён.");
                        } else {
                            tf tfVar5 = this.T;
                            if (tfVar5 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tfVar5.f5(str);
                            tf tfVar6 = this.T;
                            if (tfVar6 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tfVar6.O4("vless");
                            z80 z80Var5 = z80.a;
                            z80.c("ADB debug: профиль VLESS сохранён (" + g61VarG.b() + "), регион переключён на VLESS.");
                        }
                    }
                    finish();
                    return true;
                }
                return false;
            case -1043542528:
                if (string.equals("RESET_WARP_REGISTRATION")) {
                    tf tfVar7 = this.T;
                    if (tfVar7 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    tfVar7.f4();
                    tf tfVar8 = this.T;
                    if (tfVar8 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    tfVar8.A();
                    z80 z80Var6 = z80.a;
                    z80.c("ADB reset WARP registration выполнен: cached bootstrap/config очищены, adaptive ranking сохранён.");
                    finish();
                    return true;
                }
                return false;
            case -1012284314:
                if (string.equals("PROBE_CONTROL_HANDSHAKE")) {
                    ym.K(this, new Intent(this, (Class<?>) PortalVpnService.class).setAction("PROBE_CONTROL_HANDSHAKE"));
                    z80 z80Var7 = z80.a;
                    z80.c("ADB debug: запросили у службы контрольный замер рукопожатия.");
                    finish();
                    return true;
                }
                return false;
            case -928880947:
                if (string.equals("DOUBLE_ENROLL_MASQUE")) {
                    ym.K(this, new Intent(this, (Class<?>) PortalVpnService.class).setAction("DOUBLE_ENROLL_MASQUE"));
                    z80 z80Var8 = z80.a;
                    z80.c("ADB debug: запросили у службы двойной выпуск ключа MASQUE.");
                    finish();
                    return true;
                }
                return false;
            case -581656431:
                if (string.equals("PROBE_MASQUE")) {
                    ym.K(this, new Intent(this, (Class<?>) PortalVpnService.class).setAction("PROBE_MASQUE"));
                    z80 z80Var9 = z80.a;
                    z80.c("ADB debug: запросили у службы пробу MASQUE.");
                    finish();
                    return true;
                }
                return false;
            case 1314536148:
                if (string.equals("FORCE_WARP_DIRECT_REGISTRATION_ONCE")) {
                    tf tfVar9 = this.T;
                    if (tfVar9 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    gg0.l(tfVar9.b, "warp_debug_skip_fast_proxy_once", true);
                    z80 z80Var10 = z80.a;
                    z80.c("ADB debug: следующий запуск регистрации WARP пропустит быстрый proxy path и пойдёт в прямой obfuscated этап.");
                    finish();
                    return true;
                }
                return false;
            case 1400414740:
                if (string.equals("DUMP_MASQUE_CONFIG")) {
                    booleanExtra = intent != null ? intent.getBooleanExtra("include_secrets", false) : false;
                    ym.K(this, new Intent(this, (Class<?>) PortalVpnService.class).setAction("DUMP_MASQUE_CONFIG").putExtra("include_secrets", booleanExtra));
                    z80 z80Var11 = z80.a;
                    z80.c(booleanExtra ? "ADB debug: запросили у службы выгрузку профиля MASQUE без маскировки." : "ADB debug: запросили у службы выгрузку профиля MASQUE.");
                    finish();
                    return true;
                }
                return false;
            case 2004539224:
                if (string.equals("SET_WARP_IDENTITY")) {
                    String string3 = (intent == null || (stringExtra3 = intent.getStringExtra("warp_token")) == null) ? null : pw0.L0(stringExtra3).toString();
                    String str2 = string3 == null ? "" : string3;
                    String string4 = (intent == null || (stringExtra2 = intent.getStringExtra("warp_device_id")) == null) ? null : pw0.L0(stringExtra2).toString();
                    String str3 = string4 == null ? "" : string4;
                    if (str2.length() == 0 || str3.length() == 0) {
                        z80 z80Var12 = z80.a;
                        z80.c("ADB debug: не заданы warp_token/warp_device_id — личность не подменена.");
                    } else {
                        tf tfVar10 = this.T;
                        if (tfVar10 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        g71 g71VarB2 = tfVar10.B2();
                        tf tfVar11 = this.T;
                        if (tfVar11 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        String str4 = g71VarB2 != null ? g71VarB2.a : null;
                        String str5 = str4 == null ? "" : str4;
                        String str6 = g71VarB2 != null ? g71VarB2.b : null;
                        String str7 = str6 == null ? "" : str6;
                        String str8 = g71VarB2 != null ? g71VarB2.c : null;
                        String str9 = str8 == null ? "" : str8;
                        String str10 = g71VarB2 != null ? g71VarB2.d : null;
                        String str11 = str10 == null ? "" : str10;
                        String str12 = g71VarB2 != null ? g71VarB2.e : null;
                        String str13 = str12 == null ? "" : str12;
                        String str14 = g71VarB2 != null ? g71VarB2.f : null;
                        String str15 = str14 == null ? "" : str14;
                        String str16 = g71VarB2 != null ? g71VarB2.g : null;
                        String str17 = str3;
                        tf.v4(tfVar11, new g71(str5, str7, str9, str11, str13, str15, str16, str2, str3, null, null));
                        tf tfVar12 = this.T;
                        if (tfVar12 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar12.t4(null);
                        tf tfVar13 = this.T;
                        if (tfVar13 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar13.U4();
                        z80 z80Var13 = z80.a;
                        gg0.o("ADB debug: запасная личность подменена на внешнюю (device_id=", str17, "). Ключ MASQUE стёрт — будет выпущен заново на этом устройстве.");
                    }
                    finish();
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    public final void n0(Intent intent) {
        String str;
        String str2;
        if (intent == null) {
            return;
        }
        if (intent.getBooleanExtra("run_opera_only", false)) {
            String stringExtra = intent.getStringExtra("exit_region");
            String string = pw0.L0(stringExtra != null ? stringExtra : "").toString();
            Locale locale = Locale.ROOT;
            String lowerCase = string.toLowerCase(locale);
            lowerCase.getClass();
            String str3 = lowerCase.equals("us") ? "us" : "eu";
            String upperCase = str3.toUpperCase(locale);
            upperCase.getClass();
            String strConcat = "OPERA-".concat(upperCase);
            this.a1 = "Подключение...";
            k0(strConcat);
            k1("CONNECTING");
            Intent intent2 = new Intent(this, (Class<?>) PortalVpnService.class);
            intent2.setAction("START_OPERA_ONLY");
            v(intent2);
            intent2.putExtra("exit_region", str3);
            f1(intent2);
            return;
        }
        if (intent.getBooleanExtra("run_warp_diagnostics", false)) {
            String stringExtra2 = intent.getStringExtra("exit_region");
            str = stringExtra2 != null ? stringExtra2 : "";
            str2 = pw0.s0(str) ? "ru" : str;
            z80 z80Var = z80.a;
            z80.c("Automation intent: run_warp_diagnostics=true, region=".concat(str2));
            Intent intent3 = new Intent(this, (Class<?>) PortalVpnService.class);
            intent3.setAction("RUN_WARP_DIAGNOSTICS");
            v(intent3);
            intent3.putExtra("exit_region", str2);
            ym.K(this, intent3);
            return;
        }
        if (intent.getBooleanExtra("run_warp_quality_diagnostics", false)) {
            String stringExtra3 = intent.getStringExtra("exit_region");
            str = stringExtra3 != null ? stringExtra3 : "";
            str2 = pw0.s0(str) ? "ru" : str;
            z80 z80Var2 = z80.a;
            z80.c("Automation intent: run_warp_quality_diagnostics=true, region=".concat(str2));
            Intent intent4 = new Intent(this, (Class<?>) PortalVpnService.class);
            intent4.setAction("START_WARP_QUALITY_DIAGNOSTICS");
            v(intent4);
            intent4.putExtra("exit_region", str2);
            ym.K(this, intent4);
        }
    }

    public final void o0(Intent intent) {
        GlowPillButton glowPillButton;
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("extra_widget_action");
        String string = stringExtra != null ? pw0.L0(stringExtra).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return;
        }
        intent.removeExtra("extra_widget_action");
        if (string.equals("next_profile") && (glowPillButton = this.I) != null) {
            if (glowPillButton == null) {
                a40.H("btnNextProfile");
                throw null;
            }
            if (glowPillButton.getVisibility() != 0) {
                Toast.makeText(this, "Переключать профиль сейчас не на что", 0).show();
                return;
            }
            GlowPillButton glowPillButton2 = this.I;
            if (glowPillButton2 != null) {
                glowPillButton2.performClick();
            } else {
                a40.H("btnNextProfile");
                throw null;
            }
        }
    }

    @Override // defpackage.j4, androidx.activity.a, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        tf tfVar = this.T;
        if (tfVar != null) {
            k1(tfVar.d1());
        } else {
            a40.H("clientData");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04fd  */
    @Override // defpackage.j4, androidx.activity.a, defpackage.lh, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.MainActivity.onCreate(android.os.Bundle):void");
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        F0();
        F("экран закрыт");
        Handler handler = this.d1;
        handler.removeCallbacks(this.f1);
        handler.removeCallbacks(this.g1);
        this.C0.shutdown();
        this.D0.shutdown();
        this.E0.shutdown();
        if (this.G0.e != vs.o) {
            Object value = this.G0.getValue();
            value.getClass();
            ((ExecutorService) value).shutdown();
        }
    }

    @Override // androidx.activity.a, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null) {
            setIntent(intent);
            if (m0(intent)) {
                return;
            }
            n0(intent);
            o0(intent);
        }
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.V = false;
        AtomicBoolean atomicBoolean = rm0.a;
        p90 p90Var = this.d0;
        p90Var.getClass();
        rm0.c.remove(p90Var);
        z0();
        w90 w90Var = this.h1;
        Handler handler = this.d1;
        handler.removeCallbacks(w90Var);
        handler.removeCallbacks(this.f1);
        handler.removeCallbacks(this.M);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x011b  */
    @Override // defpackage.j4, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.MainActivity.onResume():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    @Override // androidx.activity.a, defpackage.lh, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSaveInstanceState(android.os.Bundle r3) {
        /*
            r2 = this;
            r3.getClass()
            java.lang.String r0 = "pending_status_text"
            java.lang.String r1 = r2.a1
            r3.putString(r0, r1)
            boolean r0 = r2.Z0
            if (r0 != 0) goto L22
            tf r0 = r2.T
            if (r0 == 0) goto L1b
            boolean r0 = r0.s2()
            if (r0 == 0) goto L19
            goto L22
        L19:
            r0 = 0
            goto L23
        L1b:
            java.lang.String r2 = "clientData"
            defpackage.a40.H(r2)
            r2 = 0
            throw r2
        L22:
            r0 = 1
        L23:
            java.lang.String r1 = "start_flow_active"
            r3.putBoolean(r1, r0)
            super.onSaveInstanceState(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.MainActivity.onSaveInstanceState(android.os.Bundle):void");
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onStart() {
        super.onStart();
        IntentFilter intentFilter = new IntentFilter("com.kiberportal.lite.VPN_STATE");
        int i = Build.VERSION.SDK_INT;
        x90 x90Var = this.i1;
        if (i >= 33) {
            registerReceiver(x90Var, intentFilter, 4);
        } else {
            registerReceiver(x90Var, intentFilter);
        }
        IntentFilter intentFilter2 = new IntentFilter("com.kiberportal.lite.VPN_PROCESS_DOOMED");
        x90 x90Var2 = this.j1;
        if (i >= 33) {
            registerReceiver(x90Var2, intentFilter2, 4);
        } else {
            registerReceiver(x90Var2, intentFilter2);
        }
        IntentFilter intentFilter3 = new IntentFilter("com.kiberportal.lite.WARP_CONFIG_DISCOVERY");
        x90 x90Var3 = this.l1;
        if (i >= 33) {
            registerReceiver(x90Var3, intentFilter3, 4);
        } else {
            registerReceiver(x90Var3, intentFilter3);
        }
        IntentFilter intentFilter4 = new IntentFilter("com.kiberportal.lite.action.UPDATE_STATE_CHANGED");
        x90 x90Var4 = this.E1;
        if (i >= 33) {
            registerReceiver(x90Var4, intentFilter4, 4);
        } else {
            registerReceiver(x90Var4, intentFilter4);
        }
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onStop() {
        super.onStop();
        try {
            unregisterReceiver(this.i1);
        } catch (Exception unused) {
        }
        try {
            unregisterReceiver(this.j1);
        } catch (Exception unused2) {
        }
        try {
            unregisterReceiver(this.l1);
        } catch (Exception unused3) {
        }
        try {
            unregisterReceiver(this.E1);
        } catch (Exception unused4) {
        }
    }

    public final int q0() throws IOException {
        List<String> listN0;
        long jCurrentTimeMillis;
        Socket socket;
        BufferedReader bufferedReader;
        Iterator it = (this.W0 ? jg.c0(new ug0(zf.a.get(0), "/cdn-cgi/trace"), new ug0("www.cloudflare.com", "/cdn-cgi/trace")) : jg.c0(new ug0(zf.a.get(1), "/cdn-cgi/trace"), new ug0("one.one.one.one", "/cdn-cgi/trace"))).iterator();
        while (true) {
            if (!it.hasNext()) {
                try {
                    Proxy.Type type = Proxy.Type.HTTP;
                    Object obj = dg0.a;
                    Proxy proxy = new Proxy(type, dg0.s(this));
                    if (this.W0) {
                        listN0 = zf.c;
                    } else {
                        ArrayList arrayList = zf.c;
                        arrayList.getClass();
                        if (arrayList.size() <= 1) {
                            listN0 = ig.M0(arrayList);
                        } else {
                            listN0 = ig.N0(arrayList);
                            Collections.reverse(listN0);
                        }
                    }
                    for (String str : listN0) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        String strV0 = v0(proxy, str, 3000);
                        if (strV0 != null && !pw0.s0(strV0)) {
                            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                        }
                    }
                    this.W0 = !this.W0;
                    return -1;
                } catch (Exception unused) {
                    this.W0 = !this.W0;
                    return -1;
                }
            }
            ug0 ug0Var = (ug0) it.next();
            String str2 = (String) ug0Var.d;
            String str3 = (String) ug0Var.e;
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            String str4 = null;
            String strConcat = xw0.j0(str3, "/", false) ? str3 : null;
            if (strConcat == null) {
                strConcat = "/".concat(str3);
            }
            try {
                socket = new Socket();
                try {
                    socket.setSoTimeout(3000);
                    Object obj2 = dg0.a;
                    socket.connect(dg0.s(this), 3000);
                    OutputStream outputStream = socket.getOutputStream();
                    outputStream.getClass();
                    Charset charset = rd.b;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, charset), 8192);
                    bufferedWriter.write("GET http://" + str2 + strConcat + " HTTP/1.1\r\n");
                    StringBuilder sb = new StringBuilder("Host: ");
                    sb.append(str2);
                    sb.append("\r\n");
                    bufferedWriter.write(sb.toString());
                    bufferedWriter.write("User-Agent: KiberportalAndroid/1.12\r\n");
                    bufferedWriter.write("Accept: text/plain,*/*\r\n");
                    bufferedWriter.write("Connection: close\r\n\r\n");
                    bufferedWriter.flush();
                    InputStream inputStream = socket.getInputStream();
                    inputStream.getClass();
                    bufferedReader = new BufferedReader(new InputStreamReader(inputStream, charset), 8192);
                } finally {
                }
            } catch (Exception unused2) {
            }
            try {
                String strI = nf0.I(bufferedReader);
                bufferedReader.close();
                s60 s60Var = new s60(strI);
                String str5 = (String) (!s60Var.hasNext() ? null : s60Var.next());
                if (str5 == null) {
                    str5 = "";
                }
                if (pw0.l0(str5, " 200 ", false)) {
                    String strE0 = pw0.E0(strI, "\r\n\r\n", "");
                    if (pw0.s0(strE0)) {
                        strE0 = pw0.E0(strI, "\n\n", "");
                    }
                    String string = pw0.L0(strE0).toString();
                    if (pw0.s0(string)) {
                        string = null;
                    }
                    socket.close();
                    str4 = string;
                } else {
                    socket.close();
                }
                if (str4 != null && !pw0.s0(str4)) {
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis3;
                    break;
                }
            } finally {
            }
        }
        return (int) jCurrentTimeMillis;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x012b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01de A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[LOOP:3: B:66:0x0153->B:146:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012c A[LOOP:0: B:10:0x0062->B:61:0x012c, LOOP_END] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int r0(android.net.Network r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.MainActivity.r0(android.net.Network):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u0() throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r3 = this;
            boolean r0 = r3.p0
            if (r0 == 0) goto L45
            boolean r0 = r3.c0()
            if (r0 == 0) goto L45
            boolean r0 = r3.P()
            if (r0 != 0) goto L11
            goto L45
        L11:
            q90 r0 = r3.q0
            q90 r1 = defpackage.q90.f
            r2 = 1
            if (r0 != r1) goto L41
            com.kiberportal.lite.TronRingsView r0 = r3.R
            r1 = 0
            if (r0 == 0) goto L3b
            int r0 = r0.getVisibility()
            if (r0 == 0) goto L41
            com.kiberportal.lite.BackdropRevealImageView r0 = r3.O
            if (r0 == 0) goto L35
            float r0 = r0.getAlpha()
            r1 = 1065336439(0x3f7fbe77, float:0.999)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L33
            goto L41
        L33:
            r0 = 0
            goto L42
        L35:
            java.lang.String r3 = "ivBackgroundArt"
            defpackage.a40.H(r3)
            throw r1
        L3b:
            java.lang.String r3 = "tronBackdrop"
            defpackage.a40.H(r3)
            throw r1
        L41:
            r0 = r2
        L42:
            r3.G0(r2, r0)
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.MainActivity.u0():void");
    }

    public final void v(Intent intent) {
        boolean z = os0.a;
        tf tfVar = this.T;
        if (tfVar != null) {
            intent.putExtras(os0.d(this, tfVar));
        } else {
            a40.H("clientData");
            throw null;
        }
    }

    public final String v0(Proxy proxy, String str, int i) {
        try {
            yh yhVar = new yh(4);
            yhVar.g(str);
            yhVar.d("User-Agent", "KiberportalAndroid/1.12");
            yhVar.d("Accept", "text/plain,*/*");
            l5 l5VarB = yhVar.b();
            se0 se0VarA = ((te0) this.F0.getValue()).a();
            se0VarA.b(proxy);
            long j = i;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            se0VarA.a(j, timeUnit);
            se0VarA.y = j31.b(j, timeUnit);
            se0VarA.w = j31.b(i + 1500, timeUnit);
            lq0 lq0VarD = new xn0(new te0(se0VarA), l5VarB).d();
            try {
                if (!lq0VarD.h()) {
                    lq0VarD.close();
                    return null;
                }
                oq0 oq0Var = lq0VarD.j;
                String strL = oq0Var != null ? oq0Var.l() : null;
                lq0VarD.close();
                return strL;
            } finally {
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean w() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        tf tfVar = this.T;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        if (!tfVar.H3().optBoolean("registering", false)) {
            return false;
        }
        int color = Color.parseColor("#C99514");
        Color.parseColor("#F1C64A");
        B("РЕГИСТРАЦИЯ... ОЖИДАЙТЕ", color);
        return true;
    }

    public final void w0() throws JSONException, IOException {
        if (V() || Z() || this.Z0 || Y()) {
            return;
        }
        String strO = O();
        Network networkN = N();
        if (networkN != null && e0(networkN)) {
            if (strO.equals("STOPPED")) {
                tf tfVar = this.T;
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                if (tfVar.Z0() == null) {
                    z80 z80Var = z80.a;
                    z80.c("После ручного stop в системе ещё висит stale VPN Киберпортал. Не синхронизируем UI в CONNECTED и просим сервис дожать cleanup.");
                    L0();
                    return;
                }
            }
            if (strO.equals("STOPPED")) {
                tf tfVar2 = this.T;
                if (tfVar2 == null) {
                    a40.H("clientData");
                    throw null;
                }
                String str = "CONNECTING";
                if (tfVar2.Z()) {
                    tf tfVar3 = this.T;
                    if (tfVar3 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    if (tfVar3.Z0() != null) {
                        z80 z80Var2 = z80.a;
                        z80.c("Обнаружен системный VPN Киберпортал без живого состояния приложения. Пытаемся восстановить сеанс.");
                        tf tfVar4 = this.T;
                        if (tfVar4 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tf.y4(tfVar4, "CONNECTING", tfVar4.c1(), 0, 0, null, null, 124);
                        tf tfVar5 = this.T;
                        if (tfVar5 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        this.f0 = tfVar5.c1();
                        k1("CONNECTING");
                        try {
                            Intent intent = new Intent(this, (Class<?>) PortalVpnService.class);
                            intent.setAction("RESTORE_LAST_SESSION");
                            ym.K(this, intent);
                            return;
                        } catch (Exception e) {
                            z80 z80Var3 = z80.a;
                            gg0.m(e, new StringBuilder("Не удалось восстановить VPN-сеанс Киберпортал: "));
                            return;
                        }
                    }
                }
                String strP0 = P0(networkN);
                if (pw0.s0(strP0)) {
                    tf tfVar6 = this.T;
                    if (tfVar6 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    strP0 = tfVar6.c1();
                }
                if (pw0.s0(strP0)) {
                    strP0 = this.f0;
                    if (pw0.s0(strP0)) {
                        strP0 = "OPERA";
                    }
                }
                String str2 = strP0;
                if (!this.Z0) {
                    tf tfVar7 = this.T;
                    if (tfVar7 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    if (!tfVar7.s2()) {
                        tf tfVar8 = this.T;
                        if (tfVar8 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        if (!tfVar8.r2()) {
                            str = "CONNECTED";
                        }
                    }
                }
                String str3 = str;
                z80 z80Var4 = z80.a;
                z80.c("Обнаружен системный VPN Киберпортал без локального состояния. Синхронизируем UI с системным VPN без принудительного stop.");
                tf tfVar9 = this.T;
                if (tfVar9 == null) {
                    a40.H("clientData");
                    throw null;
                }
                tf.y4(tfVar9, str3, str2, 0, 0, null, null, 124);
                this.f0 = str2;
                k1(str3);
            }
        }
    }

    public final void x() {
        if (this.H == null) {
            return;
        }
        if (c0()) {
            tf tfVar = this.T;
            if (tfVar == null) {
                a40.H("clientData");
                throw null;
            }
            if (!tfVar.o2()) {
                GlowPillButton glowPillButton = this.H;
                if (glowPillButton != null) {
                    glowPillButton.c(Color.parseColor("#12D18E"), 1400L);
                    return;
                } else {
                    a40.H("btnConnect");
                    throw null;
                }
            }
        }
        if (!a40.a(this.U, "CONNECTING") && !this.Z0) {
            tf tfVar2 = this.T;
            if (tfVar2 == null) {
                a40.H("clientData");
                throw null;
            }
            if (!tfVar2.s2()) {
                tf tfVar3 = this.T;
                if (tfVar3 == null) {
                    a40.H("clientData");
                    throw null;
                }
                if (!tfVar3.o2()) {
                    tf tfVar4 = this.T;
                    if (tfVar4 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    if (!tfVar4.H3().optBoolean("registering", false)) {
                        GlowPillButton glowPillButton2 = this.H;
                        if (glowPillButton2 != null) {
                            glowPillButton2.c(Color.parseColor("#E53935"), 1800L);
                            return;
                        } else {
                            a40.H("btnConnect");
                            throw null;
                        }
                    }
                }
            }
        }
        GlowPillButton glowPillButton3 = this.H;
        if (glowPillButton3 != null) {
            glowPillButton3.c(Color.parseColor("#F5A524"), 900L);
        } else {
            a40.H("btnConnect");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean x0() {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.MainActivity.x0():boolean");
    }

    public final void y() {
        GlowPillButton glowPillButton = this.H;
        if (glowPillButton == null) {
            return;
        }
        glowPillButton.setEnabled(SystemClock.elapsedRealtime() >= this.m0);
        if (!this.n0 && a0()) {
            GlowPillButton glowPillButton2 = this.H;
            if (glowPillButton2 == null) {
                a40.H("btnConnect");
                throw null;
            }
            glowPillButton2.setText("Отключить");
        }
        x();
    }

    public final void y0() {
        UpdateChipView updateChipView = this.J;
        if (updateChipView != null) {
            if (updateChipView != null) {
                updateChipView.setVisibility(8);
            } else {
                a40.H("btnInstallUpdate");
                throw null;
            }
        }
    }

    public final boolean z() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        tf tfVar = this.T;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        boolean zO2 = tfVar.o2();
        w90 w90Var = this.I1;
        Handler handler = this.d1;
        if (!zO2) {
            handler.removeCallbacks(w90Var);
            return false;
        }
        String str = "РЕГИСТРАЦИЯ GATE" + xw0.f0(".", (this.H1 % 3) + 1);
        int color = Color.parseColor("#C99514");
        Color.parseColor("#F1C64A");
        B(str, color);
        this.Z = "...";
        this.a0 = "...";
        this.e0 = "--";
        i1();
        handler.removeCallbacks(w90Var);
        handler.postDelayed(w90Var, this.G1);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
    
        if (r1 == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z0() {
        /*
            r4 = this;
            z71 r0 = r4.W
            r1 = 0
            if (r0 == 0) goto Lb
            boolean r0 = r0.a
            r2 = 1
            if (r0 != r2) goto Lb
            r1 = r2
        Lb:
            boolean r0 = r4.V
            r2 = 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L3b
            java.lang.String r0 = r4.U
            java.lang.String r3 = "CONNECTING"
            boolean r0 = defpackage.a40.a(r0, r3)
            if (r0 != 0) goto L33
            tf r0 = r4.T
            if (r0 == 0) goto L2c
            java.lang.String r0 = r0.d1()
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L33
            if (r1 == 0) goto L3b
            goto L33
        L2c:
            java.lang.String r4 = "clientData"
            defpackage.a40.H(r4)
            r4 = 0
            throw r4
        L33:
            android.view.Window r4 = r4.getWindow()
            r4.addFlags(r2)
            return
        L3b:
            android.view.Window r4 = r4.getWindow()
            r4.clearFlags(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.MainActivity.z0():void");
    }
}
