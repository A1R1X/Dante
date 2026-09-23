package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Handler;
import android.os.Looper;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.work.impl.WorkDatabase;
import com.kiberportal.lite.MainActivity;
import com.kiberportal.lite.PortalVpnService;
import com.kiberportal.lite.SettingsActivity;
import com.kiberportal.lite.WarpConfigsActivity;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import kiberportal.Kiberportal;
import org.json.JSONException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class k90 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ k90(String str, tf tfVar, File file, PortalVpnService portalVpnService, String str2) {
        this.d = 1;
        this.e = str;
        this.f = tfVar;
        this.g = file;
        this.h = str2;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, IOException {
        Object rq0Var;
        Object rq0Var2;
        Object rq0Var3;
        String strConcat;
        String strS;
        int i = 13;
        int i2 = 0;
        switch (this.d) {
            case 0:
                ConnectivityManager connectivityManager = (ConnectivityManager) this.f;
                Network network = (Network) this.g;
                MainActivity mainActivity = (MainActivity) this.h;
                String str = (String) this.e;
                int i3 = MainActivity.J1;
                Boolean boolB = qq0.b(connectivityManager, network, true);
                if (boolB != null) {
                    boolean zBooleanValue = boolB.booleanValue();
                    tf tfVar = mainActivity.T;
                    if (tfVar == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    tf.i(tfVar, str, zBooleanValue);
                    z80 z80Var = z80.a;
                    z80.c(zBooleanValue ? "На активной мобильной сети заранее обнаружен режим белых списков. При следующем WARP-подключении AUTO-маскировка сразу ограничится доменами из white.sni." : "На активной мобильной сети публичные DNS IP доступны. При следующем WARP-подключении AUTO-маскировку можно не форсировать заранее.");
                    new Handler(Looper.getMainLooper()).post(new d90(mainActivity, 8));
                    return;
                }
                return;
            case 1:
                String str2 = (String) this.e;
                tf tfVar2 = (tf) this.f;
                File file = (File) this.g;
                String str3 = (String) this.h;
                boolean z = PortalVpnService.Y1;
                z80 z80Var2 = z80.a;
                z80.c("ADB debug: двойной выпуск MASQUE, устройство " + str2 + '.');
                String str4 = "";
                for (Object obj : jg.c0("masque_enroll_a.json", "masque_enroll_b.json")) {
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        jg.g0();
                        throw null;
                    }
                    String str5 = (String) obj;
                    try {
                        Kiberportal.forgetMasqueEnrollResult(str2);
                    } catch (Throwable unused) {
                    }
                    try {
                        rq0Var = Kiberportal.ensureMasqueConfig("", str3, str2, "Киберпортал Android");
                        if (rq0Var == null) {
                            rq0Var = "";
                        }
                    } catch (Throwable th) {
                        rq0Var = new rq0(th);
                    }
                    Throwable thA = sq0.a(rq0Var);
                    if (thA != null) {
                        z80 z80Var3 = z80.a;
                        StringBuilder sb = new StringBuilder("ADB debug: выпуск ");
                        sb.append(i4);
                        sb.append(" не удался: ");
                        gg0.q(thA, sb);
                        rq0Var = "";
                    }
                    String str6 = (String) rq0Var;
                    rv.j0(new File(file, str5), pw0.s0(str6) ? "{}" : str6, rd.a);
                    if (!pw0.s0(str6)) {
                        str4 = str6;
                    }
                    z80 z80Var4 = z80.a;
                    StringBuilder sb2 = new StringBuilder("ADB debug: выпуск ");
                    sb2.append(i4);
                    sb2.append(" — ");
                    sb2.append(pw0.s0(str6) ? "пусто" : str6.length() + " символов");
                    sb2.append(", файл ");
                    sb2.append(str5);
                    sb2.append('.');
                    z80.c(sb2.toString());
                    i2 = i4;
                }
                if (!pw0.s0(str4)) {
                    tfVar2.t4(str4);
                }
                z80 z80Var5 = z80.a;
                z80.c("ADB debug: двойной выпуск MASQUE закончен. Файлы в " + file.getAbsolutePath() + '.');
                return;
            case 2:
                List list = (List) this.f;
                aa1 aa1Var = (aa1) this.g;
                ai aiVar = (ai) this.h;
                WorkDatabase workDatabase = (WorkDatabase) this.e;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((ur0) it.next()).a(aa1Var.a);
                }
                wr0.b(aiVar, workDatabase, list);
                return;
            case 3:
                Integer num = (Integer) this.f;
                SettingsActivity settingsActivity = (SettingsActivity) this.g;
                Switch r2 = (Switch) this.h;
                TextView textView = (TextView) this.e;
                int i5 = SettingsActivity.N0;
                boolean z2 = (num != null && num.intValue() == 2) || (num != null && num.intValue() == 1);
                tf tfVar3 = settingsActivity.B;
                if (tfVar3 == null) {
                    a40.H("clientData");
                    throw null;
                }
                gg0.l(tfVar3.b, "quick_tile_added", z2);
                settingsActivity.X(r2, textView, z2);
                Toast.makeText(settingsActivity, (num != null && num.intValue() == 2) ? "Плитка Киберпортал добавлена." : (num != null && num.intValue() == 1) ? "Плитка Киберпортал уже добавлена." : (num != null && num.intValue() == 0) ? "Добавление плитки отменено." : (num != null && num.intValue() == 1004) ? "Открой настройки Киберпортал на экране и попробуй ещё раз." : (num != null && num.intValue() == 1001) ? "Системный запрос уже открыт." : "Не удалось добавить плитку автоматически.", 0).show();
                return;
            case 4:
                SettingsActivity settingsActivity2 = (SettingsActivity) this.f;
                String str7 = (String) this.e;
                String str8 = (String) this.g;
                String str9 = (String) this.h;
                int i6 = SettingsActivity.N0;
                try {
                    rq0Var2 = Kiberportal.setWarpLicense(str7, str8, str9);
                } catch (Throwable th2) {
                    rq0Var2 = new rq0(th2);
                }
                settingsActivity2.runOnUiThread(new t4(rq0Var2, i, settingsActivity2));
                return;
            case 5:
                SettingsActivity settingsActivity3 = (SettingsActivity) this.f;
                TextView textView2 = (TextView) this.g;
                TextView textView3 = (TextView) this.h;
                pm0 pm0Var = (pm0) this.e;
                int i7 = SettingsActivity.N0;
                if (settingsActivity3.isFinishing() || settingsActivity3.isDestroyed()) {
                    return;
                }
                textView2.setEnabled(true);
                textView2.setAlpha(1.0f);
                textView2.setText("Обновить профили GATE");
                textView3.setText(pm0Var.b);
                Toast.makeText(settingsActivity3, pm0Var.b, 1).show();
                return;
            case 6:
                WarpConfigsActivity warpConfigsActivity = (WarpConfigsActivity) this.f;
                String str10 = (String) this.e;
                pa1 pa1Var = (pa1) this.g;
                String str11 = (String) this.h;
                List list2 = WarpConfigsActivity.c0;
                c cVarS = wa.s(warpConfigsActivity, str10, true, new k70(warpConfigsActivity, 1, pa1Var));
                if (!(cVarS instanceof q61) && !(cVarS instanceof r61)) {
                    warpConfigsActivity.runOnUiThread(new k90(pa1Var, warpConfigsActivity, cVarS, str11, 8));
                    return;
                }
                try {
                    InputStream inputStreamOpenStream = new URL(str10).openStream();
                    inputStreamOpenStream.getClass();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenStream, rd.a), 8192);
                    try {
                        rq0Var3 = nf0.I(bufferedReader);
                        bufferedReader.close();
                    } finally {
                    }
                } catch (Throwable th3) {
                    rq0Var3 = new rq0(th3);
                }
                String str12 = (String) (rq0Var3 instanceof rq0 ? null : rq0Var3);
                warpConfigsActivity.runOnUiThread(new k90(pa1Var, warpConfigsActivity, warpConfigsActivity.A(str12 != null ? str12 : ""), str11, 7));
                return;
            case 7:
                pa1 pa1Var2 = (pa1) this.f;
                WarpConfigsActivity warpConfigsActivity2 = (WarpConfigsActivity) this.g;
                u71 u71Var = (u71) this.h;
                int i8 = u71Var.a;
                String str13 = (String) this.e;
                List list3 = WarpConfigsActivity.c0;
                a3 a3Var = (a3) pa1Var2.c;
                if (a3Var.isShowing() && !((WarpConfigsActivity) pa1Var2.d).isFinishing()) {
                    try {
                        a3Var.dismiss();
                    } catch (Throwable unused2) {
                    }
                }
                String str14 = u71Var.d;
                int i9 = u71Var.b;
                if (i8 <= 0) {
                    if (str14 == null || pw0.s0(str14)) {
                        Toast.makeText(warpConfigsActivity2, "Подходящих конфигураций не найдено", 0).show();
                        return;
                    } else {
                        Toast.makeText(warpConfigsActivity2, str14, 1).show();
                        return;
                    }
                }
                warpConfigsActivity2.Y(u71Var);
                strConcat = pw0.s0(str13) ? "" : " с ".concat(str13);
                StringBuilder sb3 = new StringBuilder("Импортировано (");
                w60 w60VarG = sn0.g();
                int i10 = u71Var.c;
                if (i9 > 0) {
                    w60VarG.add("AWG: " + i9);
                }
                if (i10 > 0) {
                    w60VarG.add("VLESS: " + i10);
                }
                w60 w60VarD = sn0.d(w60VarG);
                sb3.append(w60VarD.isEmpty() ? String.valueOf(i8) : ig.x0(w60VarD, ", ", null, 62));
                sb3.append(')');
                sb3.append(strConcat);
                Toast.makeText(warpConfigsActivity2, sb3.toString(), 1).show();
                return;
            default:
                pa1 pa1Var3 = (pa1) this.f;
                WarpConfigsActivity warpConfigsActivity3 = (WarpConfigsActivity) this.g;
                c cVar = (c) this.h;
                String str15 = (String) this.e;
                List list4 = WarpConfigsActivity.c0;
                a3 a3Var2 = (a3) pa1Var3.c;
                if (a3Var2.isShowing() && !((WarpConfigsActivity) pa1Var3.d).isFinishing()) {
                    try {
                        a3Var2.dismiss();
                    } catch (Throwable unused3) {
                    }
                }
                tf tfVar4 = warpConfigsActivity3.B;
                if (tfVar4 == null) {
                    a40.H("clientData");
                    throw null;
                }
                tfVar4.R4(true);
                warpConfigsActivity3.e0(WarpConfigsActivity.x(warpConfigsActivity3, true));
                warpConfigsActivity3.X();
                strConcat = pw0.s0(str15) ? "" : " с ".concat(str15);
                if (cVar instanceof t61) {
                    StringBuilder sb4 = new StringBuilder();
                    StringBuilder sbK = gg0.k("Подписка", strConcat, ": профилей ");
                    t61 t61Var = (t61) cVar;
                    h61 h61Var = t61Var.x;
                    int i11 = t61Var.v;
                    int i12 = t61Var.u;
                    sbK.append(t61Var.w);
                    sb4.append(sbK.toString());
                    if (i12 > 0) {
                        sb4.append(", добавлено " + i12);
                    }
                    if (i11 > 0) {
                        sb4.append(", удалено " + i11);
                    }
                    String strX0 = ig.x0(ig.G0(h61Var.h.entrySet(), new xk0(13)), ", ", new gj0(25), 30);
                    if (!pw0.s0(strX0)) {
                        sb4.append(". Пропущено: ".concat(strX0));
                    }
                    if (h61Var.f > 0 || h61Var.g) {
                        sb4.append(". Список обрезан по лимиту");
                    }
                    strS = sb4.toString();
                } else if (cVar instanceof s61) {
                    StringBuilder sbK2 = gg0.k("Подписка", strConcat, " не изменилась, профилей ");
                    sbK2.append(((s61) cVar).u);
                    strS = sbK2.toString();
                } else if (cVar instanceof q61) {
                    StringBuilder sbK3 = gg0.k("Подписка", strConcat, " не загрузилась: ");
                    sbK3.append(((q61) cVar).u);
                    strS = sbK3.toString();
                } else {
                    if (!cVar.equals(r61.u)) {
                        s7.s();
                        return;
                    }
                    strS = gg0.s("По адресу", strConcat, " нет профилей VLESS");
                }
                Toast.makeText(warpConfigsActivity3, strS, 1).show();
                return;
        }
    }

    public /* synthetic */ k90(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.d = i;
        this.f = obj;
        this.g = obj2;
        this.h = obj3;
        this.e = obj4;
    }

    public /* synthetic */ k90(j4 j4Var, String str, Object obj, String str2, int i) {
        this.d = i;
        this.f = j4Var;
        this.e = str;
        this.g = obj;
        this.h = str2;
    }
}
