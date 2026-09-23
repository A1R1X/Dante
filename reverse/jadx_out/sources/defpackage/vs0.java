package defpackage;

import android.widget.TextView;
import com.kiberportal.lite.SettingsActivity;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class vs0 implements gz {
    public final /* synthetic */ SettingsActivity d;
    public final /* synthetic */ TextView e;

    public /* synthetic */ vs0(SettingsActivity settingsActivity, TextView textView) {
        this.d = settingsActivity;
        this.e = textView;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        String str = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        int i = SettingsActivity.N0;
        str.getClass();
        SettingsActivity settingsActivity = this.d;
        tf tfVar = settingsActivity.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        Set setO0 = ig.O0(tfVar.k1());
        if (zBooleanValue) {
            setO0.add(str);
        } else {
            setO0.remove(str);
        }
        tf tfVar2 = settingsActivity.B;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        tfVar2.a5(setO0);
        TextView textView = this.e;
        textView.getClass();
        textView.setVisibility(8);
        textView.setText("");
        settingsActivity.M();
        return r21.a;
    }
}
