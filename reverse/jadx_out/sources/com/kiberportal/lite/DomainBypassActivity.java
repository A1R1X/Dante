package com.kiberportal.lite;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.Editable;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import com.kiberportal.lite.DomainBypassActivity;
import defpackage.a40;
import defpackage.ae;
import defpackage.c;
import defpackage.c40;
import defpackage.gg0;
import defpackage.ig;
import defpackage.j4;
import defpackage.jh0;
import defpackage.np;
import defpackage.nr;
import defpackage.o8;
import defpackage.op;
import defpackage.or;
import defpackage.os0;
import defpackage.pw0;
import defpackage.qr;
import defpackage.r21;
import defpackage.rq0;
import defpackage.sq0;
import defpackage.tf;
import defpackage.y3;
import defpackage.ym;
import defpackage.z8;
import defpackage.z80;
import go.kiberportal.gojni.R;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class DomainBypassActivity extends j4 {
    public static final /* synthetic */ int Q = 0;
    public tf B;
    public Switch C;
    public CheckBox D;
    public CheckBox E;
    public CheckBox F;
    public EditText G;
    public TextView H;
    public boolean I;
    public boolean K;
    public volatile String O;
    public final Handler J = new Handler(Looper.getMainLooper());
    public final or L = new or(this, 0);
    public final Handler M = new Handler(Looper.getMainLooper());
    public final ExecutorService N = Executors.newSingleThreadExecutor(new y3(1));
    public final z8 P = new z8(5, this);

    @Override // defpackage.j4, androidx.activity.a, defpackage.lh, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        z80 z80Var = z80.a;
        z80.g(this);
        setContentView(R.layout.activity_domain_bypass);
        Set set = jh0.a;
        View viewFindViewById = findViewById(android.R.id.content);
        viewFindViewById.getClass();
        jh0.a(viewFindViewById);
        this.B = new tf(this);
        View viewFindViewById2 = findViewById(R.id.sw_domain_bypass);
        viewFindViewById2.getClass();
        this.C = (Switch) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.cb_zone_ru);
        viewFindViewById3.getClass();
        this.D = (CheckBox) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.cb_zone_su);
        viewFindViewById4.getClass();
        this.E = (CheckBox) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.cb_zone_cyrillic);
        viewFindViewById5.getClass();
        this.F = (CheckBox) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.et_domain_bypass_custom);
        viewFindViewById6.getClass();
        this.G = (EditText) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.tv_domain_bypass_summary);
        viewFindViewById7.getClass();
        this.H = (TextView) viewFindViewById7;
        final int i = 1;
        this.I = true;
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        boolean zA2 = tfVar.a2();
        Switch r3 = this.C;
        if (r3 == null) {
            a40.H("swBypass");
            throw null;
        }
        r3.setChecked(zA2);
        tf tfVar2 = this.B;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        String strQ0 = tfVar2.q0();
        if (strQ0.length() == 0) {
            CheckBox checkBox = this.D;
            if (checkBox == null) {
                a40.H("cbZoneRu");
                throw null;
            }
            checkBox.setChecked(true);
            CheckBox checkBox2 = this.E;
            if (checkBox2 == null) {
                a40.H("cbZoneSu");
                throw null;
            }
            checkBox2.setChecked(true);
            CheckBox checkBox3 = this.F;
            if (checkBox3 == null) {
                a40.H("cbZoneCyrillic");
                throw null;
            }
            checkBox3.setChecked(true);
        } else {
            Set setL = c.L(strQ0);
            CheckBox checkBox4 = this.D;
            if (checkBox4 == null) {
                a40.H("cbZoneRu");
                throw null;
            }
            checkBox4.setChecked(setL.contains("ru"));
            CheckBox checkBox5 = this.E;
            if (checkBox5 == null) {
                a40.H("cbZoneSu");
                throw null;
            }
            checkBox5.setChecked(setL.contains("su"));
            CheckBox checkBox6 = this.F;
            if (checkBox6 == null) {
                a40.H("cbZoneCyrillic");
                throw null;
            }
            checkBox6.setChecked(setL.contains("cyrillic"));
        }
        tf tfVar3 = this.B;
        if (tfVar3 == null) {
            a40.H("clientData");
            throw null;
        }
        String strP0 = tfVar3.p0();
        EditText editText = this.G;
        if (editText == null) {
            a40.H("etCustom");
            throw null;
        }
        editText.setText(strP0);
        s(zA2);
        z();
        final int i2 = 0;
        this.I = false;
        Switch r2 = this.C;
        if (r2 == null) {
            a40.H("swBypass");
            throw null;
        }
        r2.setOnCheckedChangeListener(new ae(this, 1));
        final int i3 = 2;
        final np npVar = new np(2, this);
        CheckBox checkBox7 = this.D;
        if (checkBox7 == null) {
            a40.H("cbZoneRu");
            throw null;
        }
        checkBox7.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: pr
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i4 = i2;
                np npVar2 = npVar;
                switch (i4) {
                    case 0:
                        int i5 = DomainBypassActivity.Q;
                        npVar2.g(compoundButton, Boolean.valueOf(z));
                        break;
                    case 1:
                        int i6 = DomainBypassActivity.Q;
                        npVar2.g(compoundButton, Boolean.valueOf(z));
                        break;
                    default:
                        int i7 = DomainBypassActivity.Q;
                        npVar2.g(compoundButton, Boolean.valueOf(z));
                        break;
                }
            }
        });
        CheckBox checkBox8 = this.E;
        if (checkBox8 == null) {
            a40.H("cbZoneSu");
            throw null;
        }
        checkBox8.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: pr
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i4 = i;
                np npVar2 = npVar;
                switch (i4) {
                    case 0:
                        int i5 = DomainBypassActivity.Q;
                        npVar2.g(compoundButton, Boolean.valueOf(z));
                        break;
                    case 1:
                        int i6 = DomainBypassActivity.Q;
                        npVar2.g(compoundButton, Boolean.valueOf(z));
                        break;
                    default:
                        int i7 = DomainBypassActivity.Q;
                        npVar2.g(compoundButton, Boolean.valueOf(z));
                        break;
                }
            }
        });
        CheckBox checkBox9 = this.F;
        if (checkBox9 == null) {
            a40.H("cbZoneCyrillic");
            throw null;
        }
        checkBox9.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: pr
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i4 = i3;
                np npVar2 = npVar;
                switch (i4) {
                    case 0:
                        int i5 = DomainBypassActivity.Q;
                        npVar2.g(compoundButton, Boolean.valueOf(z));
                        break;
                    case 1:
                        int i6 = DomainBypassActivity.Q;
                        npVar2.g(compoundButton, Boolean.valueOf(z));
                        break;
                    default:
                        int i7 = DomainBypassActivity.Q;
                        npVar2.g(compoundButton, Boolean.valueOf(z));
                        break;
                }
            }
        });
        EditText editText2 = this.G;
        if (editText2 != null) {
            editText2.addTextChangedListener(new op(this, 1));
        } else {
            a40.H("etCustom");
            throw null;
        }
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.J.removeCallbacks(this.L);
        this.M.removeCallbacks(this.P);
        this.N.shutdownNow();
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.M.removeCallbacks(this.P);
        u();
        if (this.K) {
            this.J.removeCallbacks(this.L);
            this.K = false;
            w();
        }
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onResume() {
        super.onResume();
        z();
        Handler handler = this.M;
        z8 z8Var = this.P;
        handler.removeCallbacks(z8Var);
        Switch r2 = this.C;
        if (r2 == null) {
            a40.H("swBypass");
            throw null;
        }
        try {
            this.N.execute(new nr(this, r2.isChecked(), 0));
        } catch (Throwable unused) {
        }
        handler.postDelayed(z8Var, 2000L);
    }

    public final void s(boolean z) {
        float f = z ? 1.0f : 0.45f;
        CheckBox checkBox = this.D;
        if (checkBox == null) {
            a40.H("cbZoneRu");
            throw null;
        }
        checkBox.setEnabled(z);
        CheckBox checkBox2 = this.D;
        if (checkBox2 == null) {
            a40.H("cbZoneRu");
            throw null;
        }
        checkBox2.setAlpha(f);
        CheckBox checkBox3 = this.E;
        if (checkBox3 == null) {
            a40.H("cbZoneSu");
            throw null;
        }
        checkBox3.setEnabled(z);
        CheckBox checkBox4 = this.E;
        if (checkBox4 == null) {
            a40.H("cbZoneSu");
            throw null;
        }
        checkBox4.setAlpha(f);
        CheckBox checkBox5 = this.F;
        if (checkBox5 == null) {
            a40.H("cbZoneCyrillic");
            throw null;
        }
        checkBox5.setEnabled(z);
        CheckBox checkBox6 = this.F;
        if (checkBox6 == null) {
            a40.H("cbZoneCyrillic");
            throw null;
        }
        checkBox6.setAlpha(f);
        EditText editText = this.G;
        if (editText == null) {
            a40.H("etCustom");
            throw null;
        }
        editText.setEnabled(z);
        EditText editText2 = this.G;
        if (editText2 == null) {
            a40.H("etCustom");
            throw null;
        }
        editText2.setAlpha(f);
        TextView textView = this.H;
        if (textView != null) {
            textView.setAlpha(f);
        } else {
            a40.H("tvSummary");
            throw null;
        }
    }

    public final String t(boolean z) {
        if (!z) {
            return "";
        }
        boolean z2 = os0.a;
        tf tfVar = this.B;
        qr qrVar = null;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        if (!os0.j(this, tfVar)) {
            return "VPN не подключён — правила применятся при подключении.";
        }
        tf tfVar2 = this.B;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        JSONObject jSONObjectY3 = tf.y3(tfVar2.m);
        if (jSONObjectY3 != null) {
            int iOptInt = jSONObjectY3.optInt("learned", 0);
            long jOptLong = jSONObjectY3.optLong("relayed", 0L);
            int iOptInt2 = jSONObjectY3.optInt("installed", 0);
            int iOptInt3 = jSONObjectY3.optInt("listeners", 0);
            long jOptLong2 = jSONObjectY3.optLong("dropped", 0L);
            long jOptLong3 = jSONObjectY3.optLong("quic_skipped", 0L);
            boolean zOptBoolean = jSONObjectY3.optBoolean("enabled", false);
            boolean zOptBoolean2 = jSONObjectY3.optBoolean("transport_supported", true);
            boolean zOptBoolean3 = jSONObjectY3.optBoolean("dns_intercept", false);
            String strOptString = jSONObjectY3.optString("backend", "");
            strOptString.getClass();
            qrVar = new qr(iOptInt, jOptLong, iOptInt2, iOptInt3, jOptLong2, jOptLong3, zOptBoolean, zOptBoolean2, zOptBoolean3, strOptString, jSONObjectY3.optLong("updated_at", 0L), jSONObjectY3.optInt("relay_state", 0));
        }
        if (qrVar == null) {
            return "Ядро ещё не отчиталось о правилах.";
        }
        long j = qrVar.f;
        long j2 = qrVar.e;
        int i = qrVar.a;
        if (!qrVar.h) {
            String str = qrVar.j;
            if (pw0.s0(str)) {
                str = "текущий";
            }
            return gg0.s("Транспорт ", str, " отдаёт трафик tun2proxy: зоны не работают, свои домены выведены вырезом маршрута — правки списка подействуют после переподключения.");
        }
        if (qrVar.l == 2) {
            return "Релей обхода остановился — трафик вернулся в туннель. Переподключитесь, чтобы поднять его заново.";
        }
        if (!qrVar.i) {
            return "Перехват DNS выключен — адреса зон учить неоткуда. Включите шифрованный DNS.";
        }
        if (i == 0 && v().length() > 0) {
            return "Выучено адресов: 0. Похоже, мешает «Частный DNS» (" + v() + "): система шифрует запросы сама, и ядру их не видно. Отключите его в настройках Android → Сеть и интернет → Частный DNS.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Выучено адресов: " + i + " из 256");
        StringBuilder sb2 = new StringBuilder(", потоков мимо туннеля: ");
        sb2.append(qrVar.b);
        sb.append(sb2.toString());
        if (j2 > 0) {
            sb.append(", вытеснено: " + j2);
        }
        if (j > 0) {
            sb.append(", пакетов QUIC мимо обхода: " + j);
        }
        return sb.toString();
    }

    public final void u() {
        EditText editText = this.G;
        if (editText == null) {
            a40.H("etCustom");
            throw null;
        }
        Editable text = editText.getText();
        String string = text != null ? text.toString() : null;
        if (string == null) {
            string = "";
        }
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        if (string.equals(tfVar.p0())) {
            return;
        }
        tf tfVar2 = this.B;
        if (tfVar2 != null) {
            tfVar2.K4(string);
        } else {
            a40.H("clientData");
            throw null;
        }
    }

    public final String v() {
        Object rq0Var;
        try {
            rq0Var = Settings.Global.getString(getContentResolver(), "private_dns_mode");
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (rq0Var instanceof rq0) {
            rq0Var = null;
        }
        String str = (String) rq0Var;
        String string = str != null ? pw0.L0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        String lowerCase = string.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != -539229175) {
            if (iHashCode != -299803597) {
                if (iHashCode != 0) {
                    if (iHashCode == 109935 && lowerCase.equals("off")) {
                        return "";
                    }
                } else if (lowerCase.equals("")) {
                    return "";
                }
            } else if (lowerCase.equals("hostname")) {
                return "имя узла провайдера";
            }
        } else if (lowerCase.equals("opportunistic")) {
            return "Автоматически";
        }
        return string;
    }

    public final void w() {
        Object rq0Var;
        u();
        boolean z = os0.a;
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        Context applicationContext = getApplicationContext();
        try {
            applicationContext.getClass();
            ym.K(applicationContext, os0.c(applicationContext, tfVar));
            rq0Var = r21.a;
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        Throwable thA = sq0.a(rq0Var);
        if (thA != null) {
            z80 z80Var = z80.a;
            gg0.q(thA, new StringBuilder("Обход по доменам не доехал до службы — "));
        }
        if (rq0Var instanceof rq0) {
            Toast.makeText(this, "Не удалось применить изменения к текущему сеансу", 1).show();
        }
    }

    public final void x() {
        ArrayList arrayList = new ArrayList();
        CheckBox checkBox = this.D;
        if (checkBox == null) {
            a40.H("cbZoneRu");
            throw null;
        }
        if (checkBox.isChecked()) {
            arrayList.add("ru");
        }
        CheckBox checkBox2 = this.E;
        if (checkBox2 == null) {
            a40.H("cbZoneSu");
            throw null;
        }
        if (checkBox2.isChecked()) {
            arrayList.add("su");
        }
        CheckBox checkBox3 = this.F;
        if (checkBox3 == null) {
            a40.H("cbZoneCyrillic");
            throw null;
        }
        if (checkBox3.isChecked()) {
            arrayList.add("cyrillic");
        }
        String strX0 = ig.x0(arrayList, ",", null, 62);
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        tfVar.L4(strX0);
        z80 z80Var = z80.a;
        z80.c("DomainBypass: зоны сохранены → \"" + strX0 + '\"');
    }

    public final void y(long j) {
        or orVar = this.L;
        Handler handler = this.J;
        boolean z = os0.a;
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        if (os0.j(this, tfVar)) {
            handler.removeCallbacks(orVar);
            this.K = true;
            handler.postDelayed(orVar, j);
        }
    }

    public final void z() {
        String string;
        ArrayList arrayList = new ArrayList();
        CheckBox checkBox = this.D;
        if (checkBox == null) {
            a40.H("cbZoneRu");
            throw null;
        }
        if (checkBox.isChecked()) {
            arrayList.add(".ru");
        }
        CheckBox checkBox2 = this.E;
        if (checkBox2 == null) {
            a40.H("cbZoneSu");
            throw null;
        }
        if (checkBox2.isChecked()) {
            arrayList.add(".su");
        }
        CheckBox checkBox3 = this.F;
        if (checkBox3 == null) {
            a40.H("cbZoneCyrillic");
            throw null;
        }
        if (checkBox3.isChecked()) {
            arrayList.add("кириллические");
        }
        EditText editText = this.G;
        if (editText == null) {
            a40.H("etCustom");
            throw null;
        }
        Editable text = editText.getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        int size = c.K(string).size();
        String strB = size > 32 ? gg0.b(size, "доменов: ", " (адресами применяются первые 32)") : c40.k("доменов: ", size);
        String strConcat = arrayList.isEmpty() ? "зоны не выбраны" : "зоны: ".concat(ig.x0(arrayList, ", ", null, 62));
        TextView textView = this.H;
        if (textView == null) {
            a40.H("tvSummary");
            throw null;
        }
        String str = strConcat + " · " + strB;
        String str2 = this.O;
        if (str2 == null || str2.length() <= 0) {
            str2 = null;
        }
        textView.setText(ig.x0(o8.S(new String[]{str, str2}), "\n", null, 62));
    }
}
