package defpackage;

import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import com.kiberportal.lite.DnsSettingsActivity;
import com.kiberportal.lite.LogsActivity;
import com.kiberportal.lite.SettingsActivity;
import com.kiberportal.lite.SniMaskSettingsActivity;
import go.kiberportal.gojni.R;
import java.util.Locale;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class gr implements RadioGroup.OnCheckedChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ j4 b;

    public /* synthetic */ gr(j4 j4Var, int i) {
        this.a = i;
        this.b = j4Var;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public final void onCheckedChanged(RadioGroup radioGroup, int i) {
        String str;
        int i2 = this.a;
        j4 j4Var = this.b;
        switch (i2) {
            case 0:
                DnsSettingsActivity dnsSettingsActivity = (DnsSettingsActivity) j4Var;
                if (!dnsSettingsActivity.X && dnsSettingsActivity.t("смена пути до узлов")) {
                    RadioGroup radioGroup2 = dnsSettingsActivity.I;
                    if (radioGroup2 == null) {
                        a40.H("rgRouteMode");
                        throw null;
                    }
                    int checkedRadioButtonId = radioGroup2.getCheckedRadioButtonId();
                    dnsSettingsActivity.a0 = checkedRadioButtonId == R.id.rb_dns_route_direct ? nq.e : checkedRadioButtonId == R.id.rb_dns_route_tunnel ? nq.f : nq.g;
                    dnsSettingsActivity.v();
                    String lowerCase = dnsSettingsActivity.a0.name().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    dnsSettingsActivity.w("путь до узлов — ".concat(lowerCase));
                    return;
                }
                return;
            case 1:
                LogsActivity logsActivity = (LogsActivity) j4Var;
                if (logsActivity.L) {
                    return;
                }
                logsActivity.t();
                return;
            case 2:
                SettingsActivity settingsActivity = (SettingsActivity) j4Var;
                RadioButton radioButton = settingsActivity.H;
                if (radioButton == null) {
                    a40.H("rbMaskCustom");
                    throw null;
                }
                str = i == radioButton.getId() ? "custom" : "auto";
                tf tfVar = settingsActivity.B;
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                tfVar.b.edit().putString("traffic_mask_mode", tf.g3(str)).commit();
                Switch r5 = settingsActivity.I;
                if (r5 == null) {
                    a40.H("swTrafficMask");
                    throw null;
                }
                RadioGroup radioGroup3 = settingsActivity.J;
                if (radioGroup3 == null) {
                    a40.H("rgTrafficMaskMode");
                    throw null;
                }
                EditText editText = settingsActivity.K;
                if (editText == null) {
                    a40.H("etTrafficMaskHost");
                    throw null;
                }
                TextView textView = settingsActivity.M;
                if (textView != null) {
                    settingsActivity.Y(r5, radioGroup3, editText, textView);
                    return;
                } else {
                    a40.H("tvTrafficMaskActive");
                    throw null;
                }
            default:
                SniMaskSettingsActivity sniMaskSettingsActivity = (SniMaskSettingsActivity) j4Var;
                int i3 = SniMaskSettingsActivity.I;
                str = i == R.id.rb_sni_custom ? "custom" : "auto";
                tf tfVar2 = sniMaskSettingsActivity.B;
                if (tfVar2 == null) {
                    a40.H("clientData");
                    throw null;
                }
                tfVar2.Z4(str);
                sniMaskSettingsActivity.s(str);
                sniMaskSettingsActivity.t();
                z80 z80Var = z80.a;
                z80.c("SNI маскировка: режим " + str + '.');
                return;
        }
    }
}
