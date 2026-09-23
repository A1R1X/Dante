package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class h4 implements sr0 {
    public final /* synthetic */ int a;
    public final Object b;

    public h4(p4 p4Var) {
        this.a = 1;
        this.b = new LinkedHashSet();
        p4Var.e("androidx.savedstate.Restarter", this);
    }

    @Override // defpackage.sr0
    public final Bundle a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Bundle bundle = new Bundle();
                ((j4) obj).k().getClass();
                return bundle;
            default:
                Bundle bundle2 = new Bundle();
                bundle2.putStringArrayList("classes_to_restore", new ArrayList<>((LinkedHashSet) obj));
                return bundle2;
        }
    }

    public h4(j4 j4Var) {
        this.a = 0;
        this.b = j4Var;
    }
}
