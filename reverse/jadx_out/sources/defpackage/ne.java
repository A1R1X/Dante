package defpackage;

import android.app.Dialog;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.Switch;
import com.kiberportal.lite.DiagnosticsActivity;
import com.kiberportal.lite.SettingsActivity;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class ne implements View.OnClickListener {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ne(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 0:
                re reVar = (re) obj;
                EditText editText = reVar.i;
                if (editText == null) {
                    return;
                }
                Editable text = editText.getText();
                if (text != null) {
                    text.clear();
                }
                reVar.p();
                return;
            case 1:
                ((Dialog) obj).dismiss();
                return;
            case 2:
                DiagnosticsActivity diagnosticsActivity = (DiagnosticsActivity) obj;
                int i2 = DiagnosticsActivity.k;
                FrameLayout frameLayout = diagnosticsActivity.i;
                if (frameLayout == null) {
                    return;
                }
                boolean z = diagnosticsActivity.j;
                diagnosticsActivity.j = !z;
                frameLayout.setVisibility(z ? 8 : 0);
                return;
            case 3:
                ((ms) obj).t();
                return;
            case 4:
                ((jb0) obj).G();
                throw null;
            case 5:
                vg0 vg0Var = (vg0) obj;
                EditText editText2 = vg0Var.f;
                if (editText2 == null) {
                    return;
                }
                int selectionEnd = editText2.getSelectionEnd();
                EditText editText3 = vg0Var.f;
                if (editText3 != null && (editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                    i = 1;
                }
                EditText editText4 = vg0Var.f;
                if (i != 0) {
                    editText4.setTransformationMethod(null);
                } else {
                    editText4.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
                if (selectionEnd >= 0) {
                    vg0Var.f.setSelection(selectionEnd);
                }
                vg0Var.p();
                return;
            default:
                int i3 = SettingsActivity.N0;
                ((Switch) obj).toggle();
                return;
        }
    }
}
