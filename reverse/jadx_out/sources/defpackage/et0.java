package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.VpnService;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.kiberportal.lite.PortalVpnService;
import com.kiberportal.lite.SettingsActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class et0 implements cz {
    public final /* synthetic */ int d = 0;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ et0(SettingsActivity settingsActivity, TextView textView, RadioGroup radioGroup, ArrayList arrayList, String str) {
        this.f = settingsActivity;
        this.g = textView;
        this.h = radioGroup;
        this.e = arrayList;
        this.i = str;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) throws IOException {
        Object rq0Var;
        Object rq0Var2;
        String strS;
        int i = this.d;
        r21 r21Var = r21.a;
        Object obj2 = this.i;
        Object obj3 = this.h;
        Object obj4 = this.g;
        Object obj5 = this.f;
        int i2 = 1;
        switch (i) {
            case 0:
                SettingsActivity settingsActivity = (SettingsActivity) obj5;
                TextView textView = (TextView) obj4;
                RadioGroup radioGroup = (RadioGroup) obj3;
                String str = (String) obj2;
                pm0 pm0Var = (pm0) obj;
                int i3 = SettingsActivity.N0;
                pm0Var.getClass();
                boolean z = pm0Var.c;
                String str2 = pm0Var.b;
                settingsActivity.w0 = str2;
                AtomicBoolean atomicBoolean = rm0.a;
                if (!rm0.g.get()) {
                    z80 z80Var = z80.a;
                    if (z) {
                        strS = "Proton: профили выпущены (" + pm0Var.a.size() + " шт.), но за это время выбран другой транспорт — регион не меняем и не переподключаемся.";
                    } else {
                        strS = gg0.s("Proton: выпуск не удался (", str2, "), но транспорт за это время выбран другой — экран не трогаем.");
                    }
                    z80.c(strS);
                    settingsActivity.w0 = null;
                } else if (z) {
                    tf tfVar = settingsActivity.B;
                    if (tfVar == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    tfVar.O4("proton");
                    settingsActivity.u0 = "proton";
                    rm0.c();
                    tf tfVar2 = settingsActivity.B;
                    if (tfVar2 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    tfVar2.Y4(false);
                    Context applicationContext = settingsActivity.getApplicationContext();
                    if (settingsActivity.E()) {
                        settingsActivity.runOnUiThread(new ws0(settingsActivity, i2));
                    } else {
                        int i4 = 2;
                        if (VpnService.prepare(applicationContext) != null) {
                            z80 z80Var2 = z80.a;
                            z80.c("Proton: профили готовы, но согласие на VPN не выдано — ждём кнопку на главном экране.");
                            settingsActivity.runOnUiThread(new ws0(settingsActivity, i4));
                        } else {
                            try {
                                Intent intent = new Intent(applicationContext, (Class<?>) PortalVpnService.class);
                                intent.setAction("CONNECT_SMART");
                                intent.putExtra("exit_region", "proton");
                                ym.K(applicationContext, intent);
                                try {
                                    applicationContext.getClass();
                                    tm0 tm0VarE = new vm0(applicationContext).e();
                                    rq0Var2 = Boolean.valueOf((tm0VarE != null ? tm0VarE.d : 0) > 0);
                                } catch (Throwable th) {
                                    rq0Var2 = new rq0(th);
                                }
                                Object obj6 = Boolean.FALSE;
                                if (rq0Var2 instanceof rq0) {
                                    rq0Var2 = obj6;
                                }
                                boolean zBooleanValue = ((Boolean) rq0Var2).booleanValue();
                                z80 z80Var3 = z80.a;
                                z80.c("Proton: профили готовы, запускаем подключение к ".concat(zBooleanValue ? "самому быстрому." : "наименее загруженному — замер не прошёл."));
                                settingsActivity.runOnUiThread(new nr(settingsActivity, zBooleanValue, 2));
                                rq0Var = r21Var;
                            } catch (Throwable th2) {
                                rq0Var = new rq0(th2);
                            }
                            Throwable thA = sq0.a(rq0Var);
                            if (thA != null) {
                                z80 z80Var4 = z80.a;
                                gg0.q(thA, new StringBuilder("Proton: не удалось начать подключение — "));
                            }
                        }
                    }
                    textView.post(new ft0(settingsActivity, textView, pm0Var));
                } else {
                    z80 z80Var5 = z80.a;
                    z80.c("Proton: выпуск профилей не удался — ".concat(str2));
                    rm0.c();
                    tf tfVar3 = settingsActivity.B;
                    if (tfVar3 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    tfVar3.Y4(false);
                    textView.post(new ft0(settingsActivity, textView, radioGroup, this.e, str, pm0Var));
                }
                return r21Var;
            default:
                ip0 ip0Var = (ip0) obj5;
                ArrayList arrayList = (ArrayList) obj4;
                hp0 hp0Var = (hp0) obj3;
                StringBuilder sb = (StringBuilder) obj2;
                String str3 = (String) obj;
                str3.getClass();
                ArrayList arrayList2 = this.e;
                if (arrayList2.size() < 20000) {
                    ip0Var.d++;
                    String string = pw0.L0(str3).toString();
                    if (string.length() != 0) {
                        if (!xw0.j0(string, "#", false) && !xw0.j0(string, "//", false)) {
                            Set set = g61.v;
                            g61 g61VarG = v21.g(string);
                            if (g61VarG != null) {
                                hp0Var.d = true;
                                arrayList2.add(g61VarG);
                            } else if (!hp0Var.d && sb.length() < 8388608 && j61.a.a(string)) {
                                sb.append(string);
                            }
                        } else if (ip0Var.d <= 10) {
                            arrayList.add(string);
                        }
                    }
                }
                return r21Var;
        }
    }

    public /* synthetic */ et0(ArrayList arrayList, ip0 ip0Var, ArrayList arrayList2, hp0 hp0Var, StringBuilder sb) {
        this.e = arrayList;
        this.f = ip0Var;
        this.g = arrayList2;
        this.h = hp0Var;
        this.i = sb;
    }
}
