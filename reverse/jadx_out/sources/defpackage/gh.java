package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class gh implements ef0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ j4 b;

    public /* synthetic */ gh(j4 j4Var, int i) {
        this.a = i;
        this.b = j4Var;
    }

    @Override // defpackage.ef0
    public final void a() {
        int i = this.a;
        j4 j4Var = this.b;
        switch (i) {
            case 0:
                Bundle bundleC = ((p4) j4Var.h.c).c("android:support:activity-result");
                if (bundleC != null) {
                    hh hhVar = j4Var.n;
                    HashMap map = hhVar.b;
                    HashMap map2 = hhVar.a;
                    Bundle bundle = hhVar.g;
                    ArrayList<Integer> integerArrayList = bundleC.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleC.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        hhVar.d = bundleC.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        bundle.putAll(bundleC.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
                        for (int i2 = 0; i2 < stringArrayList.size(); i2++) {
                            String str = stringArrayList.get(i2);
                            if (map.containsKey(str)) {
                                Integer num = (Integer) map.remove(str);
                                if (!bundle.containsKey(str)) {
                                    map2.remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i2);
                            num2.intValue();
                            String str2 = stringArrayList.get(i2);
                            map2.put(num2, str2);
                            hhVar.b.put(str2, num2);
                        }
                        break;
                    }
                }
                break;
            default:
                jx jxVar = (jx) j4Var.v.e;
                jxVar.x.b(jxVar, jxVar, null);
                break;
        }
    }
}
