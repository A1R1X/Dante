package defpackage;

import android.content.DialogInterface;
import android.widget.Toast;
import com.kiberportal.lite.DnsSettingsActivity;
import com.kiberportal.lite.SettingsActivity;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class ar implements DialogInterface.OnClickListener {
    public final /* synthetic */ int d;
    public final /* synthetic */ j4 e;

    public /* synthetic */ ar(j4 j4Var, int i) {
        this.d = i;
        this.e = j4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.d;
        j4 j4Var = this.e;
        switch (i2) {
            case 0:
                DnsSettingsActivity dnsSettingsActivity = (DnsSettingsActivity) j4Var;
                uq uqVar = dnsSettingsActivity.G;
                if (uqVar == null) {
                    a40.H("dnsRuleAdapter");
                    throw null;
                }
                List listA = wq.a();
                ArrayList arrayList = uqVar.g;
                arrayList.clear();
                arrayList.addAll(listA);
                uqVar.a.b();
                dnsSettingsActivity.w("сброс к умолчаниям");
                Toast.makeText(dnsSettingsActivity, "Исходный список возвращён.", 0).show();
                return;
            default:
                SettingsActivity settingsActivity = (SettingsActivity) j4Var;
                tf tfVar = settingsActivity.B;
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                tfVar.P5(new ug0("license", pw0.L0("").toString()));
                tf tfVar2 = settingsActivity.B;
                if (tfVar2 == null) {
                    a40.H("clientData");
                    throw null;
                }
                tfVar2.g5("");
                settingsActivity.a0();
                Toast.makeText(settingsActivity, "Лицензия убрана", 0).show();
                return;
        }
    }
}
