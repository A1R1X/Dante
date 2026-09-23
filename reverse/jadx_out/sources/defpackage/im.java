package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.kiberportal.lite.PortalVpnService;
import com.kiberportal.lite.SettingsActivity;
import go.kiberportal.gojni.R;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class im implements View.OnClickListener {
    public final /* synthetic */ int d;
    public final /* synthetic */ Serializable e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ KeyEvent.Callback g;
    public final /* synthetic */ KeyEvent.Callback h;

    public /* synthetic */ im(Serializable serializable, Object obj, KeyEvent.Callback callback, KeyEvent.Callback callback2, int i) {
        this.d = i;
        this.e = serializable;
        this.f = obj;
        this.g = callback;
        this.h = callback2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object rq0Var;
        int i = this.d;
        KeyEvent.Callback callback = this.h;
        KeyEvent.Callback callback2 = this.g;
        Object obj = this.f;
        Serializable serializable = this.e;
        switch (i) {
            case 0:
                ((hp0) serializable).d = true;
                ((tf) obj).G2();
                ((Dialog) callback2).dismiss();
                ym.F((Activity) callback);
                break;
            default:
                ql0 ql0Var = (ql0) serializable;
                SettingsActivity settingsActivity = (SettingsActivity) obj;
                TextView textView = (TextView) callback2;
                TextView textView2 = (TextView) callback;
                int i2 = SettingsActivity.N0;
                if (ql0Var != ql0.e) {
                    TextView textView3 = (TextView) settingsActivity.findViewById(R.id.btn_proton_refresh);
                    if (textView3 != null) {
                        TextView textView4 = (TextView) settingsActivity.findViewById(R.id.tv_warp_generate_status);
                        z80 z80Var = z80.a;
                        z80.c("WARP-генератор: пользователь попросил выпустить свои профили (перерегистрация личности: нет).");
                        try {
                            Intent intent = new Intent(settingsActivity, (Class<?>) PortalVpnService.class);
                            intent.setAction("GENERATE_WARP_PROFILES");
                            intent.putExtra("warp_generate_force", false);
                            ym.K(settingsActivity, intent);
                            rq0Var = r21.a;
                        } catch (Throwable th) {
                            rq0Var = new rq0(th);
                        }
                        Throwable thA = sq0.a(rq0Var);
                        if (thA == null) {
                            settingsActivity.l0 = System.currentTimeMillis();
                            settingsActivity.M0 = true;
                            textView3.setEnabled(false);
                            textView3.setAlpha(0.5f);
                            textView3.setText("Профили Cloudflare выпускаются…");
                            if (textView4 != null) {
                                textView4.setVisibility(0);
                            }
                            if (textView4 != null) {
                                textView4.setText("WARP: запускаю выпуск");
                            }
                            settingsActivity.k0 = true;
                            Handler handler = settingsActivity.j0;
                            ws0 ws0Var = settingsActivity.n0;
                            handler.removeCallbacks(ws0Var);
                            handler.post(ws0Var);
                            break;
                        } else {
                            z80 z80Var2 = z80.a;
                            z80.c("WARP-генератор: службу не удалось разбудить — " + thA.getMessage());
                            Toast.makeText(settingsActivity, "Не удалось начать выпуск профилей WARP", 1).show();
                            break;
                        }
                    }
                } else {
                    AtomicBoolean atomicBoolean = rm0.a;
                    if (!rm0.a.get()) {
                        settingsActivity.A();
                        settingsActivity.w0 = null;
                        textView2.setVisibility(0);
                        zs0 zs0Var = new zs0(settingsActivity, textView2, 1);
                        settingsActivity.v0 = zs0Var;
                        rm0.a(zs0Var);
                        textView.setEnabled(false);
                        textView.setAlpha(0.5f);
                        textView.setText("Профили Proton выпускаются…");
                        z80 z80Var3 = z80.a;
                        z80.c("Proton: пользователь попросил обновить профили — выпускаем заново, регион и подключение не трогаем.");
                        if (!rm0.d(settingsActivity, false, new k7(settingsActivity, textView, textView2, 5), 4)) {
                            z80.c("Proton: обновление не начали — выпуск уже ведёт другой процесс.");
                            textView.setEnabled(true);
                            textView.setAlpha(1.0f);
                            textView.setText("Обновить профили Proton");
                            break;
                        }
                    } else {
                        z80 z80Var4 = z80.a;
                        z80.c("Proton: обновление не начали — выпуск уже идёт.");
                        Toast.makeText(settingsActivity, "Выпуск профилей Proton уже идёт", 0).show();
                        break;
                    }
                }
                break;
        }
    }
}
