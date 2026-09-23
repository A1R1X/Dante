package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import go.kiberportal.gojni.R;
import java.util.Locale;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class pb1 extends go0 {
    public final db0 c;

    public pb1(db0 db0Var) {
        this.c = db0Var;
    }

    @Override // defpackage.go0
    public final int a() {
        return this.c.Y.i;
    }

    @Override // defpackage.go0
    public final void c(ep0 ep0Var, int i) {
        db0 db0Var = this.c;
        int i2 = db0Var.Y.d.f + i;
        TextView textView = ((ob1) ep0Var).t;
        textView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i2)));
        Context context = textView.getContext();
        textView.setContentDescription(h31.b().get(1) == i2 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i2)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i2)));
        fa1 fa1Var = db0Var.b0;
        if (h31.b().get(1) == i2) {
            Object obj = fa1Var.c;
        } else {
            Object obj2 = fa1Var.b;
        }
        throw null;
    }

    @Override // defpackage.go0
    public final ep0 d(ViewGroup viewGroup) {
        return new ob1((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
