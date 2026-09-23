package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class s70 implements cz {
    public final /* synthetic */ int d;
    public final /* synthetic */ tf e;

    public /* synthetic */ s70(tf tfVar, int i) {
        this.d = i;
        this.e = tfVar;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        int i = this.d;
        tf tfVar = this.e;
        Map.Entry entry = (Map.Entry) obj;
        switch (i) {
            case 0:
                entry.getClass();
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                tfVar.u4(str, list);
                return str + ": " + list.size();
            default:
                entry.getClass();
                String str2 = (String) entry.getKey();
                List list2 = (List) entry.getValue();
                List listK2 = tfVar.K2(str2, list2);
                StringBuilder sbO = c40.o(str2, ": лента дала ");
                sbO.append(list2.size());
                sbO.append(", в кэше стало ");
                sbO.append(listK2.size());
                return sbO.toString();
        }
    }
}
