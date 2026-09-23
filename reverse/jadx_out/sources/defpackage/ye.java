package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class ye implements cz {
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;

    public /* synthetic */ ye(int i, long j) {
        this.d = i;
        this.e = j;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) throws JSONException {
        boolean z;
        int i = this.d;
        r21 r21Var = r21.a;
        long j = this.e;
        JSONObject jSONObject = (JSONObject) obj;
        switch (i) {
            case 0:
                jSONObject.getClass();
                jSONObject.put("opera_endpoint_feed_synced_at", j);
                return r21Var;
            case 1:
                jSONObject.getClass();
                jSONObject.put("opera_endpoint_feed_attempt_at", j);
                return r21Var;
            case 2:
                jSONObject.getClass();
                jSONObject.put("nodes_checked_at", j);
                return Boolean.TRUE;
            case 3:
                jSONObject.getClass();
                if (jSONObject.optLong("bg_failed_at", 0L) == j) {
                    z = false;
                } else {
                    jSONObject.put("bg_failed_at", j);
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                jSONObject.getClass();
                jSONObject.put("backfill_failed_at", j);
                return r21Var;
        }
    }
}
