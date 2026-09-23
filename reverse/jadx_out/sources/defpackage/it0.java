package defpackage;

import android.widget.TextView;
import com.kiberportal.lite.SettingsActivity;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class it0 extends mx0 implements gz {
    public final /* synthetic */ SettingsActivity h;
    public final /* synthetic */ int i;
    public final /* synthetic */ TextView j;
    public final /* synthetic */ boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it0(SettingsActivity settingsActivity, int i, TextView textView, boolean z, ok okVar) {
        super(2, okVar);
        this.h = settingsActivity;
        this.i = i;
        this.j = textView;
        this.k = z;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        it0 it0Var = (it0) k((ok) obj2, (jl) obj);
        r21 r21Var = r21.a;
        it0Var.m(r21Var);
        return r21Var;
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        return new it0(this.h, this.i, this.j, this.k, okVar);
    }

    @Override // defpackage.pk
    public final Object m(Object obj) {
        z11.R(obj);
        SettingsActivity settingsActivity = this.h;
        boolean zIsFinishing = settingsActivity.isFinishing();
        r21 r21Var = r21.a;
        if (!zIsFinishing && !settingsActivity.isDestroyed()) {
            TextView textView = this.j;
            textView.setVisibility(0);
            List list = ei.a;
            textView.setText(ei.d(this.i, this.k));
        }
        return r21Var;
    }
}
