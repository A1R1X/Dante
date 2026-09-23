package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.PowerManager;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.Toast;
import com.kiberportal.lite.SettingsActivity;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class v3 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v3(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                e7 e7Var = (e7) obj2;
                e7Var.d = z;
                ((x3) obj).c.g(e7Var.a, Boolean.valueOf(z));
                break;
            case 1:
                e7 e7Var2 = (e7) obj2;
                e7Var2.d = z;
                ((qp) obj).c.g(e7Var2.a, Boolean.valueOf(z));
                break;
            case 2:
                uq uqVar = (uq) obj;
                int iB = ((tq) obj2).b();
                if (iB != -1) {
                    uqVar.d.g(Integer.valueOf(iB), Boolean.valueOf(z));
                    break;
                }
                break;
            default:
                SettingsActivity settingsActivity = (SettingsActivity) obj2;
                TextView textView = (TextView) obj;
                if (!settingsActivity.X) {
                    if (!z) {
                        Toast.makeText(settingsActivity, "Открой системный экран и отключи работу Киберпортал без ограничений.", 1).show();
                        settingsActivity.startActivity(new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS"));
                    } else if (((PowerManager) settingsActivity.getSystemService(PowerManager.class)).isIgnoringBatteryOptimizations(settingsActivity.getPackageName())) {
                        vs vsVar = vs.p;
                        if (!vsVar.q(settingsActivity).b.isEmpty() && !vs.r(settingsActivity, vsVar.q(settingsActivity).b)) {
                            Toast.makeText(settingsActivity, "Не удалось открыть доп. настройки фона на этом устройстве.", 0).show();
                        }
                    } else {
                        Intent intent = new Intent();
                        if (!((PowerManager) settingsActivity.getSystemService(PowerManager.class)).isIgnoringBatteryOptimizations(settingsActivity.getPackageName())) {
                            intent.setAction("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                            intent.setData(Uri.parse("package:" + settingsActivity.getPackageName()));
                            settingsActivity.startActivity(intent);
                        }
                    }
                    settingsActivity.Z(textView);
                    break;
                }
                break;
        }
    }
}
