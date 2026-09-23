package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ox implements k2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ wx b;

    public /* synthetic */ ox(wx wxVar, int i) {
        this.a = i;
        this.b = wxVar;
    }

    @Override // defpackage.k2
    public final void a(Object obj) {
        int i = this.a;
        wx wxVar = this.b;
        switch (i) {
            case 0:
                Map map = (Map) obj;
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    iArr[i2] = ((Boolean) arrayList.get(i2)).booleanValue() ? 0 : -1;
                }
                tx txVar = (tx) wxVar.C.pollFirst();
                if (txVar == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                    break;
                } else {
                    String str = txVar.d;
                    if (wxVar.c.f(str) == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                        break;
                    }
                }
                break;
            case 1:
                j2 j2Var = (j2) obj;
                tx txVar2 = (tx) wxVar.C.pollFirst();
                if (txVar2 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                    break;
                } else {
                    String str2 = txVar2.d;
                    int i3 = txVar2.e;
                    hx hxVarF = wxVar.c.f(str2);
                    if (hxVarF == null) {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str2);
                        break;
                    } else {
                        hxVarF.p(i3, j2Var.d, j2Var.e);
                        break;
                    }
                }
            default:
                j2 j2Var2 = (j2) obj;
                tx txVar3 = (tx) wxVar.C.pollFirst();
                if (txVar3 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                    break;
                } else {
                    String str3 = txVar3.d;
                    int i4 = txVar3.e;
                    hx hxVarF2 = wxVar.c.f(str3);
                    if (hxVarF2 == null) {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                        break;
                    } else {
                        hxVarF2.p(i4, j2Var2.d, j2Var2.e);
                        break;
                    }
                }
        }
    }
}
