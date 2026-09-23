package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class jv extends mr0 {
    public final HashMap h = new HashMap();

    @Override // defpackage.mr0
    public final jr0 a(Object obj) {
        return (jr0) this.h.get(obj);
    }

    @Override // defpackage.mr0
    public final Object b(Object obj) {
        Object objB = super.b(obj);
        this.h.remove(obj);
        return objB;
    }
}
