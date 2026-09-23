package defpackage;

import android.app.AlertDialog;
import android.app.StatusBarManager;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.util.AtomicFile;
import android.view.KeyEvent;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import com.kiberportal.lite.NotificationSettingsActivity;
import com.kiberportal.lite.PortalTileService;
import com.kiberportal.lite.PortalVpnService;
import com.kiberportal.lite.SettingsActivity;
import go.kiberportal.gojni.R;
import java.util.function.Consumer;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class ys0 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ KeyEvent.Callback c;
    public final /* synthetic */ TextView d;

    public /* synthetic */ ys0(Object obj, KeyEvent.Callback callback, TextView textView, int i) {
        this.a = i;
        this.b = obj;
        this.c = callback;
        this.d = textView;
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [ct0] */
    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        switch (this.a) {
            case 0:
                final SettingsActivity settingsActivity = (SettingsActivity) this.b;
                final Switch r4 = (Switch) this.c;
                final TextView textView = this.d;
                if (settingsActivity.Z) {
                    return;
                }
                if (!z) {
                    tf tfVar = settingsActivity.B;
                    if (tfVar == null) {
                        a40.H("clientData");
                        throw null;
                    }
                    gg0.l(tfVar.b, "quick_tile_added", false);
                    settingsActivity.X(r4, textView, false);
                    new AlertDialog.Builder(settingsActivity).setTitle("Удаление плитки Киберпортал").setMessage("Android не позволяет приложению убрать плитку автоматически.\n\nЧтобы удалить её:\n1. Потяни шторку вниз\n2. Нажми ✏️ или \"Изменить\"\n3. Убери плитку Киберпортал из активной области").setPositiveButton("Понятно", (DialogInterface.OnClickListener) null).show();
                    return;
                }
                if (Build.VERSION.SDK_INT < 33) {
                    new AlertDialog.Builder(settingsActivity).setTitle("Плитка быстрых настроек").setMessage("Как добавить плитку Киберпортал в шторку:\n\n1. Потяните шторку сверху вниз\n2. Нажмите значок ✏️ (редактировать)\n3. Найдите плитку \"Киберпортал\"\n4. Перетащите её в верхнюю часть").setPositiveButton("Понятно", (DialogInterface.OnClickListener) null).show();
                    return;
                }
                StatusBarManager statusBarManagerC = q0.c(settingsActivity.getSystemService(q0.j()));
                if (statusBarManagerC == null) {
                    new AlertDialog.Builder(settingsActivity).setTitle("Плитка быстрых настроек").setMessage("Как добавить плитку Киберпортал в шторку:\n\n1. Потяните шторку сверху вниз\n2. Нажмите значок ✏️ (редактировать)\n3. Найдите плитку \"Киберпортал\"\n4. Перетащите её в верхнюю часть").setPositiveButton("Понятно", (DialogInterface.OnClickListener) null).show();
                    return;
                }
                ComponentName componentName = new ComponentName(settingsActivity, (Class<?>) PortalTileService.class);
                Icon iconCreateWithResource = Icon.createWithResource(settingsActivity, R.drawable.ic_qs_portal);
                iconCreateWithResource.getClass();
                statusBarManagerC.requestAddTileService(componentName, settingsActivity.getString(R.string.app_launcher_name), iconCreateWithResource, settingsActivity.getMainExecutor(), new Consumer() { // from class: ct0
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        Integer num = (Integer) obj;
                        int i = SettingsActivity.N0;
                        SettingsActivity settingsActivity2 = settingsActivity;
                        settingsActivity2.runOnUiThread(new k90(num, settingsActivity2, r4, textView, 3));
                    }
                });
                return;
            case 1:
                SettingsActivity settingsActivity2 = (SettingsActivity) this.b;
                Switch r1 = (Switch) this.c;
                TextView textView2 = this.d;
                tf tfVar2 = settingsActivity2.B;
                if (tfVar2 == null) {
                    a40.H("clientData");
                    throw null;
                }
                synchronized (tf.S) {
                    try {
                        JSONObject jSONObjectY3 = tf.y3(tfVar2.o);
                        if (jSONObjectY3 == null) {
                            jSONObjectY3 = new JSONObject();
                        }
                        jSONObjectY3.put("enabled", z);
                        AtomicFile atomicFile = tfVar2.o;
                        String string = jSONObjectY3.toString();
                        string.getClass();
                        tf.K5(atomicFile, string);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                settingsActivity2.v(r1);
                SettingsActivity.O(settingsActivity2, textView2);
                z80 z80Var = z80.a;
                StringBuilder sb = new StringBuilder("Фоновая адаптация I1: ");
                sb.append(z ? "включена" : "выключена");
                sb.append('.');
                z80.c(sb.toString());
                return;
            default:
                tf tfVar3 = (tf) this.b;
                NotificationSettingsActivity notificationSettingsActivity = (NotificationSettingsActivity) this.c;
                TextView textView3 = this.d;
                int i = NotificationSettingsActivity.B;
                gg0.l(tfVar3.b, "notification_details_enabled", z);
                textView3.setText(z ? "В шторке: Киберпортал VPN — AWG PROTON · NL · ↓ 1,4 МБ/с ↑ 0,2 МБ/с" : "В шторке: Киберпортал VPN");
                if (tfVar3.d1().equals("STOPPED")) {
                    return;
                }
                try {
                    Intent intent = new Intent(notificationSettingsActivity, (Class<?>) PortalVpnService.class);
                    intent.setAction("REFRESH_FOREGROUND_NOTIFICATION");
                    intent.putExtra("notification_details_enabled", z);
                    ym.K(notificationSettingsActivity, intent);
                    return;
                } catch (Throwable unused) {
                    return;
                }
        }
    }
}
