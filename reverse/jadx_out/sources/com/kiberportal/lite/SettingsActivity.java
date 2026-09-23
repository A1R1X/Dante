package com.kiberportal.lite;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.kiberportal.lite.SettingsActivity;
import defpackage.a40;
import defpackage.au;
import defpackage.br;
import defpackage.bx0;
import defpackage.c;
import defpackage.cw0;
import defpackage.dg0;
import defpackage.di;
import defpackage.du;
import defpackage.e31;
import defpackage.e7;
import defpackage.ei;
import defpackage.f31;
import defpackage.fn;
import defpackage.g4;
import defpackage.gg0;
import defpackage.gt0;
import defpackage.ht0;
import defpackage.ic;
import defpackage.ig;
import defpackage.im;
import defpackage.j4;
import defpackage.jc1;
import defpackage.jg;
import defpackage.jp;
import defpackage.jt0;
import defpackage.lt0;
import defpackage.mk;
import defpackage.nf0;
import defpackage.np0;
import defpackage.nt0;
import defpackage.ok;
import defpackage.os0;
import defpackage.p9;
import defpackage.pn;
import defpackage.pw0;
import defpackage.q7;
import defpackage.ql0;
import defpackage.qm0;
import defpackage.r21;
import defpackage.rm0;
import defpackage.rq0;
import defpackage.s7;
import defpackage.sn0;
import defpackage.sq0;
import defpackage.ss0;
import defpackage.tf;
import defpackage.vk0;
import defpackage.vs;
import defpackage.w60;
import defpackage.wk0;
import defpackage.ws0;
import defpackage.x3;
import defpackage.xk0;
import defpackage.xp;
import defpackage.xw0;
import defpackage.y31;
import defpackage.y90;
import defpackage.ym;
import defpackage.z80;
import go.kiberportal.gojni.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class SettingsActivity extends j4 {
    public static final /* synthetic */ int N0 = 0;
    public String A0;
    public tf B;
    public String B0;
    public x3 C;
    public boolean C0;
    public NestedScrollView D;
    public boolean D0;
    public EditText E;
    public boolean E0;
    public RecyclerView F;
    public final ws0 F0;
    public RadioButton G;
    public final nt0 G0;
    public RadioButton H;
    public final nt0 H0;
    public Switch I;
    public boolean I0;
    public RadioGroup J;
    public boolean J0;
    public EditText K;
    public boolean K0;
    public TextView L;
    public gt0 L0;
    public TextView M;
    public boolean M0;
    public TextView N;
    public Switch O;
    public LinearLayout P;
    public TextView Q;
    public TextView R;
    public TextView S;
    public ProgressBar T;
    public TextView U;
    public cw0 W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public long c0;
    public long g0;
    public final lt0 h0;
    public final lt0 i0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final mk o0;
    public int p0;
    public Set q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public String u0;
    public qm0 v0;
    public String w0;
    public final Handler x0;
    public String y0;
    public boolean z0;
    public List V = au.d;
    public final Handler a0 = new Handler(Looper.getMainLooper());
    public final Handler b0 = new Handler(Looper.getMainLooper());
    public String d0 = "";
    public String e0 = "";
    public String f0 = "STOPPED";
    public final Handler j0 = new Handler(Looper.getMainLooper());
    public final ws0 n0 = new ws0(this, 3);

    public SettingsActivity() {
        int i = 1;
        this.h0 = new lt0(this, i);
        int i2 = 0;
        this.i0 = new lt0(this, i2);
        bx0 bx0Var = new bx0();
        pn pnVar = xp.a;
        this.o0 = c.c(nf0.C(bx0Var, y90.a));
        this.q0 = du.d;
        this.r0 = true;
        this.s0 = true;
        this.u0 = "auto";
        this.x0 = new Handler(Looper.getMainLooper());
        this.y0 = "auto";
        this.A0 = "auto";
        this.B0 = "";
        this.F0 = new ws0(this, 4);
        this.G0 = new nt0(this, i2);
        this.H0 = new nt0(this, i);
    }

    public static String B(String str) {
        String upperCase = pw0.L0(str).toString().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        if (xw0.j0(upperCase, "OPERA-", false)) {
            String strD0 = pw0.D0(upperCase, '-', upperCase);
            if (!pw0.s0(strD0)) {
                return strD0;
            }
        } else if (!xw0.j0(upperCase, "OPERA", false)) {
            return "WARP";
        }
        return "OPERA";
    }

    public static String C(String str) {
        List list = ei.a;
        String strC = np0.c(str);
        int iHashCode = strC.hashCode();
        return iHashCode != -1081270014 ? iHashCode != -979799162 ? iHashCode != 3248 ? iHashCode != 3651 ? iHashCode != 3742 ? (iHashCode == 105948115 && strC.equals("opera")) ? "CONNECT" : "AUTO" : !strC.equals("us") ? "AUTO" : "CONNECT US" : !strC.equals("ru") ? "AUTO" : "WARP" : !strC.equals("eu") ? "AUTO" : "CONNECT EU" : !strC.equals("proton") ? "AUTO" : "GATE" : !strC.equals("masque") ? "AUTO" : "MASQUE";
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012e A[PHI: r8
      0x012e: PHI (r8v5 java.lang.String) = (r8v4 java.lang.String), (r8v6 java.lang.String) binds: [B:94:0x0134, B:90:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean D(android.net.ConnectivityManager r8, com.kiberportal.lite.SettingsActivity r9, android.net.Network r10) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.SettingsActivity.D(android.net.ConnectivityManager, com.kiberportal.lite.SettingsActivity, android.net.Network):boolean");
    }

    public static final void L(SettingsActivity settingsActivity, TextView textView) {
        String strF0;
        tf tfVar = settingsActivity.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        String strP3 = tfVar.p3("opera_custom_api_proxy");
        if (pw0.s0(strP3)) {
            strF0 = "Не задан: вызовы API идут обычным порядком";
        } else {
            String strG0 = pw0.G0(strP3, "://", "");
            String strE0 = pw0.E0(strP3, "://", strP3);
            strF0 = pw0.F0(strE0, '@', strE0);
            if (strG0.length() != 0) {
                strF0 = strG0 + "://" + strF0;
            }
        }
        textView.setText(strF0);
    }

    public static final void O(SettingsActivity settingsActivity, TextView textView) {
        String str;
        tf tfVar = settingsActivity.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        Map mapC0 = tfVar.c0();
        tf tfVar2 = settingsActivity.B;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        if (!tfVar2.Y1()) {
            str = "Выключено";
        } else if (mapC0.isEmpty()) {
            str = "Включено, подбор ещё не начинался";
        } else {
            str = "Подобрано профилей: " + mapC0.size() + " — нажмите, чтобы посмотреть";
        }
        textView.setText(str);
    }

    public static /* synthetic */ void Q(SettingsActivity settingsActivity) {
        EditText editText = settingsActivity.E;
        if (editText == null) {
            a40.H("etSearch");
            throw null;
        }
        Editable text = editText.getText();
        String string = text != null ? text.toString() : null;
        if (string == null) {
            string = "";
        }
        settingsActivity.P(string);
    }

    public static final int s(ConnectivityManager connectivityManager, SettingsActivity settingsActivity, Network network) {
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
        if (networkCapabilities == null || !networkCapabilities.hasTransport(4)) {
            return Integer.MIN_VALUE;
        }
        int i = D(connectivityManager, settingsActivity, network) ? 1000 : 0;
        if (networkCapabilities.hasCapability(16)) {
            i += 200;
        }
        return networkCapabilities.hasCapability(12) ? i + 50 : i;
    }

    public static final void t(SettingsActivity settingsActivity, List list) {
        Set set = jp.a;
        tf tfVar = settingsActivity.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        Set setB = jp.b(settingsActivity, tfVar);
        if (setB.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e7 e7Var = (e7) it.next();
            e7Var.f = setB.contains(e7Var.a);
        }
    }

    public static final void u(SettingsActivity settingsActivity) throws Throwable {
        RadioGroup radioGroup;
        TextView textView;
        TextView textView2 = (TextView) settingsActivity.findViewById(R.id.tv_connection_selector_title);
        if (textView2 == null || (radioGroup = (RadioGroup) settingsActivity.findViewById(R.id.rg_exit_region)) == null || (textView = (TextView) settingsActivity.findViewById(R.id.tv_exit_last)) == null) {
            return;
        }
        List list = ei.e;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            RadioButton radioButton = (RadioButton) settingsActivity.findViewById(((Number) it.next()).intValue());
            if (radioButton != null) {
                arrayList.add(radioButton);
            }
        }
        int size = arrayList.size();
        List list2 = ei.a;
        if (size >= list2.size()) {
            settingsActivity.z(textView2, radioGroup, arrayList, textView);
            return;
        }
        z80 z80Var = z80.a;
        z80.c("Селектор протокола/региона не перенастроен: найдено " + arrayList.size() + " кнопок из " + list2.size() + '.');
    }

    public final void A() {
        qm0 qm0Var = this.v0;
        if (qm0Var != null) {
            AtomicBoolean atomicBoolean = rm0.a;
            rm0.c.remove(qm0Var);
        }
        this.v0 = null;
    }

    public final boolean E() {
        boolean zF;
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        String strD1 = tfVar.d1();
        if (!strD1.equals("CONNECTED") && !strD1.equals("CONNECTING")) {
            tf tfVar2 = this.B;
            if (tfVar2 == null) {
                a40.H("clientData");
                throw null;
            }
            if (tfVar2.Z0() == null) {
                ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class);
                if (connectivityManager != null) {
                    Network activeNetwork = connectivityManager.getActiveNetwork();
                    if (activeNetwork == null || !D(connectivityManager, this, activeNetwork)) {
                        Network[] allNetworks = connectivityManager.getAllNetworks();
                        allNetworks.getClass();
                        ArrayList arrayList = new ArrayList();
                        for (Network network : allNetworks) {
                            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                            if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                                arrayList.add(network);
                            }
                        }
                        Network network2 = (Network) ig.z0(arrayList, new wk0(5, new vk0(connectivityManager, 3, this)));
                        if (network2 == null || !D(connectivityManager, this, network2)) {
                            if (network2 != null) {
                                tf tfVar3 = this.B;
                                if (tfVar3 == null) {
                                    a40.H("clientData");
                                    throw null;
                                }
                                String strD12 = tfVar3.d1();
                                if (!strD12.equals("CONNECTED") && !strD12.equals("CONNECTING")) {
                                    tf tfVar4 = this.B;
                                    if (tfVar4 == null) {
                                        a40.H("clientData");
                                        throw null;
                                    }
                                    if (!tfVar4.r2()) {
                                        tf tfVar5 = this.B;
                                        if (tfVar5 == null) {
                                            a40.H("clientData");
                                            throw null;
                                        }
                                        if (!tfVar5.s2()) {
                                            tf tfVar6 = this.B;
                                            if (tfVar6 == null) {
                                                a40.H("clientData");
                                                throw null;
                                            }
                                            long jCurrentTimeMillis = System.currentTimeMillis() - tfVar6.e1();
                                            if (jCurrentTimeMillis < 0) {
                                                jCurrentTimeMillis = 0;
                                            }
                                            tf tfVar7 = this.B;
                                            if (tfVar7 == null) {
                                                a40.H("clientData");
                                                throw null;
                                            }
                                            zF = tfVar7.Z0() != null && 0 <= jCurrentTimeMillis && jCurrentTimeMillis < 90001 && F();
                                        }
                                        if (!zF) {
                                        }
                                    }
                                }
                                zF = F();
                                if (!zF) {
                                }
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final boolean F() {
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

    public final void G(String str) {
        boolean z = os0.a;
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        if (os0.k(this, tfVar)) {
            Toast.makeText(this, str, 0).show();
        }
    }

    public final void H(String str) {
        boolean z = os0.a;
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        if (os0.l(this, tfVar)) {
            Toast.makeText(this, str, 0).show();
        }
    }

    public final void I(boolean z) {
        cw0 cw0Var = this.W;
        if (cw0Var == null || !cw0Var.H()) {
            if (!z && !this.V.isEmpty()) {
                Q(this);
                g4 g4Var = g4.a;
                g4.f(this);
            } else {
                cw0 cw0Var2 = this.W;
                ok okVar = null;
                if (cw0Var2 != null) {
                    cw0Var2.i(null);
                }
                this.W = c.C(this.o0, null, 0, new p9(this, okVar, 4), 3);
            }
        }
    }

    public final void J(boolean z, boolean z2, boolean z3, boolean z4) {
        if ((z || z2 || z3 || z4) && E()) {
            z80 z80Var = z80.a;
            StringBuilder sb = new StringBuilder("Настройки запускают мягкое применение: splitChanged=");
            sb.append(z);
            sb.append(", regionChanged=");
            sb.append(z2);
            sb.append('(');
            tf tfVar = this.B;
            if (tfVar == null) {
                a40.H("clientData");
                throw null;
            }
            sb.append(tfVar.s0());
            sb.append("), protocolChanged=");
            sb.append(z3);
            sb.append('(');
            tf tfVar2 = this.B;
            if (tfVar2 == null) {
                a40.H("clientData");
                throw null;
            }
            sb.append(tfVar2.t0());
            sb.append("), trafficMaskChanged=");
            sb.append(z4);
            sb.append('(');
            tf tfVar3 = this.B;
            if (tfVar3 == null) {
                a40.H("clientData");
                throw null;
            }
            sb.append(tfVar3.s1());
            sb.append(':');
            tf tfVar4 = this.B;
            if (tfVar4 == null) {
                a40.H("clientData");
                throw null;
            }
            sb.append(tfVar4.q1());
            sb.append(')');
            z80.c(sb.toString());
            String str = z3 ? "Применяем новый протокол VPN..." : z2 ? "Применяем новый регион VPN..." : z4 ? "Применяем новые параметры подключения..." : "Применяем новые правила VPN...";
            boolean z5 = os0.a;
            tf tfVar5 = this.B;
            if (tfVar5 == null) {
                a40.H("clientData");
                throw null;
            }
            if (os0.m(this, tfVar5)) {
                G(str);
            } else {
                H(str);
            }
        }
    }

    public final void K(String str) {
        Object rq0Var;
        String str2;
        tf tfVar;
        if (E()) {
            try {
                z80 z80Var = z80.a;
                z80.c("Регион VPN изменён в Настройках на " + str + ". Запускаем немедленный мягкий реконнект.");
                str2 = "Переключаем VPN на " + C(str) + "...";
                boolean z = os0.a;
                tfVar = this.B;
            } catch (Throwable th) {
                rq0Var = new rq0(th);
            }
            if (tfVar == null) {
                a40.H("clientData");
                throw null;
            }
            if (os0.m(this, tfVar)) {
                G(str2);
            } else {
                H(str2);
            }
            this.u0 = str;
            this.D0 = true;
            rq0Var = r21.a;
            Throwable thA = sq0.a(rq0Var);
            if (thA != null) {
                z80 z80Var2 = z80.a;
                gg0.q(thA, new StringBuilder("Не удалось сразу применить новый регион VPN: "));
            }
        }
    }

    public final void M() {
        boolean zE = E();
        z80 z80Var = z80.a;
        StringBuilder sb = new StringBuilder("Split tunneling изменён в UI. Планируем reapply: active=");
        sb.append(zE);
        sb.append(" mode=");
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        sb.append(tfVar.l1());
        sb.append(" apps=");
        tf tfVar2 = this.B;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        sb.append(tfVar2.k1().size());
        z80.c(sb.toString());
        if (zE) {
            Handler handler = this.b0;
            ws0 ws0Var = this.F0;
            handler.removeCallbacks(ws0Var);
            handler.postDelayed(ws0Var, 650L);
        }
    }

    public final void N(boolean z) {
        NestedScrollView nestedScrollView = this.D;
        if (nestedScrollView == null) {
            a40.H("scrollContent");
            throw null;
        }
        nestedScrollView.requestDisallowInterceptTouchEvent(z);
        RecyclerView recyclerView = this.F;
        if (recyclerView == null) {
            a40.H("rvApps");
            throw null;
        }
        for (ViewParent parent = recyclerView.getParent(); parent != null; parent = parent.getParent()) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public final void P(String str) {
        if (this.C == null) {
            return;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        boolean z = tfVar.b.getBoolean("show_system_apps", false);
        boolean zS0 = pw0.s0(lowerCase);
        List list = this.V;
        if (!zS0) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                e7 e7Var = (e7) obj;
                String str2 = e7Var.b;
                Locale locale = Locale.ROOT;
                String lowerCase2 = str2.toLowerCase(locale);
                lowerCase2.getClass();
                if (!pw0.l0(lowerCase2, lowerCase, false)) {
                    String lowerCase3 = e7Var.a.toLowerCase(locale);
                    lowerCase3.getClass();
                    if (pw0.l0(lowerCase3, lowerCase, false)) {
                    }
                }
                arrayList.add(obj);
            }
            list = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            e7 e7Var2 = (e7) obj2;
            if (z || !e7Var2.e || e7Var2.d) {
                arrayList2.add(obj2);
            }
        }
        List listG0 = ig.G0(arrayList2, new wk0(6, new xk0(9)));
        x3 x3Var = this.C;
        if (x3Var == null) {
            a40.H("adapter");
            throw null;
        }
        x3Var.d = listG0;
        x3Var.a.b();
    }

    public final void R(boolean z) {
        int i;
        RecyclerView recyclerView = this.F;
        if (recyclerView == null) {
            a40.H("rvApps");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (z) {
            i = (int) (getResources().getDisplayMetrics().heightPixels * 0.76f);
            int i2 = (int) (620.0f * getResources().getDisplayMetrics().density);
            if (i < i2) {
                i = i2;
            }
            int i3 = (int) (1080.0f * getResources().getDisplayMetrics().density);
            if (i > i3) {
                i = i3;
            }
        } else {
            i = (int) (360.0f * getResources().getDisplayMetrics().density);
        }
        layoutParams.height = i;
        RecyclerView recyclerView2 = this.F;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutParams(layoutParams);
        } else {
            a40.H("rvApps");
            throw null;
        }
    }

    public final void S(int i, RecyclerView recyclerView, EditText editText, TextView textView, TextView textView2, boolean z) {
        boolean z2 = i != 0;
        View viewFindViewById = findViewById(R.id.row_show_system_apps);
        int i2 = 8;
        if (z2) {
            recyclerView.setVisibility(0);
            editText.setVisibility(0);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            recyclerView.setNestedScrollingEnabled(true);
            R(true);
            I(false);
            Q(this);
            if (z) {
                NestedScrollView nestedScrollView = this.D;
                if (nestedScrollView == null) {
                    a40.H("scrollContent");
                    throw null;
                }
                nestedScrollView.post(new ic(this, textView, recyclerView, i2));
            }
        } else {
            recyclerView.setVisibility(8);
            editText.setVisibility(8);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            recyclerView.setNestedScrollingEnabled(false);
            R(false);
        }
        editText.setEnabled(z2);
        textView2.setVisibility(8);
        textView2.setText("");
    }

    public final void T(LinearLayout linearLayout, Switch r5) {
        boolean zIsEmpty = vs.p.q(this).a.isEmpty();
        boolean z = !zIsEmpty;
        linearLayout.setVisibility(!zIsEmpty ? 0 : 8);
        this.Y = true;
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        r5.setChecked(tfVar.b.getBoolean("autostart_enabled_hint", false));
        r5.isChecked();
        v(r5);
        r5.setEnabled(z);
        this.Y = false;
    }

    public final void U(TextView textView) {
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        String strC = C(tfVar.s0());
        tf tfVar2 = this.B;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        String str = tfVar2.u0().a;
        if (pw0.s0(str)) {
            str = "?";
        }
        tf tfVar3 = this.B;
        if (tfVar3 == null) {
            a40.H("clientData");
            throw null;
        }
        String str2 = tfVar3.u0().b;
        String str3 = pw0.s0(str2) ? "?" : str2;
        tf tfVar4 = this.B;
        if (tfVar4 == null) {
            a40.H("clientData");
            throw null;
        }
        String str4 = tfVar4.u0().c;
        if (pw0.s0(str4)) {
            str4 = "неизвестно";
        }
        textView.setText("Предпочтение: " + strC + ". Последний выход: " + str + " / " + str3 + " / " + str4);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V(android.widget.TextView r7) {
        /*
            r6 = this;
            tf r0 = r6.B
            java.lang.String r1 = "clientData"
            r2 = 0
            if (r0 == 0) goto L9d
            o80 r0 = r0.D0()
            tf r3 = r6.B
            if (r3 == 0) goto L99
            boolean r3 = r3.g2()
            if (r0 == 0) goto L28
            java.lang.String r4 = r0.c
            if (r4 == 0) goto L28
            boolean r5 = defpackage.pw0.s0(r4)
            if (r5 == 0) goto L30
            tf r6 = r6.B
            if (r6 == 0) goto L24
            goto L2c
        L24:
            defpackage.a40.H(r1)
            throw r2
        L28:
            tf r6 = r6.B
            if (r6 == 0) goto L95
        L2c:
            java.lang.String r4 = r6.c1()
        L30:
            if (r0 == 0) goto L35
            java.util.List r6 = r0.g
            goto L36
        L35:
            r6 = r2
        L36:
            if (r6 != 0) goto L3a
            au r6 = defpackage.au.d
        L3a:
            boolean r1 = r6.isEmpty()
            r5 = 0
            if (r1 == 0) goto L42
            goto L61
        L42:
            java.util.Iterator r6 = r6.iterator()
        L46:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L61
            java.lang.Object r1 = r6.next()
            tz r1 = (defpackage.tz) r1
            vz r1 = r1.c
            boolean r1 = r1.e
            if (r1 == 0) goto L46
            int r5 = r5 + 1
            if (r5 < 0) goto L5d
            goto L46
        L5d:
            defpackage.jg.f0()
            throw r2
        L61:
            r6 = 1
            if (r0 == 0) goto L77
            boolean r1 = r0.b
            if (r1 != r6) goto L77
            if (r3 == 0) goto L77
            if (r5 <= 0) goto L77
            java.lang.String r6 = B(r4)
            java.lang.String r0 = "Раздача активна, выход в "
            java.lang.String r6 = r0.concat(r6)
            goto L91
        L77:
            if (r0 == 0) goto L8a
            boolean r0 = r0.b
            if (r0 != r6) goto L8a
            if (r3 == 0) goto L8a
            java.lang.String r6 = B(r4)
            java.lang.String r0 = "Прокси активен, выход в "
            java.lang.String r6 = r0.concat(r6)
            goto L91
        L8a:
            if (r3 == 0) goto L8f
            java.lang.String r6 = "Прокси включён, ждёт живой VPN"
            goto L91
        L8f:
            java.lang.String r6 = "Пустить в VPN устройства, подключённые к телефону"
        L91:
            r7.setText(r6)
            return
        L95:
            defpackage.a40.H(r1)
            throw r2
        L99:
            defpackage.a40.H(r1)
            throw r2
        L9d:
            defpackage.a40.H(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.SettingsActivity.V(android.widget.TextView):void");
    }

    public final void W(boolean z) {
        f31 f31Var;
        String str;
        if (!z) {
            AtomicBoolean atomicBoolean = q7.a;
        }
        e31 e31Var = e31.e;
        if (z) {
            tf tfVar = this.B;
            if (tfVar == null) {
                a40.H("clientData");
                throw null;
            }
            f31Var = new f31(e31Var, tfVar.A0(), 0, 0L, 0L, "Проверяем наличие новой версии...");
        } else {
            f31Var = !pw0.s0("") ? new f31(e31.h, "", 100, 0L, 0L, "Скачано обновление ".concat("")) : q7.j(this);
        }
        long j = f31Var.e;
        e31 e31Var2 = f31Var.a;
        String str2 = f31Var.f;
        TextView textView = this.S;
        if (textView == null) {
            a40.H("rowManualUpdateCheck");
            throw null;
        }
        e31 e31Var3 = e31.f;
        boolean z2 = true;
        textView.setEnabled(!(e31Var2 == e31Var || e31Var2 == e31Var3 || e31Var2 == e31.g || e31Var2 == e31.i));
        TextView textView2 = this.S;
        if (textView2 == null) {
            a40.H("rowManualUpdateCheck");
            throw null;
        }
        textView2.setAlpha(textView2.isEnabled() ? 1.0f : 0.8f);
        TextView textView3 = this.S;
        if (textView3 == null) {
            a40.H("rowManualUpdateCheck");
            throw null;
        }
        textView3.setTextColor(ht0.b[e31Var2.ordinal()] == 1 ? Color.parseColor("#13A10E") : -1);
        TextView textView4 = this.S;
        if (textView4 == null) {
            a40.H("rowManualUpdateCheck");
            throw null;
        }
        switch (e31Var2.ordinal()) {
            case 0:
            case 2:
            case 3:
            case 6:
                str = "Проверить обновления";
                break;
            case 1:
                str = "Проверяем обновления...";
                break;
            case 4:
                str = "Обновить приложение";
                break;
            case 5:
                str = "Устанавливаем обновление...";
                break;
            default:
                s7.s();
                return;
        }
        textView4.setText(str);
        switch (e31Var2.ordinal()) {
            case 0:
                ProgressBar progressBar = this.T;
                if (progressBar == null) {
                    a40.H("pbManualUpdate");
                    throw null;
                }
                progressBar.setVisibility(8);
                TextView textView5 = this.U;
                if (textView5 != null) {
                    textView5.setVisibility(8);
                    return;
                } else {
                    a40.H("tvManualUpdateStatus");
                    throw null;
                }
            case 1:
            case 2:
            case 3:
            case 5:
                ProgressBar progressBar2 = this.T;
                if (progressBar2 == null) {
                    a40.H("pbManualUpdate");
                    throw null;
                }
                progressBar2.setVisibility(0);
                ProgressBar progressBar3 = this.T;
                if (progressBar3 == null) {
                    a40.H("pbManualUpdate");
                    throw null;
                }
                if (e31Var2 != e31Var && (e31Var2 != e31Var3 || j > 0)) {
                    z2 = false;
                }
                progressBar3.setIndeterminate(z2);
                if (e31Var2 != e31Var && (e31Var2 != e31Var3 || j > 0)) {
                    ProgressBar progressBar4 = this.T;
                    if (progressBar4 == null) {
                        a40.H("pbManualUpdate");
                        throw null;
                    }
                    progressBar4.setProgress(ym.m(f31Var.c, 0, 100));
                }
                TextView textView6 = this.U;
                if (textView6 == null) {
                    a40.H("tvManualUpdateStatus");
                    throw null;
                }
                textView6.setVisibility(0);
                TextView textView7 = this.U;
                if (textView7 != null) {
                    textView7.setText(str2);
                    return;
                } else {
                    a40.H("tvManualUpdateStatus");
                    throw null;
                }
            case 4:
                ProgressBar progressBar5 = this.T;
                if (progressBar5 == null) {
                    a40.H("pbManualUpdate");
                    throw null;
                }
                progressBar5.setVisibility(8);
                TextView textView8 = this.U;
                if (textView8 == null) {
                    a40.H("tvManualUpdateStatus");
                    throw null;
                }
                textView8.setVisibility(0);
                TextView textView9 = this.U;
                if (textView9 != null) {
                    textView9.setText(str2);
                    return;
                } else {
                    a40.H("tvManualUpdateStatus");
                    throw null;
                }
            case 6:
                ProgressBar progressBar6 = this.T;
                if (progressBar6 == null) {
                    a40.H("pbManualUpdate");
                    throw null;
                }
                progressBar6.setVisibility(8);
                TextView textView10 = this.U;
                if (textView10 == null) {
                    a40.H("tvManualUpdateStatus");
                    throw null;
                }
                textView10.setVisibility(0);
                TextView textView11 = this.U;
                if (textView11 != null) {
                    textView11.setText(str2);
                    return;
                } else {
                    a40.H("tvManualUpdateStatus");
                    throw null;
                }
            default:
                s7.s();
                return;
        }
    }

    public final void X(Switch r2, TextView textView, boolean z) {
        this.Z = true;
        r2.setChecked(z);
        v(r2);
        r2.setEnabled(true);
        r2.setClickable(true);
        textView.setText("");
        textView.setVisibility(8);
        this.Z = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x032a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y(android.widget.Switch r28, android.widget.RadioGroup r29, android.widget.EditText r30, android.widget.TextView r31) {
        /*
            Method dump skipped, instructions count: 876
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.SettingsActivity.Y(android.widget.Switch, android.widget.RadioGroup, android.widget.EditText, android.widget.TextView):void");
    }

    public final void Z(TextView textView) {
        y31 y31Var = (y31) ig.t0(vs.p.q(this).b);
        String str = y31Var != null ? y31Var.a : null;
        if (str == null || pw0.s0(str)) {
            textView.setVisibility(8);
            textView.setOnClickListener(null);
        } else {
            textView.setVisibility(0);
            textView.setText("Открыть: ".concat(str));
            textView.setOnClickListener(new ss0(this, 0));
        }
    }

    public final void a0() {
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        String strB1 = tfVar.B1();
        tf tfVar2 = this.B;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        String strOptString = tfVar2.M3().optString("account_type");
        strOptString.getClass();
        String string = pw0.L0(strOptString).toString();
        tf tfVar3 = this.B;
        if (tfVar3 == null) {
            a40.H("clientData");
            throw null;
        }
        String strOptString2 = tfVar3.M3().optString("last_error");
        strOptString2.getClass();
        String string2 = pw0.L0(strOptString2).toString();
        TextView textView = this.L;
        if (textView != null) {
            textView.setText(pw0.s0(strB1) ? "Не задана — аккаунт бесплатный" : !pw0.s0(string2) ? "Ключ не принят: ".concat(string2) : pw0.s0(string) ? "Ключ сохранён, аккаунт ещё не проверен" : string.equalsIgnoreCase("free") ? "Ключ сохранён, но аккаунт остался бесплатным" : "Аккаунт: ".concat(string));
        } else {
            a40.H("tvWarpLicenseNote");
            throw null;
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:279:0x0a16  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0496  */
    @Override // defpackage.j4, androidx.activity.a, defpackage.lh, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r62) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.SettingsActivity.onCreate(android.os.Bundle):void");
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.b0.removeCallbacks(this.F0);
        this.k0 = false;
        this.j0.removeCallbacks(this.n0);
        try {
            unregisterReceiver(this.G0);
        } catch (Exception unused) {
        }
        if (this.I0) {
            try {
                unregisterReceiver(this.H0);
            } catch (Exception unused2) {
            } catch (Throwable th) {
                this.I0 = false;
                throw th;
            }
            this.I0 = false;
        }
        cw0 cw0Var = this.W;
        if (cw0Var != null) {
            cw0Var.i(null);
        }
        qm0 qm0Var = this.v0;
        if (qm0Var != null) {
            rm0.c.remove(qm0Var);
        }
        this.v0 = null;
        c.m(this.o0);
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onPause() {
        super.onPause();
        lt0 lt0Var = this.h0;
        Handler handler = this.a0;
        handler.removeCallbacks(lt0Var);
        handler.removeCallbacks(this.i0);
        this.k0 = false;
        this.j0.removeCallbacks(this.n0);
        this.b0.removeCallbacks(this.F0);
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        int iL1 = tfVar.l1();
        tf tfVar2 = this.B;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        Set setK1 = tfVar2.k1();
        tf tfVar3 = this.B;
        if (tfVar3 == null) {
            a40.H("clientData");
            throw null;
        }
        boolean Z = tfVar3.Z();
        tf tfVar4 = this.B;
        if (tfVar4 == null) {
            a40.H("clientData");
            throw null;
        }
        boolean z = tfVar4.b.getBoolean("auto_app_update", false);
        tf tfVar5 = this.B;
        if (tfVar5 == null) {
            a40.H("clientData");
            throw null;
        }
        String strS0 = tfVar5.s0();
        tf tfVar6 = this.B;
        if (tfVar6 == null) {
            a40.H("clientData");
            throw null;
        }
        String strT0 = tfVar6.t0();
        tf tfVar7 = this.B;
        if (tfVar7 == null) {
            a40.H("clientData");
            throw null;
        }
        boolean zP1 = tfVar7.p1();
        tf tfVar8 = this.B;
        if (tfVar8 == null) {
            a40.H("clientData");
            throw null;
        }
        String strS1 = tfVar8.s1();
        tf tfVar9 = this.B;
        if (tfVar9 == null) {
            a40.H("clientData");
            throw null;
        }
        String strQ1 = tfVar9.q1();
        boolean z2 = true;
        boolean z3 = ((iL1 == this.p0 && setK1.equals(this.q0)) || this.C0) ? false : true;
        boolean zEquals = strS0.equals(this.u0);
        boolean zEquals2 = strT0.equals(this.y0);
        boolean z4 = (zP1 == this.z0 && strS1.equals(this.A0) && strQ1.equals(this.B0)) ? false : true;
        boolean z5 = (zEquals || this.D0) ? false : true;
        boolean z6 = (zEquals2 || this.E0) ? false : true;
        if (Z == this.r0 && z == this.s0 && !z5 && !z6 && !z4) {
            z2 = false;
        }
        if (z3 || z2) {
            AtomicBoolean atomicBoolean = tf.B;
        }
        J(z3, z5, z6, z4);
        this.C0 = false;
        this.D0 = false;
        this.E0 = false;
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onResume() throws Throwable {
        super.onResume();
        tf tfVar = this.B;
        ok okVar = null;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        this.p0 = tfVar.l1();
        tf tfVar2 = this.B;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        this.q0 = tfVar2.k1();
        AtomicBoolean atomicBoolean = q7.a;
        Switch r0 = (Switch) findViewById(R.id.sw_background);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.row_autostart);
        Switch r4 = (Switch) findViewById(R.id.sw_autostart);
        TextView textView = (TextView) findViewById(R.id.row_background_vendor);
        r0.getClass();
        x(r0);
        linearLayout.getClass();
        r4.getClass();
        T(linearLayout, r4);
        textView.getClass();
        Z(textView);
        TextView textView2 = (TextView) findViewById(R.id.tv_warp_configs_note);
        if (textView2 != null) {
            textView2.setText("Загрузка...");
            c.C(this.o0, null, 0, new jt0(textView2, this, null), 3);
        }
        TextView textView3 = (TextView) findViewById(R.id.tv_local_proxy_note);
        if (textView3 != null) {
            V(textView3);
        }
        View viewFindViewById = findViewById(R.id.tv_connection_selector_title);
        viewFindViewById.getClass();
        TextView textView4 = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.rg_exit_region);
        viewFindViewById2.getClass();
        RadioGroup radioGroup = (RadioGroup) viewFindViewById2;
        List list = ei.e;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            RadioButton radioButton = (RadioButton) findViewById(((Number) it.next()).intValue());
            if (radioButton != null) {
                arrayList.add(radioButton);
            }
        }
        View viewFindViewById3 = findViewById(R.id.tv_exit_last);
        viewFindViewById3.getClass();
        z(textView4, radioGroup, arrayList, (TextView) viewFindViewById3);
        Switch r02 = this.I;
        if (r02 == null) {
            a40.H("swTrafficMask");
            throw null;
        }
        RadioGroup radioGroup2 = this.J;
        if (radioGroup2 == null) {
            a40.H("rgTrafficMaskMode");
            throw null;
        }
        EditText editText = this.K;
        if (editText == null) {
            a40.H("etTrafficMaskHost");
            throw null;
        }
        TextView textView5 = this.M;
        if (textView5 == null) {
            a40.H("tvTrafficMaskActive");
            throw null;
        }
        Y(r02, radioGroup2, editText, textView5);
        tf tfVar3 = this.B;
        if (tfVar3 == null) {
            a40.H("clientData");
            throw null;
        }
        int i = 1;
        if (tfVar3.l1() != 0) {
            I(true);
        }
        Handler handler = this.a0;
        lt0 lt0Var = this.h0;
        handler.removeCallbacks(lt0Var);
        handler.post(lt0Var);
        lt0 lt0Var2 = this.i0;
        handler.removeCallbacks(lt0Var2);
        handler.post(lt0Var2);
        this.k0 = true;
        Handler handler2 = this.j0;
        ws0 ws0Var = this.n0;
        handler2.removeCallbacks(ws0Var);
        handler2.post(ws0Var);
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImplF = jc1.F(this);
        fn fnVar = xp.b;
        c.C(lifecycleCoroutineScopeImplF, fnVar, 0, new p9(this, okVar, 6), 2);
        TextView textView6 = (TextView) findViewById(R.id.tv_tor_bridges_status);
        if (textView6 == null) {
            return;
        }
        c.C(jc1.F(this), fnVar, 0, new jt0(this, textView6, okVar, i), 2);
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onStart() {
        super.onStart();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addDataScheme("package");
        try {
            int i = Build.VERSION.SDK_INT;
            nt0 nt0Var = this.G0;
            if (i >= 33) {
                registerReceiver(nt0Var, intentFilter, 4);
            } else {
                registerReceiver(nt0Var, intentFilter);
            }
        } catch (Exception unused) {
        }
        if (this.I0) {
            return;
        }
        IntentFilter intentFilter2 = new IntentFilter("com.kiberportal.lite.VPN_STATE");
        try {
            int i2 = Build.VERSION.SDK_INT;
            nt0 nt0Var2 = this.H0;
            if (i2 >= 33) {
                registerReceiver(nt0Var2, intentFilter2, 4);
            } else {
                registerReceiver(nt0Var2, intentFilter2);
            }
            this.I0 = true;
        } catch (Exception unused2) {
        }
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onStop() {
        super.onStop();
        try {
            unregisterReceiver(this.G0);
        } catch (Exception unused) {
        }
        if (this.I0) {
            try {
                unregisterReceiver(this.H0);
            } catch (Exception unused2) {
            } catch (Throwable th) {
                this.I0 = false;
                throw th;
            }
            this.I0 = false;
        }
    }

    public final void v(Switch r2) {
        r2.setThumbTintList(ym.r(this, R.color.switch_thumb_tint_liquid));
        r2.setTrackTintList(ym.r(this, R.color.switch_track_tint_liquid));
    }

    public final void w(TextView textView, boolean z) {
        ql0 ql0VarU;
        String str;
        TextView textView2 = (TextView) findViewById(R.id.btn_proton_refresh);
        if (textView2 == null) {
            return;
        }
        ql0 ql0Var = ql0.f;
        if (z) {
            tf tfVar = this.B;
            if (tfVar == null) {
                a40.H("clientData");
                throw null;
            }
            ql0VarU = a40.u(rm0.g.get(), tfVar.s0());
        } else {
            ql0VarU = ql0Var;
        }
        if (ql0VarU == ql0Var) {
            textView2.setVisibility(8);
            textView2.setOnClickListener(null);
            return;
        }
        textView2.setVisibility(0);
        int[] iArr = ht0.a;
        boolean z2 = iArr[ql0VarU.ordinal()] == 1 ? rm0.a.get() : this.M0;
        boolean z3 = iArr[ql0VarU.ordinal()] == 1 ? this.K0 : this.J0;
        textView2.setEnabled(!z2);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        int iOrdinal = ql0VarU.ordinal();
        if (iOrdinal == 0) {
            str = z2 ? "Профили Cloudflare выпускаются…" : z3 ? "Обновить свои профили Cloudflare" : "Сгенерировать свои профили Cloudflare";
        } else if (iOrdinal == 1) {
            str = z2 ? "Профили GATE выпускаются…" : z3 ? "Обновить профили GATE" : "Выпустить профили GATE";
        } else {
            if (iOrdinal != 2) {
                s7.s();
                return;
            }
            str = "";
        }
        textView2.setText(str);
        textView2.setOnClickListener(new im(ql0VarU, this, textView2, textView, 1));
    }

    public final void x(Switch r4) {
        ColorStateList.valueOf(Color.parseColor("#13A10E")).getClass();
        ColorStateList.valueOf(-7829368).getClass();
        this.X = true;
        r4.setChecked(((PowerManager) getSystemService(PowerManager.class)).isIgnoringBatteryOptimizations(getPackageName()));
        v(r4);
        r4.setEnabled(true);
        this.X = false;
    }

    public final void y(RadioGroup radioGroup, ArrayList arrayList) {
        List list = ei.a;
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        String strS0 = tfVar.s0();
        if (rm0.g.get()) {
            strS0 = "proton";
        }
        RadioButton radioButton = (RadioButton) ig.u0(arrayList, ei.b(strS0));
        if (radioButton != null) {
            radioGroup.check(radioButton.getId());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v18, types: [android.widget.RadioGroup$OnCheckedChangeListener, gt0] */
    public final void z(TextView textView, final RadioGroup radioGroup, final ArrayList arrayList, final TextView textView2) throws Throwable {
        Object obj;
        Throwable th;
        char c;
        tf tfVar = this.B;
        Throwable th2 = null;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        int i = 0;
        if (tfVar.e2()) {
            w(textView2, false);
            textView.setText("Выбор протокола");
            textView.setTextColor(Color.parseColor("#F3C94A"));
            w60 w60VarG = sn0.g();
            w60VarG.add("auto");
            tf tfVar2 = this.B;
            if (tfVar2 == null) {
                a40.H("clientData");
                throw null;
            }
            w60VarG.addAll(tfVar2.a0());
            List listP0 = ig.p0(sn0.d(w60VarG));
            tf tfVar3 = this.B;
            if (tfVar3 == null) {
                a40.H("clientData");
                throw null;
            }
            String strT0 = tfVar3.t0();
            if (!listP0.contains(strT0)) {
                strT0 = null;
            }
            String str = strT0 != null ? strT0 : "auto";
            radioGroup.setOnCheckedChangeListener(null);
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(Color.parseColor("#F3C94A"));
            colorStateListValueOf.getClass();
            int size = arrayList.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                int i4 = i2 + 1;
                if (i2 < 0) {
                    Throwable th3 = th2;
                    jg.g0();
                    throw th3;
                }
                RadioButton radioButton = (RadioButton) obj2;
                String str2 = (String) ig.u0(listP0, i2);
                if (str2 == null) {
                    radioButton.setVisibility(8);
                    radioButton.setEnabled(false);
                    radioButton.setTag(th2);
                    th = th2;
                    c = 65535;
                } else {
                    radioButton.setVisibility(0);
                    radioButton.setEnabled(true);
                    th = th2;
                    radioButton.setAlpha(1.0f);
                    radioButton.setTag(str2);
                    if (this.B == null) {
                        a40.H("clientData");
                        throw th;
                    }
                    radioButton.setText(tf.U(str2));
                    radioButton.setButtonTintList(colorStateListValueOf);
                    c = 65535;
                    radioButton.setTextColor(-1);
                }
                th2 = th;
                i2 = i4;
            }
            Throwable th4 = th2;
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    obj = th4;
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                if (a40.a(((RadioButton) obj3).getTag(), str)) {
                    obj = obj3;
                    break;
                }
            }
            RadioButton radioButton2 = (RadioButton) obj;
            if (radioButton2 == null) {
                radioButton2 = (RadioButton) ig.t0(arrayList);
            }
            if (radioButton2 != null) {
                radioGroup.check(radioButton2.getId());
            } else {
                radioGroup.clearCheck();
            }
            radioGroup.setOnCheckedChangeListener(new br(arrayList, this, textView2));
            return;
        }
        if (arrayList.size() < ei.a.size()) {
            return;
        }
        textView.setText("Выбор протокола/региона");
        textView.setTextColor(-1);
        ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(Color.parseColor("#13A10E"));
        colorStateListValueOf2.getClass();
        int size3 = arrayList.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj4 = arrayList.get(i5);
            i5++;
            RadioButton radioButton3 = (RadioButton) obj4;
            radioButton3.setVisibility(0);
            radioButton3.setEnabled(true);
            radioButton3.setAlpha(1.0f);
            radioButton3.setTag(null);
            radioButton3.setButtonTintList(colorStateListValueOf2);
            radioButton3.setTextColor(-1);
        }
        int size4 = arrayList.size();
        int i6 = 0;
        int i7 = 0;
        while (i7 < size4) {
            Object obj5 = arrayList.get(i7);
            i7++;
            int i8 = i6 + 1;
            if (i6 < 0) {
                jg.g0();
                throw null;
            }
            RadioButton radioButton4 = (RadioButton) obj5;
            String str3 = (String) ig.u0(ei.b, i6);
            if (str3 == null) {
                str3 = "";
            }
            radioButton4.setText(str3);
            i6 = i8;
        }
        int size5 = arrayList.size();
        int i9 = 0;
        while (i9 < size5) {
            Object obj6 = arrayList.get(i9);
            i9++;
            RadioButton radioButton5 = (RadioButton) obj6;
            radioButton5.setEnabled(true);
            radioButton5.setAlpha(1.0f);
        }
        List list = ei.a;
        Object obj7 = dg0.a;
        boolean zY = dg0.y(this);
        tf tfVar4 = this.B;
        if (tfVar4 == null) {
            a40.H("clientData");
            throw null;
        }
        di diVarA = ei.a(zY, tfVar4.H3().optBoolean("registering", false), this.u0);
        String str4 = diVarA.c;
        int size6 = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size6) {
            Object obj8 = arrayList.get(i11);
            i11++;
            int i12 = i10 + 1;
            if (i10 < 0) {
                jg.g0();
                throw null;
            }
            RadioButton radioButton6 = (RadioButton) obj8;
            Boolean bool = (Boolean) ig.u0(diVarA.a, i10);
            boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
            radioButton6.setEnabled(zBooleanValue);
            radioButton6.setAlpha(zBooleanValue ? 1.0f : 0.45f);
            i10 = i12;
        }
        String str5 = diVarA.b;
        if (str5 != null) {
            tf tfVar5 = this.B;
            if (tfVar5 == null) {
                a40.H("clientData");
                throw null;
            }
            tfVar5.O4(str5);
            this.u0 = str5;
            Toast.makeText(this, "CONNECT недоступен на этом устройстве.", 1).show();
        }
        if (!pw0.s0(str4)) {
            textView2.setText(str4);
            radioGroup.setOnCheckedChangeListener(null);
            y(radioGroup, arrayList);
            return;
        }
        radioGroup.setOnCheckedChangeListener(null);
        AtomicBoolean atomicBoolean = rm0.a;
        boolean z = rm0.g.get();
        y(radioGroup, arrayList);
        ?? r5 = new RadioGroup.OnCheckedChangeListener() { // from class: gt0
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i13) throws JSONException, IOException {
                String str6;
                int i14 = SettingsActivity.N0;
                ArrayList arrayList2 = arrayList;
                int size7 = arrayList2.size();
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                while (true) {
                    if (i17 >= size7) {
                        i16 = -1;
                        break;
                    }
                    Object obj9 = arrayList2.get(i17);
                    i17++;
                    if (((RadioButton) obj9).getId() == i13) {
                        break;
                    } else {
                        i16++;
                    }
                }
                String strC = "auto";
                if (i16 >= 0 && (str6 = (String) ig.u0(ei.a, i16)) != null) {
                    strC = str6;
                }
                boolean zEquals = strC.equals("tor");
                SettingsActivity settingsActivity = this;
                RadioGroup radioGroup3 = radioGroup;
                TextView textView3 = textView2;
                ok okVar = null;
                if (zEquals) {
                    z80 z80Var = z80.a;
                    z80.c("Настройки: выбран TOR — транспорта ещё нет, запускаем обновление мостов.");
                    c.C(jc1.F(settingsActivity), xp.b, 0, new jt0(settingsActivity, textView3, okVar, i15), 2);
                    radioGroup3.setOnCheckedChangeListener(null);
                    settingsActivity.y(radioGroup3, arrayList2);
                    radioGroup3.setOnCheckedChangeListener(settingsActivity.L0);
                    return;
                }
                List list2 = ei.a;
                tf tfVar6 = settingsActivity.B;
                if (tfVar6 == null) {
                    a40.H("clientData");
                    throw null;
                }
                String strO0 = tfVar6.O0();
                if (strC.equals("opera")) {
                    strC = ei.c(strO0);
                }
                int i18 = 1;
                if (!strC.equals("proton")) {
                    AtomicBoolean atomicBoolean2 = rm0.a;
                    rm0.c();
                    tf tfVar7 = settingsActivity.B;
                    if (tfVar7 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    tfVar7.Y4(false);
                    settingsActivity.A();
                    settingsActivity.w0 = null;
                    textView3.setVisibility(8);
                    settingsActivity.x0.removeCallbacksAndMessages(null);
                    tf tfVar8 = settingsActivity.B;
                    if (tfVar8 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    tfVar8.O4(strC);
                    settingsActivity.U(textView3);
                    settingsActivity.w(textView3, true);
                    if (strC.equals(settingsActivity.u0)) {
                        return;
                    }
                    settingsActivity.K(strC);
                    return;
                }
                settingsActivity.A();
                AtomicBoolean atomicBoolean3 = rm0.a;
                rm0.g.set(true);
                settingsActivity.w0 = null;
                textView3.setVisibility(0);
                zs0 zs0Var = new zs0(settingsActivity, textView3, 0);
                settingsActivity.v0 = zs0Var;
                rm0.a(zs0Var);
                tf tfVar9 = settingsActivity.B;
                if (tfVar9 == null) {
                    a40.H("clientData");
                    throw null;
                }
                String strS0 = tfVar9.s0();
                tf tfVar10 = settingsActivity.B;
                if (tfVar10 == null) {
                    a40.H("clientData");
                    throw null;
                }
                tfVar10.O4("proton");
                tf tfVar11 = settingsActivity.B;
                if (tfVar11 == null) {
                    a40.H("clientData");
                    throw null;
                }
                tfVar11.Y4(true);
                settingsActivity.u0 = "proton";
                if (rm0.d(settingsActivity, false, new et0(settingsActivity, textView3, radioGroup3, arrayList2, strS0), 6)) {
                    return;
                }
                z80 z80Var2 = z80.a;
                z80.c("Proton: прогон уже идёт — подписываемся на его итог, второй не заводим.");
                rm0.a(new v90(settingsActivity, i18));
            }
        };
        this.L0 = r5;
        radioGroup.setOnCheckedChangeListener(r5);
        String str6 = this.w0;
        w(textView2, true);
        if (!z) {
            tf tfVar6 = this.B;
            if (tfVar6 == null) {
                a40.H("clientData");
                throw null;
            }
            if (!tfVar6.s0().equals("proton")) {
                if (str6 != null) {
                    textView2.setVisibility(0);
                    textView2.setText(str6);
                    return;
                } else {
                    textView2.setVisibility(8);
                    U(textView2);
                    return;
                }
            }
        }
        textView2.setVisibility(0);
        if (str6 == null) {
            Object obj9 = rm0.b.get();
            obj9.getClass();
            String str7 = (String) obj9;
            if (pw0.s0(str7)) {
                str7 = "Proton: профили не создавались";
            }
            str6 = str7;
        }
        textView2.setText(str6);
    }
}
