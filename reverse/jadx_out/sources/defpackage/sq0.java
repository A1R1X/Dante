package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class sq0 implements Serializable {
    public static final Throwable a(Object obj) {
        if (obj instanceof rq0) {
            return ((rq0) obj).d;
        }
        return null;
    }

    public static final boolean b(Serializable serializable) {
        return serializable instanceof rq0;
    }
}
