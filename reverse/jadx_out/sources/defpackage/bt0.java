package defpackage;

import android.content.DialogInterface;
import android.text.Editable;
import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.kiberportal.lite.SettingsActivity;
import com.kiberportal.lite.WarpConfigsActivity;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class bt0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object g;

    public /* synthetic */ bt0(Object obj, KeyEvent.Callback callback, Object obj2, int i) {
        this.d = i;
        this.e = obj;
        this.f = callback;
        this.g = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.d) {
            case 0:
                SettingsActivity settingsActivity = (SettingsActivity) this.e;
                EditText editText = (EditText) this.f;
                TextView textView = (TextView) this.g;
                tf tfVar = settingsActivity.B;
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                Editable text = editText.getText();
                String string = text != null ? text.toString() : null;
                if (string == null) {
                    string = "";
                }
                tfVar.J(new te(pw0.J0(pw0.L0(string).toString(), 200), 1));
                SettingsActivity.L(settingsActivity, textView);
                return;
            default:
                List list = (List) this.e;
                WarpConfigsActivity warpConfigsActivity = (WarpConfigsActivity) this.f;
                u61 u61Var = (u61) this.g;
                List list2 = WarpConfigsActivity.c0;
                int iIntValue = ((Number) ((ug0) list.get(i)).d).intValue();
                tf tfVar2 = warpConfigsActivity.B;
                if (tfVar2 == null) {
                    a40.H("clientData");
                    throw null;
                }
                tfVar2.C4(u61.a(u61Var, iIntValue, 0L, null, 495));
                wa.y(warpConfigsActivity);
                dialogInterface.dismiss();
                Toast.makeText(warpConfigsActivity, "Интервал обновления: " + ((String) ((ug0) list.get(i)).e), 0).show();
                return;
        }
    }
}
