package defpackage;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class sv implements cz {
    public final /* synthetic */ int d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ sv(g81 g81Var, ArrayList arrayList) {
        this.d = 2;
        this.e = arrayList;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) throws JSONException {
        int i = this.d;
        r21 r21Var = r21.a;
        ArrayList arrayList = this.e;
        switch (i) {
            case 0:
                String str = (String) obj;
                str.getClass();
                arrayList.add(str);
                break;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                if (xw0.j0(str2, "#", false) && arrayList.size() < 10) {
                    arrayList.add(str2);
                    break;
                }
                break;
            default:
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                jSONObject.put("profiles", g81.u(arrayList));
                break;
        }
        return r21Var;
    }

    public /* synthetic */ sv(ArrayList arrayList, int i) {
        this.d = i;
        this.e = arrayList;
    }
}
