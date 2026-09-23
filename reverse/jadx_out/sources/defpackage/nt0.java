package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import com.kiberportal.lite.SettingsActivity;
import java.io.File;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class nt0 extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public final /* synthetic */ SettingsActivity b;

    public /* synthetic */ nt0(SettingsActivity settingsActivity, int i) {
        this.a = i;
        this.b = settingsActivity;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) throws Throwable {
        Uri data;
        switch (this.a) {
            case 0:
                if (a40.a((intent == null || (data = intent.getData()) == null) ? null : data.getScheme(), "package")) {
                    SettingsActivity settingsActivity = this.b;
                    int i = SettingsActivity.N0;
                    g4 g4Var = g4.a;
                    synchronized (g4.e) {
                        g4.g = "";
                        g4.h = au.d;
                        g4.f.clear();
                    }
                    Context applicationContext = settingsActivity.getApplicationContext();
                    if (applicationContext != null) {
                        try {
                            new File(applicationContext.getFilesDir(), "installed_apps_cache.json").delete();
                        } catch (Throwable unused) {
                        }
                    }
                    tf tfVar = settingsActivity.B;
                    if (tfVar == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    if (tfVar.l1() != 0) {
                        settingsActivity.I(true);
                        return;
                    } else {
                        g4 g4Var2 = g4.a;
                        g4.f(settingsActivity);
                        return;
                    }
                }
                return;
            default:
                SettingsActivity settingsActivity2 = this.b;
                if (a40.a(intent != null ? intent.getAction() : null, "com.kiberportal.lite.VPN_STATE") && !intent.getBooleanExtra("tile_refresh_only", false)) {
                    String stringExtra = intent.getStringExtra("state");
                    if (stringExtra == null) {
                        stringExtra = "";
                    }
                    if (pw0.s0(stringExtra)) {
                        stringExtra = "STOPPED";
                    }
                    settingsActivity2.f0 = stringExtra;
                    String stringExtra2 = intent.getStringExtra("mask_host");
                    if (stringExtra2 == null) {
                        stringExtra2 = "";
                    }
                    settingsActivity2.d0 = stringExtra2;
                    String stringExtra3 = intent.getStringExtra("mask_pool");
                    settingsActivity2.e0 = stringExtra3 != null ? stringExtra3 : "";
                    settingsActivity2.g0 = System.currentTimeMillis();
                    Switch r4 = settingsActivity2.I;
                    if (r4 == null) {
                        a40.H("swTrafficMask");
                        throw null;
                    }
                    RadioGroup radioGroup = settingsActivity2.J;
                    if (radioGroup == null) {
                        a40.H("rgTrafficMaskMode");
                        throw null;
                    }
                    EditText editText = settingsActivity2.K;
                    if (editText == null) {
                        a40.H("etTrafficMaskHost");
                        throw null;
                    }
                    TextView textView = settingsActivity2.M;
                    if (textView == null) {
                        a40.H("tvTrafficMaskActive");
                        throw null;
                    }
                    settingsActivity2.Y(r4, radioGroup, editText, textView);
                    SettingsActivity.u(settingsActivity2);
                    return;
                }
                return;
        }
    }
}
