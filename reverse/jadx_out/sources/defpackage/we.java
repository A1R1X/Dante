package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class we implements cz {
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;
    public final /* synthetic */ long f;

    public /* synthetic */ we(int i, long j, String str) {
        this.d = i;
        this.e = str;
        this.f = j;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) throws JSONException {
        int i = this.d;
        long j = this.f;
        String str = this.e;
        JSONObject jSONObject = (JSONObject) obj;
        switch (i) {
            case 0:
                jSONObject.getClass();
                jSONObject.put(str, j);
                return r21.a;
            default:
                jSONObject.getClass();
                jSONObject.put("nodes_source", str);
                jSONObject.put("nodes_checked_at", j);
                return Boolean.TRUE;
        }
    }
}
