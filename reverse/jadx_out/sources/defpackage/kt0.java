package defpackage;

import com.kiberportal.lite.SettingsActivity;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class kt0 extends mx0 implements gz {
    public final /* synthetic */ int h;
    public final /* synthetic */ SettingsActivity i;
    public final /* synthetic */ List j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kt0(SettingsActivity settingsActivity, List list, ok okVar, int i) {
        super(2, okVar);
        this.h = i;
        this.i = settingsActivity;
        this.j = list;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        int i = this.h;
        r21 r21Var = r21.a;
        jl jlVar = (jl) obj;
        ok okVar = (ok) obj2;
        switch (i) {
        }
        return ((kt0) k(okVar, jlVar)).m(r21Var);
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        int i = this.h;
        List list = this.j;
        SettingsActivity settingsActivity = this.i;
        switch (i) {
            case 0:
                return new kt0(settingsActivity, list, okVar, 0);
            default:
                return new kt0(settingsActivity, list, okVar, 1);
        }
    }

    @Override // defpackage.pk
    public final Object m(Object obj) {
        int i = this.h;
        List list = this.j;
        SettingsActivity settingsActivity = this.i;
        switch (i) {
            case 0:
                z11.R(obj);
                SettingsActivity.t(settingsActivity, list);
                break;
            default:
                z11.R(obj);
                SettingsActivity.t(settingsActivity, list);
                break;
        }
        return list;
    }
}
