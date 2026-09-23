package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import com.kiberportal.lite.SettingsActivity;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class mt0 implements TextWatcher {
    public final /* synthetic */ int d;
    public final /* synthetic */ SettingsActivity e;

    public /* synthetic */ mt0(SettingsActivity settingsActivity, int i) {
        this.d = i;
        this.e = settingsActivity;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.d) {
            case 0:
                SettingsActivity settingsActivity = this.e;
                tf tfVar = settingsActivity.B;
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                tfVar.b.edit().putString("traffic_mask_host", tf.f3(editable != null ? editable.toString() : null)).commit();
                Switch r5 = settingsActivity.I;
                if (r5 == null) {
                    a40.H("swTrafficMask");
                    throw null;
                }
                RadioGroup radioGroup = settingsActivity.J;
                if (radioGroup == null) {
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
                    settingsActivity.Y(r5, radioGroup, editText, textView);
                    return;
                } else {
                    a40.H("tvTrafficMaskActive");
                    throw null;
                }
            default:
                return;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = this.d;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.d) {
            case 0:
                break;
            default:
                String string = charSequence != null ? charSequence.toString() : null;
                if (string == null) {
                    string = "";
                }
                int i4 = SettingsActivity.N0;
                this.e.P(string);
                break;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
