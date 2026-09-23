package defpackage;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import go.kiberportal.gojni.R;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class vg0 extends iu {
    public final int e;
    public EditText f;
    public final ne g;

    public vg0(hu huVar, int i) {
        super(huVar);
        this.e = R.drawable.design_password_eye;
        this.g = new ne(5, this);
        if (i != 0) {
            this.e = i;
        }
    }

    @Override // defpackage.iu
    public final void b() {
        p();
    }

    @Override // defpackage.iu
    public final int c() {
        return R.string.password_toggle_content_description;
    }

    @Override // defpackage.iu
    public final int d() {
        return this.e;
    }

    @Override // defpackage.iu
    public final View.OnClickListener f() {
        return this.g;
    }

    @Override // defpackage.iu
    public final boolean j() {
        return true;
    }

    @Override // defpackage.iu
    public final boolean k() {
        EditText editText = this.f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // defpackage.iu
    public final void l(EditText editText) {
        this.f = editText;
        p();
    }

    @Override // defpackage.iu
    public final void q() {
        EditText editText = this.f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // defpackage.iu
    public final void r() {
        EditText editText = this.f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
