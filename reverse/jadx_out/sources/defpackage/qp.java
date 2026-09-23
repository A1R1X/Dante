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
public final class qp extends go0 {
    public final np c;
    public List d = au.d;
    public boolean e = true;

    public qp(np npVar) {
        this.c = npVar;
    }

    @Override // defpackage.go0
    public final int a() {
        return this.d.size();
    }

    @Override // defpackage.go0
    public final void c(ep0 ep0Var, int i) {
        pp ppVar = (pp) ep0Var;
        e7 e7Var = (e7) this.d.get(i);
        ppVar.u.setText(e7Var.b);
        g4 g4Var = g4.a;
        g4.c(ppVar.t, e7Var);
        CheckBox checkBox = ppVar.w;
        checkBox.setOnCheckedChangeListener(null);
        boolean z = e7Var.f;
        boolean z2 = !z || this.e;
        ppVar.v.setVisibility(z ? 0 : 8);
        checkBox.setChecked(e7Var.d);
        checkBox.setEnabled(z2);
        float f = 1.0f;
        checkBox.setAlpha(z2 ? 1.0f : 0.4f);
        View view = ppVar.a;
        if (e7Var.f && !this.e) {
            f = 0.45f;
        }
        view.setAlpha(f);
        if (z2) {
            checkBox.setOnCheckedChangeListener(new v3(e7Var, 1, this));
        }
    }

    @Override // defpackage.go0
    public final ep0 d(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_app_selection, viewGroup, false);
        Set set = jh0.a;
        viewInflate.getClass();
        jh0.a(viewInflate);
        return new pp(viewInflate);
    }
}
