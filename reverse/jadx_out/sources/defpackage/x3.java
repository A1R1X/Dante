package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import go.kiberportal.gojni.R;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class x3 extends go0 {
    public final vs0 c;
    public List d = au.d;

    public x3(vs0 vs0Var) {
        this.c = vs0Var;
    }

    @Override // defpackage.go0
    public final int a() {
        return this.d.size();
    }

    @Override // defpackage.go0
    public final void c(ep0 ep0Var, int i) {
        w3 w3Var = (w3) ep0Var;
        CheckBox checkBox = w3Var.w;
        e7 e7Var = (e7) this.d.get(i);
        w3Var.u.setText(e7Var.b);
        g4 g4Var = g4.a;
        g4.c(w3Var.t, e7Var);
        w3Var.v.setVisibility(e7Var.f ? 0 : 8);
        checkBox.setEnabled(!e7Var.f);
        checkBox.setAlpha(e7Var.f ? 0.4f : 1.0f);
        checkBox.setOnCheckedChangeListener(null);
        checkBox.setChecked(e7Var.d);
        checkBox.setOnCheckedChangeListener(new v3(e7Var, 0, this));
    }

    @Override // defpackage.go0
    public final ep0 d(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_app_selection, viewGroup, false);
        Set set = jh0.a;
        viewInflate.getClass();
        jh0.a(viewInflate);
        return new w3(viewInflate);
    }
}
