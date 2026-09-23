package defpackage;

import com.kiberportal.lite.SettingsActivity;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ot0 extends mx0 implements gz {
    public final /* synthetic */ SettingsActivity h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ot0(SettingsActivity settingsActivity, boolean z, boolean z2, ok okVar) {
        super(2, okVar);
        this.h = settingsActivity;
        this.i = z;
        this.j = z2;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) throws Throwable {
        ot0 ot0Var = (ot0) k((ok) obj2, (jl) obj);
        r21 r21Var = r21.a;
        ot0Var.m(r21Var);
        return r21Var;
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        return new ot0(this.h, this.i, this.j, okVar);
    }

    @Override // defpackage.pk
    public final Object m(Object obj) throws Throwable {
        z11.R(obj);
        SettingsActivity settingsActivity = this.h;
        boolean zIsFinishing = settingsActivity.isFinishing();
        r21 r21Var = r21.a;
        if (!zIsFinishing && !settingsActivity.isDestroyed()) {
            boolean z = settingsActivity.J0;
            boolean z2 = this.j;
            boolean z3 = this.i;
            if (z3 != z || z2 != settingsActivity.K0) {
                settingsActivity.J0 = z3;
                settingsActivity.K0 = z2;
                SettingsActivity.u(settingsActivity);
            }
        }
        return r21Var;
    }
}
