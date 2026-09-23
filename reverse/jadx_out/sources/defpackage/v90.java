package defpackage;

import com.kiberportal.lite.MainActivity;
import com.kiberportal.lite.SettingsActivity;
import java.io.IOException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class v90 implements qm0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ j4 b;

    public /* synthetic */ v90(j4 j4Var, int i) {
        this.a = i;
        this.b = j4Var;
    }

    @Override // defpackage.qm0
    public final void a(String str) throws IOException {
        int i = this.a;
        j4 j4Var = this.b;
        switch (i) {
            case 0:
                if (rm0.a.get()) {
                    return;
                }
                rm0.c.remove(this);
                if (rm0.g.get()) {
                    return;
                }
                tf tfVar = ((MainActivity) j4Var).T;
                if (tfVar != null) {
                    tfVar.Y4(false);
                    return;
                } else {
                    a40.H("clientData");
                    throw null;
                }
            default:
                if (rm0.a.get()) {
                    return;
                }
                rm0.c.remove(this);
                if (rm0.g.get()) {
                    return;
                }
                tf tfVar2 = ((SettingsActivity) j4Var).B;
                if (tfVar2 != null) {
                    tfVar2.Y4(false);
                    return;
                } else {
                    a40.H("clientData");
                    throw null;
                }
        }
    }
}
