package com.kiberportal.lite;

import android.app.UiModeManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.kiberportal.lite.LocalProxyActivity;
import defpackage.a40;
import defpackage.au;
import defpackage.ig;
import defpackage.j4;
import defpackage.jh0;
import defpackage.kk;
import defpackage.o80;
import defpackage.tf;
import defpackage.tz;
import defpackage.w11;
import defpackage.ym;
import defpackage.z8;
import go.kiberportal.gojni.R;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class LocalProxyActivity extends j4 {
    public static final /* synthetic */ int a0 = 0;
    public tf B;
    public TextView C;
    public TextView D;
    public TextView E;
    public TextView F;
    public TextView G;
    public TextView H;
    public TextView I;
    public TextView J;
    public TextView K;
    public LinearLayout L;
    public LinearLayout M;
    public TextView N;
    public TextView O;
    public TextView P;
    public TextView Q;
    public TextView R;
    public TextView S;
    public TextView T;
    public TextView U;
    public long W;
    public long X;
    public List V = au.d;
    public final Handler Y = new Handler(Looper.getMainLooper());
    public final z8 Z = new z8(13, this);

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(1, 0, 0);
        } else {
            overridePendingTransition(0, 0);
        }
    }

    @Override // defpackage.j4, androidx.activity.a, defpackage.lh, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(0, 0, 0);
        } else {
            overridePendingTransition(0, 0);
        }
        setContentView(R.layout.activity_local_proxy);
        Set set = jh0.a;
        View viewFindViewById = findViewById(android.R.id.content);
        viewFindViewById.getClass();
        jh0.a(viewFindViewById);
        this.B = new tf(this);
        View viewFindViewById2 = findViewById(R.id.btn_toggle_proxy);
        viewFindViewById2.getClass();
        this.C = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.tv_proxy_status);
        viewFindViewById3.getClass();
        this.D = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.tv_proxy_summary);
        viewFindViewById4.getClass();
        this.E = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.tv_host_port);
        viewFindViewById5.getClass();
        this.F = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.tv_username);
        viewFindViewById6.getClass();
        this.G = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.tv_password);
        viewFindViewById7.getClass();
        this.H = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.btn_regenerate_creds);
        viewFindViewById8.getClass();
        this.I = (TextView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.tv_unauthorized_counter);
        viewFindViewById9.getClass();
        this.J = (TextView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.tv_unauthorized_empty);
        viewFindViewById10.getClass();
        this.K = (TextView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.container_unauthorized_attempts);
        viewFindViewById11.getClass();
        this.L = (LinearLayout) viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.container_gateway_endpoints);
        viewFindViewById12.getClass();
        this.M = (LinearLayout) viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.tv_gateway_empty);
        viewFindViewById13.getClass();
        this.N = (TextView) viewFindViewById13;
        View viewFindViewById14 = findViewById(R.id.tv_portal_url);
        viewFindViewById14.getClass();
        this.O = (TextView) viewFindViewById14;
        View viewFindViewById15 = findViewById(R.id.tv_pac_url);
        viewFindViewById15.getClass();
        this.P = (TextView) viewFindViewById15;
        View viewFindViewById16 = findViewById(R.id.btn_toggle_open_tethered);
        viewFindViewById16.getClass();
        this.Q = (TextView) viewFindViewById16;
        View viewFindViewById17 = findViewById(R.id.tv_open_tethered_hint);
        viewFindViewById17.getClass();
        this.R = (TextView) viewFindViewById17;
        View viewFindViewById18 = findViewById(R.id.btn_toggle_allow_direct);
        viewFindViewById18.getClass();
        this.S = (TextView) viewFindViewById18;
        View viewFindViewById19 = findViewById(R.id.tv_allow_direct_hint);
        viewFindViewById19.getClass();
        this.T = (TextView) viewFindViewById19;
        View viewFindViewById20 = findViewById(R.id.tv_gateway_lead);
        viewFindViewById20.getClass();
        this.U = (TextView) viewFindViewById20;
        TextView textView = this.C;
        if (textView == null) {
            a40.H("btnToggle");
            throw null;
        }
        TextView textView2 = this.O;
        if (textView2 == null) {
            a40.H("tvPortalUrl");
            throw null;
        }
        TextView textView3 = this.P;
        if (textView3 == null) {
            a40.H("tvPacUrl");
            throw null;
        }
        TextView textView4 = this.F;
        if (textView4 == null) {
            a40.H("tvHostPort");
            throw null;
        }
        TextView textView5 = this.G;
        if (textView5 == null) {
            a40.H("tvUsername");
            throw null;
        }
        TextView textView6 = this.H;
        if (textView6 == null) {
            a40.H("tvPassword");
            throw null;
        }
        TextView textView7 = this.I;
        if (textView7 == null) {
            a40.H("btnRegenerate");
            throw null;
        }
        TextView textView8 = this.Q;
        if (textView8 == null) {
            a40.H("btnToggleOpenTethered");
            throw null;
        }
        boolean z = false;
        TextView textView9 = this.S;
        if (textView9 == null) {
            a40.H("btnToggleAllowDirect");
            throw null;
        }
        final int i = 1;
        final int i2 = 2;
        final int i3 = 3;
        final int i4 = 4;
        View[] viewArr = {textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9};
        UiModeManager uiModeManager = (UiModeManager) kk.b(this, UiModeManager.class);
        if (uiModeManager != null && uiModeManager.getCurrentModeType() == 4) {
            int i5 = 0;
            while (i5 < 9) {
                View view = viewArr[i5];
                view.setFocusable(true);
                view.setFocusableInTouchMode(z);
                if (Build.VERSION.SDK_INT >= 26) {
                    view.setDefaultFocusHighlightEnabled(false);
                }
                view.setOnFocusChangeListener(new w11());
                i5++;
                z = false;
            }
        }
        TextView textView10 = this.S;
        if (textView10 == null) {
            a40.H("btnToggleAllowDirect");
            throw null;
        }
        textView10.setOnClickListener(new View.OnClickListener(this) { // from class: m80
            public final /* synthetic */ LocalProxyActivity e;

            {
                this.e = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException, IOException {
                String str;
                int i6 = i;
                LocalProxyActivity localProxyActivity = this.e;
                switch (i6) {
                    case 0:
                        tf tfVar = localProxyActivity.B;
                        if (tfVar == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        ug0 ug0VarA4 = tfVar.a4();
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, "Новые данные: " + ((String) ug0VarA4.d) + " / " + ((String) ug0VarA4.e), 0).show();
                        return;
                    case 1:
                        tf tfVar2 = localProxyActivity.B;
                        if (tfVar2 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zC2 = tfVar2.c2();
                        boolean z2 = !zC2;
                        tf tfVar3 = localProxyActivity.B;
                        if (tfVar3 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar3.b.edit().putBoolean("gateway_allow_direct_without_vpn", z2).commit();
                        tfVar3.L5(new ug0("allow_direct", Boolean.valueOf(z2)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, !zC2 ? "Без VPN трафик клиентов пойдёт открыто" : "Без VPN трафик клиентов выпускаться не будет", 0).show();
                        return;
                    case 2:
                        int i7 = LocalProxyActivity.a0;
                        String strU = localProxyActivity.u();
                        if (pw0.s0(strU)) {
                            return;
                        }
                        localProxyActivity.s("Адрес страницы настройки", strU);
                        return;
                    case 3:
                        int i8 = LocalProxyActivity.a0;
                        String strT = localProxyActivity.t();
                        if (pw0.s0(strT)) {
                            return;
                        }
                        localProxyActivity.s("PAC", strT);
                        return;
                    case 4:
                        tf tfVar4 = localProxyActivity.B;
                        if (tfVar4 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zD2 = tfVar4.d2();
                        boolean z3 = !zD2;
                        tf tfVar5 = localProxyActivity.B;
                        if (tfVar5 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar5.b.edit().putBoolean("gateway_open_for_tethered", z3).commit();
                        tfVar5.L5(new ug0("open_for_tethered", Boolean.valueOf(z3)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, !zD2 ? "Клиенты раздачи подключаются без пароля" : "Логин и пароль снова обязательны для всех", 0).show();
                        return;
                    case 5:
                        int i9 = LocalProxyActivity.a0;
                        tz tzVarV = localProxyActivity.v();
                        if (tzVarV == null || (str = tzVarV.a) == null) {
                            str = "127.0.0.1";
                        }
                        if (localProxyActivity.B != null) {
                            localProxyActivity.s("Прокси", str.concat(":1370"));
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    case 6:
                        tf tfVar6 = localProxyActivity.B;
                        if (tfVar6 != null) {
                            localProxyActivity.s("Логин прокси", (String) tfVar6.S().d);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    case 7:
                        tf tfVar7 = localProxyActivity.B;
                        if (tfVar7 != null) {
                            localProxyActivity.s("Пароль прокси", (String) tfVar7.S().e);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    default:
                        tf tfVar8 = localProxyActivity.B;
                        if (tfVar8 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zG2 = tfVar8.g2();
                        boolean z4 = !zG2;
                        if (!zG2) {
                            tf tfVar9 = localProxyActivity.B;
                            if (tfVar9 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tfVar9.S();
                        }
                        tf tfVar10 = localProxyActivity.B;
                        if (tfVar10 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar10.b.edit().putBoolean("local_proxy_enabled", z4).commit();
                        tfVar10.L5(new ug0("enabled", Boolean.valueOf(z4)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        return;
                }
            }
        });
        TextView textView11 = this.O;
        if (textView11 == null) {
            a40.H("tvPortalUrl");
            throw null;
        }
        textView11.setOnClickListener(new View.OnClickListener(this) { // from class: m80
            public final /* synthetic */ LocalProxyActivity e;

            {
                this.e = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException, IOException {
                String str;
                int i6 = i2;
                LocalProxyActivity localProxyActivity = this.e;
                switch (i6) {
                    case 0:
                        tf tfVar = localProxyActivity.B;
                        if (tfVar == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        ug0 ug0VarA4 = tfVar.a4();
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, "Новые данные: " + ((String) ug0VarA4.d) + " / " + ((String) ug0VarA4.e), 0).show();
                        return;
                    case 1:
                        tf tfVar2 = localProxyActivity.B;
                        if (tfVar2 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zC2 = tfVar2.c2();
                        boolean z2 = !zC2;
                        tf tfVar3 = localProxyActivity.B;
                        if (tfVar3 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar3.b.edit().putBoolean("gateway_allow_direct_without_vpn", z2).commit();
                        tfVar3.L5(new ug0("allow_direct", Boolean.valueOf(z2)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, !zC2 ? "Без VPN трафик клиентов пойдёт открыто" : "Без VPN трафик клиентов выпускаться не будет", 0).show();
                        return;
                    case 2:
                        int i7 = LocalProxyActivity.a0;
                        String strU = localProxyActivity.u();
                        if (pw0.s0(strU)) {
                            return;
                        }
                        localProxyActivity.s("Адрес страницы настройки", strU);
                        return;
                    case 3:
                        int i8 = LocalProxyActivity.a0;
                        String strT = localProxyActivity.t();
                        if (pw0.s0(strT)) {
                            return;
                        }
                        localProxyActivity.s("PAC", strT);
                        return;
                    case 4:
                        tf tfVar4 = localProxyActivity.B;
                        if (tfVar4 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zD2 = tfVar4.d2();
                        boolean z3 = !zD2;
                        tf tfVar5 = localProxyActivity.B;
                        if (tfVar5 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar5.b.edit().putBoolean("gateway_open_for_tethered", z3).commit();
                        tfVar5.L5(new ug0("open_for_tethered", Boolean.valueOf(z3)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, !zD2 ? "Клиенты раздачи подключаются без пароля" : "Логин и пароль снова обязательны для всех", 0).show();
                        return;
                    case 5:
                        int i9 = LocalProxyActivity.a0;
                        tz tzVarV = localProxyActivity.v();
                        if (tzVarV == null || (str = tzVarV.a) == null) {
                            str = "127.0.0.1";
                        }
                        if (localProxyActivity.B != null) {
                            localProxyActivity.s("Прокси", str.concat(":1370"));
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    case 6:
                        tf tfVar6 = localProxyActivity.B;
                        if (tfVar6 != null) {
                            localProxyActivity.s("Логин прокси", (String) tfVar6.S().d);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    case 7:
                        tf tfVar7 = localProxyActivity.B;
                        if (tfVar7 != null) {
                            localProxyActivity.s("Пароль прокси", (String) tfVar7.S().e);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    default:
                        tf tfVar8 = localProxyActivity.B;
                        if (tfVar8 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zG2 = tfVar8.g2();
                        boolean z4 = !zG2;
                        if (!zG2) {
                            tf tfVar9 = localProxyActivity.B;
                            if (tfVar9 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tfVar9.S();
                        }
                        tf tfVar10 = localProxyActivity.B;
                        if (tfVar10 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar10.b.edit().putBoolean("local_proxy_enabled", z4).commit();
                        tfVar10.L5(new ug0("enabled", Boolean.valueOf(z4)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        return;
                }
            }
        });
        TextView textView12 = this.P;
        if (textView12 == null) {
            a40.H("tvPacUrl");
            throw null;
        }
        textView12.setOnClickListener(new View.OnClickListener(this) { // from class: m80
            public final /* synthetic */ LocalProxyActivity e;

            {
                this.e = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException, IOException {
                String str;
                int i6 = i3;
                LocalProxyActivity localProxyActivity = this.e;
                switch (i6) {
                    case 0:
                        tf tfVar = localProxyActivity.B;
                        if (tfVar == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        ug0 ug0VarA4 = tfVar.a4();
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, "Новые данные: " + ((String) ug0VarA4.d) + " / " + ((String) ug0VarA4.e), 0).show();
                        return;
                    case 1:
                        tf tfVar2 = localProxyActivity.B;
                        if (tfVar2 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zC2 = tfVar2.c2();
                        boolean z2 = !zC2;
                        tf tfVar3 = localProxyActivity.B;
                        if (tfVar3 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar3.b.edit().putBoolean("gateway_allow_direct_without_vpn", z2).commit();
                        tfVar3.L5(new ug0("allow_direct", Boolean.valueOf(z2)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, !zC2 ? "Без VPN трафик клиентов пойдёт открыто" : "Без VPN трафик клиентов выпускаться не будет", 0).show();
                        return;
                    case 2:
                        int i7 = LocalProxyActivity.a0;
                        String strU = localProxyActivity.u();
                        if (pw0.s0(strU)) {
                            return;
                        }
                        localProxyActivity.s("Адрес страницы настройки", strU);
                        return;
                    case 3:
                        int i8 = LocalProxyActivity.a0;
                        String strT = localProxyActivity.t();
                        if (pw0.s0(strT)) {
                            return;
                        }
                        localProxyActivity.s("PAC", strT);
                        return;
                    case 4:
                        tf tfVar4 = localProxyActivity.B;
                        if (tfVar4 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zD2 = tfVar4.d2();
                        boolean z3 = !zD2;
                        tf tfVar5 = localProxyActivity.B;
                        if (tfVar5 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar5.b.edit().putBoolean("gateway_open_for_tethered", z3).commit();
                        tfVar5.L5(new ug0("open_for_tethered", Boolean.valueOf(z3)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, !zD2 ? "Клиенты раздачи подключаются без пароля" : "Логин и пароль снова обязательны для всех", 0).show();
                        return;
                    case 5:
                        int i9 = LocalProxyActivity.a0;
                        tz tzVarV = localProxyActivity.v();
                        if (tzVarV == null || (str = tzVarV.a) == null) {
                            str = "127.0.0.1";
                        }
                        if (localProxyActivity.B != null) {
                            localProxyActivity.s("Прокси", str.concat(":1370"));
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    case 6:
                        tf tfVar6 = localProxyActivity.B;
                        if (tfVar6 != null) {
                            localProxyActivity.s("Логин прокси", (String) tfVar6.S().d);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    case 7:
                        tf tfVar7 = localProxyActivity.B;
                        if (tfVar7 != null) {
                            localProxyActivity.s("Пароль прокси", (String) tfVar7.S().e);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    default:
                        tf tfVar8 = localProxyActivity.B;
                        if (tfVar8 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zG2 = tfVar8.g2();
                        boolean z4 = !zG2;
                        if (!zG2) {
                            tf tfVar9 = localProxyActivity.B;
                            if (tfVar9 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tfVar9.S();
                        }
                        tf tfVar10 = localProxyActivity.B;
                        if (tfVar10 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar10.b.edit().putBoolean("local_proxy_enabled", z4).commit();
                        tfVar10.L5(new ug0("enabled", Boolean.valueOf(z4)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        return;
                }
            }
        });
        TextView textView13 = this.Q;
        if (textView13 == null) {
            a40.H("btnToggleOpenTethered");
            throw null;
        }
        textView13.setOnClickListener(new View.OnClickListener(this) { // from class: m80
            public final /* synthetic */ LocalProxyActivity e;

            {
                this.e = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException, IOException {
                String str;
                int i6 = i4;
                LocalProxyActivity localProxyActivity = this.e;
                switch (i6) {
                    case 0:
                        tf tfVar = localProxyActivity.B;
                        if (tfVar == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        ug0 ug0VarA4 = tfVar.a4();
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, "Новые данные: " + ((String) ug0VarA4.d) + " / " + ((String) ug0VarA4.e), 0).show();
                        return;
                    case 1:
                        tf tfVar2 = localProxyActivity.B;
                        if (tfVar2 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zC2 = tfVar2.c2();
                        boolean z2 = !zC2;
                        tf tfVar3 = localProxyActivity.B;
                        if (tfVar3 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar3.b.edit().putBoolean("gateway_allow_direct_without_vpn", z2).commit();
                        tfVar3.L5(new ug0("allow_direct", Boolean.valueOf(z2)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, !zC2 ? "Без VPN трафик клиентов пойдёт открыто" : "Без VPN трафик клиентов выпускаться не будет", 0).show();
                        return;
                    case 2:
                        int i7 = LocalProxyActivity.a0;
                        String strU = localProxyActivity.u();
                        if (pw0.s0(strU)) {
                            return;
                        }
                        localProxyActivity.s("Адрес страницы настройки", strU);
                        return;
                    case 3:
                        int i8 = LocalProxyActivity.a0;
                        String strT = localProxyActivity.t();
                        if (pw0.s0(strT)) {
                            return;
                        }
                        localProxyActivity.s("PAC", strT);
                        return;
                    case 4:
                        tf tfVar4 = localProxyActivity.B;
                        if (tfVar4 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zD2 = tfVar4.d2();
                        boolean z3 = !zD2;
                        tf tfVar5 = localProxyActivity.B;
                        if (tfVar5 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar5.b.edit().putBoolean("gateway_open_for_tethered", z3).commit();
                        tfVar5.L5(new ug0("open_for_tethered", Boolean.valueOf(z3)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, !zD2 ? "Клиенты раздачи подключаются без пароля" : "Логин и пароль снова обязательны для всех", 0).show();
                        return;
                    case 5:
                        int i9 = LocalProxyActivity.a0;
                        tz tzVarV = localProxyActivity.v();
                        if (tzVarV == null || (str = tzVarV.a) == null) {
                            str = "127.0.0.1";
                        }
                        if (localProxyActivity.B != null) {
                            localProxyActivity.s("Прокси", str.concat(":1370"));
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    case 6:
                        tf tfVar6 = localProxyActivity.B;
                        if (tfVar6 != null) {
                            localProxyActivity.s("Логин прокси", (String) tfVar6.S().d);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    case 7:
                        tf tfVar7 = localProxyActivity.B;
                        if (tfVar7 != null) {
                            localProxyActivity.s("Пароль прокси", (String) tfVar7.S().e);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    default:
                        tf tfVar8 = localProxyActivity.B;
                        if (tfVar8 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zG2 = tfVar8.g2();
                        boolean z4 = !zG2;
                        if (!zG2) {
                            tf tfVar9 = localProxyActivity.B;
                            if (tfVar9 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tfVar9.S();
                        }
                        tf tfVar10 = localProxyActivity.B;
                        if (tfVar10 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar10.b.edit().putBoolean("local_proxy_enabled", z4).commit();
                        tfVar10.L5(new ug0("enabled", Boolean.valueOf(z4)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        return;
                }
            }
        });
        TextView textView14 = this.F;
        if (textView14 == null) {
            a40.H("tvHostPort");
            throw null;
        }
        final int i6 = 5;
        textView14.setOnClickListener(new View.OnClickListener(this) { // from class: m80
            public final /* synthetic */ LocalProxyActivity e;

            {
                this.e = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException, IOException {
                String str;
                int i62 = i6;
                LocalProxyActivity localProxyActivity = this.e;
                switch (i62) {
                    case 0:
                        tf tfVar = localProxyActivity.B;
                        if (tfVar == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        ug0 ug0VarA4 = tfVar.a4();
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, "Новые данные: " + ((String) ug0VarA4.d) + " / " + ((String) ug0VarA4.e), 0).show();
                        return;
                    case 1:
                        tf tfVar2 = localProxyActivity.B;
                        if (tfVar2 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zC2 = tfVar2.c2();
                        boolean z2 = !zC2;
                        tf tfVar3 = localProxyActivity.B;
                        if (tfVar3 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar3.b.edit().putBoolean("gateway_allow_direct_without_vpn", z2).commit();
                        tfVar3.L5(new ug0("allow_direct", Boolean.valueOf(z2)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, !zC2 ? "Без VPN трафик клиентов пойдёт открыто" : "Без VPN трафик клиентов выпускаться не будет", 0).show();
                        return;
                    case 2:
                        int i7 = LocalProxyActivity.a0;
                        String strU = localProxyActivity.u();
                        if (pw0.s0(strU)) {
                            return;
                        }
                        localProxyActivity.s("Адрес страницы настройки", strU);
                        return;
                    case 3:
                        int i8 = LocalProxyActivity.a0;
                        String strT = localProxyActivity.t();
                        if (pw0.s0(strT)) {
                            return;
                        }
                        localProxyActivity.s("PAC", strT);
                        return;
                    case 4:
                        tf tfVar4 = localProxyActivity.B;
                        if (tfVar4 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zD2 = tfVar4.d2();
                        boolean z3 = !zD2;
                        tf tfVar5 = localProxyActivity.B;
                        if (tfVar5 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar5.b.edit().putBoolean("gateway_open_for_tethered", z3).commit();
                        tfVar5.L5(new ug0("open_for_tethered", Boolean.valueOf(z3)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, !zD2 ? "Клиенты раздачи подключаются без пароля" : "Логин и пароль снова обязательны для всех", 0).show();
                        return;
                    case 5:
                        int i9 = LocalProxyActivity.a0;
                        tz tzVarV = localProxyActivity.v();
                        if (tzVarV == null || (str = tzVarV.a) == null) {
                            str = "127.0.0.1";
                        }
                        if (localProxyActivity.B != null) {
                            localProxyActivity.s("Прокси", str.concat(":1370"));
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    case 6:
                        tf tfVar6 = localProxyActivity.B;
                        if (tfVar6 != null) {
                            localProxyActivity.s("Логин прокси", (String) tfVar6.S().d);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    case 7:
                        tf tfVar7 = localProxyActivity.B;
                        if (tfVar7 != null) {
                            localProxyActivity.s("Пароль прокси", (String) tfVar7.S().e);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    default:
                        tf tfVar8 = localProxyActivity.B;
                        if (tfVar8 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zG2 = tfVar8.g2();
                        boolean z4 = !zG2;
                        if (!zG2) {
                            tf tfVar9 = localProxyActivity.B;
                            if (tfVar9 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tfVar9.S();
                        }
                        tf tfVar10 = localProxyActivity.B;
                        if (tfVar10 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar10.b.edit().putBoolean("local_proxy_enabled", z4).commit();
                        tfVar10.L5(new ug0("enabled", Boolean.valueOf(z4)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        return;
                }
            }
        });
        TextView textView15 = this.G;
        if (textView15 == null) {
            a40.H("tvUsername");
            throw null;
        }
        final int i7 = 6;
        textView15.setOnClickListener(new View.OnClickListener(this) { // from class: m80
            public final /* synthetic */ LocalProxyActivity e;

            {
                this.e = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException, IOException {
                String str;
                int i62 = i7;
                LocalProxyActivity localProxyActivity = this.e;
                switch (i62) {
                    case 0:
                        tf tfVar = localProxyActivity.B;
                        if (tfVar == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        ug0 ug0VarA4 = tfVar.a4();
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, "Новые данные: " + ((String) ug0VarA4.d) + " / " + ((String) ug0VarA4.e), 0).show();
                        return;
                    case 1:
                        tf tfVar2 = localProxyActivity.B;
                        if (tfVar2 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zC2 = tfVar2.c2();
                        boolean z2 = !zC2;
                        tf tfVar3 = localProxyActivity.B;
                        if (tfVar3 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar3.b.edit().putBoolean("gateway_allow_direct_without_vpn", z2).commit();
                        tfVar3.L5(new ug0("allow_direct", Boolean.valueOf(z2)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, !zC2 ? "Без VPN трафик клиентов пойдёт открыто" : "Без VPN трафик клиентов выпускаться не будет", 0).show();
                        return;
                    case 2:
                        int i72 = LocalProxyActivity.a0;
                        String strU = localProxyActivity.u();
                        if (pw0.s0(strU)) {
                            return;
                        }
                        localProxyActivity.s("Адрес страницы настройки", strU);
                        return;
                    case 3:
                        int i8 = LocalProxyActivity.a0;
                        String strT = localProxyActivity.t();
                        if (pw0.s0(strT)) {
                            return;
                        }
                        localProxyActivity.s("PAC", strT);
                        return;
                    case 4:
                        tf tfVar4 = localProxyActivity.B;
                        if (tfVar4 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zD2 = tfVar4.d2();
                        boolean z3 = !zD2;
                        tf tfVar5 = localProxyActivity.B;
                        if (tfVar5 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar5.b.edit().putBoolean("gateway_open_for_tethered", z3).commit();
                        tfVar5.L5(new ug0("open_for_tethered", Boolean.valueOf(z3)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, !zD2 ? "Клиенты раздачи подключаются без пароля" : "Логин и пароль снова обязательны для всех", 0).show();
                        return;
                    case 5:
                        int i9 = LocalProxyActivity.a0;
                        tz tzVarV = localProxyActivity.v();
                        if (tzVarV == null || (str = tzVarV.a) == null) {
                            str = "127.0.0.1";
                        }
                        if (localProxyActivity.B != null) {
                            localProxyActivity.s("Прокси", str.concat(":1370"));
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    case 6:
                        tf tfVar6 = localProxyActivity.B;
                        if (tfVar6 != null) {
                            localProxyActivity.s("Логин прокси", (String) tfVar6.S().d);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    case 7:
                        tf tfVar7 = localProxyActivity.B;
                        if (tfVar7 != null) {
                            localProxyActivity.s("Пароль прокси", (String) tfVar7.S().e);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    default:
                        tf tfVar8 = localProxyActivity.B;
                        if (tfVar8 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zG2 = tfVar8.g2();
                        boolean z4 = !zG2;
                        if (!zG2) {
                            tf tfVar9 = localProxyActivity.B;
                            if (tfVar9 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tfVar9.S();
                        }
                        tf tfVar10 = localProxyActivity.B;
                        if (tfVar10 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar10.b.edit().putBoolean("local_proxy_enabled", z4).commit();
                        tfVar10.L5(new ug0("enabled", Boolean.valueOf(z4)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        return;
                }
            }
        });
        TextView textView16 = this.H;
        if (textView16 == null) {
            a40.H("tvPassword");
            throw null;
        }
        final int i8 = 7;
        textView16.setOnClickListener(new View.OnClickListener(this) { // from class: m80
            public final /* synthetic */ LocalProxyActivity e;

            {
                this.e = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException, IOException {
                String str;
                int i62 = i8;
                LocalProxyActivity localProxyActivity = this.e;
                switch (i62) {
                    case 0:
                        tf tfVar = localProxyActivity.B;
                        if (tfVar == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        ug0 ug0VarA4 = tfVar.a4();
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, "Новые данные: " + ((String) ug0VarA4.d) + " / " + ((String) ug0VarA4.e), 0).show();
                        return;
                    case 1:
                        tf tfVar2 = localProxyActivity.B;
                        if (tfVar2 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zC2 = tfVar2.c2();
                        boolean z2 = !zC2;
                        tf tfVar3 = localProxyActivity.B;
                        if (tfVar3 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar3.b.edit().putBoolean("gateway_allow_direct_without_vpn", z2).commit();
                        tfVar3.L5(new ug0("allow_direct", Boolean.valueOf(z2)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, !zC2 ? "Без VPN трафик клиентов пойдёт открыто" : "Без VPN трафик клиентов выпускаться не будет", 0).show();
                        return;
                    case 2:
                        int i72 = LocalProxyActivity.a0;
                        String strU = localProxyActivity.u();
                        if (pw0.s0(strU)) {
                            return;
                        }
                        localProxyActivity.s("Адрес страницы настройки", strU);
                        return;
                    case 3:
                        int i82 = LocalProxyActivity.a0;
                        String strT = localProxyActivity.t();
                        if (pw0.s0(strT)) {
                            return;
                        }
                        localProxyActivity.s("PAC", strT);
                        return;
                    case 4:
                        tf tfVar4 = localProxyActivity.B;
                        if (tfVar4 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zD2 = tfVar4.d2();
                        boolean z3 = !zD2;
                        tf tfVar5 = localProxyActivity.B;
                        if (tfVar5 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar5.b.edit().putBoolean("gateway_open_for_tethered", z3).commit();
                        tfVar5.L5(new ug0("open_for_tethered", Boolean.valueOf(z3)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, !zD2 ? "Клиенты раздачи подключаются без пароля" : "Логин и пароль снова обязательны для всех", 0).show();
                        return;
                    case 5:
                        int i9 = LocalProxyActivity.a0;
                        tz tzVarV = localProxyActivity.v();
                        if (tzVarV == null || (str = tzVarV.a) == null) {
                            str = "127.0.0.1";
                        }
                        if (localProxyActivity.B != null) {
                            localProxyActivity.s("Прокси", str.concat(":1370"));
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    case 6:
                        tf tfVar6 = localProxyActivity.B;
                        if (tfVar6 != null) {
                            localProxyActivity.s("Логин прокси", (String) tfVar6.S().d);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    case 7:
                        tf tfVar7 = localProxyActivity.B;
                        if (tfVar7 != null) {
                            localProxyActivity.s("Пароль прокси", (String) tfVar7.S().e);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    default:
                        tf tfVar8 = localProxyActivity.B;
                        if (tfVar8 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zG2 = tfVar8.g2();
                        boolean z4 = !zG2;
                        if (!zG2) {
                            tf tfVar9 = localProxyActivity.B;
                            if (tfVar9 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tfVar9.S();
                        }
                        tf tfVar10 = localProxyActivity.B;
                        if (tfVar10 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar10.b.edit().putBoolean("local_proxy_enabled", z4).commit();
                        tfVar10.L5(new ug0("enabled", Boolean.valueOf(z4)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        return;
                }
            }
        });
        TextView textView17 = this.C;
        if (textView17 == null) {
            a40.H("btnToggle");
            throw null;
        }
        final int i9 = 8;
        textView17.setOnClickListener(new View.OnClickListener(this) { // from class: m80
            public final /* synthetic */ LocalProxyActivity e;

            {
                this.e = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException, IOException {
                String str;
                int i62 = i9;
                LocalProxyActivity localProxyActivity = this.e;
                switch (i62) {
                    case 0:
                        tf tfVar = localProxyActivity.B;
                        if (tfVar == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        ug0 ug0VarA4 = tfVar.a4();
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, "Новые данные: " + ((String) ug0VarA4.d) + " / " + ((String) ug0VarA4.e), 0).show();
                        return;
                    case 1:
                        tf tfVar2 = localProxyActivity.B;
                        if (tfVar2 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zC2 = tfVar2.c2();
                        boolean z2 = !zC2;
                        tf tfVar3 = localProxyActivity.B;
                        if (tfVar3 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar3.b.edit().putBoolean("gateway_allow_direct_without_vpn", z2).commit();
                        tfVar3.L5(new ug0("allow_direct", Boolean.valueOf(z2)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, !zC2 ? "Без VPN трафик клиентов пойдёт открыто" : "Без VPN трафик клиентов выпускаться не будет", 0).show();
                        return;
                    case 2:
                        int i72 = LocalProxyActivity.a0;
                        String strU = localProxyActivity.u();
                        if (pw0.s0(strU)) {
                            return;
                        }
                        localProxyActivity.s("Адрес страницы настройки", strU);
                        return;
                    case 3:
                        int i82 = LocalProxyActivity.a0;
                        String strT = localProxyActivity.t();
                        if (pw0.s0(strT)) {
                            return;
                        }
                        localProxyActivity.s("PAC", strT);
                        return;
                    case 4:
                        tf tfVar4 = localProxyActivity.B;
                        if (tfVar4 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zD2 = tfVar4.d2();
                        boolean z3 = !zD2;
                        tf tfVar5 = localProxyActivity.B;
                        if (tfVar5 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar5.b.edit().putBoolean("gateway_open_for_tethered", z3).commit();
                        tfVar5.L5(new ug0("open_for_tethered", Boolean.valueOf(z3)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, !zD2 ? "Клиенты раздачи подключаются без пароля" : "Логин и пароль снова обязательны для всех", 0).show();
                        return;
                    case 5:
                        int i92 = LocalProxyActivity.a0;
                        tz tzVarV = localProxyActivity.v();
                        if (tzVarV == null || (str = tzVarV.a) == null) {
                            str = "127.0.0.1";
                        }
                        if (localProxyActivity.B != null) {
                            localProxyActivity.s("Прокси", str.concat(":1370"));
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    case 6:
                        tf tfVar6 = localProxyActivity.B;
                        if (tfVar6 != null) {
                            localProxyActivity.s("Логин прокси", (String) tfVar6.S().d);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    case 7:
                        tf tfVar7 = localProxyActivity.B;
                        if (tfVar7 != null) {
                            localProxyActivity.s("Пароль прокси", (String) tfVar7.S().e);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    default:
                        tf tfVar8 = localProxyActivity.B;
                        if (tfVar8 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zG2 = tfVar8.g2();
                        boolean z4 = !zG2;
                        if (!zG2) {
                            tf tfVar9 = localProxyActivity.B;
                            if (tfVar9 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tfVar9.S();
                        }
                        tf tfVar10 = localProxyActivity.B;
                        if (tfVar10 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar10.b.edit().putBoolean("local_proxy_enabled", z4).commit();
                        tfVar10.L5(new ug0("enabled", Boolean.valueOf(z4)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        return;
                }
            }
        });
        TextView textView18 = this.I;
        if (textView18 == null) {
            a40.H("btnRegenerate");
            throw null;
        }
        final int i10 = 0;
        textView18.setOnClickListener(new View.OnClickListener(this) { // from class: m80
            public final /* synthetic */ LocalProxyActivity e;

            {
                this.e = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException, IOException {
                String str;
                int i62 = i10;
                LocalProxyActivity localProxyActivity = this.e;
                switch (i62) {
                    case 0:
                        tf tfVar = localProxyActivity.B;
                        if (tfVar == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        ug0 ug0VarA4 = tfVar.a4();
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, "Новые данные: " + ((String) ug0VarA4.d) + " / " + ((String) ug0VarA4.e), 0).show();
                        return;
                    case 1:
                        tf tfVar2 = localProxyActivity.B;
                        if (tfVar2 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zC2 = tfVar2.c2();
                        boolean z2 = !zC2;
                        tf tfVar3 = localProxyActivity.B;
                        if (tfVar3 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar3.b.edit().putBoolean("gateway_allow_direct_without_vpn", z2).commit();
                        tfVar3.L5(new ug0("allow_direct", Boolean.valueOf(z2)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, !zC2 ? "Без VPN трафик клиентов пойдёт открыто" : "Без VPN трафик клиентов выпускаться не будет", 0).show();
                        return;
                    case 2:
                        int i72 = LocalProxyActivity.a0;
                        String strU = localProxyActivity.u();
                        if (pw0.s0(strU)) {
                            return;
                        }
                        localProxyActivity.s("Адрес страницы настройки", strU);
                        return;
                    case 3:
                        int i82 = LocalProxyActivity.a0;
                        String strT = localProxyActivity.t();
                        if (pw0.s0(strT)) {
                            return;
                        }
                        localProxyActivity.s("PAC", strT);
                        return;
                    case 4:
                        tf tfVar4 = localProxyActivity.B;
                        if (tfVar4 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zD2 = tfVar4.d2();
                        boolean z3 = !zD2;
                        tf tfVar5 = localProxyActivity.B;
                        if (tfVar5 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar5.b.edit().putBoolean("gateway_open_for_tethered", z3).commit();
                        tfVar5.L5(new ug0("open_for_tethered", Boolean.valueOf(z3)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        Toast.makeText(localProxyActivity, !zD2 ? "Клиенты раздачи подключаются без пароля" : "Логин и пароль снова обязательны для всех", 0).show();
                        return;
                    case 5:
                        int i92 = LocalProxyActivity.a0;
                        tz tzVarV = localProxyActivity.v();
                        if (tzVarV == null || (str = tzVarV.a) == null) {
                            str = "127.0.0.1";
                        }
                        if (localProxyActivity.B != null) {
                            localProxyActivity.s("Прокси", str.concat(":1370"));
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    case 6:
                        tf tfVar6 = localProxyActivity.B;
                        if (tfVar6 != null) {
                            localProxyActivity.s("Логин прокси", (String) tfVar6.S().d);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    case 7:
                        tf tfVar7 = localProxyActivity.B;
                        if (tfVar7 != null) {
                            localProxyActivity.s("Пароль прокси", (String) tfVar7.S().e);
                            return;
                        } else {
                            a40.H("clientData");
                            throw null;
                        }
                    default:
                        tf tfVar8 = localProxyActivity.B;
                        if (tfVar8 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        boolean zG2 = tfVar8.g2();
                        boolean z4 = !zG2;
                        if (!zG2) {
                            tf tfVar9 = localProxyActivity.B;
                            if (tfVar9 == null) {
                                a40.H("clientData");
                                throw null;
                            }
                            tfVar9.S();
                        }
                        tf tfVar10 = localProxyActivity.B;
                        if (tfVar10 == null) {
                            a40.H("clientData");
                            throw null;
                        }
                        tfVar10.b.edit().putBoolean("local_proxy_enabled", z4).commit();
                        tfVar10.L5(new ug0("enabled", Boolean.valueOf(z4)));
                        localProxyActivity.x();
                        localProxyActivity.w();
                        return;
                }
            }
        });
        w();
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onStart() throws JSONException, IOException {
        super.onStart();
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        if (tfVar.g2()) {
            x();
        }
        Handler handler = this.Y;
        z8 z8Var = this.Z;
        handler.removeCallbacks(z8Var);
        handler.post(z8Var);
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onStop() {
        super.onStop();
        this.Y.removeCallbacks(this.Z);
    }

    public final void s(String str, String str2) {
        Object systemService = getSystemService("clipboard");
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (clipboardManager == null) {
            return;
        }
        clipboardManager.setPrimaryClip(ClipData.newPlainText(str, str2));
        Toast.makeText(this, str.concat(" скопирован"), 0).show();
    }

    public final String t() {
        tz tzVarV = v();
        if (tzVarV == null) {
            return "";
        }
        if (this.B != null) {
            return "http://" + tzVarV.a + ":1371/nova.pac";
        }
        a40.H("clientData");
        throw null;
    }

    public final String u() {
        tz tzVarV = v();
        if (tzVarV == null) {
            return "";
        }
        if (this.B != null) {
            return "http://" + tzVarV.a + ":1371/";
        }
        a40.H("clientData");
        throw null;
    }

    public final tz v() {
        Object next;
        Iterator it = this.V.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((tz) next).c.e) {
                break;
            }
        }
        tz tzVar = (tz) next;
        return tzVar == null ? (tz) ig.t0(this.V) : tzVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:311:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e8  */
    /* JADX WARN: Type inference failed for: r16v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r16v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r16v9, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w() {
        /*
            Method dump skipped, instructions count: 1317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.LocalProxyActivity.w():void");
    }

    public final void x() throws JSONException, IOException {
        String str;
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        o80 o80VarD0 = tfVar.D0();
        boolean z = false;
        if (o80VarD0 != null && o80VarD0.b) {
            z = true;
        }
        tf tfVar2 = this.B;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        if (tfVar2.g2() || z) {
            Intent intent = new Intent(this, (Class<?>) PortalVpnService.class);
            intent.setAction("SYNC_LOCAL_PROXY");
            ym.K(this, intent);
            return;
        }
        tf tfVar3 = this.B;
        if (tfVar3 == null) {
            a40.H("clientData");
            throw null;
        }
        String strC1 = tfVar3.c1();
        tz tzVarV = v();
        if (tzVarV == null || (str = tzVarV.a) == null) {
            str = "127.0.0.1";
        }
        String str2 = str;
        if (this.B != null) {
            tf.s4(tfVar3, false, strC1, str2, null, 48);
        } else {
            a40.H("clientData");
            throw null;
        }
    }
}
