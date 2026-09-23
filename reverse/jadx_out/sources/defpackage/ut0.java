package defpackage;

import android.content.res.Resources;
import androidx.appcompat.widget.SwitchCompat;
import com.kiberportal.lite.SettingsActivity;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ut0 extends mx0 implements gz {
    public final /* synthetic */ SettingsActivity h;
    public final /* synthetic */ SwitchCompat i;
    public final /* synthetic */ boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut0(SettingsActivity settingsActivity, SwitchCompat switchCompat, boolean z, ok okVar) {
        super(2, okVar);
        this.h = settingsActivity;
        this.i = switchCompat;
        this.j = z;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) throws Resources.NotFoundException {
        ut0 ut0Var = (ut0) k((ok) obj2, (jl) obj);
        r21 r21Var = r21.a;
        ut0Var.m(r21Var);
        return r21Var;
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        return new ut0(this.h, this.i, this.j, okVar);
    }

    @Override // defpackage.pk
    public final Object m(Object obj) throws Resources.NotFoundException {
        z11.R(obj);
        SettingsActivity settingsActivity = this.h;
        boolean zIsFinishing = settingsActivity.isFinishing();
        r21 r21Var = r21.a;
        if (!zIsFinishing && !settingsActivity.isDestroyed()) {
            settingsActivity.m0 = true;
            this.i.setChecked(this.j);
            settingsActivity.m0 = false;
        }
        return r21Var;
    }
}
