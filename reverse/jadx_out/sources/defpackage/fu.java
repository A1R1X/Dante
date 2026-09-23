package defpackage;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class fu {
    public final /* synthetic */ hu a;

    public fu(hu huVar) {
        this.a = huVar;
    }

    public final void a(TextInputLayout textInputLayout) {
        hu huVar = this.a;
        eu euVar = huVar.y;
        if (huVar.v == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = huVar.v;
        if (editText != null) {
            editText.removeTextChangedListener(euVar);
            if (huVar.v.getOnFocusChangeListener() == huVar.b().e()) {
                huVar.v.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        huVar.v = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(euVar);
        }
        huVar.b().l(huVar.v);
        huVar.j(huVar.b());
    }
}
