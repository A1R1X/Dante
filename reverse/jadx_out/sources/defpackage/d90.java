package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import android.widget.Toast;
import com.kiberportal.lite.GlowPillButton;
import com.kiberportal.lite.MainActivity;
import com.kiberportal.lite.StrokeTextView;
import com.kiberportal.lite.XrayBridge;
import go.kiberportal.gojni.R;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import org.json.JSONException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class d90 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ MainActivity e;

    public /* synthetic */ d90(MainActivity mainActivity, int i) {
        this.d = i;
        this.e = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, JSONException, IOException, IllegalArgumentException, InvocationTargetException {
        View decorView;
        Object rq0Var;
        tf tfVar;
        int i = 1;
        int i2 = 0;
        switch (this.d) {
            case 0:
                MainActivity mainActivity = this.e;
                int i3 = MainActivity.J1;
                mainActivity.y();
                return;
            case 1:
                MainActivity mainActivity2 = this.e;
                if (mainActivity2.V && mainActivity2.E()) {
                    mainActivity2.n1.X("android.permission.POST_NOTIFICATIONS");
                    return;
                }
                return;
            case 2:
                MainActivity mainActivity3 = this.e;
                if (!mainActivity3.V || mainActivity3.isFinishing()) {
                    return;
                }
                final tf tfVar2 = mainActivity3.T;
                if (tfVar2 == null) {
                    a40.H("clientData");
                    throw null;
                }
                SharedPreferences sharedPreferences = tfVar2.b;
                if (sharedPreferences.getBoolean("support_dialog_hidden_forever", false)) {
                    return;
                }
                int i4 = sharedPreferences.getInt("support_dialog_launch_count", 0) + 1;
                sharedPreferences.edit().putInt("support_dialog_launch_count", i4).commit();
                if (i4 < 5) {
                    return;
                }
                long j = sharedPreferences.getLong("support_dialog_last_shown_ms", 0L);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if ((j <= 0 || jCurrentTimeMillis - j >= 259200000) && !mainActivity3.isFinishing()) {
                    Dialog dialog = new Dialog(mainActivity3);
                    dialog.requestWindowFeature(1);
                    dialog.setCanceledOnTouchOutside(true);
                    Window window = dialog.getWindow();
                    if (window != null) {
                        window.setBackgroundDrawableResource(R.drawable.bg_support_dialog);
                    }
                    dialog.setOnShowListener(new hm(mainActivity3, dialog));
                    dialog.setContentView(R.layout.dialog_support_prompt);
                    Window window2 = dialog.getWindow();
                    if (window2 != null && (decorView = window2.getDecorView()) != null) {
                        jh0.a(decorView);
                    }
                    final hp0 hp0Var = new hp0();
                    ((TextView) dialog.findViewById(R.id.btn_support_prompt_already)).setOnClickListener(new gm(hp0Var, tfVar2, dialog, i2));
                    ((TextView) dialog.findViewById(R.id.btn_support_prompt_hide)).setOnClickListener(new gm(hp0Var, tfVar2, dialog, i));
                    ((TextView) dialog.findViewById(R.id.btn_support_prompt_support)).setOnClickListener(new im(hp0Var, tfVar2, dialog, mainActivity3, 0));
                    dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: jm
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            if (hp0Var.d) {
                                return;
                            }
                            tfVar2.G2();
                        }
                    });
                    dialog.show();
                    return;
                }
                return;
            case 3:
                uo uoVar = uo.h;
                MainActivity mainActivity4 = this.e;
                int i5 = MainActivity.J1;
                try {
                    vs vsVar = vs.p;
                    Context applicationContext = mainActivity4.getApplicationContext();
                    applicationContext.getClass();
                    try {
                        applicationContext.deleteSharedPreferences("vendor_background_settings_cache");
                    } catch (Throwable unused) {
                    }
                    vsVar.q(applicationContext);
                } catch (Throwable unused2) {
                }
                try {
                    String str = XrayBridge.a.e() ? (String) XrayBridge.f(5L, new yo(17), "") : "";
                    if (pw0.s0(str)) {
                        z80 z80Var = z80.a;
                        z80.d(uoVar, "PortalApp", "Ядро Xray недоступно: ".concat(XrayBridge.c));
                        return;
                    } else {
                        z80 z80Var2 = z80.a;
                        z80.d(uoVar, "PortalApp", "Ядро Xray: ".concat(str));
                        return;
                    }
                } catch (Throwable unused3) {
                    return;
                }
            case 4:
                MainActivity mainActivity5 = this.e;
                int i6 = MainActivity.J1;
                try {
                    tfVar = mainActivity5.T;
                } catch (Throwable th) {
                    rq0Var = new rq0(th);
                }
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                rq0Var = tfVar.W0();
                Object obj = au.d;
                if (rq0Var instanceof rq0) {
                    rq0Var = obj;
                }
                mainActivity5.runOnUiThread(new t4(mainActivity5, 6, (List) rq0Var));
                return;
            case 5:
                MainActivity mainActivity6 = this.e;
                mainActivity6.o0 = false;
                mainActivity6.Z = "...";
                mainActivity6.a0 = "...";
                mainActivity6.e0 = "--";
                mainActivity6.i1();
                return;
            case 6:
                MainActivity mainActivity7 = this.e;
                mainActivity7.o0 = false;
                mainActivity7.Z = "...";
                mainActivity7.a0 = "...";
                mainActivity7.e0 = "--";
                mainActivity7.i1();
                return;
            case 7:
                MainActivity mainActivity8 = this.e;
                if (!mainActivity8.V || mainActivity8.Z0 || mainActivity8.c0()) {
                    return;
                }
                tf tfVar3 = mainActivity8.T;
                if (tfVar3 == null) {
                    a40.H("clientData");
                    throw null;
                }
                if (tfVar3.d1().equals("STOPPED")) {
                    mainActivity8.e1();
                    return;
                }
                return;
            case 8:
                MainActivity mainActivity9 = this.e;
                int i7 = MainActivity.J1;
                mainActivity9.B0();
                return;
            case 9:
                MainActivity mainActivity10 = this.e;
                int i8 = MainActivity.J1;
                mainActivity10.k1(null);
                return;
            case 10:
                MainActivity mainActivity11 = this.e;
                int i9 = MainActivity.J1;
                Toast.makeText(mainActivity11, "EU/US недоступны на этом устройстве: встроенный Opera runtime не поддерживается.", 1).show();
                StrokeTextView strokeTextView = mainActivity11.G;
                if (strokeTextView == null) {
                    a40.H("tvStatus");
                    throw null;
                }
                strokeTextView.setText("ОШИБКА РЕГИОНА");
                GlowPillButton glowPillButton = mainActivity11.H;
                if (glowPillButton == null) {
                    a40.H("btnConnect");
                    throw null;
                }
                glowPillButton.setEnabled(true);
                GlowPillButton glowPillButton2 = mainActivity11.H;
                if (glowPillButton2 != null) {
                    glowPillButton2.setText("ПОВТОРИТЬ");
                    return;
                } else {
                    a40.H("btnConnect");
                    throw null;
                }
            case 11:
                MainActivity mainActivity12 = this.e;
                int i10 = MainActivity.J1;
                mainActivity12.l0();
                mainActivity12.G();
                StrokeTextView strokeTextView2 = mainActivity12.G;
                if (strokeTextView2 == null) {
                    a40.H("tvStatus");
                    throw null;
                }
                strokeTextView2.setText("ОШИБКА");
                GlowPillButton glowPillButton3 = mainActivity12.H;
                if (glowPillButton3 == null) {
                    a40.H("btnConnect");
                    throw null;
                }
                glowPillButton3.setEnabled(true);
                GlowPillButton glowPillButton4 = mainActivity12.H;
                if (glowPillButton4 != null) {
                    glowPillButton4.setText("ПОВТОРИТЬ");
                    return;
                } else {
                    a40.H("btnConnect");
                    throw null;
                }
            case 12:
                final MainActivity mainActivity13 = this.e;
                int i11 = MainActivity.J1;
                List list = p01.a;
                final boolean zF = p01.f(mainActivity13, "выбор TOR на главном экране");
                final int size = z11.E(mainActivity13).a.size();
                mainActivity13.runOnUiThread(new Runnable() { // from class: o90
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i12 = MainActivity.J1;
                        MainActivity mainActivity14 = mainActivity13;
                        if (mainActivity14.isFinishing() || mainActivity14.isDestroyed()) {
                            return;
                        }
                        Toast.makeText(mainActivity14, ei.d(size, zF), 1).show();
                    }
                });
                return;
            case 13:
                MainActivity mainActivity14 = this.e;
                int i12 = MainActivity.J1;
                mainActivity14.y0();
                return;
            default:
                MainActivity mainActivity15 = this.e;
                mainActivity15.Y = false;
                mainActivity15.i1();
                return;
        }
    }
}
