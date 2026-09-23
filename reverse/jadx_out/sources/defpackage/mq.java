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
public final class mq extends go0 {
    public String c;
    public final zq d;
    public List e;

    public mq(String str, zq zqVar) {
        str.getClass();
        this.c = str;
        this.d = zqVar;
        this.e = au.d;
    }

    @Override // defpackage.go0
    public final int a() {
        return this.e.size();
    }

    @Override // defpackage.go0
    public final void c(ep0 ep0Var, int i) {
        lq lqVar = (lq) ep0Var;
        e7 e7Var = (e7) this.e.get(i);
        lqVar.u.setText(e7Var.b);
        g4 g4Var = g4.a;
        g4.c(lqVar.t, e7Var);
        CheckBox checkBox = lqVar.v;
        checkBox.setOnCheckedChangeListener(null);
        checkBox.setChecked(e7Var.a.equals(this.c));
        checkBox.setClickable(false);
        lqVar.a.setOnClickListener(new kq(this, 0, e7Var));
    }

    @Override // defpackage.go0
    public final ep0 d(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_app_selection, viewGroup, false);
        Set set = jh0.a;
        viewInflate.getClass();
        jh0.a(viewInflate);
        return new lq(viewInflate);
    }
}
