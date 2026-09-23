package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class f80 implements cz {
    public final /* synthetic */ int d;
    public final /* synthetic */ AtomicBoolean e;
    public final /* synthetic */ cz f;
    public final /* synthetic */ String g;

    public /* synthetic */ f80(AtomicBoolean atomicBoolean, cz czVar, String str, int i) {
        this.d = i;
        this.e = atomicBoolean;
        this.f = czVar;
        this.g = str;
    }

    @Override // defpackage.cz
    public final Object h(Object obj) {
        int i = this.d;
        r21 r21Var = r21.a;
        String str = this.g;
        cz czVar = this.f;
        AtomicBoolean atomicBoolean = this.e;
        int iIntValue = ((Integer) obj).intValue();
        switch (i) {
            case 0:
                if (atomicBoolean.compareAndSet(false, true) && czVar != null) {
                    czVar.h(str + ": первые upstream->client " + iIntValue + " B получены.");
                    break;
                }
                break;
            default:
                if (atomicBoolean.compareAndSet(false, true) && czVar != null) {
                    czVar.h(str + ": первые client->upstream " + iIntValue + " B отправлены.");
                    break;
                }
                break;
        }
        return r21Var;
    }
}
