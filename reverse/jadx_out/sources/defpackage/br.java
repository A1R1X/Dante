package defpackage;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.kiberportal.lite.DnsSettingsActivity;
import com.kiberportal.lite.SettingsActivity;
import go.kiberportal.gojni.R;
import java.io.IOException;
import java.util.ArrayList;
import org.json.JSONException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class br implements RadioGroup.OnCheckedChangeListener {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ br(TextView textView, EditText editText, RadioGroup radioGroup) {
        this.b = textView;
        this.c = editText;
        this.d = radioGroup;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public final void onCheckedChanged(RadioGroup radioGroup, int i) throws JSONException, IOException {
        int i2;
        Object obj;
        Object rq0Var;
        StringBuilder sb;
        switch (this.a) {
            case 0:
                TextView textView = this.b;
                EditText editText = (EditText) this.c;
                RadioGroup radioGroup2 = (RadioGroup) this.d;
                mk mkVar = DnsSettingsActivity.d0;
                textView.setVisibility(8);
                editText.setHint(hr.a[(radioGroup2.getCheckedRadioButtonId() == R.id.rb_dns_rule_dot ? oq.f : oq.e).ordinal()] == 1 ? "tls://dns.example.com" : "https://dns.example.com/dns-query");
                return;
            case 1:
                SettingsActivity settingsActivity = (SettingsActivity) this.c;
                TextView textView2 = this.b;
                TextView textView3 = (TextView) this.d;
                int i3 = SettingsActivity.N0;
                if (i == R.id.rb_allow) {
                    i2 = 1;
                } else {
                    i2 = i == R.id.rb_disallow ? 2 : 0;
                }
                tf tfVar = settingsActivity.B;
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                tfVar.b5(i2);
                RecyclerView recyclerView = settingsActivity.F;
                if (recyclerView == null) {
                    a40.H("rvApps");
                    throw null;
                }
                EditText editText2 = settingsActivity.E;
                if (editText2 == null) {
                    a40.H("etSearch");
                    throw null;
                }
                settingsActivity.S(i2, recyclerView, editText2, textView2, textView3, true);
                settingsActivity.M();
                return;
            default:
                ArrayList arrayList = (ArrayList) this.c;
                SettingsActivity settingsActivity2 = (SettingsActivity) this.d;
                TextView textView4 = this.b;
                int i4 = SettingsActivity.N0;
                int size = arrayList.size();
                while (true) {
                    if (i < size) {
                        obj = arrayList.get(i);
                        i++;
                        if (((RadioButton) obj).getId() == i) {
                        }
                    } else {
                        obj = null;
                    }
                }
                RadioButton radioButton = (RadioButton) obj;
                Object tag = radioButton != null ? radioButton.getTag() : null;
                String str = tag instanceof String ? (String) tag : null;
                if (str == null) {
                    str = "auto";
                }
                tf tfVar2 = settingsActivity2.B;
                if (tfVar2 == null) {
                    a40.H("clientData");
                    throw null;
                }
                tfVar2.Q4(str);
                tf tfVar3 = settingsActivity2.B;
                if (tfVar3 == null) {
                    a40.H("clientData");
                    throw null;
                }
                String strU = tf.U(tfVar3.t0());
                tf tfVar4 = settingsActivity2.B;
                if (tfVar4 == null) {
                    a40.H("clientData");
                    throw null;
                }
                String str2 = tfVar4.u0().a;
                if (pw0.s0(str2)) {
                    str2 = "?";
                }
                tf tfVar5 = settingsActivity2.B;
                if (tfVar5 == null) {
                    a40.H("clientData");
                    throw null;
                }
                String str3 = tfVar5.u0().b;
                String str4 = pw0.s0(str3) ? "?" : str3;
                tf tfVar6 = settingsActivity2.B;
                if (tfVar6 == null) {
                    a40.H("clientData");
                    throw null;
                }
                String str5 = tfVar6.u0().c;
                if (pw0.s0(str5)) {
                    str5 = "неизвестно";
                }
                textView4.setText("Протокол: " + strU + ". Последний выход: " + str2 + " / " + str4 + " / " + str5);
                if (str.equals(settingsActivity2.y0) || !settingsActivity2.E()) {
                    return;
                }
                try {
                    z80 z80Var = z80.a;
                    z80.c("Протокол VPN изменён в Настройках на " + str + ". Запускаем немедленный мягкий реконнект.");
                    sb = new StringBuilder("Переключаем протокол VPN на ");
                } catch (Throwable th) {
                    rq0Var = new rq0(th);
                }
                if (settingsActivity2.B == null) {
                    a40.H("clientData");
                    throw null;
                }
                sb.append(tf.U(str));
                sb.append("...");
                String string = sb.toString();
                boolean z = os0.a;
                tf tfVar7 = settingsActivity2.B;
                if (tfVar7 == null) {
                    a40.H("clientData");
                    throw null;
                }
                if (os0.m(settingsActivity2, tfVar7)) {
                    settingsActivity2.G(string);
                } else {
                    settingsActivity2.H(string);
                }
                settingsActivity2.y0 = str;
                settingsActivity2.E0 = true;
                rq0Var = r21.a;
                Throwable thA = sq0.a(rq0Var);
                if (thA != null) {
                    z80 z80Var2 = z80.a;
                    gg0.q(thA, new StringBuilder("Не удалось сразу применить новый протокол VPN: "));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ br(SettingsActivity settingsActivity, TextView textView, TextView textView2) {
        this.c = settingsActivity;
        this.b = textView;
        this.d = textView2;
    }

    public /* synthetic */ br(ArrayList arrayList, SettingsActivity settingsActivity, TextView textView) {
        this.c = arrayList;
        this.d = settingsActivity;
        this.b = textView;
    }
}
