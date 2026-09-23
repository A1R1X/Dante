package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class fh implements sr0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fh(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.sr0
    public final Bundle a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Bundle bundle = new Bundle();
                hh hhVar = ((j4) obj).n;
                hhVar.getClass();
                HashMap map = hhVar.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(map.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(map.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(hhVar.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) hhVar.g.clone());
                return bundle;
            case 1:
                j4 j4Var = (j4) obj;
                while (j4.m(((jx) j4Var.v.e).x)) {
                }
                j4Var.w.d(z50.ON_STOP);
                return new Bundle();
            default:
                return ((wx) obj).S();
        }
    }
}
