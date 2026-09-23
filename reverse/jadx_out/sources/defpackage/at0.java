package defpackage;

import android.content.DialogInterface;
import android.text.Editable;
import android.util.AtomicFile;
import android.widget.EditText;
import android.widget.Toast;
import com.kiberportal.lite.SettingsActivity;
import java.io.IOException;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class at0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int d;
    public final /* synthetic */ SettingsActivity e;
    public final /* synthetic */ Object f;

    public /* synthetic */ at0(SettingsActivity settingsActivity, Object obj, int i) {
        this.d = i;
        this.e = settingsActivity;
        this.f = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [rq0] */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws IOException {
        ug0 rq0Var;
        switch (this.d) {
            case 0:
                SettingsActivity settingsActivity = this.e;
                EditText editText = (EditText) this.f;
                int i2 = SettingsActivity.N0;
                Editable text = editText.getText();
                String string = text != null ? text.toString() : null;
                if (string == null) {
                    string = "";
                }
                String string2 = pw0.L0(string).toString();
                tf tfVar = settingsActivity.B;
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                tfVar.P5(new ug0("license", gg0.d(string2, string2)));
                tf tfVar2 = settingsActivity.B;
                if (tfVar2 == null) {
                    a40.H("clientData");
                    throw null;
                }
                tfVar2.g5("");
                tf tfVar3 = settingsActivity.B;
                if (tfVar3 == null) {
                    a40.H("clientData");
                    throw null;
                }
                tfVar3.P5(new ug0("last_error", pw0.J0(pw0.L0("").toString(), 160)));
                settingsActivity.a0();
                if (string2.length() == 0) {
                    return;
                }
                tf tfVar4 = settingsActivity.B;
                if (tfVar4 == null) {
                    a40.H("clientData");
                    throw null;
                }
                String strW = tfVar4.W();
                if (strW == null) {
                    strW = "";
                }
                tf tfVar5 = settingsActivity.B;
                if (tfVar5 == null) {
                    a40.H("clientData");
                    throw null;
                }
                String strG0 = tfVar5.g0();
                String str = strG0 != null ? strG0 : "";
                if (pw0.s0(strW) || pw0.s0(str)) {
                    tf tfVar6 = settingsActivity.B;
                    if (tfVar6 == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    String strH0 = tfVar6.H0();
                    if (strH0 != null) {
                        if (pw0.s0(strH0)) {
                            strH0 = null;
                        }
                        if (strH0 != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(strH0);
                                String strOptString = jSONObject.optString("access_token");
                                strOptString.getClass();
                                String string3 = pw0.L0(strOptString).toString();
                                String strOptString2 = jSONObject.optString("device_id");
                                strOptString2.getClass();
                                String string4 = pw0.L0(strOptString2).toString();
                                rq0Var = (string3.length() == 0 || string4.length() == 0) ? null : new ug0(string3, string4);
                            } catch (Throwable th) {
                                rq0Var = new rq0(th);
                            }
                            ug0Var = rq0Var instanceof rq0 ? null : rq0Var;
                        }
                    }
                } else {
                    ug0Var = new ug0(strW, str);
                }
                if (ug0Var == null) {
                    z80 z80Var = z80.a;
                    z80.c("Лицензия WARP+: ключ сохранён, но привязать не к чему — нет ни регистрации WARP, ни личности MASQUE. Применится, когда появится первая.");
                    Toast.makeText(settingsActivity, "Ключ сохранён. Он применится, когда Киберпортал зарегистрирует устройство.", 1).show();
                    return;
                }
                String str2 = (String) ug0Var.d;
                String str3 = (String) ug0Var.e;
                z80 z80Var2 = z80.a;
                z80.c("Лицензия WARP+: привязываем ключ к устройству " + str3 + '.');
                Toast.makeText(settingsActivity, "Привязываем лицензию…", 0).show();
                Thread thread = new Thread(new k90((j4) settingsActivity, str2, (Object) str3, string2, 4));
                thread.setName("PortalWarpLicense");
                thread.setDaemon(true);
                thread.start();
                return;
            default:
                SettingsActivity settingsActivity2 = this.e;
                rt0 rt0Var = (rt0) this.f;
                tf tfVar7 = settingsActivity2.B;
                if (tfVar7 == null) {
                    a40.H("clientData");
                    throw null;
                }
                synchronized (tf.S) {
                    try {
                        JSONObject jSONObjectY3 = tf.y3(tfVar7.o);
                        if (jSONObjectY3 == null) {
                            jSONObjectY3 = new JSONObject();
                        }
                        jSONObjectY3.remove("items");
                        jSONObjectY3.remove("attempts");
                        jSONObjectY3.remove("pending");
                        jSONObjectY3.remove("last_step_at");
                        AtomicFile atomicFile = tfVar7.o;
                        String string5 = jSONObjectY3.toString();
                        string5.getClass();
                        tf.K5(atomicFile, string5);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                rt0Var.b();
                Toast.makeText(settingsActivity2, "Подбор сброшен", 0).show();
                return;
        }
    }
}
