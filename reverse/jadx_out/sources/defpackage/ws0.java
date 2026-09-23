package defpackage;

import android.widget.TextView;
import android.widget.Toast;
import com.kiberportal.lite.SettingsActivity;
import go.kiberportal.gojni.R;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class ws0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ SettingsActivity e;

    public /* synthetic */ ws0(SettingsActivity settingsActivity, int i) {
        this.d = i;
        this.e = settingsActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView;
        TextView textView2;
        Object rq0Var;
        int i = this.d;
        SettingsActivity settingsActivity = this.e;
        switch (i) {
            case 0:
                if (settingsActivity.p0 != 0) {
                    g4 g4Var = g4.a;
                    g4.f(settingsActivity);
                    settingsActivity.I(false);
                    return;
                }
                return;
            case 1:
                int i2 = SettingsActivity.N0;
                settingsActivity.K("proton");
                return;
            case 2:
                int i3 = SettingsActivity.N0;
                try {
                    Toast.makeText(settingsActivity, "Профили готовы. Нажмите подключение на главном экране.", 1).show();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 3:
                int i4 = SettingsActivity.N0;
                SettingsActivity settingsActivity2 = this.e;
                if (settingsActivity2.isFinishing() || settingsActivity2.isDestroyed() || (textView = (TextView) settingsActivity2.findViewById(R.id.btn_proton_refresh)) == null || (textView2 = (TextView) settingsActivity2.findViewById(R.id.tv_warp_generate_status)) == null) {
                    return;
                }
                c.C(jc1.F(settingsActivity2), xp.b, 0, new kj(settingsActivity2, textView, textView2, (ok) null, 4), 2);
                return;
            default:
                settingsActivity.C0 = false;
                tf tfVar = settingsActivity.B;
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                int iL1 = tfVar.l1();
                tf tfVar2 = settingsActivity.B;
                if (tfVar2 == null) {
                    a40.H("clientData");
                    throw null;
                }
                Set setK1 = tfVar2.k1();
                if (!(iL1 == settingsActivity.p0 && setK1.equals(settingsActivity.q0)) && settingsActivity.E()) {
                    try {
                        z80 z80Var = z80.a;
                        z80.c("Split tunneling изменён в Настройках. Сразу применяем активный VPN-сеанс: mode=" + iL1 + " apps=" + setK1.size());
                        settingsActivity.J(true, false, false, false);
                        settingsActivity.p0 = iL1;
                        settingsActivity.q0 = setK1;
                        settingsActivity.C0 = true;
                        rq0Var = r21.a;
                    } catch (Throwable th) {
                        rq0Var = new rq0(th);
                    }
                    Throwable thA = sq0.a(rq0Var);
                    if (thA != null) {
                        settingsActivity.C0 = false;
                        z80 z80Var2 = z80.a;
                        gg0.q(thA, new StringBuilder("Не удалось сразу применить split tunneling: "));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
