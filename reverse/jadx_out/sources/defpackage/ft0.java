package defpackage;

import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.kiberportal.lite.SettingsActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class ft0 implements Runnable {
    public final /* synthetic */ int d = 1;
    public final /* synthetic */ SettingsActivity e;
    public final /* synthetic */ TextView f;
    public final /* synthetic */ pm0 g;

    public /* synthetic */ ft0(SettingsActivity settingsActivity, TextView textView, pm0 pm0Var) {
        this.e = settingsActivity;
        this.f = textView;
        this.g = pm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        int i = this.d;
        pm0 pm0Var = this.g;
        TextView textView = this.f;
        SettingsActivity settingsActivity = this.e;
        switch (i) {
            case 0:
                int i2 = SettingsActivity.N0;
                if (settingsActivity.isFinishing() || settingsActivity.isDestroyed()) {
                    return;
                }
                textView.setVisibility(0);
                textView.setText(pm0Var.b);
                return;
            default:
                int i3 = SettingsActivity.N0;
                String str = pm0Var.b;
                AtomicBoolean atomicBoolean = rm0.a;
                rm0.c();
                tf tfVar = settingsActivity.B;
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                tfVar.Y4(false);
                settingsActivity.A();
                settingsActivity.w0 = str;
                z80 z80Var = z80.a;
                z80.c("Proton: " + str + ". Регион остаётся proton, выбор не меняем.");
                if (settingsActivity.isFinishing() || settingsActivity.isDestroyed()) {
                    return;
                }
                textView.setVisibility(0);
                textView.setText(str);
                Toast.makeText(settingsActivity, str, 1).show();
                return;
        }
    }

    public /* synthetic */ ft0(SettingsActivity settingsActivity, TextView textView, RadioGroup radioGroup, ArrayList arrayList, String str, pm0 pm0Var) {
        this.e = settingsActivity;
        this.f = textView;
        this.g = pm0Var;
    }
}
